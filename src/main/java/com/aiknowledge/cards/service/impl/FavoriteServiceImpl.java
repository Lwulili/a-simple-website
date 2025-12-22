package com.aiknowledge.cards.service.impl;

import com.aiknowledge.cards.model.Favorite;
import com.aiknowledge.cards.model.KnowledgeCard;
import com.aiknowledge.cards.repository.FavoriteRepository;
import com.aiknowledge.cards.repository.KnowledgeCardRepository;
import com.aiknowledge.cards.service.FavoriteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * 收藏服务实现类
 */
@Service
@Transactional
public class FavoriteServiceImpl implements FavoriteService {

    private static final Logger logger = LoggerFactory.getLogger(FavoriteServiceImpl.class);

    private final FavoriteRepository favoriteRepository;
    private final KnowledgeCardRepository knowledgeCardRepository;

    @Autowired
    public FavoriteServiceImpl(FavoriteRepository favoriteRepository, 
                              KnowledgeCardRepository knowledgeCardRepository) {
        this.favoriteRepository = favoriteRepository;
        this.knowledgeCardRepository = knowledgeCardRepository;
    }

    @Override
    public Favorite addFavorite(Long cardId) {
        if (cardId == null || cardId <= 0) {
            logger.warn("无效的卡片ID: {}", cardId);
            throw new IllegalArgumentException("卡片ID不能为空或小于等于0");
        }

        try {
            // 检查卡片是否存在
            Optional<KnowledgeCard> cardOptional = knowledgeCardRepository.findById(cardId);
            if (!cardOptional.isPresent()) {
                logger.warn("尝试收藏不存在的卡片: {}", cardId);
                throw new IllegalArgumentException("指定的卡片不存在");
            }

            // 检查是否已经收藏
            if (favoriteRepository.existsByCardId(cardId)) {
                logger.warn("卡片已经被收藏: {}", cardId);
                throw new IllegalStateException("该卡片已经在收藏夹中");
            }

            // 创建收藏记录
            Favorite favorite = new Favorite(cardId);
            Favorite savedFavorite = favoriteRepository.save(favorite);
            
            logger.info("成功添加收藏: 卡片ID={}, 收藏ID={}", cardId, savedFavorite.getId());
            return savedFavorite;
            
        } catch (IllegalArgumentException | IllegalStateException e) {
            // 重新抛出业务异常
            throw e;
        } catch (Exception e) {
            logger.error("添加收藏时发生错误: 卡片ID={}", cardId, e);
            throw new RuntimeException("添加收藏失败", e);
        }
    }

    @Override
    public void removeFavorite(Long cardId) {
        if (cardId == null || cardId <= 0) {
            logger.warn("无效的卡片ID: {}", cardId);
            throw new IllegalArgumentException("卡片ID不能为空或小于等于0");
        }

        try {
            // 检查收藏是否存在
            if (!favoriteRepository.existsByCardId(cardId)) {
                logger.warn("尝试移除不存在的收藏: {}", cardId);
                throw new IllegalArgumentException("该卡片未被收藏");
            }

            favoriteRepository.deleteByCardId(cardId);
            logger.info("成功移除收藏: 卡片ID={}", cardId);
            
        } catch (IllegalArgumentException e) {
            // 重新抛出业务异常
            throw e;
        } catch (Exception e) {
            logger.error("移除收藏时发生错误: 卡片ID={}", cardId, e);
            throw new RuntimeException("移除收藏失败", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isFavorited(Long cardId) {
        if (cardId == null || cardId <= 0) {
            logger.warn("检查收藏状态时传入无效的卡片ID: {}", cardId);
            return false;
        }

        try {
            boolean favorited = favoriteRepository.existsByCardId(cardId);
            logger.debug("卡片收藏状态: 卡片ID={}, 已收藏={}", cardId, favorited);
            return favorited;
        } catch (Exception e) {
            logger.error("检查收藏状态时发生错误: 卡片ID={}", cardId, e);
            return false;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Favorite> getAllFavorites() {
        try {
            logger.debug("获取所有收藏记录");
            return favoriteRepository.findAllByOrderByCreatedAtDesc();
        } catch (Exception e) {
            logger.error("获取所有收藏记录时发生错误", e);
            throw new RuntimeException("获取收藏列表失败", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<KnowledgeCard> getFavoriteCards() {
        try {
            logger.debug("获取收藏的卡片列表");
            
            // 获取所有收藏的卡片ID
            List<Long> favoriteCardIds = favoriteRepository.findAllCardIds();
            
            if (favoriteCardIds.isEmpty()) {
                logger.debug("没有收藏的卡片");
                return new ArrayList<>();
            }
            
            // 根据ID列表获取卡片详情
            List<KnowledgeCard> favoriteCards = new ArrayList<>();
            for (Long cardId : favoriteCardIds) {
                Optional<KnowledgeCard> cardOptional = knowledgeCardRepository.findById(cardId);
                if (cardOptional.isPresent()) {
                    favoriteCards.add(cardOptional.get());
                } else {
                    logger.warn("收藏的卡片不存在: {}", cardId);
                    // 可以选择清理无效的收藏记录
                    try {
                        favoriteRepository.deleteByCardId(cardId);
                        logger.info("已清理无效的收藏记录: 卡片ID={}", cardId);
                    } catch (Exception cleanupException) {
                        logger.error("清理无效收藏记录时发生错误: 卡片ID={}", cardId, cleanupException);
                    }
                }
            }
            
            logger.debug("成功获取收藏的卡片列表，共{}张", favoriteCards.size());
            return favoriteCards;
            
        } catch (Exception e) {
            logger.error("获取收藏的卡片列表时发生错误", e);
            throw new RuntimeException("获取收藏卡片列表失败", e);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long getFavoriteCount() {
        try {
            logger.debug("获取收藏总数");
            return favoriteRepository.count();
        } catch (Exception e) {
            logger.error("获取收藏总数时发生错误", e);
            return 0;
        }
    }
}