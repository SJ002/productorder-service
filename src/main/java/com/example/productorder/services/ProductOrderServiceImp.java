package com.example.productorder.services;

import com.example.productorder.baseModel.OrderModel;
import com.example.productorder.repository.dto.ProductOrderDTO;
import com.example.productorder.repository.ProductOrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductOrderServiceImp implements IProductOrderService {

    private final ProductOrderRepository productOrderRepository;
    private static final Logger logger = LoggerFactory.getLogger(ProductOrderServiceImp.class);

    @Autowired
    public ProductOrderServiceImp(ProductOrderRepository productOrderRepository) {
        this.productOrderRepository = productOrderRepository;
    }

    @Override
    public ProductOrderDTO saveProductOrder(OrderModel orderModel) {
        logger.info(" ProductOrderServiceImp called  for saveProductOrder  {}", orderModel);
        return productOrderRepository.save(OrderModelToDTO(orderModel));
    }

    private ProductOrderDTO OrderModelToDTO(OrderModel orderModel) {
        ProductOrderDTO productOrderDTO = new ProductOrderDTO();
        productOrderDTO.setOrderId(orderModel.getOrderId());
        productOrderDTO.setOrderCategory(orderModel.getOrderCategory());
        productOrderDTO.setOrderDate(orderModel.getOrderDate());
        productOrderDTO.setOrderPrice(orderModel.getOrderPrice());
        productOrderDTO.setOrderQuantity(orderModel.getOrderQuantity());
        productOrderDTO.setOrderTotal(orderModel.getOrderTotal());
        productOrderDTO.setOrderStatus(orderModel.getOrderStatus());
        productOrderDTO.setOrderType(orderModel.getOrderType());
        productOrderDTO.setOrderDescription(orderModel.getOrderDescription());

        return productOrderDTO;

    }


    @Cacheable(value = "ProductOrder",key = "#orderId")
    public Optional<ProductOrderDTO> getProductOrderId(Integer orderId) {
        logger.info("ProductOrderServiceImp called for getProductOrderId {}",orderId);
        return productOrderRepository.findById(orderId);
    }


}