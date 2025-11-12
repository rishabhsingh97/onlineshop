package com.rishi.onlineshop.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@Slf4j
public class OrderController {

    @GetMapping("")
    public String getOrder() {
        log.info("");
        return "helo";
    }

    @PostMapping("")
    public String addOrder() {
        log.info("");
        return "helo";
    }

    @PutMapping("")
    public String updateOrder() {
        log.info("");
        return "helo";
    }

    @DeleteMapping("")
    public String deleteOrder() {
        log.info("");
        return "helo";
    }

}
