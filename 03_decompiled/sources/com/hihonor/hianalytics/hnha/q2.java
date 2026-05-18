package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import com.hihonor.hianalytics.hnha.a1;
import com.hihonor.hianalytics.support.HaStoreUtils;
import com.hihonor.hianalytics.util.SystemUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class q2 {

    /* renamed from: a, reason: collision with root package name */
    private a1 f5117a = new a1();
    private Map<String, a1.b> b = new HashMap();
    private Map<String, a1.c> c = new HashMap();
    private boolean d = false;

    private void a() {
        if (this.d) {
            return;
        }
        j2.a("HaConfigManager", "cloud config no init");
        k();
    }

    private Map<String, a1.b> b() {
        a();
        return this.b;
    }

    private Map<String, a1.c> j() {
        a();
        return this.c;
    }

    public int c(String str) {
        a1.c cVar = j().get(str);
        if (cVar != null && cVar.a() <= 1800 && cVar.a() >= 0) {
            return cVar.a() * 1000;
        }
        j2.a("HaConfigManager", "getActiveReportLimitPeriod config is null");
        return -1;
    }

    public int d() {
        return e().b();
    }

    public int e(String str) {
        a1.c cVar = j().get(str);
        if (cVar == null || cVar.c() < 30 || cVar.c() > 1000) {
            return -1;
        }
        return cVar.c();
    }

    public int f() {
        int c;
        a1.a c2 = c();
        if (c2 != null && (c = c2.c()) >= 5) {
            return c;
        }
        return -1;
    }

    public int g() {
        a1.a c = c();
        if (c == null) {
            return -1;
        }
        return c.f();
    }

    public int h() {
        a1.a c = c();
        if (c == null) {
            return -1;
        }
        int e = c.e();
        if (e == 0) {
            return 0;
        }
        if (e < 60) {
            return -1;
        }
        int d = c.d();
        return (d <= 0 || d > e) ? e : e + d;
    }

    public int i() {
        int g;
        a1.a c = c();
        if (c != null && (g = c.g()) >= 0 && g <= 200) {
            return g;
        }
        return -1;
    }

    public synchronized void k() {
        if (this.d) {
            return;
        }
        n();
        this.d = true;
    }

    public Boolean l() {
        a1.a c = c();
        if (c == null) {
            return null;
        }
        return c.a();
    }

    public Boolean m() {
        a1.a c = c();
        if (c == null) {
            return null;
        }
        return c.b();
    }

    public synchronized void n() {
        j2.a("HaConfigManager", "refreshConfigInfo");
        String multiProcessString = HaStoreUtils.getMultiProcessString("analyticsCloudConfigInfo", "");
        if (!a(multiProcessString)) {
            j2.a("HaConfigManager", "refreshConfigInfo no data change, json:" + multiProcessString);
            return;
        }
        this.f5117a = g(multiProcessString);
        this.b = new HashMap();
        this.c = new HashMap();
        List<a1.b> c = this.f5117a.c();
        if (c != null && !c.isEmpty()) {
            for (a1.b bVar : c) {
                List<String> a2 = bVar.a();
                if (a2 != null && !a2.isEmpty()) {
                    Iterator<String> it = a2.iterator();
                    while (it.hasNext()) {
                        this.b.put(it.next(), bVar);
                    }
                }
            }
        }
        List<a1.c> d = this.f5117a.d();
        if (d != null && !d.isEmpty()) {
            for (a1.c cVar : d) {
                this.c.put(cVar.e(), cVar);
            }
        }
    }

    private a1.a c() {
        a();
        return this.f5117a.a();
    }

    private a1 e() {
        a();
        return this.f5117a;
    }

    private a1 g(String str) {
        a1 a1Var;
        if (TextUtils.isEmpty(str)) {
            j2.a("HaConfigManager", "parse2Object data is null");
            return new a1();
        }
        try {
            j2.a("HaConfigManager", "parse2Object data:" + str);
            a1Var = a1.a(str);
        } catch (Exception e) {
            j2.b("HaConfigManager", "parse2Object e:" + SystemUtils.getDesensitizedException(e));
            a1Var = null;
        }
        return a1Var != null ? a1Var : new a1();
    }

    public synchronized boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            int optInt = new JSONObject(str).optInt("configVersion");
            j2.a("HaConfigManager", "checkHasNewVersionData,currentVersion:" + this.f5117a.b() + ", newVersion:" + optInt);
            return optInt > this.f5117a.b();
        } catch (Exception e) {
            j2.b("HaConfigManager", "checkHasNewVersionData e:" + SystemUtils.getDesensitizedException(e));
            return false;
        }
    }

    public boolean b(String str) {
        StringBuilder sb;
        String str2;
        Map<String, a1.b> b = b();
        if (b == null || b.isEmpty()) {
            sb = new StringBuilder();
            sb.append("checkIsBlackEvent event=");
            sb.append(str);
            str2 = " empty blackEvent";
        } else {
            a1.b bVar = b.get(str);
            if (bVar == null || bVar.c() == -1 || bVar.b() == -1) {
                sb = new StringBuilder();
                sb.append("checkIsBlackEvent event=");
                sb.append(str);
                str2 = " config is null";
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis < bVar.b() && currentTimeMillis > bVar.c()) {
                    j2.a("HaConfigManager", "checkIsBlackEvent event=" + str + ",ct=" + currentTimeMillis + ",st=" + bVar.c() + ",et=" + bVar.b());
                    return true;
                }
                sb = new StringBuilder();
                sb.append("checkIsBlackEvent event=");
                sb.append(str);
                str2 = " not in effect period";
            }
        }
        sb.append(str2);
        j2.a("HaConfigManager", sb.toString());
        return false;
    }

    public long d(String str) {
        a1.c cVar = j().get(str);
        if (cVar == null || cVar.b() > 1800 || cVar.b() < 0) {
            return -1L;
        }
        return cVar.b() * 1000;
    }

    public int f(String str) {
        a1.c cVar = j().get(str);
        if (cVar == null || cVar.d() < 10 || cVar.d() > 500) {
            return -1;
        }
        return cVar.d();
    }
}
