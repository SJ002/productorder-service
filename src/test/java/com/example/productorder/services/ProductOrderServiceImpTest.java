package com.example.productorder.services;

import com.example.productorder.baseModel.OrderModel;
import com.example.productorder.repository.ProductOrderRepository;
import com.example.productorder.repository.dto.ProductOrderDTO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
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
        orderModel.setOrderId(1);
        productOrderServiceImp.saveProductOrder(orderModel);

        Assertions.assertEquals(1,orderModel.getOrderId());
    }

    @Test
    void getProductOrderId() {

      //  Mockito.when(productOrderRepository.findById(1)).thenReturn(ProductOrderDTO);
        productOrderServiceImp.getProductOrderId(1);
        //Assertions.assertEquals("1",1);
    }
}