package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.i;
import com.baidu.mobads.sdk.internal.cb;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.f;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class AlipayResultActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap<String, a> f2345a = new ConcurrentHashMap<>();

    public interface a {
        void a(int i, String str, String str2);
    }

    private void a(String str, Bundle bundle) {
        a remove = f2345a.remove(str);
        if (remove == null) {
            return;
        }
        try {
            remove.a(bundle.getInt("endCode"), bundle.getString(i.b), bundle.getString("result"));
        } finally {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            try {
                String stringExtra = intent.getStringExtra(f.aC);
                Bundle bundleExtra = intent.getBundleExtra("result");
                String stringExtra2 = intent.getStringExtra(a.InterfaceC0463a.hnadsd);
                com.alipay.sdk.sys.a a2 = a.C0076a.a(stringExtra);
                if (a2 == null) {
                    finish();
                    return;
                }
                com.alipay.sdk.app.statistic.a.b(a2, com.alipay.sdk.app.statistic.b.b, "BSPSession", stringExtra + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + SystemClock.elapsedRealtime());
                if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                    a(stringExtra, bundleExtra);
                    return;
                }
                if ((TextUtils.isEmpty(stringExtra) || bundleExtra == null) && intent.getData() != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                        JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                        stringExtra = jSONObject.getString(f.aC);
                        com.alipay.sdk.app.statistic.a.b(a2, com.alipay.sdk.app.statistic.b.b, "BSPUriSession", stringExtra);
                        Bundle bundle2 = new Bundle();
                        try {
                            Iterator<String> keys = jSONObject2.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                bundle2.putString(next, jSONObject2.getString(next));
                            }
                            bundleExtra = bundle2;
                        } catch (Throwable th) {
                            th = th;
                            bundleExtra = bundle2;
                            com.alipay.sdk.app.statistic.a.a(a2, com.alipay.sdk.app.statistic.b.b, "BSPResEx", th);
                            com.alipay.sdk.app.statistic.a.a(a2, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.an, th);
                            if (TextUtils.isEmpty(stringExtra)) {
                            }
                            com.alipay.sdk.app.statistic.a.b(this, a2, "", a2.q);
                            finish();
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (!TextUtils.isEmpty(stringExtra) || bundleExtra == null) {
                    com.alipay.sdk.app.statistic.a.b(this, a2, "", a2.q);
                    finish();
                    return;
                }
                try {
                    com.alipay.sdk.app.statistic.a.b(a2, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.P, "" + SystemClock.elapsedRealtime());
                    com.alipay.sdk.app.statistic.a.b(a2, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.Q, bundleExtra.getInt("endCode", -1) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + bundleExtra.getString(i.b, "-"));
                    OpenAuthTask.a(stringExtra, 9000, cb.k, bundleExtra);
                    com.alipay.sdk.app.statistic.a.b(this, a2, "", a2.q);
                    finish();
                } catch (Throwable th3) {
                    com.alipay.sdk.app.statistic.a.b(this, a2, "", a2.q);
                    finish();
                    throw th3;
                }
            } catch (Throwable th4) {
                com.alipay.sdk.app.statistic.a.a((com.alipay.sdk.sys.a) null, com.alipay.sdk.app.statistic.b.b, "BSPSerError", th4);
                com.alipay.sdk.app.statistic.a.a((com.alipay.sdk.sys.a) null, com.alipay.sdk.app.statistic.b.b, com.alipay.sdk.app.statistic.b.am, th4);
                finish();
            }
        } catch (Throwable unused) {
            finish();
        }
    }
}
