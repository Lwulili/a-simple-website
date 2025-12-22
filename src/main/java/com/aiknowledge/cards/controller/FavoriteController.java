package com.aiknowledge.cards.controller;

import com.aiknowledge.cards.model.Favorite;
import com.aiknowledge.cards.model.KnowledgeCard;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 收藏控制器接口
 */
@RequestMapping("/api/favorites")
public interface FavoriteController {

    /**
     * 添加收藏
     * @param cardId 卡片ID
     * @return 收藏记录响应
     */
    @PostMapping
    ResponseEntity<Favorite> addFavorite(@RequestParam Long cardId);

    /**
     * 移除收藏
     * @param id 收藏记录ID
     * @return 删除响应
     */
    @DeleteMapping("/{id}")
    ResponseEntity<Void> removeFavorite(@PathVariable Long id);

    /**
     * 根据卡片ID移除收藏
     * @param cardId 卡片ID
     * @return 删除响应
     */
    @DeleteMapping("/card/{cardId}")
    ResponseEntity<Void> removeFavoriteByCardId(@PathVariable Long cardId);

    /**
     * 获取所有收藏
     * @return 收藏记录列表响应
     */
    @GetMapping
    ResponseEntity<List<Favorite>> getAllFavorites();

    /**
     * 获取收藏的卡片列表
     * @return 收藏卡片列表响应
     */
    @GetMapping("/cards")
    ResponseEntity<List<KnowledgeCard>> getFavoriteCards();
}