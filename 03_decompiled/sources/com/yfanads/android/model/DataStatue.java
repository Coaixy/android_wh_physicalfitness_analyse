package com.yfanads.android.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public enum DataStatue {
    NORMAL(YFAdError.ERROR_EMPTY),
    HIT_FREQUENCY(YFAdError.ERROR_OVER_NUM),
    HIT_HOUR(YFAdError.ERROR_OVER_HOUR),
    HIT_DAY(YFAdError.ERROR_OVER_DAY);

    String errorCode;

    DataStatue(String str) {
        this.errorCode = str;
    }

    public String getValue() {
        return this.errorCode;
    }
}
