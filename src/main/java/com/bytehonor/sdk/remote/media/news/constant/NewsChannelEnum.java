package com.bytehonor.sdk.remote.media.news.constant;

import com.bytehonor.sdk.framework.lang.core.StringKit;

/**
 * 新闻频道枚举。
 *
 * @author lijianqiang
 *
 */
public enum NewsChannelEnum {

    INSTANT("INSTANT", "实时"),

    TODAY("TODAY", "今天"),

    YESTODAY("YESTODAY", "昨天"),

    ;

    private String key;

    private String name;

    private NewsChannelEnum(String key, String name) {
        this.key = key;
        this.name = name;
    }

    public static NewsChannelEnum keyOf(String key) {
        if (StringKit.isEmpty(key)) {
            return TODAY;
        }
        for (NewsChannelEnum item : NewsChannelEnum.values()) {
            if (item.getKey().equals(key)) {
                return item;
            }
        }
        return TODAY;
    }

    public static NewsChannelEnum nameOf(String name) {
        if (StringKit.isEmpty(name)) {
            return TODAY;
        }
        for (NewsChannelEnum item : NewsChannelEnum.values()) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        return TODAY;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
