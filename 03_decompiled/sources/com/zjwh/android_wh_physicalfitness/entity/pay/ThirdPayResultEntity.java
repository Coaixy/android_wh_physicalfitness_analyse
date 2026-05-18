package com.zjwh.android_wh_physicalfitness.entity.pay;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ThirdPayResultEntity {
    public static final int CANCEL = -10001;
    public static final int FAILED = -10000;
    public static final int SUCCESS = 10000;
    private int code;
    private String message;
    private String orderNo;

    public ThirdPayResultEntity(int code, String orderNo) {
        this.code = code;
        this.orderNo = orderNo;
    }

    public static ThirdPayResultEntity builder(int code, String orderNo) {
        ThirdPayResultEntity thirdPayResultEntity = new ThirdPayResultEntity(code, orderNo);
        if (code == -10000) {
            thirdPayResultEntity.setMessage("支付失败");
        } else if (code != 10000) {
            thirdPayResultEntity.setMessage("取消支付");
        } else {
            thirdPayResultEntity.setMessage("支付成功");
        }
        return thirdPayResultEntity;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public String getOrderNo() {
        return this.orderNo;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }
}
