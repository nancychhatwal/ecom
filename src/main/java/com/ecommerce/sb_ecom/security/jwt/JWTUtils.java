package com.ecommerce.sb_ecom.security.jwt;

import com.ecommerce.sb_ecom.security.services.UserDetailsImpl;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.util.WebUtils;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Component
public class JWTUtils {
    //Getting JWT from header
    //Generating Token from username
    //Getting username from JWT token
    //Generate Signing key
    //Validate JWT token

    public static final Logger logger = LoggerFactory.getLogger(JWTUtils.class);
    @Value("${spring.app.jwtExpirationMs}")
    //Value will be injected from application.properties
    public Integer expirationInMs;
    @Value("${spring.app.jwtSecret}")
    //Value will be injected from application.properties
    public String jwtSecret;
    @Value("${spring.app.jwtCookieName}")
    private String jwtCookieName;
    //Getting JWT from header
    public  String getJwtFromHeader(HttpServletRequest request){
        String bearerToken=request.getHeader("Authorization");//We pass the token in the format Authorization:Bearer<Token>
        System.out.println("bearerToken"+bearerToken);
        logger.debug("Authorization header : {}",bearerToken);
        if(bearerToken != null && bearerToken.startsWith("Bearer ")){
            return bearerToken.substring(7); //because we want the token string after the string "Bearer"
        }
        return null;
    }
    public String getJwtFromCookie(HttpServletRequest request){
       Cookie jwt = WebUtils.getCookie(request,jwtCookieName);//get the attribute from the request, which is holding the jwt token in the cookie
        if(jwt != null){
            return jwt.getValue();
        }
        return null;
    }
    public ResponseCookie generateJwtCookie(UserDetailsImpl userDetails){
        String jwtFromUsername = generateTokenFromUserName(userDetails);
        ResponseCookie responsCookie = ResponseCookie.from(jwtCookieName,jwtFromUsername)
                                                        .path("/api")//this cookie will be valid acorss this path
                                                        .maxAge(24*60*60)//life of the cookie, eg , 24 hours
                                                        .httpOnly(false)//indicates whether a cookie should be accessible through client-side scripts (e.g., JavaScript).
                                                        .build();
        return responsCookie;
    }

    //Generating Token from username
     public String generateTokenFromUserName(UserDetails userDetails){
        String username = userDetails.getUsername();
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(new Date().getTime()+expirationInMs))
                .signWith(key())//getting signed it by secret key
                .compact();//to make the token compact
     }

     //Getting username from JWT token
    public String getUserNameFromToken(String token){
        return Jwts.parser()
                .verifyWith((SecretKey) key())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
    public ResponseCookie getCleanCookie(){
        ResponseCookie responseCookie = ResponseCookie.from(jwtCookieName,null)
                                        .path("/api")
                                        .build();
        return responseCookie;
    }
    //Generate Signed-key
    public Key key(){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }

    //Validate JWT token
    public Boolean validateJwtToken(String authToken){
        try{
            System.out.println("Validate");
            Jwts.parser().verifyWith((SecretKey) key()).build().parseSignedClaims(authToken);
            return true;
        }
        catch(MalformedJwtException ex){
            logger.error("Invalid Jwt Token : {}",ex.getMessage());
        }
        catch(ExpiredJwtException ex){
            logger.error("Expired Jwt Token : {}",ex.getMessage());
        }
        catch(UnsupportedJwtException ex){
            logger.error("Jwt Token is unsupported : {}",ex.getMessage());
        }
        catch(IllegalArgumentException ex){
            logger.error("Jwt claims string is empty : {}",ex.getMessage());
        }
        return false;
    }
}
