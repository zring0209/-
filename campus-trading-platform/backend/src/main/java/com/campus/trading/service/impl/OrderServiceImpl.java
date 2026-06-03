package com.campus.trading.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.trading.entity.Goods;
import com.campus.trading.entity.Order;
import com.campus.trading.mapper.GoodsMapper;
import com.campus.trading.mapper.OrderMapper;
import com.campus.trading.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Autowired
    private GoodsMapper goodsMapper;

    @Override
    @Transactional
    public Order createOrder(Long goodsId, Long buyerId) {
        Goods goods = goodsMapper.selectById(goodsId);
        if (goods == null || goods.getStatus() != 1) {
            throw new RuntimeException("商品不存在或已下架");
        }
        if (goods.getUserId().equals(buyerId)) {
            throw new RuntimeException("不能购买自己的商品");
        }

        // 生成订单号
        String orderNo = "CT" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + String.format("%04d", (int)(Math.random() * 10000));

        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setGoodsId(goodsId);
        order.setBuyerId(buyerId);
        order.setSellerId(goods.getUserId());
        order.setAmount(goods.getPrice());
        order.setStatus(1);
        this.save(order);

        // 更新商品状态为已售出
        goods.setStatus(2);
        goodsMapper.updateById(goods);

        return order;
    }
}
