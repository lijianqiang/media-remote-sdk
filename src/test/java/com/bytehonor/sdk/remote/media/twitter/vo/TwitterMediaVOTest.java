package com.bytehonor.sdk.remote.media.twitter.vo;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.bytehonor.sdk.framework.lang.util.JacksonKit;

public class TwitterMediaVOTest {

    private static final Logger LOG = LoggerFactory.getLogger(TwitterMediaVOTest.class);
    
    @Test
    public void test() {
        TwitterMediaVO vo = new TwitterMediaVO();
        vo.setMediaId("123");
        String json = JacksonKit.toJson(vo);
        LOG.info("json:{}", json);
    }

}
