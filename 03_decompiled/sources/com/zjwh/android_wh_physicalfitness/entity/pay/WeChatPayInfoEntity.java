package com.zjwh.android_wh_physicalfitness.entity.pay;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class WeChatPayInfoEntity {
    private String appid;
    private String noncestr;
    private String partnerid;
    private String prepayid;
    private String prepayidpackage;
    private String sign;
    private String timestamp;

    public WeChatPayInfoEntity() {
    }

    public String getAppid() {
        return this.appid;
    }

    public String getNoncestr() {
        return this.noncestr;
    }

    public String getPartnerid() {
        return this.partnerid;
    }

    public String getPrepayid() {
        return this.prepayid;
    }

    public String getPrepayidpackage() {
        return this.prepayidpackage;
    }

    public String getSign() {
        return this.sign;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public void setNoncestr(String noncestr) {
        this.noncestr = noncestr;
    }

    public void setPartnerid(String partnerid) {
        this.partnerid = partnerid;
    }

    public void setPrepayid(String prepayid) {
        this.prepayid = prepayid;
    }

    public void setPrepayidpackage(String prepayidpackage) {
        this.prepayidpackage = prepayidpackage;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String toString() {
        return "WeChatPayInfoEntity{appid='" + this.appid + "', partnerid='" + this.partnerid + "', prepayid='" + this.prepayid + "', noncestr='" + this.noncestr + "', timestamp='" + this.timestamp + "', prepayidpackage='" + this.prepayidpackage + "', sign='" + this.sign + "'}";
    }

    public WeChatPayInfoEntity(String appid, String partnerid, String prepayid, String noncestr, String timestamp, String prepayidpackage, String sign) {
        this.appid = appid;
        this.partnerid = partnerid;
        this.prepayid = prepayid;
        this.noncestr = noncestr;
        this.timestamp = timestamp;
        this.prepayidpackage = prepayidpackage;
        this.sign = sign;
    }
}
