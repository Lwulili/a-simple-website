package com.aiknowledge.cards.service;

import com.aiknowledge.cards.model.KnowledgeCard;

import java.util.List;
import java.util.Optional;

/**
 * 知识卡片服务接口
 */
public interface KnowledgeCardService {

    /**
     * 获取随机卡片
     * @return 随机卡片
     */
    Optional<KnowledgeCard> getRandomCard();

    /**
     * 根据ID获取卡片
     * @param id 卡片ID
     * @return 卡片信息
     */
    Optional<KnowledgeCard> getCardById(Long id);

    /**
     * 获取所有卡片
     * @return 卡片列表
     */
    List<KnowledgeCard> getAllCards();

    /**
     * 根据类别获取卡片
     * @param category 类别名称
     * @return 卡片列表
     */
    List<KnowledgeCard> getCardsByCategory(String category);

    /**
     * 保存卡片
     * @param card 卡片信息
     * @return 保存后的卡片
     */
    KnowledgeCard saveCard(KnowledgeCard card);

    /**
     * 获取卡片总数
     * @return 卡片总数
     */
    long getCardCount();
}