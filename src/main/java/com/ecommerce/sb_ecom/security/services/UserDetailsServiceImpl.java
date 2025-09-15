package com.ecommerce.sb_ecom.security.services;

import com.ecommerce.sb_ecom.Exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.User;
import com.ecommerce.sb_ecom.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    UserRepository userRepo;

    @Override
    @Transactional
    /*It marks a method (or class) as transactional, meaning the method runs within a database transaction.
      Spring manages the transaction boundaries: begin, commit, and rollback.
      If an unchecked (runtime) exception is thrown, the transaction will roll back by default.
      Checked exceptions do not trigger rollback unless configured.*/
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUserName(username).orElseThrow(()->new UsernameNotFoundException("User with username "+username+" could not be found!"));
        return UserDetailsImpl.build(user);
    }
}
