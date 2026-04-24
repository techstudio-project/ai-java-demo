package com.demo.mall.adapter.web;

import com.demo.mall.app.OrderApplicationService;
import com.demo.mall.client.dto.OrderCreateCmd;
import com.demo.mall.client.dto.OrderDTO;
import com.demo.mall.common.context.UserContext;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Validated
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderApplicationService orderApplicationService;

    public OrderController(OrderApplicationService orderApplicationService) {
        this.orderApplicationService = orderApplicationService;
    }

    @PostMapping
    public Long create(@Valid @RequestBody OrderCreateCmd cmd) {
        return orderApplicationService.create(UserContext.getUserId(), cmd);
    }

    @PostMapping("/{orderId}/pay")
    public Boolean pay(@PathVariable Long orderId) {
        orderApplicationService.pay(UserContext.getUserId(), orderId);
        return true;
    }

    @PostMapping("/{orderId}/ship")
    public Boolean ship(@PathVariable Long orderId) {
        orderApplicationService.ship(orderId);
        return true;
    }

    @PostMapping("/{orderId}/complete")
    public Boolean complete(@PathVariable Long orderId) {
        orderApplicationService.complete(UserContext.getUserId(), orderId);
        return true;
    }

    @PostMapping("/{orderId}/cancel")
    public Boolean cancel(@PathVariable Long orderId) {
        orderApplicationService.cancel(UserContext.getUserId(), orderId);
        return true;
    }

    @GetMapping
    public List<OrderDTO> listMyOrders() {
        return orderApplicationService.listByUser(UserContext.getUserId());
    }
}
