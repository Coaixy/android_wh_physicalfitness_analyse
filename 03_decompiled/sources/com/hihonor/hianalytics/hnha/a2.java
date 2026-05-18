package com.hihonor.hianalytics.hnha;

import android.content.Context;
import android.text.TextUtils;
import com.hihonor.hianalytics.util.SystemUtils;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a2 {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f5064a = new Object();

    public static n0 a(h2 h2Var, String str) {
        if (h2Var == null || TextUtils.isEmpty(str)) {
            return null;
        }
        String a2 = h2Var.a();
        String c = h2Var.c();
        Long b = h2Var.b();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_constants", c);
        } catch (JSONException unused) {
            j2.g("HiAnalyticsV1Server", "onEventSupportV1 JSONException");
        }
        return new n0(str, 0, a2, 41, b.longValue(), com.hihonor.hianalytics.util.r.e(), jSONObject.toString(), null, 0, null, null);
    }

    public static void b(g2 g2Var, String str) {
        Context context = SystemUtils.getContext();
        if (g2Var != null && g2Var.d() && context != null) {
            a(context, g2Var.a(), 0L, null, "$AppOnResume", "OnResume", g2Var.c(), str);
            return;
        }
        j2.g("HiAnalyticsV1Server", "dealBisdkResumeTask illegalPageEvent=" + g2Var + ",tag=" + str);
    }

    private static void a(Context context, String str, long j, LinkedHashMap<String, String> linkedHashMap, String str2, String str3, long j2, String str4) {
        JSONObject a2 = z1.a(str, j, linkedHashMap, str3);
        LinkedList linkedList = new LinkedList();
        linkedList.add(new n0(str4, 0, str2, 41, j2, com.hihonor.hianalytics.util.r.e(), a2.toString(), null, 0, null, null));
        p2.c().b(linkedList);
    }

    public static void b(String str) {
        p2.c().a(str, 0, 2);
    }

    public static void a(g2 g2Var, String str) {
        Context context = SystemUtils.getContext();
        if (g2Var != null && g2Var.d() && context != null) {
            a(context, g2Var.a(), g2Var.b(), null, "$AppOnPause", "OnPause", g2Var.c(), str);
            return;
        }
        j2.g("HiAnalyticsV1Server", "dealBisdkPauseTask illegalPageEvent=" + g2Var + ",tag=" + str);
    }

    public static void a(String str) {
        Context context = SystemUtils.getContext();
        if (context == null) {
            j2.g("HiAnalyticsV1Server", "handleV1Cache context null");
            return;
        }
        synchronized (f5064a) {
            try {
                if (f2.a(context)) {
                    j2.c("HiAnalyticsV1Server", "handleV1Cache cached data by BISDK has already handled.");
                } else {
                    f2.b(context);
                    t3.f(new c2(context, str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
