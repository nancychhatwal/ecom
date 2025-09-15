package com.ecommerce.sb_ecom.model;

import jakarta.persistence.*;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;
    @OneToOne(mappedBy = "payment",cascade = {CascadeType.PERSIST,CascadeType.MERGE})
    private Order order;
    private String paymentMethod;
    private String paymentGatewayId;
    private String paymentGatewayStatus;
    private String pgResponseMessage;
    private String pgName;

    public Payment(Long paymentId,String paymentMethod,String paymentGatewayId,String paymentGatewayStatus,String pgResponseMessage,String pgName){
        this.paymentId=paymentId;
        this.paymentGatewayId=paymentGatewayId;
        this.paymentMethod=paymentMethod;
        this.paymentGatewayStatus=paymentGatewayStatus;
        this.pgName = pgName;
        this.pgResponseMessage=pgResponseMessage;
    }

    public Payment() {
    }

    public Payment(Long paymentId, Order order, String paymentMethod, String paymentGatewayId, String paymentGatewayStatus, String pgResponseMessage, String pgName) {
        this.paymentId = paymentId;
        this.order = order;
        this.paymentMethod = paymentMethod;
        this.paymentGatewayId = paymentGatewayId;
        this.paymentGatewayStatus = paymentGatewayStatus;
        this.pgResponseMessage = pgResponseMessage;
        this.pgName = pgName;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentGatewayId() {
        return paymentGatewayId;
    }

    public void setPaymentGatewayId(String paymentGatewayId) {
        this.paymentGatewayId = paymentGatewayId;
    }

    public String getPaymentGatewayStatus() {
        return paymentGatewayStatus;
    }

    public void setPaymentGatewayStatus(String paymentGatewayStatus) {
        this.paymentGatewayStatus = paymentGatewayStatus;
    }

    public String getPgResponseMessage() {
        return pgResponseMessage;
    }

    public void setPgResponseMessage(String pgResponseMessage) {
        this.pgResponseMessage = pgResponseMessage;
    }

    public String getPgName() {
        return pgName;
    }

    public void setPgName(String pgName) {
        this.pgName = pgName;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentId=" + paymentId +
                ", order=" + order +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", paymentGatewayId='" + paymentGatewayId + '\'' +
                ", paymentGatewayStatus='" + paymentGatewayStatus + '\'' +
                ", pgResponseMessage='" + pgResponseMessage + '\'' +
                ", pgName='" + pgName + '\'' +
                '}';
    }
}
