package com.ecommerce.sb_ecom.security.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class AuthTokenFilter extends OncePerRequestFilter { //ensuring that the filter executes once for each request
     @Autowired
     private JWTUtils jwtUtils;
     @Autowired
     private UserDetailsService userDetailsService;
     private static final Logger logger = LoggerFactory.getLogger(AuthTokenFilter.class);
    @Override
    //This method is overridden to define the filtering logic. It takes in the request and response objects and a filter chain to proceed with.
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        logger.debug("AuthTokenFilter called for URI : {}",request.getRequestURI());
        try{
           // String jwt = jwtUtils.getJwtFromHeader(request);//extract the JWT from the request, often from the Authorization header.
            String jwt = getJwtFromRequest(request);
            System.out.println("jwt in AuthTokenFilter->"+jwt);
            if(jwt != null && jwtUtils.validateJwtToken(jwt)){ //Here, it checks if the JWT exists and is valid. If valid, it proceeds to set the authentication context.
               /*After validation, this code converts the JWT into an Authentication object that represents
               the user and their roles, setting it in the SecurityContext.
                This informs the application about the user's authentication status.*/
                String username = jwtUtils.getUserNameFromToken(jwt);
                UserDetails userDetails =  userDetailsService.loadUserByUsername(username);
                UsernamePasswordAuthenticationToken authenticationObj = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
                authenticationObj.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationObj);
            }
            /*At this point, the filter chain is allowed to continue, moving to the next
            filter or the requested resource.*/
            filterChain.doFilter(request,response);
        }
        catch(Exception e){
            logger.error("Could not set the user Authentication : {}",e);
        }
    }
    //this method will retrieve jwt token based on how it has been passed,i.e., via header using authorization or via cookie
    public String getJwtFromRequest(HttpServletRequest request){
       String jwtFromHeader =  jwtUtils.getJwtFromHeader(request);
       if(jwtFromHeader != null){
           return jwtFromHeader;
       }
       String jwtFromCookie = jwtUtils.getJwtFromCookie(request);
       if(jwtFromCookie != null){
           return jwtFromCookie;
       }
       return null;
    }
}
