package com.zjwh.android_wh_physicalfitness.entity.pay;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ThirdPayEntity {
    private AliPayInfoEntity aliPay;
    private String orderNo;
    private int payChannel;
    private WeChatPayInfoEntity weChatPay;

    public AliPayInfoEntity getAliPay() {
        return this.aliPay;
    }

    public String getOrderNo() {
        return this.orderNo;
    }

    public int getPayChannel() {
        return this.payChannel;
    }

    public WeChatPayInfoEntity getWeChatPay() {
        return this.weChatPay;
    }

    public void setAliPay(AliPayInfoEntity aliPay) {
        this.aliPay = aliPay;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public void setPayChannel(int payChannel) {
        this.payChannel = payChannel;
    }

    public void setWeChatPay(WeChatPayInfoEntity weChatPay) {
        this.weChatPay = weChatPay;
    }
}
