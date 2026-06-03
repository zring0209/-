package com.campus.trading.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.trading.common.Result;
import com.campus.trading.entity.Goods;
import com.campus.trading.service.GoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/goods")
public class GoodsController {

    @Autowired
    private GoodsService goodsService;

    /**
     * 分页查询商品列表
     */
    @GetMapping("/list")
    public Result<Page<Goods>> list(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {
        Page<Goods> page = goodsService.pageList(pageNum, pageSize, categoryId, keyword);
        return Result.success(page);
    }

    /**
     * 获取商品详情
     */
    @GetMapping("/detail/{id}")
    public Result<Goods> detail(@PathVariable Long id) {
        Goods goods = goodsService.getDetail(id);
        if (goods == null) {
            return Result.error("商品不存在");
        }
        return Result.success(goods);
    }

    /**
     * 发布商品
     */
    @PostMapping("/publish")
    public Result<Goods> publish(@RequestBody Goods goods) {
        goods.setStatus(1);
        goods.setViewCount(0);
        goodsService.save(goods);
        return Result.success(goods);
    }

    /**
     * 更新商品
     */
    @PutMapping("/update")
    public Result<Goods> update(@RequestBody Goods goods) {
        goodsService.updateById(goods);
        return Result.success(goods);
    }

    /**
     * 下架商品
     */
    @PutMapping("/offline/{id}")
    public Result<Void> offline(@PathVariable Long id) {
        Goods goods = goodsService.getById(id);
        if (goods != null) {
            goods.setStatus(0);
            goodsService.updateById(goods);
        }
        return Result.success();
    }

    /**
     * 我发布的商品
     */
    @GetMapping("/my")
    public Result<Page<Goods>> myGoods(
            @RequestParam Long userId,
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        Page<Goods> page = new Page<>(pageNum, pageSize);
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Goods> wrapper =
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        wrapper.eq(Goods::getUserId, userId)
               .orderByDesc(Goods::getCreateTime);
        goodsService.page(page, wrapper);
        return Result.success(page);
    }
}
