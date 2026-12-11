package com.bytehonor.sdk.remote.media.news.vo;

import java.io.Serializable;

/**
 * 新闻文章信息对象（关键词订阅的外发文章契约）。
 *
 * @author lijianqiang
 */
public class NewsArticleVO implements Serializable {

    private static final long serialVersionUID = 4521145813626570354L;

    /**
     * 文章主键。
     */
    private Long id;

    /**
     * 文章标题。
     */
    private String title;

    /**
     * 作者名称。
     */
    private String author;

    /**
     * 发布时间戳。
     */
    private Long time;

    /**
     * 文章访问地址。
     */
    private String url;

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

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Long getTime() {
        return time;
    }

    public void setTime(Long time) {
        this.time = time;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
