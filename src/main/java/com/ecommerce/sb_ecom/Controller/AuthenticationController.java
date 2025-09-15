package com.ecommerce.sb_ecom.Controller;

import com.ecommerce.sb_ecom.payload.*;
import com.ecommerce.sb_ecom.repositories.RoleRepository;
import com.ecommerce.sb_ecom.repositories.UserRepository;
import com.ecommerce.sb_ecom.security.jwt.JWTUtils;
import com.ecommerce.sb_ecom.security.services.UserDetailsImpl;
import com.ecommerce.sb_ecom.service.AuthService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {
    @Autowired
    AuthenticationManager authManager;
    @Autowired
    JWTUtils jwtUtils;
    @Autowired
    UserRepository userRepo;
    @Autowired
    RoleRepository roleRepo;
    @Autowired
    AuthService authService;
    @Autowired
    PasswordEncoder passwordEncoder;//this will be injected from SecurityConfig configuration file, because we've created a bean for PasswordEncoder there, telling Spring that this is the type of PasswordEncode we wanna use instead of your default
    //HERE WE GET USER CREDS IN THE PARAMETER

    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequestDTO loginReq){
        LoginResponseDTO response = authService.authenticateUser(loginReq);
        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE,response.getJwtFromCookie().toString()).body(response);
    }
//    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequestDTO loginReq){
//        //STEP 1 : WE HAVE TO CREATE AN AUTH OBJECT
//        Authentication authObj;
//        try{
//            //STEP 2 : OBJECT IS SHARED WITH AUTH MANAGER, WHICH AUTHENTICATES THE USER WITH THE HELP OF AUTH PROVIDER INTERNALLY
//            authObj = authManager.authenticate(new UsernamePasswordAuthenticationToken(loginReq.getUserName(),loginReq.getPassword()));
//
//        }
//        catch(AuthenticationException e){
//            Map<String,Object> body = new HashMap<>();
//            body.put("message","Bad Credentials!!");
//            body.put("status",false);
//            return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
//        }
//        //STEP 3:ONCE THE USER IS AUTHENTICATED,SECURITY CONTEXT IS POPULATED
//        SecurityContextHolder.getContext().setAuthentication(authObj);
//        UserDetailsImpl userDetails = (UserDetailsImpl)authObj.getPrincipal();//getPrincipal() is used to obtain the authenticated user from the current Authentication object.
//        //STEP 4 : NOW THAT THE USER HAS BEEN AUTHENTICATED, SERVER WILL GENERATE A JWT TOKEN AND GIVE IT TO THE USER
//        String jwt = jwtUtils.generateTokenFromUserName(userDetails);
//        //STEP 5 : GET ROLES(AUTHORIZATION INFO BASICALLY) FROM AUTH OBJECT
//        List<String> roles = authObj.getAuthorities().stream()
//                .map(item->item.getAuthority())
//                .toList();
//        LoginResponseDTO res = new LoginResponseDTO(jwt,userDetails.getUsername(),roles);
//        return ResponseEntity.ok(res);
//    }

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequestDTO signupReq){
        return authService.registerUser(signupReq);
    }
//    public ResponseEntity<?> registerUser(@RequestBody SignupRequestDTO signupReq){
//        if(userRepo.existsByUserName(signupReq.getUsername())){
//            return  ResponseEntity.badRequest().body(new MessageResponse("Username already taken!"));
//        }
//        if(userRepo.existsByEmail(signupReq.getEmail())){
//            return ResponseEntity.badRequest().body(new MessageResponse("Email already taken!"));
//        }
//        User user = new User(signupReq.getUsername(),signupReq.getEmail(),passwordEncoder.encode(signupReq.getPassword()));
//        Set<String> inputRoles = signupReq.getRoles();
//        Set<Role> roles = new HashSet<>();
//        if(inputRoles.isEmpty()){
//            //add user role by default if input hasn't provided any roles
//            Role userRole = roleRepo.findByRoleName(AppRole.ROLE_USER).orElseThrow(()->new RuntimeException("Role Not Found!!"));
//            roles.add(userRole);
//        }
//        else{
//            inputRoles.forEach(role->{
//                switch(role){
//                    case "admin":
//                        Role adminRole = roleRepo.findByRoleName(AppRole.ROLE_ADMIN).orElseThrow(()->new RuntimeException("Role Not Found!!"));
//                        roles.add(adminRole);
//                        break;
//                    case "seller":
//                        Role sellerRole = roleRepo.findByRoleName(AppRole.ROLE_SELLER).orElseThrow(()->new RuntimeException("Role Not Found!!"));
//                        roles.add(sellerRole);
//                        break;
//                    default:
//                        Role userRole = roleRepo.findByRoleName(AppRole.ROLE_USER).orElseThrow(()->new RuntimeException("Role Not Found!!"));
//                        roles.add(userRole);
//
//                }
//            });
//        }
//        user.setRoles(roles);
//        return ResponseEntity.ok(new MessageResponse("User has been registered"));
//    }

    @GetMapping("/currentUser")
    public String getCurrentUsername(Authentication authObj){
        return authService.getUsername(authObj);
    }
    @GetMapping("/userDetails")
    public UserDTO getCurrentUserDetails(Authentication authObj){
        return authService.getUserDetails(authObj);
    }
    @PostMapping("/signout")
    public ResponseEntity<?> signout(){
        ResponseCookie responseCookie = authService.signout();
        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE,responseCookie.toString())
                                .body(new MessageResponse("You have been signed out!!"));
    }
}
