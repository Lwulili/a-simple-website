package com.aiknowledge.cards.service;

import com.aiknowledge.cards.model.Favorite;
import com.aiknowledge.cards.model.KnowledgeCard;

import java.util.List;

/**
 * 收藏服务接口
 */
public interface FavoriteService {

    /**
     * 添加收藏
     * @param cardId 卡片ID
     * @return 收藏记录
     */
    Favorite addFavorite(Long cardId);

    /**
     * 移除收藏
     * @param cardId 卡片ID
     */
    void removeFavorite(Long cardId);

    /**
     * 检查是否已收藏
     * @param cardId 卡片ID
     * @return 是否已收藏
     */
    boolean isFavorited(Long cardId);

    /**
     * 获取所有收藏记录
     * @return 收藏记录列表
     */
    List<Favorite> getAllFavorites();

    /**
     * 获取收藏的卡片列表
     * @return 收藏的卡片列表
     */
    List<KnowledgeCard> getFavoriteCards();

    /**
     * 获取收藏总数
     * @return 收藏总数
     */
    long getFavoriteCount();
}