package com.ecommerce.sb_ecom.payload;

import java.util.List;

public class CartDTO {
    private Long cartId;
    private double price=0.0;
    private List<ProductDTO> cartProducts;

    public CartDTO() {
    }

    public CartDTO(Long cartId, double price, List<ProductDTO> cartProducts) {
        this.cartId = cartId;
        this.price = price;
        this.cartProducts = cartProducts;
    }

    public Long getCartId() {
        return cartId;
    }

    public void setCartId(Long cartId) {
        this.cartId = cartId;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<ProductDTO> getCartProducts() {
        return cartProducts;
    }

    public void setCartProducts(List<ProductDTO> cartProducts) {
        this.cartProducts = cartProducts;
    }

    @Override
    public String toString() {
        return "CartDTO{" +
                "cartId=" + cartId +
                ", price=" + price +
                ", cartProducts=" + cartProducts +
                '}';
    }
}
