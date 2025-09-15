package com.ecommerce.sb_ecom.payload;

import org.springframework.http.ResponseCookie;

import java.util.List;
public class LoginResponseDTO {
    private Long id;
  //private String jwtToken;
    private String userName;
    private List<String> userRoles;
    private ResponseCookie jwtFromCookie;

    public LoginResponseDTO(Long id, String userName, List<String> userRoles, ResponseCookie jwtFromCookie) {
        this.id = id;
        this.userName = userName;
        this.userRoles = userRoles;
        this.jwtFromCookie = jwtFromCookie;
    }

    public LoginResponseDTO(Long id, String jwtToken, String userName, List<String> userRoles) {
        this.id = id;
       // this.jwtToken = jwtToken;
        this.userName = userName;
        this.userRoles = userRoles;
    }

    public ResponseCookie getJwtFromCookie() {
        return jwtFromCookie;
    }

    public void setJwtFromCookie(ResponseCookie jwtFromCookie) {
        this.jwtFromCookie = jwtFromCookie;
    }

//    public String getJwtToken() {
//        return jwtToken;
//    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

//    public void setJwtToken(String jwtToken) {
//        this.jwtToken = jwtToken;
//    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public List<String> getUserRoles() {
        return userRoles;
    }

    public void setUserRoles(List<String> userRoles) {
        this.userRoles = userRoles;
    }
}
