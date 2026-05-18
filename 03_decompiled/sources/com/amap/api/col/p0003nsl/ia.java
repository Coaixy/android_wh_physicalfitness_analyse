package com.amap.api.col.p0003nsl;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ia {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f2749a = true;
    public static volatile boolean b = true;
    public static volatile boolean c = true;
    public static volatile boolean d = true;

    public static synchronized void a(Context context, String str, JSONObject jSONObject) {
        synchronized (ia.class) {
            if (context == null) {
                return;
            }
            try {
                pj pjVar = new pj(context, "navi", "10.0.700", str);
                pjVar.a(jSONObject.toString());
                pk.a(pjVar, context);
            } catch (Throwable unused) {
            }
        }
    }
}
