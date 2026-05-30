package com.xaw.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="product-service")
public interface ProductService {
    //调用的请求路径
    @GetMapping( "/product/{oid}")
    public String findProductsByOid(@PathVariable("oid") Integer oid);
}

