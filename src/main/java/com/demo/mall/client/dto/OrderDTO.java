package com.demo.mall.client.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderDTO {
    private Long id;
    private String orderNo;
    private BigDecimal amount;
    private String status;
    private String shippingAddress;
}
