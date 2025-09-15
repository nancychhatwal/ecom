package com.ecommerce.sb_ecom.repositories;

import com.ecommerce.sb_ecom.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    //Optional<T> is a container object that may or may not contain a non-null value of type T.
    //It helps you express the possibility of absence without returning null and without risking NullPointerException.
    Optional<User> findByUserName(String username);
    Boolean existsByUserName(String username);
    Boolean existsByEmail(String email);

}
