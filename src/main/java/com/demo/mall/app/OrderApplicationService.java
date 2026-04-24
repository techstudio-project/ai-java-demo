package com.demo.mall.app;

import com.demo.mall.client.dto.OrderCreateCmd;
import com.demo.mall.client.dto.OrderDTO;
import com.demo.mall.common.constants.ErrorCode;
import com.demo.mall.common.exception.BizException;
import com.demo.mall.domain.gateway.OrderGateway;
import com.demo.mall.domain.model.Order;
import com.demo.mall.domain.model.OrderStatus;
import com.demo.mall.domain.service.OrderDomainService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderApplicationService {

    private final OrderGateway orderGateway;
    private final OrderDomainService orderDomainService;

    public OrderApplicationService(OrderGateway orderGateway, OrderDomainService orderDomainService) {
        this.orderGateway = orderGateway;
        this.orderDomainService = orderDomainService;
    }

    public Long create(Long userId, OrderCreateCmd cmd) {
        Order order = new Order();
        order.setUserId(userId);
        order.setOrderNo("OD" + UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        order.setAmount(cmd.getAmount());
        order.setShippingAddress(cmd.getShippingAddress());
        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        return orderGateway.save(order);
    }

    public void pay(Long userId, Long orderId) {
        Order order = getOwnedOrder(userId, orderId);
        orderDomainService.pay(order);
        order.setUpdatedAt(LocalDateTime.now());
        orderGateway.update(order);
    }

    public void ship(Long orderId) {
        Order order = mustGet(orderId);
        orderDomainService.ship(order);
        order.setUpdatedAt(LocalDateTime.now());
        orderGateway.update(order);
    }

    public void complete(Long userId, Long orderId) {
        Order order = getOwnedOrder(userId, orderId);
        orderDomainService.complete(order);
        order.setUpdatedAt(LocalDateTime.now());
        orderGateway.update(order);
    }

    public void cancel(Long userId, Long orderId) {
        Order order = getOwnedOrder(userId, orderId);
        orderDomainService.cancel(order);
        order.setUpdatedAt(LocalDateTime.now());
        orderGateway.update(order);
    }

    public List<OrderDTO> listByUser(Long userId) {
        return orderGateway.findByUserId(userId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    private Order getOwnedOrder(Long userId, Long orderId) {
        Order order = mustGet(orderId);
        if (!userId.equals(order.getUserId())) {
            throw new BizException(ErrorCode.FORBIDDEN, "无权访问该订单");
        }
        return order;
    }

    private Order mustGet(Long orderId) {
        Order order = orderGateway.findById(orderId);
        if (order == null) {
            throw new BizException(ErrorCode.ORDER_NOT_FOUND, "订单不存在");
        }
        return order;
    }

    private OrderDTO toDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setOrderNo(order.getOrderNo());
        dto.setAmount(order.getAmount());
        dto.setStatus(order.getStatus().name());
        dto.setShippingAddress(order.getShippingAddress());
        return dto;
    }
}
