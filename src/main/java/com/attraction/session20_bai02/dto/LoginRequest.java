package com.attraction.session20_bai02.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String username;
    private String password;
}