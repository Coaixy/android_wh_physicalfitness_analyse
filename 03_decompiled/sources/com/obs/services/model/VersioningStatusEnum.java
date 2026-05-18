package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum VersioningStatusEnum {
    SUSPENDED(BucketVersioningConfiguration.SUSPENDED),
    ENABLED("Enabled");

    private String code;

    VersioningStatusEnum(String str) {
        this.code = str;
    }

    public static VersioningStatusEnum getValueFromCode(String str) {
        for (VersioningStatusEnum versioningStatusEnum : values()) {
            if (versioningStatusEnum.code.equals(str)) {
                return versioningStatusEnum;
            }
        }
        return null;
    }

    public String getCode() {
        return this.code;
    }
}
