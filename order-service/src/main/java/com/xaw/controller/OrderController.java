package com.xaw.controller;

import com.xaw.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    @Autowired
    private ProductService productService;
    @GetMapping(value = "/order/{id}")
    public String findProductsByOid(@PathVariable("id") Integer id) {
        return productService.findProductsByOid(id);
    }
}

