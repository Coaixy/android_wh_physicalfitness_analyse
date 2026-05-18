package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Build;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.igexin.push.g.s;
import com.obs.services.internal.Constants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class my extends na {

    /* renamed from: a, reason: collision with root package name */
    public String f2996a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    protected byte[] j;

    public my(Context context) {
        super(context);
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final byte[] getEntityBytes() {
        byte[] bArr = this.j;
        if (bArr != null) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "remap");
            jSONObject.put("package_name", mf.c(this.k));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_type", "Android");
            jSONObject.put("sdk_version", "4.3.13");
            String a2 = mw.a();
            this.f2996a = a2;
            jSONObject.put(a.a0, a2);
            jSONObject.put("old_t1", mt.g(this.k));
            String b = mw.b();
            this.b = b;
            jSONObject.put(a.b0, b);
            jSONObject.put("old_t2", mt.h(this.k));
            String c = mw.c();
            this.c = c;
            jSONObject.put(a.c0, c);
            jSONObject.put("old_t3", mt.i(this.k));
            String d = mw.d();
            this.d = d;
            jSONObject.put("s1", d);
            jSONObject.put("old_s1", mt.j(this.k));
            String e = mw.e();
            this.e = e;
            jSONObject.put("s2", e);
            jSONObject.put("old_s2", mt.k(this.k));
            String f = mw.f();
            this.f = f;
            jSONObject.put(Constants.SERVICE, f);
            jSONObject.put("old_s3", mt.l(this.k));
            String g = mw.g();
            this.g = g;
            jSONObject.put("s4", g);
            jSONObject.put("old_s4", mt.m(this.k));
            jSONObject.put(Constant.MAP_KEY_UUID, mw.a(this.k));
            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, mj.g());
            jSONObject.put("hostname", mw.h());
            String t = mj.t(this.k);
            this.h = t;
            jSONObject.put(a.hnadsv, t);
            jSONObject.put("old_gaid", mt.n(this.k));
            String e2 = mj.e(this.k);
            this.i = e2;
            jSONObject.put(a.hnadsw, e2);
            jSONObject.put("old_oaid", mt.b(this.k));
            jSONObject.put("aaid", mt.c(this.k));
            jSONObject.put("resetToken", mt.f(this.k));
            jSONObject.put("uabc", mt.e(this.k));
            this.j = mw.a(ms.d(jSONObject.toString().getBytes(s.b)), ms.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
        } catch (Throwable unused) {
        }
        return this.j;
    }
}
