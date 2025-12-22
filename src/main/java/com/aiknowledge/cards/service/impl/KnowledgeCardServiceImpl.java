package com.aiknowledge.cards.service.impl;

import com.aiknowledge.cards.model.KnowledgeCard;
import com.aiknowledge.cards.repository.KnowledgeCardRepository;
import com.aiknowledge.cards.service.KnowledgeCardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 知识卡片服务实现类
 */
@Service
@Transactional
public class KnowledgeCardServiceImpl implements KnowledgeCardService {

    private static final Logger logger = LoggerFactory.getLogger(KnowledgeCardServiceImpl.class);

    private final KnowledgeCardRepository knowledgeCardRepository;

    @Autowired
    public KnowledgeCardServiceImpl(KnowledgeCardRepository knowledgeCardRepository) {
        this.knowledgeCardRepository = knowledgeCardRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<KnowledgeCard> getRandomCard() {
        try {
            logger.debug("获取随机卡片");
            
            // 检查是否有可用的卡片
            long totalCards = knowledgeCardRepository.count();
            if (totalCards == 0) {
                logger.warn("数据库中没有可用的知识卡片");
                return Optional.empty();
            }
            
            KnowledgeCard randomCard = knowledgeCardRepository.findRandomCard();
            if (randomCard != null) {
                logger.debug("成功获取随机卡片: {}", randomCard.getTitle());
                return Optional.of(randomCard);
            } else {
                logger.warn("随机查询返回空结果");
                return Optional.empty();
            }
        } catch (Exception e) {
            logger.error("获取随机卡片时发生错误", e);
            return Optional.empty();
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<KnowledgeCard> getCardById(Long id) {
        if (id == null || id <= 0) {
            logger.warn("无效的卡片ID: {}", id);
            return Optional.empty();
        }
        
        try {
            logger.debug("根据ID获取卡片: {}", id);
            return knowledgeCardRepository.findById(id);
        } catch (Exception e) {
            logger.error("根据ID获取卡片时发生错误: {}", id, e);
            return Optional.empty();
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<KnowledgeCard> getAllCards() {
        try {
            logger.debug("获取所有卡片");
            return knowledgeCardRepository.findAllByOrderByCreatedAtDesc();
        } catch (Exception e) {
            logger.error("获取所有卡片时发生错误", e);
            throw new RuntimeException("获取卡片列表失败", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<KnowledgeCard> getCardsByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            logger.warn("类别参数为空");
            throw new IllegalArgumentException("类别不能为空");
        }
        
        try {
            logger.debug("根据类别获取卡片: {}", category);
            return knowledgeCardRepository.findByCategory(category.trim());
        } catch (Exception e) {
            logger.error("根据类别获取卡片时发生错误: {}", category, e);
            throw new RuntimeException("根据类别获取卡片失败", e);
        }
    }

    @Override
    public KnowledgeCard saveCard(KnowledgeCard card) {
        if (card == null) {
            logger.warn("尝试保存空的卡片对象");
            throw new IllegalArgumentException("卡片对象不能为空");
        }
        
        // 验证必需字段
        if (card.getTitle() == null || card.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("卡片标题不能为空");
        }
        
        if (card.getContent() == null || card.getContent().trim().isEmpty()) {
            throw new IllegalArgumentException("卡片内容不能为空");
        }
        
        if (card.getCategory() == null || card.getCategory().trim().isEmpty()) {
            throw new IllegalArgumentException("卡片类别不能为空");
        }
        
        try {
            logger.debug("保存卡片: {}", card.getTitle());
            KnowledgeCard savedCard = knowledgeCardRepository.save(card);
            logger.info("成功保存卡片: ID={}, 标题={}", savedCard.getId(), savedCard.getTitle());
            return savedCard;
        } catch (Exception e) {
            logger.error("保存卡片时发生错误: {}", card.getTitle(), e);
            throw new RuntimeException("保存卡片失败", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long getCardCount() {
        try {
            logger.debug("获取卡片总数");
            return knowledgeCardRepository.count();
        } catch (Exception e) {
            logger.error("获取卡片总数时发生错误", e);
            return 0;
        }
    }
}