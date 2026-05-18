package com.opos.mobad.template.h;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.opos.mobad.d.e.a;
import com.opos.mobad.template.a;
import com.opos.mobad.template.cmn.j;
import com.opos.mobad.template.h.a;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class v extends com.opos.mobad.template.j.b {

    /* renamed from: a, reason: collision with root package name */
    com.opos.mobad.template.cmn.p f9461a;
    private com.opos.mobad.template.cmn.baseview.c b;
    private Context f;
    private com.opos.mobad.d.d.a g;
    private com.opos.mobad.d.a h;
    private com.opos.mobad.template.d.c i;
    private a j;
    private int k;
    private boolean l;
    private com.opos.mobad.d.e.a m;
    private boolean n;
    private int o;
    private com.opos.mobad.template.e.c.a p;
    private boolean q;
    private com.opos.mobad.template.cmn.p r;
    private com.opos.mobad.template.cmn.p s;
    private com.opos.mobad.template.cmn.q t;
    private com.opos.mobad.template.cmn.baseview.f u;
    private com.opos.mobad.template.cmn.p v;
    private com.opos.mobad.d.d.b w;
    private j.b x;

    private v(Context context, int i, int i2, boolean z, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        super(i);
        this.o = 0;
        this.q = false;
        this.f9461a = new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.h.v.7
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                v.this.h(view, iArr);
            }
        };
        this.r = new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.h.v.8
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                v.this.h(view, iArr);
            }
        };
        this.s = new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.h.v.9
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                v.this.i(view, iArr);
            }
        };
        this.t = new com.opos.mobad.template.cmn.q() { // from class: com.opos.mobad.template.h.v.10
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                v.this.g(view, iArr);
            }
        };
        this.u = new com.opos.mobad.template.cmn.baseview.f() { // from class: com.opos.mobad.template.h.v.11
            @Override // com.opos.mobad.template.cmn.baseview.f
            public void a(View view, int i3, boolean z2) {
                com.opos.cmn.an.f.a.a("RewardOPTVideoTemplate", "onMockEventIntercepted->clickMockEvent:" + i3 + ";disAllowClick:" + z2 + ";view:" + view.getClass().getName());
                v.this.a(view, i3, z2);
            }
        };
        this.v = new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.h.v.12
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                v.this.a(view, iArr);
            }
        };
        this.w = new com.opos.mobad.d.d.b() { // from class: com.opos.mobad.template.h.v.13
            @Override // com.opos.mobad.d.d.b
            public void a(Map<String, String> map) {
                if (v.this.r()) {
                    return;
                }
                v.this.c(map);
            }

            @Override // com.opos.mobad.d.d.b
            public void c() {
                if (v.this.r()) {
                    return;
                }
                v.this.a(new Callable() { // from class: com.opos.mobad.template.h.v.13.1
                    @Override // java.util.concurrent.Callable
                    public Object call() throws Exception {
                        v.this.s();
                        return Boolean.TRUE;
                    }
                });
            }

            @Override // com.opos.mobad.d.d.b
            public void d() {
                v vVar = v.this;
                vVar.c(0L, vVar.g.c());
                v.this.j.a(com.opos.mobad.template.cmn.t.START);
            }

            @Override // com.opos.mobad.d.d.b
            public void e() {
                v.this.l = true;
                v.this.o();
                v.this.j.a(com.opos.mobad.template.cmn.t.COMPLETE);
                if (v.this.p == null || !v.this.p.e()) {
                    return;
                }
                if (!(v.this.p instanceof com.opos.mobad.template.e.c.d)) {
                    if (!(v.this.p instanceof com.opos.mobad.template.e.c.e) || v.this.p.c() == null || v.this.p.c().getVisibility() == 8) {
                        return;
                    }
                    v.this.p.c().setVisibility(8);
                    return;
                }
                if (v.this.i.J.containsKey("EXT_PARAM_KEY_SHOW_ENDPAGE")) {
                    String str = v.this.i.J.get("EXT_PARAM_KEY_SHOW_ENDPAGE");
                    if (TextUtils.isEmpty(str) || !"1".equals(str)) {
                        return;
                    }
                    v.this.p.f();
                }
            }

            @Override // com.opos.mobad.d.d.b
            public void f() {
                if (v.this.r()) {
                    return;
                }
                v.this.j.a(com.opos.mobad.template.cmn.t.RESUME);
                if (v.this.g != null) {
                    v vVar = v.this;
                    vVar.b(vVar.g.d(), v.this.g.c());
                }
            }

            @Override // com.opos.mobad.d.d.b
            public void g() {
                if (v.this.r()) {
                    return;
                }
                v.this.j.a(com.opos.mobad.template.cmn.t.PAUSE);
                if (v.this.g != null) {
                    v vVar = v.this;
                    vVar.a(vVar.g.d(), v.this.g.c());
                }
            }

            @Override // com.opos.mobad.d.d.b
            public void h() {
                if (v.this.r()) {
                    return;
                }
                v.this.j.a(com.opos.mobad.template.cmn.t.BUFFERINGSTART);
            }

            @Override // com.opos.mobad.d.d.b
            public void i() {
                if (v.this.r()) {
                    return;
                }
                v.this.j.a(com.opos.mobad.template.cmn.t.BUFFERINGEND);
            }

            @Override // com.opos.mobad.d.d.b
            public void j() {
                if (v.this.r()) {
                    return;
                }
                v.this.j.a(com.opos.mobad.template.cmn.t.RENDERFIRSTFRAME);
            }
        };
        this.x = new j.b() { // from class: com.opos.mobad.template.h.v.4
            @Override // com.opos.mobad.template.cmn.j.b
            public boolean a() {
                return v.this.r();
            }
        };
        this.f = context.getApplicationContext();
        this.k = i2;
        this.n = z;
        this.g = aVar;
        this.h = aVar2;
        if (aVar != null) {
            aVar.a(this.w);
        }
        p();
    }

    public static com.opos.mobad.template.a a(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        if (context == null) {
            return null;
        }
        return new v(context, i, 0, true, aVar, aVar2);
    }

    public static com.opos.mobad.template.a b(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        if (context == null) {
            return null;
        }
        return new v(context, i, 1, true, aVar, aVar2);
    }

    public static /* synthetic */ int d(v vVar) {
        int i = vVar.o;
        vVar.o = i + 1;
        return i;
    }

    public static com.opos.mobad.template.a e(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        if (context == null) {
            return null;
        }
        return new v(context, i, 4, true, aVar, aVar2);
    }

    public static com.opos.mobad.template.a g(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        if (context == null) {
            return null;
        }
        return new v(context, i, 7, false, aVar, aVar2);
    }

    public static com.opos.mobad.template.a h(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        if (context == null) {
            return null;
        }
        return new v(context, i, 8, true, aVar, aVar2);
    }

    private void p() {
        com.opos.mobad.template.cmn.baseview.c cVar = new com.opos.mobad.template.cmn.baseview.c(this.f);
        this.b = cVar;
        cVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        a c = c(this.k);
        this.j = c;
        this.b.addView(c.a());
        q();
        if (Build.VERSION.SDK_INT >= 29) {
            this.b.setForceDarkAllowed(false);
        }
    }

    private void q() {
        this.j.a(this.r).b(this.s).a(this.t).b_(this.u).c(this.v).a(new a.InterfaceC0994a() { // from class: com.opos.mobad.template.h.v.1
            @Override // com.opos.mobad.template.h.a.InterfaceC0994a
            public void a(long j, long j2) {
                if (v.this.r()) {
                    return;
                }
                v.this.c(j, j2);
                if (v.this.p == null || !(v.this.p instanceof com.opos.mobad.template.e.c.e)) {
                    return;
                }
                if (v.this.o == 3 && v.this.p.e() && v.this.p.c() != null && v.this.p.c().getVisibility() != 0) {
                    v.this.p.c().setVisibility(0);
                }
                if (v.this.o == 13 && v.this.p.e() && v.this.p.c() != null && v.this.p.c().getVisibility() != 8) {
                    v.this.p.c().setVisibility(8);
                }
                v.d(v.this);
            }
        });
        com.opos.mobad.template.cmn.p.a(this.b, this.f9461a);
        this.b.a(this.u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r() {
        return n() == 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        if (this.m == null) {
            com.opos.mobad.d.e.a aVar = new com.opos.mobad.d.e.a(this.f);
            this.m = aVar;
            aVar.a(new a.InterfaceC0932a() { // from class: com.opos.mobad.template.h.v.2
                @Override // com.opos.mobad.d.e.a.InterfaceC0932a
                public void a(boolean z) {
                    if (v.this.i == null) {
                        return;
                    }
                    if (!z) {
                        v.this.l();
                        return;
                    }
                    v.this.a(v.this.k == 1 ? com.opos.mobad.template.h.a(v.this.p, v.this.i) : com.opos.mobad.template.h.a(v.this.p));
                    v.this.k();
                    if (v.this.p == null || !(v.this.p instanceof com.opos.mobad.template.e.c.d) || v.this.p.c() == null || !v.this.p.e() || v.this.p.c().getVisibility() == 0) {
                        return;
                    }
                    v.this.p.c().setVisibility(0);
                }
            });
            this.m.a(new a.c() { // from class: com.opos.mobad.template.h.v.3
                @Override // com.opos.mobad.d.e.a.c
                public void a(boolean z, boolean z2) {
                    com.opos.cmn.an.f.a.b("RewardOPTVideoTemplate", "onViewVisibleWithoutFocus: " + z + ", " + z2);
                    if (v.this.i == null) {
                        return;
                    }
                    Map<String, String> a2 = com.opos.mobad.template.h.a(v.this.p);
                    a2.put("isVisibleRect", String.valueOf(z));
                    a2.put("isAttached", String.valueOf(z2));
                    v.this.b(a2);
                }
            }, c());
        }
        if (this.b.indexOfChild(this.m) < 0) {
            this.b.addView(this.m, new RelativeLayout.LayoutParams(0, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Bitmap bitmap) {
        com.opos.mobad.d.c.c.c(new Runnable() { // from class: com.opos.mobad.template.h.v.6
            @Override // java.lang.Runnable
            public void run() {
                if (v.this.r()) {
                    return;
                }
                v.this.j.a(bitmap);
            }
        });
    }

    public static com.opos.mobad.template.a d(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        if (context == null) {
            return null;
        }
        return new v(context, i, 3, false, aVar, aVar2);
    }

    public static com.opos.mobad.template.a f(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        if (context == null) {
            return null;
        }
        return new v(context, i, 5, true, aVar, aVar2);
    }

    public static com.opos.mobad.template.a i(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        if (context == null) {
            return null;
        }
        return new v(context, i, 9, true, aVar, aVar2);
    }

    public static com.opos.mobad.template.a j(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        if (context == null) {
            return null;
        }
        return new v(context, i, 12, true, aVar, aVar2);
    }

    @Override // com.opos.mobad.template.a
    public View c() {
        return this.b;
    }

    private void b(com.opos.mobad.template.d.c cVar) {
        com.opos.mobad.template.d.e eVar;
        if (this.h == null || cVar == null || (eVar = cVar.k) == null || TextUtils.isEmpty(eVar.f8865a)) {
            a((Bitmap) null);
            return;
        }
        int a2 = com.opos.cmn.an.h.f.a.a(this.f, 42.0f);
        com.opos.mobad.template.d.e eVar2 = cVar.k;
        com.opos.mobad.template.cmn.j.a(eVar2.f8865a, eVar2.b, a2, a2, this.h, new j.c() { // from class: com.opos.mobad.template.h.v.5
            @Override // com.opos.mobad.template.cmn.j.c
            public void a(int i) {
                if (i != 1) {
                    v.this.a((Bitmap) null);
                }
                v.this.b(i);
            }

            @Override // com.opos.mobad.template.cmn.j.c
            public void a(Bitmap bitmap) {
                v.this.a(bitmap);
            }
        }, this.x);
    }

    public static com.opos.mobad.template.a c(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        if (context == null) {
            return null;
        }
        return new v(context, i, 2, false, aVar, aVar2);
    }

    @Override // com.opos.mobad.template.j.a, com.opos.mobad.template.a
    public void a(a.InterfaceC0977a interfaceC0977a) {
        super.a(interfaceC0977a);
        this.j.a(i());
    }

    @Override // com.opos.mobad.template.j.a
    public boolean f() {
        com.opos.mobad.d.d.a aVar = this.g;
        if (aVar != null) {
            if (this.l) {
                com.opos.cmn.an.f.a.b("RewardOPTVideoTemplate", "do nothing for has complete");
                return false;
            }
            aVar.g();
        }
        com.opos.mobad.template.e.c.a aVar2 = this.p;
        if (aVar2 == null || !(aVar2 instanceof com.opos.mobad.template.e.c.d)) {
            return true;
        }
        aVar2.h();
        return true;
    }

    @Override // com.opos.mobad.template.j.a
    public boolean g() {
        com.opos.mobad.d.d.a aVar = this.g;
        if (aVar != null) {
            if (this.l) {
                com.opos.cmn.an.f.a.b("RewardOPTVideoTemplate", "do nothing for has complete");
                return false;
            }
            aVar.f();
        }
        com.opos.mobad.template.e.c.a aVar2 = this.p;
        if (aVar2 == null || !(aVar2 instanceof com.opos.mobad.template.e.c.d)) {
            return true;
        }
        aVar2.i();
        return true;
    }

    @Override // com.opos.mobad.template.j.a
    public void h() {
        this.i = null;
        com.opos.mobad.d.d.a aVar = this.g;
        if (aVar != null) {
            aVar.f();
            this.g.h();
        }
        com.opos.mobad.template.e.c.a aVar2 = this.p;
        if (aVar2 != null) {
            aVar2.j();
        }
        com.opos.mobad.template.cmn.baseview.c cVar = this.b;
        if (cVar != null) {
            cVar.removeAllViews();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.opos.mobad.template.d.b r9) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.template.h.v.a(com.opos.mobad.template.d.b):void");
    }

    private a c(int i) {
        a zVar;
        switch (i) {
            case 0:
                return new z(this.f, this.h, this.g, true);
            case 1:
                zVar = new z(this.f, this.h, this.g, false);
                break;
            case 2:
                return new y(this.f, this.h, this.g, true);
            case 3:
                zVar = new y(this.f, this.h, this.g, false);
                break;
            case 4:
                return new z(this.f, this.h, this.g, true, 1);
            case 5:
                return new z(this.f, this.h, this.g, false, 1);
            case 6:
            case 10:
            case 11:
            default:
                return new z(this.f, this.h, this.g, true);
            case 7:
                return new y(this.f, this.h, this.g, false, 1);
            case 8:
                return new z(this.f, this.h, this.g, true, 2);
            case 9:
                return new z(this.f, this.h, this.g, false, 2);
            case 12:
                return new z(this.f, this.h, this.g, true, 3);
        }
        return zVar;
    }

    private void a(com.opos.mobad.template.d.c cVar) {
        if (cVar != null) {
            this.j.a(cVar);
            b(cVar);
            a((com.opos.mobad.template.d.b) cVar);
        }
    }

    @Override // com.opos.mobad.template.a
    public void a(com.opos.mobad.template.d.f fVar) {
        if (fVar == null) {
            com.opos.cmn.an.f.a.a("RewardOPTVideoTemplate", "data is null");
        } else {
            com.opos.mobad.template.d.c b = fVar.b();
            if (b != null && !TextUtils.isEmpty(b.M.f8865a)) {
                a(b);
                if (this.i == null) {
                    this.g.a(b.M.f8865a, false);
                    this.g.a(b.A == 1 ? 1.0f : 0.0f);
                }
                this.i = b;
                return;
            }
            com.opos.cmn.an.f.a.d("RewardOPTVideoTemplate", "render with data null");
        }
        a(1);
    }
}
