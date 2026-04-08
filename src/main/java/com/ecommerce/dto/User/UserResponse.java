package com.ecommerce.dto.User;

import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private String phoneNo;
    private boolean active;
    private String role;
}