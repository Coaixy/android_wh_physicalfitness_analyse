package com.getui.gs.e;

import com.getui.gs.h.b;
import com.getui.gtc.base.http.GtHttpClient;
import com.getui.gtc.base.http.Interceptor;
import com.getui.gtc.base.http.LoggerInterceptor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static GtHttpClient f4583a = new GtHttpClient.Builder().addInterceptor(new LoggerInterceptor(b.a.f4600a.f4599a)).build();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final e f4584a = new e(com.getui.gs.a.d.c(), com.getui.gs.a.d.b());
        private static final f b = new f();
    }

    public static com.getui.gs.e.a a(String str) throws JSONException {
        com.getui.gs.e.a aVar = new com.getui.gs.e.a();
        JSONObject jSONObject = new JSONObject(str);
        aVar.f4582a = jSONObject.getString("errcode");
        aVar.b = jSONObject.getString("errmsg");
        aVar.c = jSONObject.getInt("errno");
        return aVar;
    }

    public static Interceptor a(boolean z) {
        return z ? a.f4584a : a.b;
    }

    public static JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("os", "android");
        jSONObject.put("gtcid", com.getui.gs.a.d.f());
        jSONObject.put("appid", com.getui.gs.a.d.d());
        return jSONObject;
    }
}
