package com.fasterxml.jackson.databind.jsonFormatVisitors;

import com.bytedance.pangle.provider.ContentProviderManager;
import com.fasterxml.jackson.annotation.JsonValue;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public enum JsonValueFormat {
    COLOR("color"),
    DATE("date"),
    DATE_TIME("date-time"),
    EMAIL("email"),
    HOST_NAME("host-name"),
    IP_ADDRESS("ip-address"),
    IPV6("ipv6"),
    PHONE("phone"),
    REGEX("regex"),
    STYLE("style"),
    TIME(CrashHianalyticsData.TIME),
    URI(ContentProviderManager.PROVIDER_URI),
    UTC_MILLISEC("utc-millisec"),
    UUID(Constant.MAP_KEY_UUID);

    private final String _desc;

    JsonValueFormat(String str) {
        this._desc = str;
    }

    @Override // java.lang.Enum
    @JsonValue
    public String toString() {
        return this._desc;
    }
}
