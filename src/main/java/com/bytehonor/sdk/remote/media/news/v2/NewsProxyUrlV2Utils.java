package com.bytehonor.sdk.remote.media.news.v2;

import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.remote.media.news.constant.NewsRemoteConstants;

public class NewsProxyUrlV2Utils {

    private static final String HOST = NewsRemoteConstants.HOST;
    private static String CONN = "/";

    private static String proxyPath(String path) {
        Tools.requireNonNull(path, "path");
        if (path.startsWith(CONN) == false) {
            return HOST + CONN + path;
        }
        return HOST + path;
    }

    public static String proxyNewsSource(String dataType, Long dataId) {
        Tools.requireNonNull(dataType, "dataType");
        Tools.requireNonNull(dataId, "dataId");
        return proxyPath(NewsPathV2Utils.newsSourceAny(dataType, dataId));
    }

    public static String proxyWeibo(String statusId) {
        Tools.requireNonNull(statusId, "statusId");
        return proxyPath(NewsPathV2Utils.weibo(statusId));
    }

    public static String proxyNewsGid(String gid) {
        Tools.requireNonNull(gid, "gid");
        return proxyPath(NewsPathV2Utils.newsGid(gid));
    }

    public static String proxyNewsHour(String date) {
        return proxyPath(NewsPathV2Utils.newsHour(date));
    }
}
