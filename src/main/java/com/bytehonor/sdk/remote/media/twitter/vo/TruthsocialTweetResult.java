package com.bytehonor.sdk.remote.media.twitter.vo;

import java.util.List;

import com.bytehonor.sdk.framework.lang.core.Tools;

/**
 * Truth Social 推文列表查询结果。
 *
 * @author lijianqiang
 *
 */
public class TruthsocialTweetResult implements TwitterSerializable {

    private static final long serialVersionUID = -6917140509426525585L;

    private String uid;

    private List<TwitterTweetVO> list;

    public static TruthsocialTweetResult of(String uid, List<TwitterTweetVO> list) {
        Tools.requireNonNull(uid, "uid");
        TruthsocialTweetResult result = new TruthsocialTweetResult();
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
