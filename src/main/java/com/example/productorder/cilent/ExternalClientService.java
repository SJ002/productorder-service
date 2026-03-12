package com.example.productorder.cilent;

import com.example.productorder.externalModel.ProductModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExternalClientService {

    private final CatalogClient catalogClient;

    @Autowired
    public ExternalClientService(CatalogClient catalogClient) {
        this.catalogClient = catalogClient;
    }

    public ProductModel catalogClient(int orderId){
        ProductModel productModel =null;
        productModel = catalogClient.getProductById(orderId);
        return productModel;
    }
}
