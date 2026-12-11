package com.bytehonor.sdk.remote.media.twitter.vo;

import com.bytehonor.sdk.framework.lang.core.Tools;

/**
 * 好友列表查询请求。
 *
 * @author lijianqiang
 *
 */
public class TwitterFriendRequest implements TwitterSerializable {

    private static final long serialVersionUID = 8578532358684333363L;

    private String uid;

    private String since;

    private Long ts;

    public TwitterFriendRequest() {
        this.uid = "";
        this.since = "";
        this.ts = System.currentTimeMillis();
    }

    public static TwitterFriendRequest of(String uid) {
        return of(uid, "");
    }

    public static TwitterFriendRequest of(String uid, String since) {
        Tools.requireNonNull(uid, "uid");
        TwitterFriendRequest request = new TwitterFriendRequest();
        request.setUid(uid);
        request.setSince(since);
        return request;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getSince() {
        return since;
    }

    public void setSince(String since) {
        this.since = since;
    }

    public Long getTs() {
        return ts;
    }

    public void setTs(Long ts) {
        this.ts = ts;
    }

}
