package org.example.service;

import org.example.bean.UserConfig;

public class OrderService {

    private UserService userService;
    private  UserConfig userConfig;

    private  OrderService(UserService userService, UserConfig userConfig) {
        this.userService = userService;
        this.userConfig = userConfig;
    }

    public static OrderService createInstance(UserService userService, UserConfig userConfig) {
        return new OrderService(userService, userConfig);
    }
}
