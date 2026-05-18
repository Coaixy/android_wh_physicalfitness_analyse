package com.byazt.iv;

import android.text.TextUtils;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 111, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f {
    public static String st(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        String str = com.alipay.sdk.packet.e.d;
        if (TextUtils.isEmpty(map.get(com.alipay.sdk.packet.e.d))) {
            str = "Content-Type";
        }
        return map.get(str);
    }
}
