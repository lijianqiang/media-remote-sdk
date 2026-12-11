package com.bytehonor.sdk.remote.media.twitter.vo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 用户配置与订阅统计信息。
 *
 * @author lijianqiang
 *
 */
public class TwitterUserConfigVO implements TwitterSerializable {

    private static final long serialVersionUID = 3326434601523758653L;

    private String uid;

    /**
     * 配置评分或活跃度值。
     */
    private Integer rate;

    @JsonProperty("subscribes_count")
    /**
     * 订阅总数。
     */
    private Integer subscribesCount;

    @JsonProperty("paid_count")
    /**
     * 付费订阅数。
     */
    private Integer paidCount;

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public Integer getRate() {
        return rate;
    }

    public void setRate(Integer rate) {
        this.rate = rate;
    }

    public Integer getSubscribesCount() {
        return subscribesCount;
    }

    public void setSubscribesCount(Integer subscribesCount) {
        this.subscribesCount = subscribesCount;
    }

    public Integer getPaidCount() {
        return paidCount;
    }

    public void setPaidCount(Integer paidCount) {
        this.paidCount = paidCount;
    }

}
