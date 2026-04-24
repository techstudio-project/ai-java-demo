package com.demo.mall.client.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class RegisterCmd {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    @NotBlank
    private String nickname;
}
