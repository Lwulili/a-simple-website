package com.aiknowledge.cards.repository;

import com.aiknowledge.cards.model.KnowledgeCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 知识卡片数据访问接口
 */
@Repository
public interface KnowledgeCardRepository extends JpaRepository<KnowledgeCard, Long> {

    /**
     * 根据类别查询卡片
     * @param category 类别名称
     * @return 卡片列表
     */
    List<KnowledgeCard> findByCategory(String category);

    /**
     * 随机获取一张卡片
     * @return 随机卡片
     */
    @Query(value = "SELECT * FROM knowledge_cards ORDER BY RANDOM() LIMIT 1", nativeQuery = true)
    KnowledgeCard findRandomCard();

    /**
     * 获取所有卡片，按创建时间排序
     * @return 卡片列表
     */
    List<KnowledgeCard> findAllByOrderByCreatedAtDesc();
}