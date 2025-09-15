package com.ecommerce.sb_ecom.payload;

import com.ecommerce.sb_ecom.model.Cart;
import com.ecommerce.sb_ecom.model.Product;

public class CartItemDTO {
    private Long cartItemId;
    private CartDTO cart;
    private double discount;
    private double productPrice;
    private Integer quantity;
    private ProductDTO product;

    public CartItemDTO() {
    }

    public CartItemDTO(Long cartItemId, CartDTO cart, double discount, double productPrice, Integer quantity, ProductDTO product) {
        this.cartItemId = cartItemId;
        this.cart = cart;
        this.discount = discount;
        this.productPrice = productPrice;
        this.quantity = quantity;
        this.product = product;
    }

    public Long getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(Long cartItemId) {
        this.cartItemId = cartItemId;
    }

    public CartDTO getCart() {
        return cart;
    }

    public void setCart(CartDTO cart) {
        this.cart = cart;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public ProductDTO getProduct() {
        return product;
    }

    public void setProduct(ProductDTO product) {
        this.product = product;
    }

    @Override
    public String toString() {
        return "CartItemDTO{" +
                "cartItemId=" + cartItemId +
                ", cart=" + cart +
                ", discount=" + discount +
                ", productPrice=" + productPrice +
                ", quantity=" + quantity +
                ", product=" + product +
                '}';
    }
}
