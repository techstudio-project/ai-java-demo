package com.demo.mall.app;

import com.demo.mall.client.dto.LoginCmd;
import com.demo.mall.client.dto.LoginDTO;
import com.demo.mall.client.dto.RegisterCmd;
import com.demo.mall.common.constants.ErrorCode;
import com.demo.mall.common.exception.BizException;
import com.demo.mall.domain.gateway.UserGateway;
import com.demo.mall.domain.model.User;
import com.demo.mall.infrastructure.security.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthApplicationService {
    private final UserGateway userGateway;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthApplicationService(UserGateway userGateway, PasswordEncoder passwordEncoder, JwtTokenProvider jwtTokenProvider) {
        this.userGateway = userGateway;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public Long register(RegisterCmd cmd) {
        if (userGateway.findByUsername(cmd.getUsername()) != null) {
            throw new BizException(ErrorCode.USER_ALREADY_EXISTS, "用户名已存在");
        }
        User user = new User();
        user.setUsername(cmd.getUsername());
        user.setPassword(passwordEncoder.encode(cmd.getPassword()));
        user.setNickname(cmd.getNickname());
        user.setCreatedAt(LocalDateTime.now());
        return userGateway.save(user);
    }

    public LoginDTO login(LoginCmd cmd) {
        User user = userGateway.findByUsername(cmd.getUsername());
        if (user == null || !passwordEncoder.matches(cmd.getPassword(), user.getPassword())) {
            throw new BizException(ErrorCode.USERNAME_OR_PASSWORD_ERROR, "用户名或密码错误");
        }
        String token = jwtTokenProvider.createToken(user.getId(), user.getUsername());
        return new LoginDTO(user.getId(), user.getUsername(), token);
    }
}
