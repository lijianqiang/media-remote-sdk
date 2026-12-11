package com.bytehonor.sdk.remote.media.weibo.vo;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class WeiboOauthTokenVO implements Serializable {

    private static final long serialVersionUID = 5673333021859300302L;

    private Long uid;

    @JsonProperty("client_id")
    private String clientId;

    @JsonProperty("access_token")
    private String accessToken;

    private Boolean privated;

    @JsonProperty("expire_at")
    private Long expireAt;

    public Long getUid() {
        return uid;
    }

    public void setUid(Long uid) {
        this.uid = uid;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public Boolean getPrivated() {
        return privated;
    }

    public void setPrivated(Boolean privated) {
        this.privated = privated;
    }

    public Long getExpireAt() {
        return expireAt;
    }

    public void setExpireAt(Long expireAt) {
        this.expireAt = expireAt;
    }

}
