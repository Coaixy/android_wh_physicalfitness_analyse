package com.opos.mobad.q;

import android.os.Handler;
import android.os.Looper;
import com.opos.mobad.ad.i;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class f<T> extends i.a implements com.opos.mobad.ad.b {

    /* renamed from: a, reason: collision with root package name */
    protected Handler f8614a;
    private com.opos.mobad.ad.d.a<T> b;
    private o c = l.a();
    private p d;

    public f(com.opos.mobad.ad.d.a<T> aVar) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f8614a = handler;
        this.d = new p(handler, new Runnable() { // from class: com.opos.mobad.q.f.1
            @Override // java.lang.Runnable
            public void run() {
                f.this.g();
            }
        });
        this.b = aVar;
    }

    public void b() {
        this.d.b();
        this.c.a(5);
    }

    @Override // com.opos.mobad.ad.b
    public int c() {
        return this.c.a();
    }

    public abstract boolean c(String str);

    public boolean d() {
        return false;
    }

    public void g() {
        this.d.a();
        int a2 = this.c.a(6);
        com.opos.cmn.an.f.a.b("SyncStateController", "onTimeout state=" + a2 + ",Ad = " + this);
        if (6 == a2) {
            b(11009, "network timeout, please check network status and retry");
        }
    }

    public void a() {
        b(m.a());
    }

    public void b(int i, String str) {
        com.opos.mobad.ad.d.a<T> aVar = this.b;
        if (aVar != null) {
            aVar.a(i, str);
        }
    }

    public final void c(final int i, final String str) {
        this.d.a();
        this.f8614a.post(new Runnable() { // from class: com.opos.mobad.q.f.3
            @Override // java.lang.Runnable
            public void run() {
                int a2 = f.this.c.a(1, 0);
                com.opos.cmn.an.f.a.b("SyncStateController", "state=" + a2 + ",Ad = " + this);
                if (5 == a2) {
                    return;
                }
                f.this.b(i, str);
            }
        });
    }

    @Override // com.opos.mobad.ad.b
    public void a(int i) {
        a(m.a(), i);
    }

    @Override // com.opos.mobad.ad.b
    public void b(String str) {
        com.opos.cmn.an.f.a.b("", "loadAd:" + str);
        a(str, 30000);
    }

    @Override // com.opos.mobad.ad.b
    public void a(int i, String str) {
        a(m.a(), i, null, str);
    }

    public final void b(List<T> list) {
        com.opos.mobad.ad.d.a<T> aVar;
        this.d.a();
        if (2 != this.c.a(2) || (aVar = this.b) == null) {
            return;
        }
        aVar.a(list);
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

    @Override // com.opos.mobad.ad.b
    public void a(String str) {
        a(30000, str);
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
    public void a(final String str, final int i) {
        com.opos.cmn.an.f.a.b("", "loadAd :" + str + ", " + i);
        a(new Callable<Boolean>() { // from class: com.opos.mobad.q.f.2
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return Boolean.valueOf(f.this.b(str, i));
            }
        });
    }

    public boolean b(String str, int i, List<String> list, String str2) {
        if (i > 0) {
            this.d.a(i);
        } else {
            this.d.a();
        }
        return a(str, list, str2);
    }

    @Override // com.opos.mobad.ad.k
    public void a(final String str, final int i, final List<String> list) {
        com.opos.cmn.an.f.a.b("", "loadAd :" + str + ", " + i + "," + list);
        a(new Callable<Boolean>() { // from class: com.opos.mobad.q.f.4
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return Boolean.valueOf(f.this.b(str, i, list));
            }
        });
    }

    @Override // com.opos.mobad.ad.k
    public void a(final String str, final int i, final List<String> list, final String str2) {
        com.opos.cmn.an.f.a.b("", "loadAd :" + str + ", " + i);
        a(new Callable<Boolean>() { // from class: com.opos.mobad.q.f.5
            @Override // java.util.concurrent.Callable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return Boolean.valueOf(f.this.b(str, i, list, str2));
            }
        });
    }

    public void a(List<String> list) {
    }

    private final void a(Callable<Boolean> callable) {
        int a2 = this.c.a(1, callable);
        com.opos.cmn.an.f.a.b("", "loadAd state=" + a2 + ",Ad =" + this);
        if (1 == a2) {
            return;
        }
        if (5 == a2) {
            b(11001, "ad has destroyed.");
            return;
        }
        b(-1, "load with illegal state:" + a2);
    }

    public boolean a(String str, List<String> list) {
        return false;
    }

    public boolean a(String str, List<String> list, String str2) {
        return false;
    }
}
