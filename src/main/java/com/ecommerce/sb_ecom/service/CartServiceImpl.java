package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.Controller.AuthenticationController;
import com.ecommerce.sb_ecom.Exceptions.APIException;
import com.ecommerce.sb_ecom.Exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.Cart;
import com.ecommerce.sb_ecom.model.CartItem;
import com.ecommerce.sb_ecom.model.Product;
import com.ecommerce.sb_ecom.model.User;
import com.ecommerce.sb_ecom.payload.CartDTO;
import com.ecommerce.sb_ecom.payload.CartItemDTO;
import com.ecommerce.sb_ecom.payload.ProductDTO;
import com.ecommerce.sb_ecom.payload.UserDTO;
import com.ecommerce.sb_ecom.repositories.CartItemRepository;
import com.ecommerce.sb_ecom.repositories.CartRepository;
import com.ecommerce.sb_ecom.repositories.ProductRepository;
import com.ecommerce.sb_ecom.repositories.UserRepository;
import com.ecommerce.sb_ecom.security.services.UserDetailsImpl;
import com.ecommerce.sb_ecom.util.AuthUtils;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {
    @Autowired
    private CartRepository cartRepo;
    @Autowired
    private ProductRepository productRepo;
    @Autowired
    private AuthUtils authUtils;
    @Autowired
    private CartItemRepository cartItemRepo;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CartDTO addToCart(Long productId, Integer quantity){
    //Find existing cart or create one
    //Fetch the product from productId
    //Perform validations like checking if the product is in stock or not
    //Create cart Item
    //Save cart item
    //return updated cart

        Cart userCart = getCart(authUtils.getUserEmail());
        Product product = productRepo.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product","productId",productId));
        Integer stock = product.getQuantity();
        CartItem cartItem = cartItemRepo.findByCartIdAndProductId(userCart.getCartId(),productId);
        if(cartItem != null){
            throw new APIException("Product : "+product.getProductName()+" already exists in cart.");
        }
        if(stock == 0){
            throw new APIException("Product : "+product.getProductName()+" is out of stock.");
        }
        if(stock<quantity){
            throw new APIException("Please select quantity less than or equal to "+stock);
        }
        CartItem cartItemObj = new CartItem();
        cartItemObj.setProduct(product);
        cartItemObj.setCart(userCart);
        cartItemObj.setDiscount(product.getDiscount());
        cartItemObj.setProductPrice(product.getPrice());
        cartItemObj.setQuantity(quantity);
        cartItemRepo.save(cartItemObj);
       // product.setQuantity(stock-quantity); //we'll be updating stock when the order is placed
        userCart.setTotalPrice(userCart.getTotalPrice()+(product.getSpecialPrice()*quantity));
        userCart.getCartItems().add(cartItemObj);
        List<CartItem> cartItemList = userCart.getCartItems();
        List<ProductDTO> cartProductsList = cartItemList.stream().map(ci-> {
            ProductDTO pdto = modelMapper.map(ci.getProduct(), ProductDTO.class);
            pdto.setQuantity(quantity);
            return pdto;
        }).toList();
        Cart savedCart = cartRepo.save(userCart);
        CartDTO cartDto = modelMapper.map(savedCart,CartDTO.class);
        cartDto.setCartProducts(cartProductsList);

        return cartDto;
    }
    public Cart getCart(String email){
        Cart userCart = cartRepo.findByUserEmail(email);
        if(userCart != null){
            return userCart;
        }
        Cart cart = new Cart();
        cart.setTotalPrice(0.00);
        cart.setUser(authUtils.getLoggedInUser());
        return cartRepo.save(cart);
    }
    @Override
    public List<CartDTO> getCarts(){
        List<Cart> carts = cartRepo.findAll();
        if(carts.isEmpty()){
            throw new APIException("There are no carts to return.");
        }
        List<CartDTO> cartDtoList = carts.stream().map(cart->{
            CartDTO crt = modelMapper.map(cart,CartDTO.class);
            List<ProductDTO> prodDto = cart.getCartItems().stream().map(ci->{
                ProductDTO pdto = modelMapper.map(ci.getProduct(),ProductDTO.class);
                pdto.setQuantity(ci.getQuantity());
                return pdto;
            }).toList();
            crt.setCartProducts(prodDto);
            return crt;
        }).toList();
        return cartDtoList;
    }
    @Override
    public CartDTO getUserCart(){
        String userEmail = authUtils.getUserEmail();
        Cart cart = cartRepo.findByUserEmail(userEmail);
        if(cart == null){
            throw new APIException("Cart for logged-in user does not exist");
        }
        CartDTO crtDto = modelMapper.map(cart,CartDTO.class);
        List<ProductDTO> cartProductsList = cart.getCartItems().stream().map(ci-> {
            ProductDTO pdto = modelMapper.map(ci.getProduct(), ProductDTO.class);
            pdto.setQuantity(ci.getQuantity());
            return pdto;
        }).toList();
        crtDto.setCartProducts(cartProductsList);
        return crtDto;
        //return modelMapper.map(cart,CartDTO.class);
    }
    @Override
    @Transactional
    public CartDTO updateProductQuantity(Long productId, Integer quantity){
        Cart cart = getCart(authUtils.getUserEmail());
        if(cart == null){
            throw new APIException("You don't have any products in your cart!");
        }
        Product product = productRepo.findById(productId).orElseThrow(()->new ResourceNotFoundException("Product","productId",productId));
        Integer stock = product.getQuantity();
        if(stock == 0){
            throw new APIException("This product is out of stock");
        }
        if(stock<quantity){
            throw new APIException("Please select quantity less than or equal to "+stock);
        }
        CartItem cartItem = cartItemRepo.findByCartIdAndProductId(cart.getCartId(),productId);
        if(cartItem == null){
            throw new APIException("Product :"+product.getProductName()+" does not exist in the cart.");
        }
        Integer newQty = cartItem.getQuantity()+quantity;
        if(newQty<0){
            newQty=0;
            throw new APIException("Product has already been removed from the cart!");
        }
        cartItem.setQuantity(newQty);
        CartItem updatedCartItem=cartItemRepo.save(cartItem);
        if(updatedCartItem.getQuantity() == 0){
            cart.getCartItems().remove(updatedCartItem);
            updatedCartItem.setCart(null);
            cartItemRepo.deleteById(updatedCartItem.getCartItemId());
        }
        double price= quantity == -1 ? -(product.getSpecialPrice()) : product.getSpecialPrice();
        cart.setTotalPrice(cart.getTotalPrice()+price);
        cartRepo.save(cart);
        CartDTO cartDto = modelMapper.map(cart,CartDTO.class);
        List<ProductDTO> cartProductsList = cart.getCartItems().stream().map(ci-> {
            ProductDTO pdto = modelMapper.map(ci.getProduct(), ProductDTO.class);
            pdto.setQuantity(ci.getQuantity());
            return pdto;
        }).toList();
        cartDto.setCartProducts(cartProductsList);
        return cartDto;
    }
    @Override
    public String deleteProduct(Long cartId, Long productId){
        Cart cart = cartRepo.findById(cartId).orElseThrow(()->new ResourceNotFoundException("Cart","cartId",cartId));
        CartItem cartItem = cartItemRepo.findByCartIdAndProductId(cartId,productId);
        if(cartItem == null){
            throw new APIException("Item not found!");
        }
        double productPrice = cartItem.getProductPrice();
        Integer productQty = cartItem.getQuantity();
//        cart.getCartItems().remove(cartItem);
        cartItem.setCart(null);
        cartItemRepo.deleteById(cartItem.getCartItemId());
        cart.setTotalPrice(cart.getTotalPrice()-(productPrice*productQty));
       // cartItemRepo.deleteCartItemByProductIdAndCartId(cartId,productId);
        cartRepo.save(cart);
        return "Product removed from cart!";
    }
}
