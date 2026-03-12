package com.example.productorder.services;

import com.example.productorder.baseModel.OrderModel;
import com.example.productorder.repository.ProductOrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProductOrderServiceImpTest {

    @Mock
    ProductOrderRepository productOrderRepository;

    @InjectMocks
    ProductOrderServiceImp productOrderServiceImp;

    @Test
    void saveProductOrder() {
        OrderModel  orderModel = new OrderModel();
        productOrderServiceImp.saveProductOrder(orderModel);
    }

    @Test
    void getProductOrderId() {
        productOrderServiceImp.getProductOrderId(1);
    }
}