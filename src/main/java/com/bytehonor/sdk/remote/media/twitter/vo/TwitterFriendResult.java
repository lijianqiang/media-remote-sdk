package com.bytehonor.sdk.remote.media.twitter.vo;

import java.util.List;

import com.bytehonor.sdk.framework.lang.core.Tools;

/**
 * 好友列表查询结果。
 *
 * @author lijianqiang
 *
 */
public class TwitterFriendResult implements TwitterSerializable {

    private static final long serialVersionUID = 572960985557493282L;

    private String uid;

    private List<TwitterUserVO> list;

    public static TwitterFriendResult of(String uid, List<TwitterUserVO> list) {
        Tools.requireNonNull(uid, "uid");
        TwitterFriendResult result = new TwitterFriendResult();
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

    public List<TwitterUserVO> getList() {
        return list;
    }

    public void setList(List<TwitterUserVO> list) {
        this.list = list;
    }

}
