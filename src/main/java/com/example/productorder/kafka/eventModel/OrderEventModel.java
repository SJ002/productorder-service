package com.example.productorder.kafka.eventModel;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;


@Data
@Setter
@Getter
public class OrderEventModel implements Serializable {

    private int orderId;
    private String orderDate;
    private String orderDescription;
    private String orderType;
    private String orderPrice;
    private Integer orderQuantity;
    private String orderCategory;
    private Double orderTotal;
    private String eventDate;
    private String eventId;
    private String orderStatus;
}
