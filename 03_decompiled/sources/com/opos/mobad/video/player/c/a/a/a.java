package com.opos.mobad.video.player.c.a.a;

import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.video.player.c.a.b f9674a;
    private volatile JSONObject b;
    private volatile String c;
    private volatile String d;
    private volatile long e = -1;

    public a(com.opos.mobad.video.player.c.a.b bVar) {
        this.f9674a = bVar;
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.video.player.c.a.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.a();
                a.this.d();
                a.this.c();
                a.this.b();
            }
        });
    }

    public JSONObject a() {
        com.opos.mobad.video.player.c.a.b bVar;
        if (this.b != null) {
            return this.b;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            bVar = this.f9674a;
        } catch (Throwable th) {
            th = th;
        }
        if (bVar != null) {
            String a2 = bVar.a();
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject2 = new JSONObject(a2);
                try {
                } catch (Throwable th2) {
                    th = th2;
                    jSONObject = jSONObject2;
                    com.opos.cmn.an.f.a.d("TTLightJSData", "getTTDataJson error", th);
                    jSONObject2 = jSONObject;
                    this.b = jSONObject2;
                    com.opos.cmn.an.f.a.b("TTLightJSData", "getTTDataJson=" + jSONObject2);
                    return jSONObject2;
                }
                if (jSONObject2.optJSONObject("extension") == null) {
                    jSONObject = new JSONObject();
                    jSONObject.put("extension", jSONObject2);
                    jSONObject2 = jSONObject;
                }
                this.b = jSONObject2;
                com.opos.cmn.an.f.a.b("TTLightJSData", "getTTDataJson=" + jSONObject2);
                return jSONObject2;
            }
        }
        return jSONObject;
    }

    public String b() {
        if (this.c != null) {
            return this.c;
        }
        try {
            this.c = "";
            JSONObject a2 = a();
            if (a2 != null) {
                a2 = a2.optJSONObject("extension");
            }
            if (a2 != null) {
                a2 = a2.optJSONObject("easy_playable");
            }
            if (a2 != null) {
                a2 = a2.optJSONObject("components");
            }
            if (a2 != null) {
                a2 = a2.optJSONObject(a2.has("vertical") ? "vertical" : "horizontal");
            }
            if (a2 != null) {
                this.c = a2.optString("entry");
            }
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("TTLightJSData", "getWebUrl error", th);
        }
        com.opos.cmn.an.f.a.b("TTLightJSData", "getWebUrl=" + this.c);
        return this.c;
    }

    public String c() {
        try {
            if (this.d != null) {
                return this.d;
            }
            com.opos.mobad.video.player.c.a.b bVar = this.f9674a;
            this.d = bVar != null ? bVar.b() : "";
            com.opos.cmn.an.f.a.b("TTLightJSData", "getStatisticUrl=" + this.d);
            return this.d;
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("TTLightJSData", "getStatisticUrl error", th);
            return "";
        }
    }

    public long d() {
        if (this.e != -1) {
            return this.e;
        }
        try {
            JSONObject a2 = a();
            if (a2 != null) {
                a2 = a2.optJSONObject("extension");
            }
            if (a2 != null) {
                a2 = a2.optJSONObject("easy_playable");
            }
            if (a2 != null) {
                a2 = a2.optJSONObject("components");
            }
            if (a2 != null) {
                a2 = a2.optJSONObject(a2.has("vertical") ? "vertical" : "horizontal");
            }
            if (a2 != null) {
                a2 = a2.optJSONObject(com.igexin.push.core.b.X);
            }
            if (a2 != null) {
                JSONArray optJSONArray = a2.optJSONArray("videoControls");
                a2 = (optJSONArray == null || optJSONArray.length() <= 0) ? null : optJSONArray.getJSONObject(0);
            }
            if (a2 != null) {
                a2 = a2.optJSONObject(CrashHianalyticsData.TIME);
            }
            r2 = a2 != null ? a2.optLong("activeTime") : 3000L;
            this.e = r2;
            com.opos.cmn.an.f.a.b("TTLightJSData", "getActiveTime=" + r2);
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d("TTLightJSData", "getActiveTime error", th);
        }
        return r2;
    }
}
