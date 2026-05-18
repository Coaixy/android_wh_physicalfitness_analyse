package com.obs.services.model;

import com.obs.services.internal.Constants;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public enum BucketTypeEnum {
    OBJECT(Constants.OBJECT),
    PFS(Constants.POSIX);

    private String code;

    BucketTypeEnum(String str) {
        this.code = str;
    }

    public String getCode() {
        return this.code;
    }
}
