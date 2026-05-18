package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.data.a;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.i;
import com.alipay.sdk.util.k;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AuthTask {

    /* renamed from: a, reason: collision with root package name */
    static final Object f2346a = e.class;
    private Activity b;
    private com.alipay.sdk.widget.a c;

    public AuthTask(Activity activity) {
        this.b = activity;
        com.alipay.sdk.sys.b.a().a(this.b);
        this.c = new com.alipay.sdk.widget.a(activity, com.alipay.sdk.widget.a.c);
    }

    private void b() {
        com.alipay.sdk.widget.a aVar = this.c;
        if (aVar != null) {
            aVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        com.alipay.sdk.widget.a aVar = this.c;
        if (aVar != null) {
            aVar.c();
        }
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new com.alipay.sdk.sys.a(this.b, str, "auth"), str, z);
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        com.alipay.sdk.sys.a aVar;
        aVar = new com.alipay.sdk.sys.a(this.b, str, "authV2");
        return i.a(aVar, innerAuth(aVar, str, z));
    }

    public synchronized String innerAuth(com.alipay.sdk.sys.a aVar, String str, boolean z) {
        String c;
        Activity activity;
        String str2;
        if (z) {
            try {
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
        com.alipay.sdk.sys.b.a().a(this.b);
        c = b.c();
        a.a("");
        try {
            try {
                c = a(this.b, str, aVar);
                com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.P, "" + SystemClock.elapsedRealtime());
                com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.Q, i.a(c, i.f2404a) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i.a(c, i.b));
                if (!com.alipay.sdk.data.a.p().n()) {
                    com.alipay.sdk.data.a.p().a(aVar, this.b);
                }
                c();
                activity = this.b;
                str2 = aVar.q;
            } finally {
            }
        } catch (Exception e) {
            com.alipay.sdk.util.c.a(e);
            com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.P, "" + SystemClock.elapsedRealtime());
            com.alipay.sdk.app.statistic.a.b(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.Q, i.a(c, i.f2404a) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + i.a(c, i.b));
            if (!com.alipay.sdk.data.a.p().n()) {
                com.alipay.sdk.data.a.p().a(aVar, this.b);
            }
            c();
            activity = this.b;
            str2 = aVar.q;
        }
        com.alipay.sdk.app.statistic.a.b(activity, aVar, str, str2);
        return c;
    }

    private e.c a() {
        return new e.c() { // from class: com.alipay.sdk.app.AuthTask.1
            @Override // com.alipay.sdk.util.e.c
            public void a() {
            }

            @Override // com.alipay.sdk.util.e.c
            public void b() {
                AuthTask.this.c();
            }
        };
    }

    private String a(Activity activity, String str, com.alipay.sdk.sys.a aVar) {
        String a2 = aVar.a(str);
        List<a.C0074a> o = com.alipay.sdk.data.a.p().o();
        if (!com.alipay.sdk.data.a.p().f2371a || o == null) {
            o = a.f2360a;
        }
        if (k.b(aVar, this.b, o)) {
            String a3 = new e(activity, aVar, a()).a(a2);
            if (!TextUtils.equals(a3, e.f2397a) && !TextUtils.equals(a3, e.b)) {
                return TextUtils.isEmpty(a3) ? b.c() : a3;
            }
            com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.ac);
            return b(activity, a2, aVar);
        }
        com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.ad);
        return b(activity, a2, aVar);
    }

    private String b(Activity activity, String str, com.alipay.sdk.sys.a aVar) {
        c cVar;
        b();
        try {
            try {
                List<com.alipay.sdk.protocol.b> a2 = com.alipay.sdk.protocol.b.a(new com.alipay.sdk.packet.impl.a().a(aVar, activity, str).c().optJSONObject(com.alipay.sdk.cons.c.c).optJSONObject(com.alipay.sdk.cons.c.d));
                c();
                for (int i = 0; i < a2.size(); i++) {
                    if (a2.get(i).b() == com.alipay.sdk.protocol.a.WapPay) {
                        String a3 = a(aVar, a2.get(i));
                        c();
                        return a3;
                    }
                }
            } catch (Throwable th) {
                c();
                throw th;
            }
        } catch (IOException e) {
            c b = c.b(c.NETWORK_ERROR.a());
            com.alipay.sdk.app.statistic.a.a(aVar, "net", e);
            c();
            cVar = b;
        } catch (Throwable th2) {
            com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.w, th2);
        }
        c();
        cVar = null;
        if (cVar == null) {
            cVar = c.b(c.FAILED.a());
        }
        return b.a(cVar.a(), cVar.b(), "");
    }

    private String a(com.alipay.sdk.sys.a aVar, com.alipay.sdk.protocol.b bVar) {
        String[] c = bVar.c();
        Bundle bundle = new Bundle();
        bundle.putString("url", c[0]);
        Intent intent = new Intent(this.b, (Class<?>) H5AuthActivity.class);
        intent.putExtras(bundle);
        a.C0076a.a(aVar, intent);
        this.b.startActivity(intent);
        Object obj = f2346a;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException unused) {
                return b.c();
            }
        }
        String a2 = b.a();
        return TextUtils.isEmpty(a2) ? b.c() : a2;
    }
}
