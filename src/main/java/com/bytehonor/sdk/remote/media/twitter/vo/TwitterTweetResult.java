package com.bytehonor.sdk.remote.media.twitter.vo;

import java.util.List;

import com.bytehonor.sdk.framework.lang.core.Tools;

/**
 * 推文列表查询结果。
 *
 * @author lijianqiang
 *
 */
public class TwitterTweetResult implements TwitterSerializable {

    private static final long serialVersionUID = 572960985557493282L;

    private String uid;

    private List<TwitterTweetVO> list;

    public static TwitterTweetResult of(String uid, List<TwitterTweetVO> list) {
        Tools.requireNonNull(uid, "uid");
        TwitterTweetResult result = new TwitterTweetResult();
        result.setUid(uid);
        result.setList(list);
        return result;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public List<TwitterTweetVO> getList() {
        return list;
    }

    public void setList(List<TwitterTweetVO> list) {
        this.list = list;
    }

}
