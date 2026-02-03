package com.example.springboot_practice.dto;


import lombok.Data;

@Data
public class Address {

    String address;
    String addressOptional;
    int pincode;
    String state;
}
