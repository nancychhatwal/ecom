package com.ecommerce.sb_ecom.payload;

import com.ecommerce.sb_ecom.model.Order;
import com.ecommerce.sb_ecom.model.Product;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class OrderItemDTO {
    private Long orderItemId;
    private ProductDTO product;
    @JsonIgnore
    private OrderDTO order;
    private Integer quantity;
    private double discount;
    private double orderItemPrice;

    public OrderItemDTO() {
    }

    public OrderItemDTO(Long orderItemId, ProductDTO product, OrderDTO order, Integer quantity, double discount, double orderItemPrice) {
        this.orderItemId = orderItemId;
        this.product = product;
        this.order = order;
        this.quantity = quantity;
        this.discount = discount;
        this.orderItemPrice = orderItemPrice;
    }

    public Long getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(Long orderItemId) {
        this.orderItemId = orderItemId;
    }

    public ProductDTO getProduct() {
        return product;
    }

    public void setProduct(ProductDTO product) {
        this.product = product;
    }

    public OrderDTO getOrder() {
        return order;
    }

    public void setOrder(OrderDTO order) {
        this.order = order;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getOrderItemPrice() {
        return orderItemPrice;
    }

    public void setOrderItemPrice(double orderItemPrice) {
        this.orderItemPrice = orderItemPrice;
    }
}
