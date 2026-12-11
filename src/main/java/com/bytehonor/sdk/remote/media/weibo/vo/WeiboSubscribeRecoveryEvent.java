package com.bytehonor.sdk.remote.media.weibo.vo;

import java.io.Serializable;

public class WeiboSubscribeRecoveryEvent implements Serializable {

    private static final long serialVersionUID = 3931494813983254598L;

    private String uuid;
    private String weibo;
    private Integer mode;

    public static WeiboSubscribeRecoveryEvent of(String uuid, String weibo, int mode) {
        WeiboSubscribeRecoveryEvent model = new WeiboSubscribeRecoveryEvent();
        model.setUuid(uuid);
        model.setWeibo(weibo);
        model.setMode(mode);
        return model;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getWeibo() {
        return weibo;
    }

    public void setWeibo(String weibo) {
        this.weibo = weibo;
    }

    public Integer getMode() {
        return mode;
    }

    public void setMode(Integer mode) {
        this.mode = mode;
    }

}
