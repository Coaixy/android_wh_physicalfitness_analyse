package com.opos.mobad.c.a;

import android.content.Context;
import android.text.TextUtils;
import com.opos.cmn.func.a.a.d;
import com.opos.cmn.i.a;
import com.opos.mobad.b.a.j;
import com.opos.mobad.b.a.k;
import com.opos.mobad.b.a.m;
import com.opos.mobad.b.a.n;
import com.opos.mobad.b.a.o;
import com.opos.mobad.provider.record.ControlEntity;
import com.opos.mobad.service.d.a;
import defpackage.uj0;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private Context f8020a;
    private String b;
    private int c;
    private int d;
    private com.opos.mobad.provider.record.a e;
    private AtomicReference<ControlEntity> f = new AtomicReference<>(null);
    private com.opos.cmn.i.a g = new com.opos.cmn.i.a(new a.b() { // from class: com.opos.mobad.c.a.b.1
        @Override // com.opos.cmn.i.a.b
        public void a(a.InterfaceC0869a interfaceC0869a) {
            if (b.this.e == null) {
                interfaceC0869a.b();
            } else {
                b.this.a(interfaceC0869a);
            }
        }
    }, 10000, 0);

    private String l() {
        return "https://uapi.ads.heytapmobi.com/union/strategy/ability/select";
    }

    public boolean c() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.c;
        }
        this.g.a();
        return k.g.booleanValue();
    }

    public boolean d() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.e;
        }
        this.g.a();
        return k.h.booleanValue();
    }

    public boolean e() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.f;
        }
        this.g.a();
        return k.i.booleanValue();
    }

    public boolean f() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.i;
        }
        this.g.a();
        return k.l.booleanValue();
    }

    public boolean g() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.h;
        }
        this.g.a();
        return k.k.booleanValue();
    }

    public boolean h() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.j;
        }
        this.g.a();
        return k.n.booleanValue();
    }

    public boolean i() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.k;
        }
        this.g.a();
        return k.m.booleanValue();
    }

    public boolean j() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.l;
        }
        this.g.a();
        return k.o.booleanValue();
    }

    public boolean k() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.m;
        }
        this.g.a();
        return k.p.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(a.InterfaceC0869a interfaceC0869a) {
        try {
            m.a i = new m.a().b(com.opos.mobad.service.e.b.n().f()).c("").g(com.opos.mobad.service.d.a.a().g()).h(com.opos.mobad.service.d.a.a().h()).i(com.opos.mobad.service.d.a.a().i());
            a.C0965a l = com.opos.mobad.service.d.a.a().l();
            if (l != null) {
                i.a(l.f8685a).a((Integer) 1);
            } else {
                i.a("");
            }
            m b = i.b();
            n b2 = new n.a().a(b).a(new o.a().c(com.opos.cmn.an.c.c.c()).a(com.opos.cmn.an.c.d.b()).b(com.opos.cmn.an.c.d.a()).b()).c(com.opos.cmn.an.c.a.a(this.f8020a)).a(com.opos.cmn.an.c.c.a()).b();
            HashMap hashMap = new HashMap();
            hashMap.put("Content-Type", "application/x-protobuf");
            hashMap.put("Route-Data", com.opos.cmn.biz.a.e.a(this.f8020a));
            d.a b3 = new d.a().a(j.c.b((com.heytap.nearx.a.a.e<j>) new j.a().a(this.b).a(b2).b(this.f8020a.getPackageName()).b(Integer.valueOf(this.c)).a(Integer.valueOf(this.d)).a(Boolean.valueOf(com.opos.mobad.service.d.a.a().k())).b(Boolean.valueOf(com.opos.mobad.service.d.a.a().e())).b())).a(hashMap).b(l());
            b3.a("POST");
            com.opos.cmn.func.a.a.e a2 = com.opos.cmn.func.a.a.b.a().a(this.f8020a, b3.a());
            if (a2 == null || 200 != a2.f7407a) {
                interfaceC0869a.b();
                return;
            }
            k a3 = k.c.a(a2.c);
            com.opos.cmn.an.f.a.b("", "control succ:", a3);
            Boolean bool = a3.s;
            if (bool == null) {
                bool = k.e;
            }
            boolean booleanValue = bool.booleanValue();
            Boolean bool2 = a3.t;
            if (bool2 == null) {
                bool2 = k.f;
            }
            boolean booleanValue2 = bool2.booleanValue();
            Boolean bool3 = a3.u;
            if (bool3 == null) {
                bool3 = k.g;
            }
            boolean booleanValue3 = bool3.booleanValue();
            Boolean bool4 = a3.v;
            if (bool4 == null) {
                bool4 = k.h;
            }
            boolean booleanValue4 = bool4.booleanValue();
            Boolean bool5 = a3.w;
            if (bool5 == null) {
                bool5 = k.i;
            }
            boolean booleanValue5 = bool5.booleanValue();
            Boolean bool6 = a3.z;
            if (bool6 == null) {
                bool6 = k.l;
            }
            boolean booleanValue6 = bool6.booleanValue();
            Boolean bool7 = a3.x;
            if (bool7 == null) {
                bool7 = k.j;
            }
            boolean booleanValue7 = bool7.booleanValue();
            Boolean bool8 = a3.y;
            if (bool8 == null) {
                bool8 = k.k;
            }
            boolean booleanValue8 = bool8.booleanValue();
            Boolean bool9 = a3.B;
            if (bool9 == null) {
                bool9 = k.n;
            }
            boolean booleanValue9 = bool9.booleanValue();
            Boolean bool10 = a3.A;
            if (bool10 == null) {
                bool10 = k.m;
            }
            boolean booleanValue10 = bool10.booleanValue();
            Boolean bool11 = a3.C;
            if (bool11 == null) {
                bool11 = k.o;
            }
            boolean booleanValue11 = bool11.booleanValue();
            Boolean bool12 = a3.D;
            if (bool12 == null) {
                bool12 = k.p;
            }
            ControlEntity controlEntity = new ControlEntity(booleanValue, booleanValue2, booleanValue3, booleanValue4, booleanValue5, booleanValue7, booleanValue6, System.currentTimeMillis(), booleanValue8, booleanValue9, booleanValue10, booleanValue11, bool12.booleanValue());
            this.f.set(controlEntity);
            try {
                this.e.a(controlEntity);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("", "set local fail", e);
            }
            interfaceC0869a.a();
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.b("", "refresh fail", th);
            interfaceC0869a.b();
        }
    }

    public void a(Context context, String str, int i, int i2) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f8020a = context;
        this.b = str;
        this.e = new com.opos.mobad.provider.record.a(context);
        this.c = i;
        this.d = i2;
        this.g.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final a.InterfaceC0869a interfaceC0869a) {
        if (this.f.get() == null) {
            com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.c.a.b.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (b.this.f.get() == null) {
                            ControlEntity d = b.this.e.d();
                            uj0.OooO00o(b.this.f, null, d);
                            com.opos.cmn.an.f.a.b("", "control local:" + d);
                        }
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.b("", "loal fail", e);
                    }
                }
            });
        }
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.c.a.b.3
            @Override // java.lang.Runnable
            public void run() {
                b.this.b(interfaceC0869a);
            }
        });
    }

    public boolean b() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.b;
        }
        this.g.a();
        return k.f.booleanValue();
    }

    public boolean a() {
        ControlEntity controlEntity = this.f.get();
        if (controlEntity != null) {
            return controlEntity.f8602a;
        }
        this.g.a();
        return k.e.booleanValue();
    }
}
