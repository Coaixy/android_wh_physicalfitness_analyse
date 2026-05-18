package com.opos.mobad.c.e;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.tools.utils.DH;
import com.opos.cmn.i.a;
import com.opos.mobad.c.e.m;
import com.opos.mobad.provider.record.CacheEntity;
import com.opos.mobad.service.h.f;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.mobad.c.d f8065a;
    private Context b;
    private m c = new m(1, 1, 80, 0.0d, new m.a() { // from class: com.opos.mobad.c.e.o.1
        @Override // com.opos.mobad.c.e.m.a
        public void a(m mVar) {
            o.this.e.a();
        }
    });
    private m d = new m(1, 1, 30, 0.0d, new m.a() { // from class: com.opos.mobad.c.e.o.2
        @Override // com.opos.mobad.c.e.m.a
        public void a(m mVar) {
            o.this.e.a();
        }
    });
    private com.opos.cmn.i.a e = new com.opos.cmn.i.a(new a.b() { // from class: com.opos.mobad.c.e.o.3
        @Override // com.opos.cmn.i.a.b
        public void a(a.InterfaceC0869a interfaceC0869a) {
            o.this.c();
            interfaceC0869a.a();
        }
    }, 0, DH.GPI_STRATEGY_VALIDITY_3_MINUTE);
    private com.opos.cmn.i.a f = new com.opos.cmn.i.a(new a.b() { // from class: com.opos.mobad.c.e.o.4
        @Override // com.opos.cmn.i.a.b
        public void a(a.InterfaceC0869a interfaceC0869a) {
            o.this.d();
            interfaceC0869a.a();
        }
    });
    private com.opos.mobad.provider.record.a g;
    private l h;
    private k i;
    private j j;
    private j k;
    private j l;
    private j m;
    private com.opos.mobad.service.i.b n;
    private k o;

    public o(com.opos.mobad.c.d dVar, Context context) {
        this.f8065a = dVar;
        this.b = context.getApplicationContext();
        this.g = new com.opos.mobad.provider.record.a(context);
        com.opos.cmn.an.j.b.b(new Runnable() { // from class: com.opos.mobad.c.e.o.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    CacheEntity a2 = o.this.g.a();
                    o.this.c.a(a2.f8601a, a2.b);
                    CacheEntity b = o.this.g.b();
                    o.this.d.a(b.f8601a, b.b);
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("", "", e);
                }
            }
        });
        a();
    }

    private void b() {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.c.e.o.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    o.this.g.c();
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("", "", e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.f8065a.d().d().a(this.c.c(), this.c.d(), this.d.c(), this.d.d());
        b();
    }

    private void a() {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.c.e.o.6
            @Override // java.lang.Runnable
            public void run() {
                o oVar;
                try {
                    int f = o.this.g.f();
                    com.opos.cmn.an.f.a.b("watch", "check cr amount:" + f);
                    if (f >= 5) {
                        oVar = o.this;
                    } else {
                        long g = o.this.g.g();
                        com.opos.cmn.an.f.a.b("watch", "check cr time:" + g);
                        if (g <= 0 || System.currentTimeMillis() - g <= 86400000) {
                            return;
                        } else {
                            oVar = o.this;
                        }
                    }
                    oVar.a(f);
                } catch (Throwable th) {
                    com.opos.cmn.an.f.a.b("watch", "report cr fail", th);
                }
            }
        });
    }

    private void c(final int i, final int i2) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.c.e.o.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    o.this.g.a(new CacheEntity(i, i2));
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("", "", e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.i != null) {
            f.a d = this.f8065a.d().d();
            k kVar = this.i;
            d.b(kVar.f8053a, kVar.b);
            this.i = null;
            return;
        }
        if (this.h != null) {
            f.a d2 = this.f8065a.d().d();
            l lVar = this.h;
            d2.a(lVar.f8054a, lVar.b);
            this.h = null;
            return;
        }
        j jVar = this.j;
        if (jVar != null) {
            this.f8065a.d().d().a(jVar.f8052a);
            this.j = null;
        }
        j jVar2 = this.k;
        if (jVar2 != null) {
            this.f8065a.d().d().b(jVar2.f8052a);
            this.k = null;
        }
        j jVar3 = this.l;
        if (jVar3 != null) {
            this.f8065a.d().d().c(jVar3.f8052a);
            this.l = null;
        }
        j jVar4 = this.m;
        if (jVar4 != null) {
            this.f8065a.d().d().d(jVar4.f8052a);
            this.m = null;
        }
        e();
        if (this.o != null) {
            f.a d3 = this.f8065a.d().d();
            k kVar2 = this.o;
            d3.c(kVar2.f8053a, kVar2.b);
            this.o = null;
        }
    }

    private void e() {
        try {
            com.opos.mobad.service.i.b bVar = this.n;
            if (bVar != null) {
                this.n = null;
                StringWriter stringWriter = new StringWriter();
                bVar.f8719a.printStackTrace(new PrintWriter(stringWriter));
                this.f8065a.d().d().f(stringWriter.toString());
            }
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.a("watch", "record strategy but exception", th);
        }
    }

    public void b(int i, int i2) {
        d(this.d.c() + i, this.d.d() + i2);
        this.d.a(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) throws Exception {
        String h = this.g.h();
        String i2 = this.g.i();
        this.f8065a.d().d().a(i, h, !TextUtils.isEmpty(i2) ? new JSONObject(i2) : null);
        this.g.a((String) null);
    }

    private void d(final int i, final int i2) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.c.e.o.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    o.this.g.b(new CacheEntity(i, i2));
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.b("", "", e);
                }
            }
        });
    }

    public void a(int i, int i2) {
        this.c.a(i, i2);
        c(i + this.c.c(), i2 + this.c.d());
    }

    public void b(String str) {
        this.k = new j(str);
        this.f.a();
    }

    public void c(String str) {
        this.l = new j(str);
        this.f.a();
    }

    public void d(String str) {
        this.m = new j(str);
        this.f.a();
    }

    public void b(Throwable th) {
        if (th == null) {
            return;
        }
        com.opos.cmn.an.f.a.b("", "record strategy error");
        this.n = new com.opos.mobad.service.i.b(th);
        this.f.a();
    }

    public void a(String str) {
        this.j = new j(str);
        this.f.a();
    }

    public void a(String str, int i) {
        this.o = new k(str, i);
        this.f.a();
    }

    public void a(Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            this.g.a(stringWriter.toString(), com.opos.mobad.s.d.a(this.b));
        } catch (Throwable th2) {
            com.opos.cmn.an.f.a.b("watch", "add cr fail", th2);
        }
    }
}
