package com.aiknowledge.cards.model;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.validation.constraints.NotBlank;

/**
 * 相关链接嵌入式类
 */
@Embeddable
public class Link {

    @NotBlank(message = "链接标题不能为空")
    @Column(name = "link_title", length = 100)
    private String title;

    @NotBlank(message = "链接地址不能为空")
    @Column(name = "link_url", length = 500)
    private String url;

    @Column(name = "link_description", length = 200)
    private String description;

    // 构造函数
    public Link() {
    }

    public Link(String title, String url) {
        this.title = title;
        this.url = url;
    }

    public Link(String title, String url, String description) {
        this.title = title;
        this.url = url;
        this.description = description;
    }

    // Getter 和 Setter 方法
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Link{" +
                "title='" + title + '\'' +
                ", url='" + url + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}