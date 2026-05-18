package com.hihonor.hianalytics.abtesting;

import android.content.Context;
import android.text.TextUtils;
import com.hihonor.hianalytics.hnha.b;
import com.hihonor.hianalytics.hnha.d;
import com.hihonor.hianalytics.hnha.e;
import com.hihonor.hianalytics.hnha.j2;
import com.hihonor.hianalytics.hnha.p2;
import com.hihonor.hianalytics.process.HiAnalyticsConfig;
import com.hihonor.hianalytics.process.HiAnalyticsInstance;
import com.hihonor.hianalytics.util.SystemUtils;
import com.hihonor.hianalytics.util.p;
import com.huawei.openalliance.ad.constant.ba;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class a {
    private static final a f = new a();

    /* renamed from: a, reason: collision with root package name */
    public Context f5057a;
    private final Object b = new Object();
    private HiAnalyticsInstance c = null;
    private ExecutorService d = Executors.newSingleThreadExecutor();
    private long e = 86400000;

    public static a b() {
        return f;
    }

    private void d() {
        if (!a()) {
            this.d.execute(new d(this.f5057a));
            return;
        }
        try {
            this.d.execute(new e(this.f5057a));
        } catch (Exception unused) {
            j2.g("ABTestManager", "startSyncTask : This exception was not catch,Exception has happened in thread!");
        }
    }

    private void e() {
        if (b.b().f()) {
            j2.c("ABTestManager", "Already requesting network, quit.");
            return;
        }
        b.b().b(true);
        if (!a()) {
            b.b().b(false);
        } else {
            j2.c("ABTestManager", "syncDataTask(): requesting network...");
            this.d.execute(new e(this.f5057a));
        }
    }

    public String a(String str) {
        if (!b.b().c()) {
            j2.g("ABTestManager", "ABTest sdk is not initialized");
            return "";
        }
        String b = b.b().b(str);
        e();
        return b;
    }

    public void c() {
        if (!b.b().c()) {
            j2.g("ABTestManager", "onReport : ABTest sdk is not initialized");
            return;
        }
        HiAnalyticsInstance hiAnalyticsInstance = this.c;
        if (hiAnalyticsInstance == null) {
            j2.g("ABTestManager", "instance is null");
        } else {
            hiAnalyticsInstance.onReport(0);
        }
    }

    public void f() {
        if (b.b().c()) {
            this.d.execute(new e(this.f5057a));
        } else {
            j2.g("ABTestManager", "syncExpParameters: ABTest sdk is not initialized");
        }
    }

    private void b(ABTestConfig aBTestConfig) {
        com.hihonor.hianalytics.process.d dVar = new com.hihonor.hianalytics.process.d("ABTesting");
        dVar.c(new HiAnalyticsConfig(aBTestConfig.b()));
        j2.c("ABTestManager", "initHiAnalyticsInstance context=" + this.f5057a);
        com.hihonor.hianalytics.process.d a2 = com.hihonor.hianalytics.process.a.c().a("ABTesting", dVar);
        if (a2 != null) {
            dVar = a2;
        }
        this.c = dVar;
        this.e = aBTestConfig.a().a() * 60000;
        p2.a().a("ABTesting");
    }

    public void a(int i) {
        if (b.b().c()) {
            this.e = i * 60000;
        } else {
            j2.g("ABTestManager", "setSyncInterval : ABTest sdk is not initialized");
        }
    }

    public void a(Context context, ABTestConfig aBTestConfig) {
        if (context == null) {
            j2.b("ABTestManager", "context is null,initialization failed!");
            return;
        }
        if (context.getApplicationContext() == null) {
            j2.b("ABTestManager", "context.getApplicationContext() is null,initialization failed!");
            return;
        }
        SystemUtils.a(context);
        if (a(aBTestConfig)) {
            synchronized (this.b) {
                try {
                    if (this.f5057a != null) {
                        j2.c("ABTestManager", "SDK has been initialized");
                        return;
                    }
                    this.f5057a = context.getApplicationContext();
                    b(aBTestConfig);
                    b.b().a(aBTestConfig.a());
                    d();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void a(String str, String str2, LinkedHashMap<String, String> linkedHashMap) {
        if (!b.b().c()) {
            j2.g("ABTestManager", "ABTest sdk is not initialized");
            return;
        }
        if (this.c == null) {
            j2.g("ABTestManager", "onEvent : instance is null");
            return;
        }
        if (linkedHashMap == null) {
            j2.c("ABTestManager", "onEvent: mapValue is empty!");
            linkedHashMap = new LinkedHashMap<>();
        }
        String a2 = b.b().a(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("groupId", a2);
        } catch (JSONException unused) {
            j2.g("ABTestManager", "json exception from getGroupId");
        }
        linkedHashMap.put("experiment", jSONObject.toString());
        String e = b.b().e();
        if (!e.equals(linkedHashMap.get(ba.r))) {
            linkedHashMap.put(ba.r, e);
        }
        this.c.onEvent(str2, linkedHashMap);
    }

    private boolean a() {
        long a2 = p.a("abtest", "expdata_refresh_time", -1L) + this.e;
        boolean z = a2 == 0 || a2 < System.currentTimeMillis();
        j2.c("ABTestManager", z ? "Achieving Request Cycle" : "Not reaching the request cycle");
        return z;
    }

    private boolean a(ABTestConfig aBTestConfig) {
        String str;
        if (aBTestConfig == null) {
            str = "ABTestConfig is null,initialization failed";
        } else if (TextUtils.isEmpty(aBTestConfig.a().c())) {
            str = "URL error ,initialization failed";
        } else if (TextUtils.isEmpty(aBTestConfig.a().d())) {
            str = "userId error,initialization failed";
        } else if (TextUtils.isEmpty(aBTestConfig.a().b())) {
            str = "secretKey error,initialization failed";
        } else {
            if (aBTestConfig.b() != null) {
                return true;
            }
            str = "HiAnalytics config is null,initialization failed";
        }
        j2.b("ABTestManager", str);
        return false;
    }
}
