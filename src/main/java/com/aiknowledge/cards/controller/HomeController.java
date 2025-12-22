package com.aiknowledge.cards.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 主页控制器 - 处理静态页面请求
 */
@Controller
public class HomeController {

    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    /**
     * 主页路由 - 返回AI知识卡片系统主页
     */
    @GetMapping("/")
    public String home() {
        logger.info("接收到主页访问请求");
        return "index.html";
    }

    /**
     * 处理所有未匹配的路由，重定向到主页
     * 这样可以支持前端路由（如果将来需要的话）
     */
    @GetMapping("/{path:[^\\.]*}")
    public String redirect() {
        logger.info("接收到未匹配路由请求，重定向到主页");
        return "forward:/";
    }
}