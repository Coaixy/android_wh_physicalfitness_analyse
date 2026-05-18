package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mx {

    /* renamed from: a, reason: collision with root package name */
    private static mx f2993a = null;
    private static boolean b = false;
    private static boolean c = false;
    private Context d;

    private mx(Context context) {
        this.d = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            if (c) {
                c = false;
                return;
            }
            c = true;
            my myVar = new my(this.d);
            new ot();
            pb a2 = ot.a(myVar);
            if (a2 != null) {
                JSONObject jSONObject = new JSONObject(ms.a(mw.a(a2.f3083a, ms.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes())));
                if (jSONObject.optBoolean("suc")) {
                    mt.f(this.d, myVar.f2996a);
                    mt.g(this.d, myVar.b);
                    mt.h(this.d, myVar.c);
                    mt.i(this.d, myVar.d);
                    mt.j(this.d, myVar.e);
                    mt.k(this.d, myVar.f);
                    mt.l(this.d, myVar.g);
                    mt.b(this.d, myVar.i);
                    mt.m(this.d, myVar.h);
                    mt.a(this.d, SystemClock.elapsedRealtime());
                    String optString = jSONObject.optString("aaid", "");
                    String optString2 = jSONObject.optString("resetToken", "");
                    String optString3 = jSONObject.optString("uabc", "");
                    if (!TextUtils.isEmpty(optString)) {
                        mt.c(this.d, optString);
                    }
                    if (!TextUtils.isEmpty(optString2)) {
                        mt.e(this.d, optString2);
                    }
                    if (!TextUtils.isEmpty(optString3)) {
                        mt.d(this.d, optString3);
                    }
                }
            }
            c = false;
        } catch (Throwable unused) {
            c = false;
        }
    }

    public static mx a(Context context) {
        if (f2993a == null) {
            synchronized (mx.class) {
                try {
                    if (f2993a == null) {
                        f2993a = new mx(context);
                    }
                } finally {
                }
            }
        }
        return f2993a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        try {
            if (b) {
                b = false;
                return;
            }
            b = true;
            mv mvVar = new mv(this.d);
            new ot();
            pb a2 = ot.a(mvVar);
            if (a2 != null) {
                JSONObject jSONObject = new JSONObject(ms.a(mw.a(a2.f3083a, ms.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes())));
                if (jSONObject.optBoolean("suc")) {
                    mt.f(this.d, mvVar.f2992a);
                    mt.g(this.d, mvVar.b);
                    mt.h(this.d, mvVar.c);
                    mt.i(this.d, mvVar.d);
                    mt.j(this.d, mvVar.e);
                    mt.k(this.d, mvVar.f);
                    mt.l(this.d, mvVar.g);
                    mt.b(this.d, mvVar.i);
                    mt.m(this.d, mvVar.h);
                    mt.a(this.d, SystemClock.elapsedRealtime());
                    String optString = jSONObject.optString("aaid", "");
                    String optString2 = jSONObject.optString("resetToken", "");
                    String optString3 = jSONObject.optString("uabc", "");
                    if (!TextUtils.isEmpty(optString)) {
                        mt.c(this.d, optString);
                    }
                    if (!TextUtils.isEmpty(optString2)) {
                        mt.e(this.d, optString2);
                    }
                    if (!TextUtils.isEmpty(optString3)) {
                        mt.d(this.d, optString3);
                    }
                }
            }
            b = false;
        } catch (Throwable unused) {
            b = false;
        }
    }

    public final String a() {
        String str = "";
        try {
            if (mu.d) {
                str = mt.c(this.d);
                long d = mt.d(this.d);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (TextUtils.isEmpty(str)) {
                    qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.mx.1
                        @Override // com.amap.api.col.p0003nsl.qd
                        public final void runTask() {
                            mx.this.b();
                        }
                    });
                } else if (elapsedRealtime - d > mu.b) {
                    qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.mx.2
                        @Override // com.amap.api.col.p0003nsl.qd
                        public final void runTask() {
                            mx.this.c();
                        }
                    });
                }
            }
        } catch (Throwable unused) {
        }
        return str;
    }
}
