package com.cmic.promopush.bean;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f4014a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;

    public c(JSONObject jSONObject) {
        this.o = jSONObject.toString();
        this.f4014a = jSONObject.optString("actId");
        this.b = jSONObject.optString("goUrl", "");
        this.c = jSONObject.optString("adUrl", "");
        this.d = jSONObject.optString("contactId", "");
        this.e = jSONObject.optString("adPosType", "");
        this.f = jSONObject.optString("creativeType", "");
        this.g = jSONObject.optString("notifyText", "");
        this.h = jSONObject.optString(RemoteMessageConst.Notification.NOTIFY_TITLE, "");
        this.j = jSONObject.optString("hotAreaType", "");
        this.k = jSONObject.optString("hotAreaWidth", "");
        this.l = jSONObject.optString("hotAreaHeight", "");
        this.m = jSONObject.optString("hotAreaX", "");
        this.n = jSONObject.optString("hotAreaY", "");
    }

    public String a() {
        return this.f4014a;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.f;
    }

    public String e() {
        return this.i;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.l;
    }

    public String h() {
        return this.j;
    }

    public String i() {
        return this.k;
    }

    public String j() {
        return this.m;
    }

    public String k() {
        return this.n;
    }

    public boolean l() {
        return (m() && TextUtils.isEmpty(b())) || (n() && !this.c.contains(".mp4"));
    }

    public boolean m() {
        return this.e.equals("4") && this.f.equals("1");
    }

    public boolean n() {
        return this.e.equals("4") && this.f.equals("2");
    }
}
