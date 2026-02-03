package com.example.springboot_practice.dto;

import lombok.Data;

import java.util.Date;

@Data
public class ErrorResponseDTO {


    String uri;
    String message;

    public ErrorResponseDTO(String uri, String message){
        this.uri = uri;
        this.message=message;
    }

}
