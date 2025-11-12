package com.rishi.onlineshop.model;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Customer {

    @NotBlank(message = "name can not be blank")
    private String name;

    private Address address;

    @Email(message = "Email is not valid")
    @NotBlank(message = "Email can not be blank")
    private String email;

    private String phoneNumber;

}
