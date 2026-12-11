package com.bytehonor.sdk.remote.media.twitter.client;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.concept.applet.response.DataList;
import com.bytehonor.sdk.concept.applet.response.JsonResponse;
import com.bytehonor.sdk.framework.lang.core.StringKit;
import com.bytehonor.sdk.framework.lang.core.Tools;
import com.bytehonor.sdk.framework.lang.util.JacksonKit;
import com.bytehonor.sdk.remote.media.twitter.vo.TwitterTweetVO;
import com.bytehonor.sdk.remote.media.twitter.vo.TwitterUserVO;
import com.bytehonor.sdk.toolkit.http.client.HttpBeautifyClient;

import tools.jackson.core.type.TypeReference;

/**
 * Twitter 代理客户端，封装用户、推文与好友查询接口。
 *
 * @author lijianqiang
 *
 */
public class TwitterProxyClient {

    private static final Logger LOG = LoggerFactory.getLogger(TwitterProxyClient.class);

    private static final String HOST = "https://mps.bytehonor.com";

    private static final String V2_USER_BY_NAME = HOST + "/twitter/v2/user/name/";

    private static final String V2_USER_BY_ID = HOST + "/twitter/v2/user/id/";

    private static final String V2_USER_FRIENDS = HOST + "/twitter/v2/user/friends";

    private static final String V2_TWEET_TIMELINE = HOST + "/twitter/v2/tweet/timeline";

    private static final String WEB_USER_BY_NAME = HOST + "/twitter/web/user/name/";

    private static final String WEB_USER_BY_ID = HOST + "/twitter/web/user/id/";

    private static final String WEB_USER_TWEETS = HOST + "/twitter/web/user/tweets";

    private static final String WEB_TWEET_DETAIL = HOST + "/twitter/web/tweet/";

    private static final String WEB_USER_FRIENDS = HOST + "/twitter/web/user/friends";

    private static final TypeReference<JsonResponse<TwitterUserVO>> USER_TYPE_REF = new TypeReference<JsonResponse<TwitterUserVO>>() {
    };

    private static final TypeReference<JsonResponse<TwitterTweetVO>> TWEET_TYPE_REF = new TypeReference<JsonResponse<TwitterTweetVO>>() {
    };

    private static final TypeReference<JsonResponse<DataList<TwitterTweetVO>>> TWEETS_TYPE_REF = new TypeReference<JsonResponse<DataList<TwitterTweetVO>>>() {
    };

    private static final TypeReference<JsonResponse<DataList<TwitterUserVO>>> FRIENDS_TYPE_REF = new TypeReference<JsonResponse<DataList<TwitterUserVO>>>() {
    };

    public static TwitterUserVO getUserByNameWeb(String username) {
        Tools.requireNonNull(username, "username");
        LOG.info("getUserByNameWeb:{}", username);
        String url = WEB_USER_BY_NAME + username;
        String result = HttpBeautifyClient.get(url);
        JsonResponse<TwitterUserVO> response = JacksonKit.fromJson(result, USER_TYPE_REF);
        return JsonResponse.safeGet(response);
    }

    public static TwitterUserVO getUserByIdWeb(String uid) {
        Tools.requireNonNull(uid, "username");
        LOG.info("getUserByIdWeb:{}", uid);
        String url = WEB_USER_BY_ID + uid;
        String result = HttpBeautifyClient.get(url);
        JsonResponse<TwitterUserVO> response = JacksonKit.fromJson(result, USER_TYPE_REF);
        return JsonResponse.safeGet(response);
    }

    public static List<TwitterUserVO> listUserFriends(String uid) {
        Tools.requireNonNull(uid, "uid");
        LOG.info("listUserFriends:{}", uid);
        Map<String, String> params = new HashMap<String, String>();
        params.put("uid", uid);
        String result = HttpBeautifyClient.get(WEB_USER_FRIENDS, params);
        JsonResponse<DataList<TwitterUserVO>> response = JacksonKit.fromJson(result, FRIENDS_TYPE_REF);
        return JsonResponse.safeGet(response).getList();
    }

    public static TwitterTweetVO getTweetDetail(String tweetId) {
        Tools.requireNonNull(tweetId, "tweetId");
        LOG.info("getUserProfile:{}", tweetId);
        String url = WEB_TWEET_DETAIL + tweetId;
        String result = HttpBeautifyClient.get(url);

        JsonResponse<TwitterTweetVO> response = JacksonKit.fromJson(result, TWEET_TYPE_REF);
        return JsonResponse.safeGet(response);
    }

    public static DataList<TwitterTweetVO> listUserTweets(String uid, String sinceId) {
        Tools.requireNonNull(uid, "uid");
        LOG.debug("listTimeline uid:{}, sinceId:{}", uid, sinceId);
        Map<String, String> params = new HashMap<String, String>();
        params.put("uid", uid);
        if (StringKit.isEmpty(sinceId) == false) {
            params.put("since_id", sinceId);
        }
        String result = HttpBeautifyClient.get(WEB_USER_TWEETS, params);

        JsonResponse<DataList<TwitterTweetVO>> response = JacksonKit.fromJson(result, TWEETS_TYPE_REF);
        return JsonResponse.safeGet(response);
    }

    public static TwitterUserVO getUserByName(String username) {
        Tools.requireNonNull(username, "username");
        LOG.info("getUserByName:{}", username);
        String url = V2_USER_BY_NAME + username;
        String result = HttpBeautifyClient.get(url);
        JsonResponse<TwitterUserVO> response = JacksonKit.fromJson(result,
                new TypeReference<JsonResponse<TwitterUserVO>>() {
                });
        return JsonResponse.safeGet(response);
    }

    public static TwitterUserVO getUserById(String uid) {
        Tools.requireNonNull(uid, "uid");
        LOG.info("getUserById:{}", uid);
        String url = V2_USER_BY_ID + uid;
        String result = HttpBeautifyClient.get(url);
        JsonResponse<TwitterUserVO> response = JacksonKit.fromJson(result,
                new TypeReference<JsonResponse<TwitterUserVO>>() {
                });
        return JsonResponse.safeGet(response);
    }

    public static DataList<TwitterTweetVO> listTimeline(String uid, String sinceId) {
        Tools.requireNonNull(uid, "uid");
        LOG.debug("listTimeline uid:{}, sinceId:{}", uid, sinceId);
        Map<String, String> params = new HashMap<String, String>();
        params.put("uid", uid);
        if (StringKit.isEmpty(sinceId) == false) {
            params.put("since_id", sinceId);
        }
        String result = HttpBeautifyClient.get(V2_TWEET_TIMELINE, params);
        JsonResponse<DataList<TwitterTweetVO>> response = JacksonKit.fromJson(result,
                new TypeReference<JsonResponse<DataList<TwitterTweetVO>>>() {
                });
        return JsonResponse.safeGet(response);
    }

    public static List<TwitterUserVO> getFriendByUid(String uid, Integer size) {
        Tools.requireNonNull(uid, "uid");
        LOG.info("listUserFriends:{}", uid);
        Map<String, String> params = new HashMap<String, String>();
        params.put("uid", uid);
        if (size != null) {
            params.put("size", size.toString());
        }
        String result = HttpBeautifyClient.get(V2_USER_FRIENDS, params);
        JsonResponse<DataList<TwitterUserVO>> response = JacksonKit.fromJson(result, FRIENDS_TYPE_REF);
        return JsonResponse.safeGet(response).getList();
    }
}
