package com.tianmu.c.p;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, com.tianmu.c.j.d> f10746a;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private static e f10747a = new e();
    }

    private e() {
        this.f10746a = new HashMap();
    }

    public static e a() {
        return b.f10747a;
    }

    public boolean b(String str) {
        com.tianmu.c.j.d dVar;
        return (TextUtils.isEmpty(str) || (dVar = this.f10746a.get(str)) == null || dVar.a() != 2) ? false : true;
    }

    public boolean c(String str) {
        com.tianmu.c.j.d dVar;
        if (TextUtils.isEmpty(str) || (dVar = this.f10746a.get(str)) == null) {
            return false;
        }
        return dVar.b();
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f10746a.remove(str);
    }

    public void a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.tianmu.c.j.d dVar = this.f10746a.get(str);
        if (dVar == null) {
            dVar = new com.tianmu.c.j.d();
            this.f10746a.put(str, dVar);
        }
        dVar.a(i);
    }
}
