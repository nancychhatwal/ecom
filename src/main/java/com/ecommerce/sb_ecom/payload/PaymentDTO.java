package com.ecommerce.sb_ecom.payload;

import com.ecommerce.sb_ecom.model.Order;

public class PaymentDTO {
    private Long paymentId;
    private String paymentMethod;
    private String paymentGatewayId;
    private String paymentGatewayStatus;
    private String pgResponseMessage;
    private String pgName;

    public PaymentDTO() {
    }

    public PaymentDTO(Long paymentId, String paymentMethod, String paymentGatewayId, String paymentGatewayStatus, String pgResponseMessage, String pgName) {
        this.paymentId = paymentId;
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
}
