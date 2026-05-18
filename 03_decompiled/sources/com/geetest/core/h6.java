package com.geetest.core;

import com.huawei.hms.hihealth.data.DeviceInfo;
import com.igexin.assist.sdk.AssistPushConsts;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public enum h6 {
    CM("CM"),
    CT(AssistPushConsts.MSG_KEY_CONTENT),
    CU("CU"),
    UNKNOWN(DeviceInfo.STR_TYPE_UNKNOWN);

    private final String type;

    h6(String str) {
        this.type = str;
    }

    public static h6 fromString(String str) {
        str.hashCode();
        switch (str) {
            case "CM":
                return CM;
            case "CT":
                return CT;
            case "CU":
                return CU;
            default:
                return UNKNOWN;
        }
    }

    public String getType() {
        return this.type;
    }
}
