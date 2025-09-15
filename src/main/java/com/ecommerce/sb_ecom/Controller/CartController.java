package com.ecommerce.sb_ecom.Controller;

import com.ecommerce.sb_ecom.payload.CartDTO;
import com.ecommerce.sb_ecom.service.CartService;
import jakarta.transaction.Transactional;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CartController {
    @Autowired
    private CartService cartService;

    @PostMapping("/carts/products/{productId}/quantity/{quantity}")
    public ResponseEntity<CartDTO> addToCart(@PathVariable Long productId, @PathVariable Integer quantity){
        CartDTO cartDto = cartService.addToCart(productId,quantity);
        return new ResponseEntity<>(cartDto, HttpStatus.CREATED);
    }
    /*By analyzing all carts, businesses can gain insights into customer preferences and behaviors,
    such as popular products or common combinations of items that are added together.
    This data can guide marketing strategies and inventory management.
    The items in shopping carts represent potential sales. By monitoring these carts,
    businesses can identify opportunities to convert abandoned carts into sales through targeted
    promotions or reminders, thereby increasing revenue.
    * */
    @GetMapping("/carts")
    public ResponseEntity<List<CartDTO>> getAllCarts(){
        return new ResponseEntity<List<CartDTO>>(cartService.getCarts(),HttpStatus.FOUND);
    }
    //Let's say if our app scales, we might want to maintain different carts for a particular user, one for mobile and one for desktop
    @GetMapping("/carts/users/cart")
    public ResponseEntity<CartDTO> getUserCart(){
        return new ResponseEntity<>(cartService.getUserCart(),HttpStatus.OK);
    }
    @PutMapping("/carts/products/{productId}/quantity/{quantity}") //here,quantity will either be +1 or -1, denoting increase the quantity or decrease it
    public ResponseEntity<CartDTO> updateProductQuantity(@PathVariable Long productId,@PathVariable Integer quantity){
        CartDTO cartDto = cartService.updateProductQuantity(productId,quantity);
        return new ResponseEntity<>(cartDto, HttpStatus.OK);
    }
    @DeleteMapping("/carts/{cartId}/products/{productId}")
    public ResponseEntity<String> deleteProductFromCart(@PathVariable Long cartId,@PathVariable Long productId){
        return new ResponseEntity<String>(cartService.deleteProduct(cartId,productId),HttpStatus.OK);
    }
}
