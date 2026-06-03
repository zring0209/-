package com.campus.trading.controller;

import com.campus.trading.common.Result;
import com.campus.trading.entity.Category;
import com.campus.trading.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list")
    public Result<List<Category>> list() {
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<Category> wrapper =
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        wrapper.orderByAsc(Category::getSort);
        return Result.success(categoryService.list(wrapper));
    }
}
