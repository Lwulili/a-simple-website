package com.aiknowledge.cards.repository;

import com.aiknowledge.cards.model.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 收藏记录数据访问接口
 */
@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    /**
     * 根据卡片ID查询收藏记录
     * @param cardId 卡片ID
     * @return 收藏记录
     */
    Optional<Favorite> findByCardId(Long cardId);

    /**
     * 检查卡片是否已收藏
     * @param cardId 卡片ID
     * @return 是否存在收藏记录
     */
    boolean existsByCardId(Long cardId);

    /**
     * 获取所有收藏记录，按创建时间倒序排列
     * @return 收藏记录列表
     */
    List<Favorite> findAllByOrderByCreatedAtDesc();

    /**
     * 根据卡片ID删除收藏记录
     * @param cardId 卡片ID
     */
    void deleteByCardId(Long cardId);

    /**
     * 获取收藏的卡片ID列表
     * @return 卡片ID列表
     */
    @Query("SELECT f.cardId FROM Favorite f ORDER BY f.createdAt DESC")
    List<Long> findAllCardIds();
}