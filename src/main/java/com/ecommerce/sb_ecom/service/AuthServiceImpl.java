package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.Exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.AppRole;
import com.ecommerce.sb_ecom.model.Role;
import com.ecommerce.sb_ecom.model.User;
import com.ecommerce.sb_ecom.payload.*;
import com.ecommerce.sb_ecom.repositories.RoleRepository;
import com.ecommerce.sb_ecom.repositories.UserRepository;
import com.ecommerce.sb_ecom.security.jwt.JWTUtils;
import com.ecommerce.sb_ecom.security.services.UserDetailsImpl;
import org.aspectj.bridge.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AuthServiceImpl implements AuthService{
    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    JWTUtils jwtUtils;
    @Autowired
    UserRepository userRepo;
    @Autowired
    RoleRepository roleRepo;

    public LoginResponseDTO authenticateUser(LoginRequestDTO req){
        /*STEP 1 : WE HAVE TO CREATE AN AUTH OBJECT.
                   AUTHENTICATION MANAGER,WITH THE HELP OF AUTH PROVIDER INTERNALLY,
                   VALIDATES THE USERNAME AND PASSWORD*/

        Authentication authObj=authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUserName(),req.getPassword()));
       /*STEP 2 : ONCE THE USER HAS BEEN AUTHENTICATED, SECURITY CONTEXT IS POPULATED,
                  WHERE ALL THE ROLES AND AUTHORIZATION PERMISSIONS RESIDE*/
        SecurityContextHolder.getContext().setAuthentication(authObj);// you’re telling Spring Security,“Hey, this request is being made by this authenticated user.”
        /*STEP 3 : OUR AUTHENTICATED USER WILL NOW BE REPRESENTED USING UserDetails, IN OUR CASE
                   OUR CUSTOM UserDetailsImpl*/
        UserDetailsImpl userDetails = (UserDetailsImpl)authObj.getPrincipal();//authenticated user
        /*STEP 4 : NOW THE USER HAS TO BE GIVEN JWT TOKEN,SO WE GET IT FROM OUR JWTUTILS*/
        //String jwtToken = jwtUtils.generateTokenFromUserName(userDetails);
        ResponseCookie jwtFromCookie = jwtUtils.generateJwtCookie(userDetails);
       // System.out.println("jwtToken->"+jwtToken);
        /*STEP 5 : WE ALSO NEED TO SEND IN THE RESPONSE WHAT ALL ROLES THE USER HAS*/
        List<String> roles = authObj.getAuthorities()
                            .stream()
                            .map(item->item.getAuthority()).toList();
        //LoginResponseDTO response = new LoginResponseDTO(userDetails.getId(),jwtToken,userDetails.getUsername(),roles);
        LoginResponseDTO response = new LoginResponseDTO(userDetails.getId(),userDetails.getUsername(),roles,jwtFromCookie);
        return response;
        //return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE,jwtFromCookie.toString()).body(response);
    }

    @Override
    public ResponseEntity<MessageResponse> registerUser(SignupRequestDTO signupReq) {
        System.out.println("signupReq->"+signupReq.toString());
        if(userRepo.existsByUserName(signupReq.getUsername())){
            System.out.println("User already exists");
            return ResponseEntity.badRequest().body(new MessageResponse("Username already taken"));
        }
        if(userRepo.existsByEmail(signupReq.getEmail())){
            return ResponseEntity.badRequest().body(new MessageResponse("Email already taken"));
        }
        User user = new User(signupReq.getUsername(),signupReq.getEmail(),signupReq.getPassword());
        System.out.println("User->"+user.toString());
        Set<String> inputRoles = signupReq.getRoles();
        Set<Role> roles = new HashSet<>();
        if(inputRoles.isEmpty()){
            Role role = roleRepo.findByRoleName(AppRole.ROLE_USER).orElseThrow(()->new ResourceNotFoundException("Role does not exist"));
            roles.add(role);
        }
        else{
            inputRoles.forEach(role->{
                switch(role){
                    case "admin":
                        Role adminrole = roleRepo.findByRoleName(AppRole.ROLE_ADMIN).orElseThrow(()->new ResourceNotFoundException("Role does not exist"));
                        roles.add(adminrole);
                        break;
                    case "seller":
                        Role sellerrole = roleRepo.findByRoleName(AppRole.ROLE_SELLER).orElseThrow(()->new ResourceNotFoundException("Role does not exist"));
                        roles.add(sellerrole);
                        break;
                    default:
                        Role userrole = roleRepo.findByRoleName(AppRole.ROLE_USER).orElseThrow(()->new ResourceNotFoundException("Role does not exist"));
                        roles.add(userrole);
                }
            });
        }
        user.setRoles(roles);
        userRepo.save(user);
        return ResponseEntity.ok(new MessageResponse("Registration Successful"));
    }
    public String getUsername(Authentication authObj){
        if(authObj != null){
            return authObj.getName();
        }
        return null;
    }
    public UserDTO getUserDetails(Authentication authObj){
        UserDetailsImpl userDetails = (UserDetailsImpl)authObj.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream().map(role->role.getAuthority()).toList();
        UserDTO userDto = new UserDTO(userDetails.getId(),userDetails.getUsername(),userDetails.getEmail(),roles);
        return userDto;
    }
    public ResponseCookie signout(){
        return jwtUtils.getCleanCookie();
    }
}
