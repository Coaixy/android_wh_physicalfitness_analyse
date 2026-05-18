package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum RequestPaymentEnum {
    BUCKET_OWNER("BucketOwner"),
    REQUESTER("Requester");

    private String code;

    RequestPaymentEnum(String str) {
        this.code = str;
    }

    public static RequestPaymentEnum getValueFromCode(String str) {
        for (RequestPaymentEnum requestPaymentEnum : values()) {
            if (requestPaymentEnum.code.equals(str)) {
                return requestPaymentEnum;
            }
        }
        return null;
    }

    public String getCode() {
        return this.code;
    }
}
