package com.example.productorder.controller;

import com.example.productorder.baseModel.OrderModel;
import com.example.productorder.repository.dto.ProductOrderDTO;
import com.example.productorder.repository.ProductOrderRepository;
import com.example.productorder.services.ProductOrderServiceImp;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductOrderControllerTest {

    @InjectMocks
    ProductOrderController productOrderController;
    @Mock
    ProductOrderServiceImp productOrderServiceImp;
    @Mock
    ProductOrderRepository productOrderRepository;

    @BeforeEach
    void setUp() {
        System.out.println("setUp test");
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDown test");
    }

    @Test
    void addOrderSuccessfully() {
        System.out.println(" Started addOrder test");
        OrderModel productOrder = new OrderModel();
        productOrder.setOrderId(12);
        productOrder.setOrderDate("2025-11-06 21:45:10");
        productOrder.setOrderDescription("Order Description");
        productOrder.setOrderStatus("Order Status");
        productOrder.setOrderType("Order Type");
        productOrder.setOrderPrice("Order Price");
        productOrder.setOrderQuantity(1);
        productOrder.setOrderTotal(100);
        productOrder.setOrderCategory("Order Category");

        productOrderController.addOrder(productOrder);

        System.out.println(" End addOrder test");

    }

    @Test
    void getOrderById() {

    }
}