package com.cmic.data.sdk.log;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TYRZDataAgent {

    /* renamed from: a, reason: collision with root package name */
    protected static boolean f3984a = false;
    protected static boolean b;
    protected static s c;
    private static Context d;

    public interface OnCallback {
        void onEventComplete(JSONObject jSONObject);
    }

    public static void init(Context context, String str, String str2, boolean z) {
        if (b.a(context, f3984a, str, str2)) {
            if (TextUtils.isEmpty(str) || l.a(str, 50)) {
                o.b("TYRZDataAgent", "Exception occurent in init ,appID cann't be empty or lenth more 50");
                throw new RuntimeException("Exception occurent in init ,appID cann't be empty or lenth more 50");
            }
            try {
                d = context.getApplicationContext();
                k.a(str);
                c = s.a(d);
                if (TextUtils.isEmpty(str2)) {
                    k.b((String) c.a("mm_tid", ""));
                } else {
                    c.b("mm_tid", str2);
                    k.b(str2);
                }
                if (TextUtils.isEmpty((String) c.a("mm_aid", ""))) {
                    c.b("mm_aid", l.a());
                }
                f3984a = true;
                b = z;
                if (z) {
                    v.a(t.a(context));
                    c.c().a(d);
                }
                o.a("TYRZDataAgent", "DataUSDK init success");
            } catch (Exception e) {
                f3984a = false;
                o.b("TYRZDataAgent", "DataUSDK init failed");
                o.b("TYRZDataAgentRun", e.toString());
            }
        }
    }

    public static void onEvent(String str, HashMap<String, String> hashMap, OnCallback onCallback) {
        try {
            o.a("TYRZDataAgent", "run in onEventBase [" + str + "]");
            if (b.a(d, f3984a, str, hashMap, onCallback)) {
                v.a(d.a(d, str, hashMap, onCallback));
            }
        } catch (Exception e) {
            o.b("TYRZDataAgent", "Exception occurred in TYRZDataAgent.onEvent(). ");
            o.a("TYRZDataAgentRun", e.toString());
            if (onCallback != null) {
                onCallback.onEventComplete(g.a("200025", e.getMessage()));
            }
        }
    }

    public static void setDebug(IRzLogger iRzLogger) {
        o.a(iRzLogger);
    }

    public static void setFailCacheSize(int i) {
        if (i < 5 || i > 30) {
            o.b("TYRZDataAgent", "大小必须5到30范围内");
        } else {
            c.c().a(i);
        }
    }
}
