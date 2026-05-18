package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.navi.AMapNavi;
import com.autonavi.amap.navicore.AMapNaviLogger;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class gn {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f2661a = false;
    private static String b = "";

    public static void a(Context context) {
        try {
            nc.a(hx.a()).a(context, fz.b(context, "full_link_log_able", true), fz.b(context, "full_link_log_mobile", false), fz.b(context, "full_link_log_debug_write", true), fz.b(context, "full_link_log_debug_upload", false));
            f2661a = fz.b(context, "full_link_log_forced_upload", false);
            nc.a(hx.a()).a(f2661a);
            AMapNaviLogger.nativeInit();
            b = mj.p(context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void b(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("content", str);
            nc.a(hx.a()).a(nb.b(b, jSONObject.toString()));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("content", str);
            nc.a(hx.a()).a(nb.a(b, jSONObject.toString()));
            if (AMapNavi.getFullLinkLogCallback() != null) {
                AMapNavi.getFullLinkLogCallback().onLogCallback(jSONObject.toString(), System.currentTimeMillis());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        try {
            f2661a = z5;
            nc.a(hx.a()).a(z, z2, z3, z4, (List<String>) null);
            nc.a(hx.a()).a(z5);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(String str, String str2) {
        try {
            String str3 = "[LM:" + str + "][LT:" + AMapNaviLogger.getTreadId() + "]" + str2;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("content", str3);
            nc.a(hx.a()).a(nb.a(b, jSONObject.toString()));
            if (AMapNavi.getFullLinkLogCallback() != null) {
                AMapNavi.getFullLinkLogCallback().onLogCallback(jSONObject.toString(), System.currentTimeMillis());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a() {
        try {
            nc.a(hx.a()).a();
            if (f2661a) {
                nc.a(hx.a()).a(true);
            } else {
                nc.a(hx.a()).b();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
