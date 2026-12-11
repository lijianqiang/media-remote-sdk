package com.bytehonor.sdk.remote.media.news.vo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 新闻相似度记录对象。
 * 
 * @author lijianqiang
 *
 */
public class NewsSimilarRecordVO {

    @JsonProperty("mapping_id")
    private Long mappingId;

    @JsonProperty("item_id")
    private Long itemId;

    @JsonProperty("draft_id")
    private Long draftId;

    @JsonProperty("similar_type")
    private String similarType;

    @JsonProperty("similar_score")
    private Integer similarScore;

    private Long weight;

    private String title;

    @JsonProperty("origin_guid")
    private String originGuid;

    @JsonProperty("data_type")
    private String dataType;

    @JsonProperty("data_id")
    private Long dataId;

    @JsonProperty("media_name")
    private String mediaName;

    @JsonProperty("author_name")
    private String authorName;

    @JsonProperty("media_weight")
    private Integer mediaWeight;

    @JsonProperty("publish_at")
    private Long publishAt;

    @JsonProperty("proxy_url")
    private String proxyUrl;

    public Long getMappingId() {
        return mappingId;
    }

    public void setMappingId(Long mappingId) {
        this.mappingId = mappingId;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public Long getDraftId() {
        return draftId;
    }

    public void setDraftId(Long draftId) {
        this.draftId = draftId;
    }

    public String getSimilarType() {
        return similarType;
    }

    public void setSimilarType(String similarType) {
        this.similarType = similarType;
    }

    public Integer getSimilarScore() {
        return similarScore;
    }

    public void setSimilarScore(Integer similarScore) {
        this.similarScore = similarScore;
    }

    public Long getWeight() {
        return weight;
    }

    public void setWeight(Long weight) {
        this.weight = weight;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOriginGuid() {
        return originGuid;
    }

    public void setOriginGuid(String originGuid) {
        this.originGuid = originGuid;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public Long getDataId() {
        return dataId;
    }

    public void setDataId(Long dataId) {
        this.dataId = dataId;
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

    public Integer getMediaWeight() {
        return mediaWeight;
    }

    public void setMediaWeight(Integer mediaWeight) {
        this.mediaWeight = mediaWeight;
    }

    public Long getPublishAt() {
        return publishAt;
    }

    public void setPublishAt(Long publishAt) {
        this.publishAt = publishAt;
    }

    public String getProxyUrl() {
        return proxyUrl;
    }

    public void setProxyUrl(String proxyUrl) {
        this.proxyUrl = proxyUrl;
    }

}
