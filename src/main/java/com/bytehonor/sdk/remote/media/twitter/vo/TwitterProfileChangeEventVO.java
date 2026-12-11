package com.bytehonor.sdk.remote.media.twitter.vo;

/**
 * 用户资料变更事件对象。
 *
 * @author lijianqiang
 */
public class TwitterProfileChangeEventVO implements TwitterSerializable {

    private static final long serialVersionUID = 2915778725900338406L;

    /**
     * 头像变更事件类型。
     */
    public static final String TYPE_AVATAR = "avatar";
    /**
     * 备注变更事件类型。
     */
    public static final String TYPE_REMARK = "remark";

    private String uid;

    private String type;

    /**
     * 变更后的值。
     */
    private String valueNew;

    /**
     * 变更后值的签名。
     */
    private String signNew;

    /**
     * 变更前的值。
     */
    private String valueOld;

    /**
     * 变更前值的签名。
     */
    private String signOld;

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getValueNew() {
        return valueNew;
    }

    public void setValueNew(String valueNew) {
        this.valueNew = valueNew;
    }

    public String getSignNew() {
        return signNew;
    }

    public void setSignNew(String signNew) {
        this.signNew = signNew;
    }

    public String getValueOld() {
        return valueOld;
    }

    public void setValueOld(String valueOld) {
        this.valueOld = valueOld;
    }

    public String getSignOld() {
        return signOld;
    }

    public void setSignOld(String signOld) {
        this.signOld = signOld;
    }

}
