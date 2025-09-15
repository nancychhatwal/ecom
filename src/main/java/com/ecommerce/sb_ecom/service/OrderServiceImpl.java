package com.ecommerce.sb_ecom.service;

import com.ecommerce.sb_ecom.Exceptions.APIException;
import com.ecommerce.sb_ecom.Exceptions.ResourceNotFoundException;
import com.ecommerce.sb_ecom.model.*;
import com.ecommerce.sb_ecom.payload.*;
import com.ecommerce.sb_ecom.repositories.*;
import com.ecommerce.sb_ecom.util.AuthUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository orderRepo;
    @Autowired
    private OrderItemRepository orderItemRepo;
    @Autowired
    private PaymentRepository paymentRepo;
    @Autowired
    private CartRepository cartRepo;
    @Autowired
    private AddressRepository addressRepo;
    @Autowired
    private ProductRepository productRepo;
    @Autowired
    private CartService cartService;
    @Autowired
    private AuthUtils authUtils;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public OrderDTO placeOrder(String paymentMethod, OrderRequestDTO order){
        //create order object
        String email = authUtils.getUserEmail();
        Cart cart = cartRepo.findByUserEmail(email);
        if(cart == null){
            throw new APIException("Cart is empty!");
        }

        Address address = addressRepo.findById(order.getAddressId()).orElseThrow(()->new ResourceNotFoundException("Address","addressId",order.getAddressId()));

        Order orderObj = new Order();
        orderObj.setEmail(email);
        orderObj.setAddress(address);
        orderObj.setOrderDate(LocalDate.now());
        orderObj.setOrderStatus("Accepted");
        orderObj.setTotalAmount(cart.getTotalPrice());

        //create payment
        Payment payment = new Payment();
        payment.setOrder(orderObj);
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentGatewayId(order.getPgPaymentId());
        payment.setPaymentGatewayStatus(order.getPgStatus());
        payment.setPgName(order.getPgName());
        payment.setPgResponseMessage(order.getPgResponseMessage());
        orderObj.setPayment(payment);
        Payment savedPayment = paymentRepo.save(payment);
        orderObj.setPayment(savedPayment);
        Order savedOrder = orderRepo.save(orderObj);

        //convert cart items to order items
        List<CartItem> cartItems = cart.getCartItems();
        if(cartItems.isEmpty()){
            throw new APIException("Cart is empty!");
        }
        List<OrderItem> orderItems = new ArrayList<>();
        cartItems.forEach(ci->{
            OrderItem oi = new OrderItem();
            oi.setDiscount(ci.getDiscount());
            oi.setQuantity(ci.getQuantity());
            //oi.setOrderItemId(ci.getCartItemId());
            oi.setOrderItemPrice(ci.getProductPrice());
            oi.setProduct(ci.getProduct());
            oi.setOrder(savedOrder);
            orderItems.add(oi);
        });
        List<OrderItem> savedOrderItems = orderItemRepo.saveAll(orderItems);

        //update the inventory : reduce the quantity of each product for which order has been placed
        List<Product> products = new ArrayList<>();
        Map<Long,Long> productVsCart = new HashMap<>();
        cartItems.forEach(ci->{
            Product product = ci.getProduct();
            System.out.println("product->"+product.getProductName());
            product.setQuantity(product.getQuantity()-ci.getQuantity());
            products.add(product);
            productVsCart.put(product.getProductId(),cart.getCartId());
        });
        //remove product from the cart
        for(Long p : productVsCart.keySet()){
            cartService.deleteProduct(productVsCart.get(p),p);
        }
        //update inventory
        productRepo.saveAll(products);

        //Prepare response
        OrderDTO orderDto = modelMapper.map(savedOrder,OrderDTO.class);
        //List<OrderItemDTO> orderItemDto = savedOrderItems.stream().map(oi -> modelMapper.map(oi, OrderDTO.class)).toList();
        List<OrderItemDTO> orderItemDto = savedOrderItems.stream()
                .map(oi -> modelMapper.map(oi, OrderItemDTO.class))
                .collect(Collectors.toList());

        orderDto.setOrderItems(orderItemDto);
        return orderDto;
    }
}
