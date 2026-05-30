package com.xaw.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    @GetMapping(value = "/product/{oid}")
    public String findProductsByOid(@PathVariable("oid") Integer oid)  {
        return "订单"+oid+"对应的商品：矿泉水2瓶";
    }
}

