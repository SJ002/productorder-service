package com.example.productorder.repository;

import com.example.productorder.repository.dto.ProductOrderDTO;
import org.springframework.data.couchbase.repository.CouchbaseRepository;



public interface ProductOrderRepository extends CouchbaseRepository<ProductOrderDTO, Integer>{
	
}
