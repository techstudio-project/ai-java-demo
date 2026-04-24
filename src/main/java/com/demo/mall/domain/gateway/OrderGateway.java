package com.demo.mall.domain.gateway;

import com.demo.mall.domain.model.Order;

import java.util.List;

public interface OrderGateway {
    Long save(Order order);

    void update(Order order);

    Order findById(Long id);

    List<Order> findByUserId(Long userId);
}
