package com.opos.mobad.q;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.opos.mobad.ad.b;
import com.opos.mobad.ad.i;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class j extends i.a implements com.opos.mobad.ad.b {

    /* renamed from: a, reason: collision with root package name */
    private b.a f8623a;
    private int b;
    private long c;
    private p d;
    protected Handler e;
    o f;

    public j(int i, b.a aVar) {
        n();
        Handler handler = new Handler(Looper.getMainLooper());
        this.e = handler;
        this.d = new p(handler, new Runnable() { // from class: com.opos.mobad.q.j.1
            @Override // java.lang.Runnable
            public void run() {
                j.this.f_();
            }
        });
        this.f8623a = aVar;
        this.b = i;
    }

    public void b() {
        this.d.b();
        this.f.a(5);
    }

    @Override // com.opos.mobad.ad.b
    public int c() {
        return this.f.a();
    }

    public abstract boolean c(String str);

    public final void d(final int i, final String str) {
        this.d.a();
        this.e.post(new Runnable() { // from class: com.opos.mobad.q.j.4
            @Override // java.lang.Runnable
            public void run() {
                int a2 = j.this.f.a(0);
                com.opos.cmn.an.f.a.b("SyncStateController", "onAdFailed state=" + a2 + ",Ad = " + this);
                if (5 == a2) {
                    return;
                }
                j.this.b(i, str);
            }
        });
    }

    public void f_() {
        this.d.a();
        int a2 = this.f.a(6);
        com.opos.cmn.an.f.a.b("SyncStateController", "onTimeout state=" + a2 + ",Ad = " + this);
        if (6 == a2) {
            b(11009, "network timeout, please check network status and retry");
        }
    }

    public void m() {
        b.a aVar = this.f8623a;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void n() {
        this.f = l.a();
    }

    public final void o() {
        this.d.a();
        if (2 == this.f.a(2)) {
            this.c = SystemClock.elapsedRealtime();
            a(new Runnable() { // from class: com.opos.mobad.q.j.5
                @Override // java.lang.Runnable
                public void run() {
                    if (j.this.f8623a != null) {
                        j.this.f8623a.a();
                    }
                }
            });
        }
    }

    public j(b.a aVar) {
        this(-1, aVar);
    }

    public void a() {
        b(m.a());
    }

    public void b(int i, String str) {
        b.a aVar = this.f8623a;
        if (aVar != null) {
            aVar.a(i, str);
        }
    }

    public final void c(final int i, final String str) {
        this.d.a();
        this.e.post(new Runnable() { // from class: com.opos.mobad.q.j.3
            @Override // java.lang.Runnable
            public void run() {
                if (6 == j.this.f.a()) {
                    com.opos.cmn.an.f.a.b("SyncStateController", "onAdFailed but timeout");
                    return;
                }
                int a2 = j.this.f.a(1, 0);
                com.opos.cmn.an.f.a.b("SyncStateController", "onLoadFailed state=" + a2 + ",Ad = " + this);
                if (5 == a2) {
                    return;
                }
                j.this.b(i, str);
            }
        });
    }

    public boolean d() {
        int i;
        return 2 == c() && ((i = this.b) <= 0 || this.c + ((long) i) >= SystemClock.elapsedRealtime());
    }

    @Override // com.opos.mobad.ad.b
    public void a(int i) {
        a(m.a(), i);
    }

    public void b(String str) {
        com.opos.cmn.an.f.a.b("", "loadAd:" + str);
        a(str, 30000);
    }

    public final void c(Callable<Boolean> callable) {
        this.d.a();
        if (2 == this.f.a(2, callable)) {
            this.c = SystemClock.elapsedRealtime();
            a(new Runnable() { // from class: com.opos.mobad.q.j.6
                @Override // java.lang.Runnable
                public void run() {
                    if (j.this.f8623a != null) {
                        j.this.f8623a.a();
                    }
                }
            });
        }
    }

    @Override // com.opos.mobad.ad.b
    public void a(int i, String str) {
        a(m.a(), i, null, str);
    }

    public final void b(Callable<Boolean> callable) {
        int a2 = this.f.a(1, callable);
        com.opos.cmn.an.f.a.b("SyncStateController", "loadAd state=" + a2 + ",Ad =" + this);
        if (1 == a2) {
            return;
        }
        if (5 == a2) {
            b(11001, "ad has destroyed.");
            return;
        }
        b(-1, "load with illegal state:" + a2);
    }

    public void a(int i, List<String> list) {
    }

    public boolean b(String str, int i) {
        if (i > 0) {
            this.d.a(i);
        } else {
            this.d.a();
        }
        return c(str);
    }

    public final void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.e.post(runnable);
        }
    }

    public boolean b(String str, int i, List<String> list) {
        if (i > 0) {
            this.d.a(i);
        } else {
            this.d.a();
        }
        return a(str, list);
    }

    @Override // com.opos.mobad.ad.b
    public void a(String str) {
        a(30000, str);
    }

    public boolean b(String str, int i, List<String> list, String str2) {
        if (i > 0) {
            this.d.a(i);
        } else {
            this.d.a();
        }
        return a(str, list, str2);
    }

    public void a(final String str, final int i) {
        com.opos.cmn.an.f.a.b("", "loadAd :" + str + ", " + i);
        b(new Callable<Boolean>() { // from class: com.opos.mobad.q.j.2
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return Boolean.valueOf(j.this.b(str, i));
            }
        });
    }

    @Override // com.opos.mobad.ad.k
    public void a(final String str, final int i, final List<String> list) {
        com.opos.cmn.an.f.a.b("", "loadAd :" + str + ", " + i + "," + list);
        b(new Callable<Boolean>() { // from class: com.opos.mobad.q.j.7
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return Boolean.valueOf(j.this.b(str, i, list));
            }
        });
    }

    @Override // com.opos.mobad.ad.k
    public void a(final String str, final int i, final List<String> list, final String str2) {
        com.opos.cmn.an.f.a.b("", "loadAd :" + str + ", " + i + ", " + str2);
        com.opos.cmn.an.f.a.b("", "bidIds:", list != null ? list.toArray() : "");
        b(new Callable<Boolean>() { // from class: com.opos.mobad.q.j.8
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return Boolean.valueOf(j.this.b(str, i, list, str2));
            }
        });
    }

    public void a(List<String> list) {
    }

    public void a(Callable<Boolean> callable) {
        this.d.a();
        int a2 = this.f.a(6, callable);
        com.opos.cmn.an.f.a.b("SyncStateController", "onTimeout state=" + a2 + ",Ad = " + this);
        if (6 == a2) {
            b(11009, "network timeout, please check network status and retry");
        }
    }

    public boolean a(String str, List<String> list) {
        return false;
    }

    public boolean a(String str, List<String> list, String str2) {
        return false;
    }
}
