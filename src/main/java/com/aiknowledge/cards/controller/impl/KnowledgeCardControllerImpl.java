package com.aiknowledge.cards.controller.impl;

import com.aiknowledge.cards.controller.KnowledgeCardController;
import com.aiknowledge.cards.model.KnowledgeCard;
import com.aiknowledge.cards.service.KnowledgeCardService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * 知识卡片控制器实现类
 */
@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/api/cards")
public class KnowledgeCardControllerImpl implements KnowledgeCardController {

    private static final Logger logger = LoggerFactory.getLogger(KnowledgeCardControllerImpl.class);

    private final KnowledgeCardService knowledgeCardService;

    @Autowired
    public KnowledgeCardControllerImpl(KnowledgeCardService knowledgeCardService) {
        this.knowledgeCardService = knowledgeCardService;
    }

    @Override
    @GetMapping("/random")
    public ResponseEntity<KnowledgeCard> getRandomCard() {
        try {
            logger.info("接收到获取随机卡片的请求");
            
            Optional<KnowledgeCard> randomCard = knowledgeCardService.getRandomCard();
            
            if (randomCard.isPresent()) {
                logger.info("成功返回随机卡片: {}", randomCard.get().getTitle());
                return ResponseEntity.ok(randomCard.get());
            } else {
                logger.warn("没有可用的知识卡片");
                return ResponseEntity.notFound().build();
            }
            
        } catch (Exception e) {
            logger.error("获取随机卡片时发生错误", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<KnowledgeCard> getCardById(@PathVariable Long id) {
        try {
            logger.info("接收到获取卡片的请求，ID: {}", id);
            
            if (id == null || id <= 0) {
                logger.warn("无效的卡片ID: {}", id);
                return ResponseEntity.badRequest().build();
            }
            
            Optional<KnowledgeCard> card = knowledgeCardService.getCardById(id);
            
            if (card.isPresent()) {
                logger.info("成功返回卡片: {}", card.get().getTitle());
                return ResponseEntity.ok(card.get());
            } else {
                logger.warn("未找到指定的卡片，ID: {}", id);
                return ResponseEntity.notFound().build();
            }
            
        } catch (Exception e) {
            logger.error("根据ID获取卡片时发生错误，ID: {}", id, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Override
    @GetMapping
    public ResponseEntity<List<KnowledgeCard>> getAllCards() {
        try {
            logger.info("接收到获取所有卡片的请求");
            
            List<KnowledgeCard> cards = knowledgeCardService.getAllCards();
            
            logger.info("成功返回{}张卡片", cards.size());
            return ResponseEntity.ok(cards);
            
        } catch (Exception e) {
            logger.error("获取所有卡片时发生错误", e);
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