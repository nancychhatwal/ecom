package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.payload.CartDTO;
import jakarta.transaction.Transactional;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface CartService {
    CartDTO addToCart(Long productId, Integer quantity);
    List<CartDTO> getCarts();

    CartDTO getUserCart();
    @Transactional
    CartDTO updateProductQuantity(Long productId, Integer quantity);
    @Transactional
    String deleteProduct(Long cartId, Long productId);
}
