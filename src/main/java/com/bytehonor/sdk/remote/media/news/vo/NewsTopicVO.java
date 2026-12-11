package com.bytehonor.sdk.remote.media.news.vo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 新闻条目对象。
 * 
 * @author lijianqiang
 *
 */
public class NewsTopicVO {

    private Long id;

    private String title;

    private Long weight;

    @JsonProperty("media_name")
    private String mediaName;

    @JsonProperty("author_name")
    private String authorName;

    @JsonProperty("publish_at")
    private Long publishAt;

    @JsonProperty("similar_count")
    private Integer similarCount;

    @JsonProperty("proxy_url")
    private String proxyUrl;

    @JsonProperty("weight_show")
    private String weightShow;

    private Boolean enabled;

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

    public Long getWeight() {
        return weight;
    }

    public void setWeight(Long weight) {
        this.weight = weight;
    }

    public String getMediaName() {
        return mediaName;
    }

    public void setMediaName(String mediaName) {
        this.mediaName = mediaName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public Long getPublishAt() {
        return publishAt;
    }

    public void setPublishAt(Long publishAt) {
        this.publishAt = publishAt;
    }

    public Integer getSimilarCount() {
        return similarCount;
    }

    public void setSimilarCount(Integer similarCount) {
        this.similarCount = similarCount;
    }

    public String getProxyUrl() {
        return proxyUrl;
    }

    public void setProxyUrl(String proxyUrl) {
        this.proxyUrl = proxyUrl;
    }

    public String getWeightShow() {
        return weightShow;
    }

    public void setWeightShow(String weightShow) {
        this.weightShow = weightShow;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

}
