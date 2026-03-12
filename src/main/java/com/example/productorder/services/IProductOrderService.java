package com.example.productorder.services;

import com.example.productorder.baseModel.OrderModel;
import com.example.productorder.repository.dto.ProductOrderDTO;

import java.util.Optional;

public interface IProductOrderService {

     ProductOrderDTO saveProductOrder(OrderModel orderModel);
     Optional<ProductOrderDTO> getProductOrderId(Integer orderId);

}
