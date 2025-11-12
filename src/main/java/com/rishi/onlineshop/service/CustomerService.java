package com.rishi.onlineshop.service;

import com.rishi.onlineshop.model.Customer;
import com.rishi.onlineshop.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;


    public String getUser() {
        log.info("");
        return "helo";
    }

    public Customer addUser(Customer customer) {
        log.info("[Service] addUser");
        Customer savedCustomer = customerRepository.insert(customer);
        return savedCustomer;
    }

    public String updateUser() {
        log.info("");
        return "helo";
    }

    public String deleteUser() {
        log.info("");
        return "helo";
    }
}
