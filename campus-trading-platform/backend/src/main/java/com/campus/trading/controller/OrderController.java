package com.campus.trading.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.trading.common.Result;
import com.campus.trading.entity.Order;
import com.campus.trading.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * 创建订单（购买商品）
     */
    @PostMapping("/create")
    public Result<Order> create(@RequestParam Long goodsId, @RequestParam Long buyerId) {
        try {
            Order order = orderService.createOrder(goodsId, buyerId);
            return Result.success(order);
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 我买到的订单
     */
    @GetMapping("/bought")
    public Result<Page<Order>> boughtOrders(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Page<Order> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getBuyerId, userId)
               .orderByDesc(Order::getCreateTime);
        orderService.page(page, wrapper);
        return Result.success(page);
    }

    /**
     * 我卖出的订单
     */
    @GetMapping("/sold")
    public Result<Page<Order>> soldOrders(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Page<Order> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Order::getSellerId, userId)
               .orderByDesc(Order::getCreateTime);
        orderService.page(page, wrapper);
        return Result.success(page);
    }
}
