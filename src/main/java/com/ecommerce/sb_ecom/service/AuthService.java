package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.payload.*;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

public interface AuthService {
    LoginResponseDTO authenticateUser(LoginRequestDTO req);
    ResponseEntity<MessageResponse> registerUser(SignupRequestDTO signupReq);
    String getUsername(Authentication authObj);
    UserDTO getUserDetails(Authentication authObj);
    ResponseCookie signout();
}
