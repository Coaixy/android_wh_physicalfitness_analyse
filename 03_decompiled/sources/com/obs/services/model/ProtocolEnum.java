package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum ProtocolEnum {
    HTTP("http"),
    HTTPS("https");

    private String code;

    ProtocolEnum(String str) {
        this.code = str;
    }

    public static ProtocolEnum getValueFromCode(String str) {
        for (ProtocolEnum protocolEnum : values()) {
            if (protocolEnum.code.equals(str)) {
                return protocolEnum;
            }
        }
        return null;
    }

    public String getCode() {
        return this.code;
    }
}
