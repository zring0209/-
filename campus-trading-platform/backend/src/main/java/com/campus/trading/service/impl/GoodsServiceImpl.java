package com.campus.trading.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.trading.entity.Goods;
import com.campus.trading.mapper.GoodsMapper;
import com.campus.trading.service.GoodsService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class GoodsServiceImpl extends ServiceImpl<GoodsMapper, Goods> implements GoodsService {

    @Override
    public Page<Goods> pageList(int pageNum, int pageSize, Long categoryId, String keyword) {
        Page<Goods> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Goods> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Goods::getStatus, 1);  // 只查在售商品

        if (categoryId != null && categoryId > 0) {
            wrapper.eq(Goods::getCategoryId, categoryId);
        }
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Goods::getTitle, keyword);
        }
        wrapper.orderByDesc(Goods::getCreateTime);

        return this.page(page, wrapper);
    }

    @Override
    public Goods getDetail(Long id) {
        Goods goods = this.getById(id);
        if (goods != null) {
            goods.setViewCount(goods.getViewCount() == null ? 1 : goods.getViewCount() + 1);
            this.updateById(goods);
        }
        return goods;
    }
}
