package com.bytehonor.sdk.remote.media.twitter.vo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 推文媒体对象（图片/视频等）。
 *
 * @author lijianqiang
 *
 */
public class TwitterMediaVO implements TwitterSerializable {

    private static final long serialVersionUID = 4602264389935991479L;

    @JsonProperty("media_id")
    private String mediaId;

    private String type;

    @JsonProperty("media_url")
    private String mediaUrl;

    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMediaUrl() {
        return mediaUrl;
    }

    public void setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl;
    }

}
