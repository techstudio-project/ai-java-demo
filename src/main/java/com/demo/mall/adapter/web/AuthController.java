package com.demo.mall.adapter.web;

import com.demo.mall.app.AuthApplicationService;
import com.demo.mall.client.dto.LoginCmd;
import com.demo.mall.client.dto.LoginDTO;
import com.demo.mall.client.dto.RegisterCmd;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@Validated
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthApplicationService authApplicationService;

    public AuthController(AuthApplicationService authApplicationService) {
        this.authApplicationService = authApplicationService;
    }

    @PostMapping("/register")
    public Long register(@Valid @RequestBody RegisterCmd cmd) {
        return authApplicationService.register(cmd);
    }

    @PostMapping("/login")
    public LoginDTO login(@Valid @RequestBody LoginCmd cmd) {
        return authApplicationService.login(cmd);
    }
}
