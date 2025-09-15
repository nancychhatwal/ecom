package com.ecommerce.sb_ecom.util;

import com.ecommerce.sb_ecom.Exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.User;
import com.ecommerce.sb_ecom.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class AuthUtils {
    @Autowired
    private UserRepository userRepo;

    public String getUserEmail(){
        Authentication authObj = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepo.findByUserName(authObj.getName()).orElseThrow(()->new UsernameNotFoundException("User does not exist"));
        return user.getEmail();
    }
    public Long getUserId(){
        Authentication authObj = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepo.findByUserName(authObj.getName()).orElseThrow(()->new UsernameNotFoundException("User does not exist"));
        return user.getUserId();
    }
    public User getLoggedInUser(){
        Authentication authObj = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepo.findByUserName(authObj.getName()).orElseThrow(()->new UsernameNotFoundException("User does not exist"));
        return user;
    }
}
