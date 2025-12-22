package com.aiknowledge.cards.model;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 知识卡片实体类
 */
@Entity
@Table(name = "knowledge_cards")
public class KnowledgeCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "标题不能为空")
    @Column(nullable = false, length = 200)
    private String title;

    @NotBlank(message = "内容不能为空")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @NotBlank(message = "类别不能为空")
    @Column(nullable = false, length = 50)
    private String category;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "card_links", joinColumns = @JoinColumn(name = "card_id"))
    private List<Link> links = new ArrayList<>();

    @NotNull
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // 构造函数
    public KnowledgeCard() {
        this.createdAt = LocalDateTime.now();
    }

    public KnowledgeCard(String title, String content, String category) {
        this();
        this.title = title;
        this.content = content;
        this.category = category;
    }

    // Getter 和 Setter 方法
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<Link> getLinks() {
        return links;
    }

    public void setLinks(List<Link> links) {
        this.links = links;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    // 便利方法
    public void addLink(Link link) {
        this.links.add(link);
    }

    @Override
    public String toString() {
        return "KnowledgeCard{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}