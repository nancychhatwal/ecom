package com.ecommerce.sb_ecom.model;

import jakarta.persistence.*;

@Entity
@Table(name="cart_items")
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartItemId;
    private double discount;
    private double productPrice;
    private Integer quantity;
    @ManyToOne
    @JoinColumn(name="product_id")
    private Product product;
    @ManyToOne
    @JoinColumn(name="cart_id")
    private Cart cart;

    public CartItem() {
    }

    public CartItem(Long cartItemId, double discount, double productPrice, Integer quantity, Product productId, Cart cart) {
        this.cartItemId = cartItemId;
        this.discount = discount;
        this.productPrice = productPrice;
        this.quantity = quantity;
        this.product = product;
        this.cart = cart;
    }

    public Long getCartItemId() {
        return cartItemId;
    }

    public void setCartItemId(Long cartItemId) {
        this.cartItemId = cartItemId;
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

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    @Override
    public String toString() {
        return "CartItem{" +
                "cartItemId=" + cartItemId +
                ", discount=" + discount +
                ", productPrice=" + productPrice +
                ", quantity=" + quantity +
                ", product=" + product +
                ", cart=" + cart +
                '}';
    }
}
