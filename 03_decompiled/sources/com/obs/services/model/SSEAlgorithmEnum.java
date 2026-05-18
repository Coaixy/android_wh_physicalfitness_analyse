package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum SSEAlgorithmEnum {
    KMS("kms"),
    AES256("AES256");

    private String code;

    SSEAlgorithmEnum(String str) {
        this.code = str;
    }

    public static SSEAlgorithmEnum getValueFromCode(String str) {
        for (SSEAlgorithmEnum sSEAlgorithmEnum : values()) {
            if (sSEAlgorithmEnum.code.equals(str)) {
                return sSEAlgorithmEnum;
            }
        }
        return null;
    }

    public String getCode() {
        return this.code;
    }
}
