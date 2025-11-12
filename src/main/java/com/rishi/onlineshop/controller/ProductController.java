package com.rishi.onlineshop.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
@Slf4j
public class ProductController {

    @GetMapping("")
    public String getProduct() {
        log.info("");
        return "helo";
    }

    @PostMapping("")
    public String addProduct() {
        log.info("");
        return "helo";
    }

    @PutMapping("")
    public String updateProduct() {
        log.info("");
        return "helo";
    }

    @DeleteMapping("")
    public String deleteProduct() {
        log.info("");
        return "helo";
    }

}
