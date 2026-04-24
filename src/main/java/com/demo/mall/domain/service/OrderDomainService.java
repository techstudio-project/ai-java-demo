package com.demo.mall.domain.service;

import com.demo.mall.common.constants.ErrorCode;
import com.demo.mall.common.exception.BizException;
import com.demo.mall.domain.model.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderDomainService {

    public void pay(Order order) {
        transition(() -> order.pay());
    }

    public void ship(Order order) {
        transition(() -> order.ship());
    }

    public void complete(Order order) {
        transition(() -> order.complete());
    }

    public void cancel(Order order) {
        transition(() -> order.cancel());
    }

    private void transition(Runnable runnable) {
        try {
            runnable.run();
        } catch (IllegalStateException ex) {
            throw new BizException(ErrorCode.ORDER_STATUS_INVALID, ex.getMessage());
        }
    }
}
