package com.example.productorder.controller;

import com.example.productorder.baseModel.OrderModel;
import com.example.productorder.cilent.ExternalClientService;
import com.example.productorder.repository.ProductOrderRepository;
import com.example.productorder.repository.dto.ProductOrderDTO;
import com.example.productorder.services.ProductOrderServiceImp;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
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
        orderModel.setOrderId(12);

        productOrderServiceImp.saveProductOrder(orderModel);
        Assertions.assertEquals(12,orderModel.getOrderId());

    }

    @Test
    void getOrderById() {
        productOrderController.getOrderById(1);
    }

}