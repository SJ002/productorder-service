package com.example.productorder.services;

import com.example.productorder.controller.ProductOrderController;
import com.example.productorder.kafka.eventModel.OrderEventModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ProductOrderProducerService {

    @Autowired
    KafkaTemplate<String, OrderEventModel> kafkaTemplate;

    @Value("${spring.kafka.topicOrder}")
    public String topic_name;

    private static final Logger logger = LoggerFactory.getLogger(ProductOrderProducerService.class);

    public void sendMessage(OrderEventModel orderModel,String id) {
        kafkaTemplate.send(topic_name,orderModel);
        logger.info("ProductOrderProducerService event published for Order {} and order id {}",orderModel,id);
    }

}
