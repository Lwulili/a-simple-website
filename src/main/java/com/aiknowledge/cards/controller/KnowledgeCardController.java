package com.aiknowledge.cards.controller;

import com.aiknowledge.cards.model.KnowledgeCard;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * 知识卡片控制器接口
 */
@RequestMapping("/api/cards")
public interface KnowledgeCardController {

    /**
     * 获取随机卡片
     * @return 随机卡片响应
     */
    @GetMapping("/random")
    ResponseEntity<KnowledgeCard> getRandomCard();

    /**
     * 根据ID获取卡片
     * @param id 卡片ID
     * @return 卡片响应
     */
    @GetMapping("/{id}")
    ResponseEntity<KnowledgeCard> getCardById(@PathVariable Long id);

    /**
     * 获取所有卡片
     * @return 卡片列表响应
     */
    @GetMapping
    ResponseEntity<List<KnowledgeCard>> getAllCards();
}