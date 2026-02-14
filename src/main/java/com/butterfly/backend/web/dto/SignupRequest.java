package com.butterfly.backend.web.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter


public class SignupRequest {

    private String username;
    private String password;
    private float phone_number;
    private String email;
}

