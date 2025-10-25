package com.example.order_service.controller;

import com.example.order_service.client.UserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/order")
public class OrderController {


    @Autowired
    private UserClient userClient;

    @GetMapping("/info/{userId}")  // dont forget this line
    public String getOrderInfo(@PathVariable Long userId) {
        Map<String, Object> user = userClient.getUser(userId);
        return "订单属于用户: " + user.get("name") + ", 邮箱: " + user.get("email");

    }

}
