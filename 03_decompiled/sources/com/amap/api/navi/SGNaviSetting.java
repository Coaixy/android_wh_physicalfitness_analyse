package com.amap.api.navi;

import com.amap.api.col.p0003nsl.ot;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class SGNaviSetting {
    public static String ADIU_HOST = "adiu.amap.com";
    public static String ADIU_HOST_V6 = "dualstack-adiu.amap.com";
    public static String REST_HOST = "restsdk.amap.com";
    public static String REST_HOST_V6 = "dualstack-restsdk.amap.com";

    public static void setExtraRequestHeaders(HashMap<String, String> hashMap) {
        ot.d = hashMap;
    }

    public static void setExtraRequestParams(HashMap<String, String> hashMap) {
        ot.e = hashMap;
    }

    public static void setHost(HashMap<String, String> hashMap) {
        if (hashMap == null) {
            ot.f3062a = 0;
        } else {
            ot.f3062a = 2;
            ot.c = hashMap;
        }
    }
}
