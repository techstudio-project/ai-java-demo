package com.demo.mall.client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginDTO {
    private Long userId;
    private String username;
    private String token;
}
