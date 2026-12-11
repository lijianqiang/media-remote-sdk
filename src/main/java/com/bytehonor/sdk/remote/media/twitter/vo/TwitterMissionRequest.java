package com.bytehonor.sdk.remote.media.twitter.vo;

/**
 * Twitter 任务请求基类，携带请求时间戳。
 *
 * @author lijianqiang
 */
public class TwitterMissionRequest implements TwitterSerializable {

    private static final long serialVersionUID = -6731739496092316675L;

    private Long ts;

    public TwitterMissionRequest() {
        this.ts = System.currentTimeMillis();
    }

    public Long getTs() {
        return ts;
    }

    public void setTs(Long ts) {
        this.ts = ts;
    }

}
