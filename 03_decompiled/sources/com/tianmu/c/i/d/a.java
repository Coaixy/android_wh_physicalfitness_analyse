package com.tianmu.c.i.d;

import android.text.TextUtils;
import com.tianmu.c.j.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static a d;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, com.tianmu.c.i.a.c> f10655a = new HashMap();
    private Map<String, com.tianmu.c.i.a.b> b = new HashMap();
    private List<String> c = new ArrayList();

    private a() {
    }

    public static String d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "TianmuApk_" + str + com.huawei.hms.ads.dynamicloader.b.b;
        }
        return "TianmuApk_" + str2 + com.huawei.hms.ads.dynamicloader.b.b;
    }

    public com.tianmu.c.i.a.c a(String str, String str2) {
        return this.f10655a.get(d(str, str2));
    }

    public com.tianmu.c.i.a.b b(String str) {
        return this.b.get(str);
    }

    public void c(String str, String str2) {
        com.tianmu.c.i.a.b bVar = this.b.get(str);
        if (bVar != null) {
            bVar.b(str2);
        }
    }

    public static a b() {
        if (d == null) {
            synchronized (a.class) {
                try {
                    if (d == null) {
                        d = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public com.tianmu.c.i.a.c a(String str, String str2, String str3, String str4, String str5) {
        String d2 = d(str, str3);
        com.tianmu.c.i.a.a aVar = new com.tianmu.c.i.a.a(d2, str2, str3, str4, str5);
        this.f10655a.put(d2, aVar);
        return aVar;
    }

    public String a(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public void b(String str, String str2) {
        this.f10655a.remove(d(str, str2));
    }

    public List<String> a() {
        return this.c;
    }

    public void a(com.tianmu.c.j.c cVar, k kVar) {
        if (cVar == null || TextUtils.isEmpty(cVar.E()) || this.b.get(cVar.E()) != null) {
            return;
        }
        com.tianmu.c.i.a.b bVar = new com.tianmu.c.i.a.b();
        bVar.c(cVar.E());
        bVar.e(cVar.L());
        bVar.d(cVar.getAppName());
        bVar.a(cVar.getAppIconUrl());
        bVar.f(cVar.getDeepLinkUrl());
        bVar.a(cVar.u());
        bVar.a(kVar);
        bVar.e(cVar.B());
        bVar.b(cVar.A());
        bVar.c(cVar.H());
        bVar.d(cVar.v());
        this.b.put(cVar.E(), bVar);
    }
}
