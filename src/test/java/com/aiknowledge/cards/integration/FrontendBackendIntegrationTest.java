package com.aiknowledge.cards.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * 前后端集成测试
 * 验证静态资源服务和API调用是否正常工作
 */
@SpringBootTest
@AutoConfigureWebMvc
public class FrontendBackendIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @Test
    public void testStaticResourceServing() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        // 测试主页是否能正确返回
        mockMvc.perform(get("/"))
                .andExpect(status().isOk());
        
        // 测试直接访问静态资源包含预期内容
        mockMvc.perform(get("/index.html"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("knowledge-card")));
    }

    @Test
    public void testApiEndpointsAccessible() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        // 测试随机卡片API
        mockMvc.perform(get("/api/cards/random")
                .header("Accept", "application/json"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").exists())
                .andExpect(jsonPath("$.content").exists())
                .andExpect(jsonPath("$.category").exists());
        
        // 测试收藏列表API
        mockMvc.perform(get("/api/favorites")
                .header("Accept", "application/json"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"));
    }

    @Test
    public void testCorsConfiguration() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        // 测试CORS预检请求
        mockMvc.perform(get("/api/cards/random")
                .header("Origin", "http://localhost:8081")
                .header("Access-Control-Request-Method", "GET"))
                .andExpect(status().isOk());
        
        // 测试API请求包含CORS头
        mockMvc.perform(get("/api/cards/random")
                .header("Origin", "http://localhost:8081"))
                .andExpect(status().isOk())
                .andExpect(header().exists("Access-Control-Allow-Origin"));
    }

    @Test
    public void testFavoriteApiIntegration() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        // 添加收藏 - 期望返回201 Created状态码
        mockMvc.perform(post("/api/favorites")
                .contentType("application/x-www-form-urlencoded")
                .param("cardId", "1"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cardId").value(1));
        
        // 验证收藏卡片列表
        mockMvc.perform(get("/api/favorites/cards")
                .header("Accept", "application/json"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1));
    }
}