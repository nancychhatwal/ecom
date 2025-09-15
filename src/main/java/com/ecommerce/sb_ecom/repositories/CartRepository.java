package com.ecommerce.sb_ecom.repositories;

import com.ecommerce.sb_ecom.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart,Long> {
    //we have to make use of a query manually because JPA Repository won't be able to find an attribute of the nested entity only by declaring the method.
    @Query("SELECT c FROM Cart c WHERE c.user.email=?1") //?1 means the first parameter passed in the method should be placed here.
    Cart findByUserEmail(String email);
    @Query("SELECT c FROM Cart c JOIN FETCH c.cartItems ci JOIN FETCH ci.product p WHERE p.id = ?1")
    List<Cart> findCartsByProductId(Long productId);

}
