package com.bytehonor.sdk.remote.media.twitter.vo;

/**
 * Twitter 用户状态
 *
 * @author lijianqiang
 *
 */
public class TwitterUserStateVO implements TwitterSerializable {

    private static final long serialVersionUID = 307598897251338034L;

    public static final int STATUS_OK = 1;
    
    private String uid;

    private Integer status;
    
    private String remark;

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }


}
