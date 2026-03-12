package com.example.productorder.baseModel;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.couchbase.core.mapping.Field;

@Data
@Getter
@Setter
public class OrderModel {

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


    @Field
    private String orderCategory;


    @Override
    public String toString() {
        return "OrderModel{" +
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
}
