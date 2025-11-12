package com.rishi.onlineshop.controller;

import com.rishi.onlineshop.model.Customer;
import com.rishi.onlineshop.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@Slf4j
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping()
    public String getCustomer(@RequestParam String email) {
        log.info("");
        return customerService.getUser();
    }

    @PostMapping("")
        public Customer addCustomer(@RequestBody @Valid Customer customer) {
        log.info("[POST] addCustomer [RequestBody]: {}", customer);
        return customerService.addUser(customer);
    }

    @PutMapping("/{email}")
    public String updateUser(@PathVariable String email) {
        log.info("");
        return customerService.updateUser();
    }

    @DeleteMapping("")
    public String deleteUser() {
        log.info("");
        return customerService.deleteUser();
    }

}
