package com.cmic.data.sdk.log;

import com.gtups.sdk.core.ErrorCode;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.openalliance.ad.views.PPSLabelView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private String f3989a = null;
    private String b = null;
    private String c = null;
    private String d = null;
    private String e = null;
    private String f = "";
    private String g = null;
    private String h = null;
    private String i = null;
    private String j = null;
    private JSONArray k = null;
    private String l = null;
    private String m = null;
    private String n = null;
    private String o = null;
    private String p = null;
    private String q = null;
    private String r = null;
    private String s = "";
    private String t = PPSLabelView.Code;

    public void a(String str) {
        this.p = str;
    }

    public void b(String str) {
        this.c = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.f3989a = str;
    }

    public void e(String str) {
        this.l = str;
    }

    public void f(String str) {
        this.g = str;
    }

    public void g(String str) {
        this.q = str;
    }

    public void h(String str) {
        this.r = str;
    }

    public void i(String str) {
        this.t = str;
    }

    public void j(String str) {
        this.s = str;
    }

    public void k(String str) {
        this.f = str;
    }

    public void l(String str) {
        this.m = str;
    }

    public void m(String str) {
        this.n = str;
    }

    public void n(String str) {
        this.h = str;
    }

    public void o(String str) {
        this.j = str;
    }

    public void p(String str) {
        this.i = str;
    }

    public void q(String str) {
        this.o = str;
    }

    public void r(String str) {
        this.e = str;
    }

    public void s(String str) {
        this.b = str;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("traceId", this.b);
            jSONObject.put("appid", this.f3989a);
            jSONObject.put("appName", this.c);
            jSONObject.put(AttributionReporter.APP_VERSION, this.d);
            jSONObject.put("sdkVersion", this.e);
            jSONObject.put("parentSDKVersion", this.f);
            jSONObject.put("clientType", this.g);
            jSONObject.put("requestTime", this.h);
            jSONObject.put("responseTime", this.i);
            jSONObject.put("requestType", this.j);
            JSONArray jSONArray = this.k;
            if (jSONArray != null && jSONArray.length() > 0) {
                jSONObject.put("exceptionStackTrace", this.k);
            }
            jSONObject.put("operatorType", this.s);
            jSONObject.put("networkType", this.t);
            jSONObject.put("brand", this.l);
            jSONObject.put("reqDevice", this.m);
            jSONObject.put("reqSystem", this.n);
            jSONObject.put(ErrorCode.RESULT_CODE, this.o);
            jSONObject.put("AID", this.p);
            jSONObject.put("eventName", this.q);
            jSONObject.put("label", this.r);
        } catch (JSONException e) {
            e.printStackTrace();
            k.f3994a.add(e);
        }
        return jSONObject;
    }

    public void a(JSONArray jSONArray) {
        this.k = jSONArray;
    }
}
