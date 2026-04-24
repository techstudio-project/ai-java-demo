package com.demo.mall.client.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class LoginCmd {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
}
