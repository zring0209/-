package com.campus.trading.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.trading.entity.Order;

public interface OrderService extends IService<Order> {
    Order createOrder(Long goodsId, Long buyerId);
}
