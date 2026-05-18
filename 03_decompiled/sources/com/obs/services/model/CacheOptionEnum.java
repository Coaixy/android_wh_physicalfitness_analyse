package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum CacheOptionEnum {
    PERFORMANCE("cache-with-performance");

    private String code;

    CacheOptionEnum(String str) {
        this.code = str;
    }

    public static CacheOptionEnum getValueFromCode(String str) {
        for (CacheOptionEnum cacheOptionEnum : values()) {
            if (cacheOptionEnum.code.equals(str)) {
                return cacheOptionEnum;
            }
        }
        return null;
    }

    public String getCode() {
        return this.code;
    }
}
