package com.bytehonor.sdk.remote.media.twitter.client;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.concept.applet.response.DataList;
import com.bytehonor.sdk.remote.media.twitter.vo.TwitterTweetVO;
import com.bytehonor.sdk.remote.media.twitter.vo.TwitterUserVO;

@Tag("network")
public class TwitterProxyClientTest {

    private static final Logger LOG = LoggerFactory.getLogger(TwitterProxyClientTest.class);

    @Test
    public void testGetUserProfile() {
        String username = "elonmusk";
        TwitterUserVO user = TwitterProxyClient.getUserByNameWeb(username);
        LOG.info("uid:{}, username:{}, display_name:{}", user.getUid(), user.getUsername(), user.getDisplayName());
        assertTrue(user != null && username.equals(user.getUsername()), "*testGetUserProfile*");
    }

    // @Test
    public void testGetTweetDetail() {
        String tweetId = "1455686318927790084";
        TwitterTweetVO tweet = TwitterProxyClient.getTweetDetail(tweetId);
        LOG.info("{}, {}", tweet.getTweetId(), tweet.getText());

        assertTrue(tweet.getTweetId() != null, "*testListUserTweets*");
    }

    // @Test
    public void testListUserTweets() {
        String uid = "44196397";
        DataList<TwitterTweetVO> list = TwitterProxyClient.listUserTweets(uid, null);
        List<TwitterTweetVO> vos = list.getList();
        for (TwitterTweetVO vo : vos) {
            LOG.info("{}, {}", vo.getTweetId(), vo.getText());
        }
        assertTrue(true, "*testListUserTweets*");
    }

}
