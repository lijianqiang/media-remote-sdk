package com.bytehonor.sdk.remote.media.twitter.vo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Twitter 用户资料对象。
 *
 * @author lijianqiang
 *
 */
public class TwitterUserVO implements TwitterSerializable {

    private static final long serialVersionUID = -8900004674273369428L;

    private String uid;

    private String username;

    @JsonProperty("display_name")
    private String displayName;

    /**
     * 粉丝数量。
     */
    @JsonProperty("followers_count")
    private Integer followersCount;

    /**
     * 关注数量。
     */
    @JsonProperty("friends_count")
    private Integer friendsCount;

    /**
     * 已发布推文数量。
     */
    @JsonProperty("statuses_count")
    private Integer statusesCount;

    private String description;

    @JsonProperty("profile_image_url")
    private String profileImageUrl;

//    private Boolean verified;
//
//    @JsonProperty("create_at")
//    private Long createAt;

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Integer getFollowersCount() {
        return followersCount;
    }

    public void setFollowersCount(Integer followersCount) {
        this.followersCount = followersCount;
    }

    public Integer getFriendsCount() {
        return friendsCount;
    }

    public void setFriendsCount(Integer friendsCount) {
        this.friendsCount = friendsCount;
    }

    public Integer getStatusesCount() {
        return statusesCount;
    }

    public void setStatusesCount(Integer statusesCount) {
        this.statusesCount = statusesCount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

}
