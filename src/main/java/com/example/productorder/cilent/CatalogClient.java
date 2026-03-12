package com.example.productorder.cilent;

import com.example.productorder.externalModel.ProductModel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "${client.name}", url = "${client.baseUrl}")
public interface CatalogClient {

    @GetMapping("${client.url.getProductById}")
    ProductModel getProductById(@PathVariable Integer productId);
}
