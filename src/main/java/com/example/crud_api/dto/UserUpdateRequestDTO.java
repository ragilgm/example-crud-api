package com.example.crud_api.dto;

import lombok.Data;

@Data
public class UserUpdateRequestDTO {
    private String fullName;
    private String lastname;
    private Integer age;
}
