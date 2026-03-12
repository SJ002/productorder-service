package com.example.productorder.controller;

import com.example.productorder.cache.CacheInspectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/productOrder-service")
public class CacheController {

    @Autowired
   CacheInspectionService cacheInspectionService;

  @GetMapping("/cacheData")
  public void cacheData(){
      cacheInspectionService.printCacheContent("getProductOrderId");
  }

}
