package com.demo.mall.infrastructure.gateway;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.demo.mall.domain.gateway.OrderGateway;
import com.demo.mall.domain.model.Order;
import com.demo.mall.domain.model.OrderStatus;
import com.demo.mall.infrastructure.entity.OrderEntity;
import com.demo.mall.infrastructure.mapper.OrderMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderGatewayImpl implements OrderGateway {

    private final OrderMapper orderMapper;

    public OrderGatewayImpl(OrderMapper orderMapper) {
        this.orderMapper = orderMapper;
    }

    @Override
    public Long save(Order order) {
        OrderEntity entity = toEntity(order);
        orderMapper.insert(entity);
        return entity.getId();
    }

    @Override
    public void update(Order order) {
        orderMapper.updateById(toEntity(order));
    }

    @Override
    public Order findById(Long id) {
        return toDomain(orderMapper.selectById(id));
    }

    @Override
    public List<Order> findByUserId(Long userId) {
        return orderMapper.selectList(new LambdaQueryWrapper<OrderEntity>()
                        .eq(OrderEntity::getUserId, userId)
                        .orderByDesc(OrderEntity::getId))
                .stream().map(this::toDomain).collect(Collectors.toList());
    }

    private OrderEntity toEntity(Order order) {
        OrderEntity entity = new OrderEntity();
        BeanUtils.copyProperties(order, entity);
        entity.setStatus(order.getStatus().name());
        return entity;
    }

    private Order toDomain(OrderEntity entity) {
        if (entity == null) {
            return null;
        }
        Order order = new Order();
        BeanUtils.copyProperties(entity, order);
        order.setStatus(OrderStatus.valueOf(entity.getStatus()));
        return order;
    }
}
