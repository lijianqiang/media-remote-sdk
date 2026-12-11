package com.bytehonor.sdk.remote.media.twitter.vo;

import com.bytehonor.sdk.framework.lang.core.Tools;

/**
 * 用户资料查询请求。
 *
 * @author lijianqiang
 *
 */
public class TwitterProfileRequest implements TwitterSerializable {

    private static final long serialVersionUID = -8605465644312238086L;

    private String uid;

    private String since;

    private Long ts;

    public TwitterProfileRequest() {
        this.uid = "";
        this.since = "";
        this.ts = System.currentTimeMillis();
    }

    public static TwitterProfileRequest of(String uid) {
        return of(uid, "");
    }

    public static TwitterProfileRequest of(String uid, String since) {
        Tools.requireNonNull(uid, "uid");
        TwitterProfileRequest request = new TwitterProfileRequest();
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
