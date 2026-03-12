package com.example.productorder.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Value("${spring.kafka.topicOrder}")
    public String topic_name;

    @Bean
    public NewTopic myTopic() {
        System.out.println(topic_name +"created at application loaded..!!");
        return TopicBuilder.name(topic_name).partitions(5)   // number of partitions
                .replicas(1)     // replication factor
                .build();


    }
}
