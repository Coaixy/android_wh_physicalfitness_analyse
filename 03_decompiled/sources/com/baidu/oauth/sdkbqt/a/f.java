package com.baidu.oauth.sdkbqt.a;

import android.text.TextUtils;
import com.igexin.sdk.PushConsts;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public static final String f3658a = "bdoauth_init";
    public static final String b = "bdoauth_open";
    public static final String c = "bdoauth_suc";
    public static final String d = "bdoauth_err";
    private static final HashMap<String, String> e;

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        e = hashMap;
        hashMap.put(PushConsts.KEY_SERVICE_PIT, "111");
        hashMap.put("type", "1023");
        hashMap.put(com.alipay.sdk.packet.e.n, "android");
    }

    private f() {
    }

    public static void a(String str) {
        a(str, null);
    }

    public static void a(String str, HashMap<String, String> hashMap) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            com.baidu.oauth.sdkbqt.a.a.g gVar = new com.baidu.oauth.sdkbqt.a.a.g();
            gVar.a(e);
            gVar.a("name", str);
            if (hashMap != null) {
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        gVar.a(entry.getKey(), entry.getValue());
                    }
                }
            }
            new com.baidu.oauth.sdkbqt.a.a.a().a(c.c(), gVar, new g(true));
        } catch (Throwable th) {
            d.a(th);
        }
    }
}
