package com.aiknowledge.cards.config;

import com.aiknowledge.cards.model.KnowledgeCard;
import com.aiknowledge.cards.repository.KnowledgeCardRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 数据初始化组件测试
 */
@SpringBootTest
@TestPropertySource(properties = {"server.port=0"}) // 使用随机端口避免冲突
public class DataInitializerTest {

    @Autowired
    private KnowledgeCardRepository knowledgeCardRepository;

    @Test
    public void testDataInitialization() {
        // 验证总共创建了10条记录
        long totalCount = knowledgeCardRepository.count();
        assertEquals(10, totalCount, "应该初始化10条AI知识内容");

        // 获取所有卡片
        List<KnowledgeCard> allCards = knowledgeCardRepository.findAll();
        
        // 验证每张卡片都有必需的字段
        for (KnowledgeCard card : allCards) {
            assertNotNull(card.getTitle(), "卡片标题不能为空");
            assertNotNull(card.getContent(), "卡片内容不能为空");
            assertNotNull(card.getCategory(), "卡片类别不能为空");
            assertNotNull(card.getCreatedAt(), "创建时间不能为空");
            assertFalse(card.getTitle().trim().isEmpty(), "卡片标题不能为空字符串");
            assertFalse(card.getContent().trim().isEmpty(), "卡片内容不能为空字符串");
            assertFalse(card.getCategory().trim().isEmpty(), "卡片类别不能为空字符串");
        }

        // 验证包含三个类别的内容
        Map<String, Long> categoryCount = allCards.stream()
                .collect(Collectors.groupingBy(KnowledgeCard::getCategory, Collectors.counting()));
        
        assertTrue(categoryCount.containsKey("原理"), "应该包含'原理'类别的内容");
        assertTrue(categoryCount.containsKey("行业前沿"), "应该包含'行业前沿'类别的内容");
        assertTrue(categoryCount.containsKey("新产品发布"), "应该包含'新产品发布'类别的内容");
        
        // 验证每个类别都有内容
        assertTrue(categoryCount.get("原理") > 0, "'原理'类别应该有内容");
        assertTrue(categoryCount.get("行业前沿") > 0, "'行业前沿'类别应该有内容");
        assertTrue(categoryCount.get("新产品发布") > 0, "'新产品发布'类别应该有内容");

        // 验证每张卡片都有相关链接
        for (KnowledgeCard card : allCards) {
            assertNotNull(card.getLinks(), "卡片应该有链接列表");
            assertFalse(card.getLinks().isEmpty(), "每张卡片都应该有相关链接");
            
            // 验证链接的完整性
            card.getLinks().forEach(link -> {
                assertNotNull(link.getTitle(), "链接标题不能为空");
                assertNotNull(link.getUrl(), "链接地址不能为空");
                assertFalse(link.getTitle().trim().isEmpty(), "链接标题不能为空字符串");
                assertFalse(link.getUrl().trim().isEmpty(), "链接地址不能为空字符串");
                assertTrue(link.getUrl().startsWith("http"), "链接地址应该是有效的URL");
            });
        }

        // 验证内容是中文
        for (KnowledgeCard card : allCards) {
            assertTrue(containsChinese(card.getTitle()), "卡片标题应该包含中文");
            assertTrue(containsChinese(card.getContent()), "卡片内容应该包含中文");
        }
    }

    /**
     * 检查字符串是否包含中文字符
     */
    private boolean containsChinese(String text) {
        return text.chars().anyMatch(ch -> ch >= 0x4E00 && ch <= 0x9FFF);
    }
}