package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum AvailableZoneEnum {
    MULTI_AZ("3az");

    private String code;

    AvailableZoneEnum(String str) {
        this.code = str;
    }

    public static AvailableZoneEnum getValueFromCode(String str) {
        for (AvailableZoneEnum availableZoneEnum : values()) {
            if (availableZoneEnum.code.equals(str)) {
                return availableZoneEnum;
            }
        }
        return null;
    }

    public String getCode() {
        return this.code;
    }
}
