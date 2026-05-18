package com.geetest.deepknow;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.hihonor.adsdk.base.g.j.e.a;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class b {
    private static long l;

    /* renamed from: a, reason: collision with root package name */
    private String f4407a;
    private volatile JSONObject b;
    private volatile JSONObject c;
    private volatile int d;
    private volatile long e;
    private volatile String f;
    private volatile long g;
    private Context h;
    private String i;
    private String j;
    private JSONObject k;

    public b(Context context, String str) {
        p.a(context);
        a(context, str);
        b(context, str);
    }

    private void a(Context context, String str) {
        if (m.a(context)) {
            throw new IllegalArgumentException("Context is an illegal parameter.");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("App_id is an illegal parameter.");
        }
    }

    private void b(Context context, String str) {
        this.h = context;
        this.f4407a = str;
        new c(context, this);
        this.b = new JSONObject();
        try {
            this.b.put("status", h.b);
            this.b.put("message", this.b);
            this.b.put("session_id", "");
        } catch (JSONException unused) {
        }
        this.d = Constants.MAX_VALID_TIME_FOR_REGISTRATION_REQUEST;
        this.i = UUID.randomUUID().toString();
        this.k = n.a(context);
        String a2 = l.a(context, i.f4415a, (String) null);
        if (TextUtils.isEmpty(a2) || "$unknown".equalsIgnoreCase(a2)) {
            e.a(context);
        }
    }

    public String c() {
        return this.j;
    }

    public String d() {
        return this.i;
    }

    public JSONObject e() {
        return this.b;
    }

    public String f() {
        return this.f;
    }

    public JSONObject g() {
        return this.c;
    }

    public String h() {
        return "1.3.0";
    }

    public void a(boolean z) {
        o.a(z ? 1 : 6, "Geetest_DeepKnow");
    }

    public void a(DPListener dPListener) {
        if (!TextUtils.isEmpty(this.f) && SystemClock.elapsedRealtime() - this.e < (this.d - 20) * 1000 && System.currentTimeMillis() - (this.g * 1000) < (this.d - 20) * 1000) {
            dPListener.onSessionStatus(true);
            dPListener.onSessionResult(this.c);
            if (System.currentTimeMillis() - l > 1000) {
                l = System.currentTimeMillis();
                g.a(this.h, this);
                return;
            }
            return;
        }
        dPListener.onSessionStatus(false);
        g.a(this.h, this, d.a(dPListener));
    }

    public void b(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public JSONObject b() {
        return this.k;
    }

    public void a(JSONObject jSONObject, DPListener dPListener) {
        if (dPListener == null) {
            try {
                throw new RuntimeException("The parameter 'callBack' is null.");
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (jSONObject == null) {
            dPListener.onSessionStatus(true);
            dPListener.onSessionResult(h.a(h.c, "The parameter 'json' is null."));
            return;
        }
        if (!TextUtils.isEmpty(this.f) && SystemClock.elapsedRealtime() - this.e < (this.d - 20) * 1000 && System.currentTimeMillis() - (this.g * 1000) < (this.d - 20) * 1000) {
            this.j = this.f;
        } else {
            this.j = "61d960668bdd04dba7abc3edd6b413c1";
        }
        try {
            String string = jSONObject.getString(a.InterfaceC0463a.hnadsd);
            dPListener.onSessionStatus(false);
            g.a(this.h, string, jSONObject, this, d.a(dPListener));
        } catch (Exception e2) {
            dPListener.onSessionStatus(true);
            dPListener.onSessionResult(h.a(h.c, e2.toString()));
        }
    }

    public void b(long j) {
        this.g = j;
    }

    public void a(String str) {
        this.f = str;
    }

    public void a(int i) {
        this.d = i;
    }

    public void a(JSONObject jSONObject) {
        this.b = jSONObject;
    }

    public String a() {
        return this.f4407a;
    }

    public void a(long j) {
        this.e = j;
    }
}
