package com.aiknowledge.cards.controller.impl;

import com.aiknowledge.cards.controller.FavoriteController;
import com.aiknowledge.cards.model.Favorite;
import com.aiknowledge.cards.model.KnowledgeCard;
import com.aiknowledge.cards.service.FavoriteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 收藏控制器实现类
 */
@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/favorites")
public class FavoriteControllerImpl implements FavoriteController {

    private static final Logger logger = LoggerFactory.getLogger(FavoriteControllerImpl.class);

    private final FavoriteService favoriteService;

    @Autowired
    public FavoriteControllerImpl(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    @Override
    @PostMapping
    public ResponseEntity<Favorite> addFavorite(@RequestParam Long cardId) {
        try {
            logger.info("接收到添加收藏的请求，卡片ID: {}", cardId);
            
            if (cardId == null || cardId <= 0) {
                logger.warn("无效的卡片ID: {}", cardId);
                return ResponseEntity.badRequest().build();
            }
            
            Favorite favorite = favoriteService.addFavorite(cardId);
            
            logger.info("成功添加收藏，收藏ID: {}, 卡片ID: {}", favorite.getId(), cardId);
            return ResponseEntity.status(HttpStatus.CREATED).body(favorite);
            
        } catch (IllegalArgumentException e) {
            logger.warn("添加收藏时参数错误: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (IllegalStateException e) {
            logger.warn("添加收藏时状态错误: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            logger.error("添加收藏时发生错误，卡片ID: {}", cardId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeFavorite(@PathVariable Long id) {
        try {
            logger.info("接收到删除收藏的请求，收藏ID: {}", id);
            
            if (id == null || id <= 0) {
                logger.warn("无效的收藏ID: {}", id);
                return ResponseEntity.badRequest().build();
            }
            
            // 注意：这里需要根据收藏ID删除，但当前服务只支持根据卡片ID删除
            // 为了保持接口一致性，我们需要先查找收藏记录获取卡片ID
            List<Favorite> favorites = favoriteService.getAllFavorites();
            Favorite targetFavorite = favorites.stream()
                    .filter(fav -> fav.getId().equals(id))
                    .findFirst()
                    .orElse(null);
            
            if (targetFavorite == null) {
                logger.warn("未找到指定的收藏记录，收藏ID: {}", id);
                return ResponseEntity.notFound().build();
            }
            
            favoriteService.removeFavorite(targetFavorite.getCardId());
            
            logger.info("成功删除收藏，收藏ID: {}", id);
            return ResponseEntity.noContent().build();
            
        } catch (IllegalArgumentException e) {
            logger.warn("删除收藏时参数错误: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            logger.error("删除收藏时发生错误，收藏ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @DeleteMapping("/card/{cardId}")
    public ResponseEntity<Void> removeFavoriteByCardId(@PathVariable Long cardId) {
        try {
            logger.info("接收到根据卡片ID删除收藏的请求，卡片ID: {}", cardId);
            
            if (cardId == null || cardId <= 0) {
                logger.warn("无效的卡片ID: {}", cardId);
                return ResponseEntity.badRequest().build();
            }
            
            favoriteService.removeFavorite(cardId);
            
            logger.info("成功删除收藏，卡片ID: {}", cardId);
            return ResponseEntity.noContent().build();
            
        } catch (IllegalArgumentException e) {
            logger.warn("根据卡片ID删除收藏时参数错误: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            logger.error("根据卡片ID删除收藏时发生错误，卡片ID: {}", cardId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @GetMapping
    public ResponseEntity<List<Favorite>> getAllFavorites() {
        try {
            logger.info("接收到获取所有收藏的请求");
            
            List<Favorite> favorites = favoriteService.getAllFavorites();
            
            logger.info("成功返回{}条收藏记录", favorites.size());
            return ResponseEntity.ok(favorites);
            
        } catch (Exception e) {
            logger.error("获取所有收藏时发生错误", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @GetMapping("/cards")
    public ResponseEntity<List<KnowledgeCard>> getFavoriteCards() {
        try {
            logger.info("接收到获取收藏卡片列表的请求");
            
            List<KnowledgeCard> favoriteCards = favoriteService.getFavoriteCards();
            
            logger.info("成功返回{}张收藏的卡片", favoriteCards.size());
            return ResponseEntity.ok(favoriteCards);
            
        } catch (Exception e) {
            logger.error("获取收藏卡片列表时发生错误", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * 检查卡片是否已收藏的API端点
     */
    @GetMapping("/check/{cardId}")
    public ResponseEntity<Map<String, Boolean>> checkFavoriteStatus(@PathVariable Long cardId) {
        try {
            logger.info("接收到检查收藏状态的请求，卡片ID: {}", cardId);
            
            if (cardId == null || cardId <= 0) {
                logger.warn("无效的卡片ID: {}", cardId);
                return ResponseEntity.badRequest().build();
            }
            
            boolean isFavorited = favoriteService.isFavorited(cardId);
            
            Map<String, Boolean> response = new HashMap<>();
            response.put("已收藏", isFavorited);
            
            logger.info("卡片收藏状态检查完成，卡片ID: {}, 已收藏: {}", cardId, isFavorited);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            logger.error("检查收藏状态时发生错误，卡片ID: {}", cardId, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * 全局异常处理
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentException(IllegalArgumentException e) {
        logger.warn("参数验证失败: {}", e.getMessage());
        
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("错误", e.getMessage());
        errorResponse.put("状态", "参数错误");
        
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, String>> handleIllegalStateException(IllegalStateException e) {
        logger.warn("状态错误: {}", e.getMessage());
        
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("错误", e.getMessage());
        errorResponse.put("状态", "操作冲突");
        
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException e) {
        logger.error("运行时异常: {}", e.getMessage(), e);
        
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("错误", "服务器内部错误，请稍后重试");
        errorResponse.put("状态", "系统错误");
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGenericException(Exception e) {
        logger.error("未预期的异常: {}", e.getMessage(), e);
        
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("错误", "系统发生未知错误，请联系管理员");
        errorResponse.put("状态", "未知错误");
        
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}