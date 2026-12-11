package com.bytehonor.sdk.remote.media.twitter.vo;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * <pre>
 * 公开地址
 * 
 * https://twitter.com/bytehonortech/status/1396027147966287875
 * 
 * </pre>
 * 
 * @author lijianqiang
 *
 */
public class TwitterTweetVO implements TwitterSerializable {

    private static final long serialVersionUID = 3555526184652725334L;

    @JsonProperty("tweet_id")
    private String tweetId;

    private String uid;

    private String text;

    @JsonProperty("tweet_type")
    private String tweetType;

    @JsonProperty("create_at")
    private Long createAt;

    private List<TwitterMediaVO> medias;

    private TwitterUserVO user;

    /**
     * 要和tweet_type 结合起来用
     */
    @JsonProperty("sub_tweet_id")
    private String subTweetId;

    @JsonProperty("sub_tweet")
    private TwitterTweetVO subTweet;

    public String getTweetId() {
        return tweetId;
    }

    public void setTweetId(String tweetId) {
        this.tweetId = tweetId;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getTweetType() {
        return tweetType;
    }

    public void setTweetType(String tweetType) {
        this.tweetType = tweetType;
    }

    public Long getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Long createAt) {
        this.createAt = createAt;
    }

    public List<TwitterMediaVO> getMedias() {
        return medias;
    }

    public void setMedias(List<TwitterMediaVO> medias) {
        this.medias = medias;
    }

    public TwitterUserVO getUser() {
        return user;
    }

    public void setUser(TwitterUserVO user) {
        this.user = user;
    }

    public String getSubTweetId() {
        return subTweetId;
    }

    public void setSubTweetId(String subTweetId) {
        this.subTweetId = subTweetId;
    }

    public TwitterTweetVO getSubTweet() {
        return subTweet;
    }

    public void setSubTweet(TwitterTweetVO subTweet) {
        this.subTweet = subTweet;
    }

}
