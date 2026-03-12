package com.example.productorder.controller;

import com.example.productorder.baseModel.OrderModel;
import com.example.productorder.cilent.ExternalClientService;
import com.example.productorder.repository.ProductOrderRepository;
import com.example.productorder.services.ProductOrderServiceImp;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProductOrderControllerTest {

    @Mock
    ProductOrderServiceImp productOrderServiceImp;

    @InjectMocks
    ProductOrderController productOrderController;

    @Mock
    ProductOrderRepository productOrderRepository;

    @Mock
    ExternalClientService  externalClientService;

    @Test
    void addOrder() {
        OrderModel orderModel = new OrderModel();
        orderModel.setOrderId(1);
        orderModel.setOrderCategory("Order Category");
        orderModel.setOrderDescription("Order Description");
        orderModel.setOrderTotal(100);
        productOrderServiceImp.saveProductOrder(orderModel);
    }

    @Test
    void getOrderById() {
        productOrderController.getOrderById(1);
    }

    @Test
    void fallBackMethodForOrder() {
    }
}