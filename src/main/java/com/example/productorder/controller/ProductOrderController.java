package com.example.productorder.controller;


import com.example.productorder.baseModel.OrderModel;
import com.example.productorder.cilent.CatalogClient;
import com.example.productorder.cilent.ExternalClientService;
import com.example.productorder.kafka.eventModel.OrderEventModel;
import com.example.productorder.externalModel.ProductModel;
import com.example.productorder.repository.dto.ProductOrderDTO;
import com.example.productorder.services.ProductOrderProducerService;
import com.example.productorder.services.ProductOrderServiceImp;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/productOrder-service")
public class ProductOrderController {



    private Optional<ProductOrderDTO> productOrderModel;
    private final ProductOrderServiceImp productOrderServiceImp;
    private final ProductOrderProducerService productOrderProducerService;
    private final ExternalClientService externaleClientService;

    private static final Logger logger = LoggerFactory.getLogger(ProductOrderController.class);


    @Autowired
    public ProductOrderController(CatalogClient catalogClient, ProductOrderServiceImp productOrderServiceImp, ProductOrderProducerService productOrderProducerService, ExternalClientService externaleClientService) {
       // System.out.println("ProductOrderController bean Created.."+productOrderServiceImp1 +" | ");
        this.productOrderServiceImp = productOrderServiceImp;
        this.productOrderProducerService = productOrderProducerService;
        this.externaleClientService = externaleClientService;
    }


    @PostMapping("/addOrder")
    public ResponseEntity<ProductOrderDTO> addOrder(@RequestBody OrderModel productOrderDTO) {
      // logger.info("ProductOrderController called for addOrder--"+request.getAttribute("requestCounter:-"));
        ProductOrderDTO orderModel= productOrderServiceImp.saveProductOrder(productOrderDTO);
        productOrderProducerService.sendMessage(orderModelToEventModel(orderModel), String.valueOf(orderModel.getOrderId()));
        return new ResponseEntity<>(orderModel,HttpStatus.OK);
    }

    private OrderEventModel orderModelToEventModel(ProductOrderDTO orderModel) {

        OrderEventModel  orderEventModel = new OrderEventModel();
        orderEventModel.setOrderId(orderModel.getOrderId());
        orderEventModel.setOrderDate(orderModel.getOrderDate());
        orderEventModel.setOrderPrice(orderModel.getOrderPrice());
        orderEventModel.setOrderDescription(orderModel.getOrderDescription());
        orderEventModel.setOrderStatus(orderModel.getOrderStatus());
        orderEventModel.setOrderQuantity(orderModel.getOrderQuantity());
        orderEventModel.setOrderCategory(orderModel.getOrderCategory());
        orderEventModel.setOrderTotal(orderModel.getOrderTotal());
        orderEventModel.setOrderType(orderModel.getOrderType());
        orderEventModel.setEventId(UUID.randomUUID().toString());
        orderEventModel.setEventDate("2025-11-04 21:45:10");
        return orderEventModel;
    }


    @GetMapping("/getOrderById/{orderId}")
    @CircuitBreaker(name="orderService",fallbackMethod = "fallBackMethodForOrder")
    public ResponseEntity<Map<String,Object>> getOrderById(@PathVariable Integer orderId) {
        logger.info("ProductOrderController called for  Controller getOrderById {}",orderId);
        productOrderModel= productOrderServiceImp.getProductOrderId(orderId);
        logger.info("Catalog Client  calling for getOfferById {}",orderId);

        ProductModel productModel =null;

        productModel = externaleClientService.catalogClient(orderId);
        logger.info("Catalog Client  called for getOfferById {}", productModel);

        Map<String,Object> mergeResponse= new HashMap<>();
        mergeResponse.put("order",productOrderModel);
        mergeResponse.put("product", productModel);

        return new ResponseEntity<>(mergeResponse, HttpStatus.OK);
    }

    public ResponseEntity<Map<String,Object>> fallBackMethodForOrder(Exception exception){
        logger.info("ProductOrderController called for fallBackMethodForOrder");
        Map<String,Object> mergeResponse= new HashMap<>();
        mergeResponse.put("order",productOrderModel);
        mergeResponse.put("product",null);
        return new ResponseEntity<>(mergeResponse,HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
