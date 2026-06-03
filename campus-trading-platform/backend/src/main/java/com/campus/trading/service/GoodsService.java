package com.campus.trading.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.trading.entity.Goods;

public interface GoodsService extends IService<Goods> {
    Page<Goods> pageList(int pageNum, int pageSize, Long categoryId, String keyword);
    Goods getDetail(Long id);
}
