package com.demo.mall.domain.gateway;

import com.demo.mall.domain.model.User;

public interface UserGateway {
    User findByUsername(String username);

    User findById(Long userId);

    Long save(User user);
}
