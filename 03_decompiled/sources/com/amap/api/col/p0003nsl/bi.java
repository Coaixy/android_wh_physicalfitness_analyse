package com.amap.api.col.p0003nsl;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class bi {

    /* renamed from: a, reason: collision with root package name */
    private static bi f2488a;
    private qc b;
    private LinkedHashMap<String, qd> c = new LinkedHashMap<>();
    private boolean d = true;

    private bi() {
        try {
            if (this.b == null) {
                this.b = qc.c();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static bi a() {
        return c();
    }

    private static synchronized bi c() {
        synchronized (bi.class) {
            try {
                bi biVar = f2488a;
                if (biVar == null) {
                    f2488a = new bi();
                } else if (biVar.b == null) {
                    biVar.b = qc.b();
                }
            } finally {
                return f2488a;
            }
        }
        return f2488a;
    }

    private void d() {
        synchronized (this.c) {
            try {
                if (this.c.size() <= 0) {
                    return;
                }
                for (Map.Entry<String, qd> entry : this.c.entrySet()) {
                    entry.getKey();
                    ((be) entry.getValue()).a();
                }
                this.c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void e() {
        f2488a = null;
    }

    public final void b() {
        d();
        this.b.e();
        this.b = null;
        e();
    }

    public final void a(bh bhVar) {
        synchronized (this.c) {
            try {
                be beVar = (be) this.c.get(bhVar.b());
                if (beVar == null) {
                    return;
                }
                beVar.a();
                this.c.remove(bhVar.b());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(bh bhVar) {
        be beVar = (be) this.c.get(bhVar.b());
        if (beVar != null) {
            synchronized (this.c) {
                beVar.b();
                this.c.remove(bhVar.b());
            }
        }
    }

    public final void a(bh bhVar, Context context) throws me {
        if (!this.c.containsKey(bhVar.b())) {
            be beVar = new be((by) bhVar, context.getApplicationContext(), (byte) 0);
            synchronized (this.c) {
                this.c.put(bhVar.b(), beVar);
            }
        }
        this.b.b(this.c.get(bhVar.b()));
    }
}
