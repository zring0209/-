package com.campus.trading.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.trading.entity.User;

public interface UserService extends IService<User> {
    User login(String username, String password);
    User register(User user);
}
