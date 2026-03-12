package com.example.productorder.repository.dto;


import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.couchbase.core.mapping.Document;
import org.springframework.data.couchbase.core.mapping.Field;

@Document
@Setter
@Getter
public class ProductOrderDTO {


    @Id
    private int orderId;

    @Field
    private String orderDate;

    @Field
    private String orderDescription;

    @Field
    private String orderStatus;

    @Field
    private String orderType;

    @Field
    private String orderPrice;

    @Field
    private int orderQuantity;

    @Field
    private double orderTotal;

    @Override
    public String toString() {
        return "ProductOrderModel{" +
                "orderId=" + orderId +
                ", orderDate='" + orderDate + '\'' +
                ", orderDescription='" + orderDescription + '\'' +
                ", orderStatus='" + orderStatus + '\'' +
                ", orderType='" + orderType + '\'' +
                ", orderPrice='" + orderPrice + '\'' +
                ", orderQuantity=" + orderQuantity +
                ", orderTotal=" + orderTotal +
                ", orderCategory='" + orderCategory + '\'' +
                '}';
    }

    @Field
    private String orderCategory;

}
