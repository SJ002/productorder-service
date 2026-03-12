package com.example.productorder.externalModel;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Setter
@Getter
@Component
public class ProductModel {

    private int productOfferId;
    private String productOfferName;
    private String productOfferDescription;
    private String productOfferPrice;
    private String productOfferCategory;
}
