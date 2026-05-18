package com.tianmu.c.i.d;

import android.content.Intent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {
    private static d b;

    /* renamed from: a, reason: collision with root package name */
    private Map<String, com.tianmu.c.i.f.a> f10658a;

    private d() {
    }

    public static d c() {
        if (b == null) {
            synchronized (c.class) {
                try {
                    if (b == null) {
                        b = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public com.tianmu.c.i.f.a a(String str) {
        Map<String, com.tianmu.c.i.f.a> map = this.f10658a;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public void b() {
        Map<String, com.tianmu.c.i.f.a> map = this.f10658a;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                this.f10658a.get(it.next()).b();
            }
            this.f10658a.clear();
        }
    }

    public void d(String str) {
        com.tianmu.c.i.f.a aVar;
        Map<String, com.tianmu.c.i.f.a> map = this.f10658a;
        if (map == null || !map.containsKey(str) || (aVar = this.f10658a.get(str)) == null) {
            return;
        }
        aVar.e();
        aVar.c();
    }

    public void e(String str) {
        com.tianmu.c.i.f.a aVar;
        Map<String, com.tianmu.c.i.f.a> map = this.f10658a;
        if (map == null || !map.containsKey(str) || (aVar = this.f10658a.get(str)) == null) {
            return;
        }
        aVar.f();
        aVar.c();
    }

    public void a() {
        Map<String, com.tianmu.c.i.f.a> map = this.f10658a;
        if (map != null) {
            for (String str : map.keySet()) {
                com.tianmu.c.i.f.a aVar = this.f10658a.get(str);
                if (aVar != null && aVar.a() == 100) {
                    aVar.b();
                    this.f10658a.remove(str);
                }
            }
        }
    }

    public void b(String str) {
        Map<String, com.tianmu.c.i.f.a> map = this.f10658a;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.f10658a.get(str).b();
    }

    public void c(String str) {
        Map<String, com.tianmu.c.i.f.a> map = this.f10658a;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        this.f10658a.get(str).b();
        this.f10658a.remove(str);
    }

    public void a(String str, int i) {
        com.tianmu.c.i.f.a aVar;
        Intent a2 = c.c().a(str);
        if (a2 != null) {
            a2.putExtra("downloadProgress", i);
        }
        Map<String, com.tianmu.c.i.f.a> map = this.f10658a;
        if (map == null || !map.containsKey(str) || (aVar = this.f10658a.get(str)) == null || !aVar.a(i)) {
            return;
        }
        aVar.e();
        aVar.g();
        aVar.c();
    }

    public void a(String str, com.tianmu.c.i.f.a aVar) {
        if (this.f10658a == null) {
            this.f10658a = new HashMap();
        }
        this.f10658a.put(str, aVar);
    }
}
