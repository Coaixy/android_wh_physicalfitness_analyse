package com.baidu.oauth.sdkbqt.a.a;

import android.os.Build;
import com.baidu.oauth.sdkbqt.auth.AuthInfo;
import com.baidu.oauth.sdkbqt.auth.BdOauthSdk;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3654a = "Utils";

    public static Map<String, String> a() {
        com.baidu.oauth.sdkbqt.a.d.b(f3654a, "buildCommonParams begin");
        HashMap hashMap = new HashMap();
        hashMap.put("client", "android");
        hashMap.put("v", String.valueOf(System.currentTimeMillis()));
        hashMap.put(com.alipay.sdk.packet.e.n, Build.MODEL);
        hashMap.put("sdk_version", "2.0.6.10");
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        if (authInfo != null) {
            hashMap.put("app_key", authInfo.getAppKey());
            hashMap.put("pkg", authInfo.getPackageName());
            hashMap.put("cuid", authInfo.getDeviceId());
            hashMap.put("app_version", com.baidu.oauth.sdkbqt.a.h.b(authInfo.getContext()));
        }
        return hashMap;
    }
}
