package com.bytehonor.sdk.remote.media.news.v2;

import java.util.List;

import com.bytehonor.sdk.framework.lang.core.Tools;

public class NewsPathV2Utils {

    /**
     * 热点集合的文章
     */
    private static String NEWS_SOURCE_WEIBO = "/news/source/weibo";
    private static String NEWS_SOURCE_ANY = "/news/source/any";
    private static String NEWS_HOUR = "/news/hour/";
    private static String NEWS_GID = "/news/g/";

    public static String newsHour(String date) {
        Tools.requireNonNull(date, "date");
        return NEWS_HOUR + date;
    }

    public static String newsSourceAny(String dataType, Long dataId) {
        Tools.requireNonNull(dataType, "dataType");
        Tools.requireNonNull(dataId, "dataId");
        return NEWS_SOURCE_ANY + "?var=" + dataType + "_" + dataId;
    }

    public static String weibo(String statusId) {
        Tools.requireNonNull(statusId, "statusId");
        return NEWS_SOURCE_WEIBO + "?sid=" + statusId;
    }

    public static String joinList(List<String> statusIds, int max) {
        if (statusIds == null || statusIds.isEmpty()) {
            return null;
        }
        if (statusIds.size() < max) {
            max = statusIds.size();
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < max; i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(statusIds.get(i));
        }
        return sb.toString();
    }

    public static String newsGid(String gid) {
        Tools.requireNonNull(gid, "gid");
        return NEWS_GID + gid;
    }
}
