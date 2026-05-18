package com.opos.mobad.template.h;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.heytap.msp.mobad.api.R;
import com.opos.mobad.d.e.a;
import com.opos.mobad.template.a;
import com.opos.mobad.template.cmn.af;
import com.opos.mobad.template.h.x;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class aa extends com.opos.mobad.template.j.b {
    private int A;
    private com.opos.mobad.template.a.c B;
    private g C;
    private Runnable D;
    private com.opos.mobad.d.e.a E;
    private b F;
    private com.opos.mobad.template.cmn.baseview.f G;

    /* renamed from: a, reason: collision with root package name */
    private Bitmap f9353a;
    private int b;
    private int f;
    private int g;
    private Context h;
    private com.opos.mobad.d.a i;
    private com.opos.mobad.template.cmn.baseview.c j;
    private e k;
    private ab l;
    private x m;
    private t n;
    private u o;
    private com.opos.mobad.template.cmn.baseview.c p;
    private com.opos.mobad.template.cmn.baseview.c q;
    private Handler r;
    private com.opos.mobad.template.d.c s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private com.opos.mobad.template.e.c.a x;
    private boolean y;
    private boolean z;

    private aa(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2, boolean z) {
        super(i);
        this.f9353a = null;
        this.g = 0;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = true;
        this.y = false;
        this.z = false;
        this.A = 0;
        this.D = new Runnable() { // from class: com.opos.mobad.template.h.aa.1
            @Override // java.lang.Runnable
            public void run() {
                if (aa.this.n() == 8) {
                    return;
                }
                long f = aa.this.l.f();
                aa.this.c(f, aa.this.l.g());
                aa.this.a(f);
                if (aa.this.x != null && (aa.this.x instanceof com.opos.mobad.template.e.c.e)) {
                    if (aa.this.A == 3 && aa.this.x.e() && aa.this.x.c() != null && aa.this.x.c().getVisibility() != 0) {
                        aa.this.x.c().setVisibility(0);
                    }
                    if (aa.this.A == 13 && aa.this.x.e() && aa.this.x.c() != null && aa.this.x.c().getVisibility() != 8) {
                        aa.this.x.c().setVisibility(8);
                    }
                    aa.d(aa.this);
                }
                aa.this.r.postDelayed(this, 1000L);
            }
        };
        this.F = new b() { // from class: com.opos.mobad.template.h.aa.10
            @Override // com.opos.mobad.template.h.b
            public void a() {
                if (aa.this.s == null) {
                    return;
                }
                aa aaVar = aa.this;
                aaVar.a(aaVar.s, aa.this.l.b());
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void b(long j, long j2) {
                aa.this.b(j, j2);
                if (aa.this.n() != 8) {
                    aa.this.r.removeCallbacks(aa.this.D);
                    aa.this.r.post(aa.this.D);
                }
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void c(int i2) {
                aa.this.b(i2);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void d(long j, long j2) {
                if (j == 0) {
                    aa.this.r.removeCallbacks(aa.this.D);
                    aa.this.r.postDelayed(aa.this.D, 10L);
                    aa.this.c(0L, r3.l.g());
                    aa.this.r();
                }
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void e() {
                aa.this.a(new Callable<Boolean>() { // from class: com.opos.mobad.template.h.aa.10.1
                    @Override // java.util.concurrent.Callable
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Boolean call() throws Exception {
                        aa.this.u();
                        aa.this.t();
                        return Boolean.TRUE;
                    }
                });
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void f(View view, int[] iArr) {
                aa.this.i(view, iArr);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void g(View view, int[] iArr) {
                aa.this.g(view, iArr);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void h(View view, int[] iArr) {
                aa.this.h(view, iArr);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void i(View view, int[] iArr) {
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void j(View view, int[] iArr) {
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void l(View view, int[] iArr) {
                aa.this.k(view, iArr);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void a(int i2) {
                aa.this.a(i2);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void b(View view, int[] iArr) {
                aa.this.e(view, iArr);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void c(long j, long j2) {
                aa.this.a(j, j2);
                if (aa.this.n() != 8) {
                    aa.this.r.removeCallbacks(aa.this.D);
                }
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void d(View view, int[] iArr) {
                aa.this.f(view, iArr);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void e(View view, int[] iArr) {
                aa.this.a(view, iArr);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void a(int i2, int[] iArr) {
                aa.this.a(i2, iArr);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void b(Map<String, String> map) {
                if (aa.this.n() != 8) {
                    aa.this.r.removeCallbacks(aa.this.D);
                }
                aa.this.c(map);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void c(View view, int[] iArr) {
                aa.this.d(view, iArr);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void a(long j, long j2) {
                aa.this.o();
                aa.this.r.removeCallbacks(aa.this.D);
                aa.this.s();
                if (aa.this.x == null || !aa.this.x.e()) {
                    return;
                }
                if (aa.this.x instanceof com.opos.mobad.template.e.c.d) {
                    if (aa.this.s.J.containsKey("EXT_PARAM_KEY_SHOW_ENDPAGE")) {
                        String str = aa.this.s.J.get("EXT_PARAM_KEY_SHOW_ENDPAGE");
                        if (TextUtils.isEmpty(str) || !"1".equals(str)) {
                            return;
                        }
                        aa.this.x.f();
                        return;
                    }
                    return;
                }
                if (!(aa.this.x instanceof com.opos.mobad.template.e.c.e) || aa.this.x.c() == null || aa.this.x.c().getVisibility() == 8) {
                    return;
                }
                aa.this.x.c().setVisibility(8);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void b(int[] iArr) {
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void a(View view, int i2, boolean z2) {
                aa.this.a(view, i2, z2);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void a(View view, int[] iArr) {
                aa.this.j(view, iArr);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void a(View view, int[] iArr, boolean z2) {
                aa.this.a(view, iArr, z2);
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void a(Map<String, String> map) {
            }

            @Override // com.opos.mobad.template.a.InterfaceC0977a
            public void a(int[] iArr) {
                aa.this.b(iArr);
            }
        };
        this.G = new com.opos.mobad.template.cmn.baseview.f() { // from class: com.opos.mobad.template.h.aa.2
            @Override // com.opos.mobad.template.cmn.baseview.f
            public void a(View view, int i2, boolean z2) {
                com.opos.cmn.an.f.a.a("RewardVideoTemplate", "onMockEventIntercepted->clickMockEvent:" + i2 + ";disAllowClick:" + z2 + ";view:" + view.getClass().getName());
                aa.this.a(view, i2, z2);
            }
        };
        this.h = context;
        this.r = new Handler(Looper.getMainLooper());
        this.i = aVar2;
        boolean a2 = com.opos.mobad.d.c.b.a(this.h);
        this.v = a2;
        z = a2 ? true : z;
        this.w = z;
        a(z);
        a(aVar, z);
    }

    public static /* synthetic */ int d(aa aaVar) {
        int i = aaVar.A;
        aaVar.A = i + 1;
        return i;
    }

    @Override // com.opos.mobad.template.j.a
    public boolean g() {
        this.l.a();
        com.opos.mobad.template.e.c.a aVar = this.x;
        if (aVar == null || !(aVar instanceof com.opos.mobad.template.e.c.d)) {
            return true;
        }
        aVar.i();
        return true;
    }

    @Override // com.opos.mobad.template.j.a
    public void h() {
        com.opos.cmn.an.f.a.b("RewardVideoTemplate", "do End");
        this.l.d();
        e eVar = this.k;
        if (eVar != null) {
            eVar.a();
        }
        g gVar = this.C;
        if (gVar != null) {
            gVar.a();
        }
        this.r.removeCallbacks(this.D);
        com.opos.mobad.template.e.c.a aVar = this.x;
        if (aVar != null) {
            aVar.j();
        }
        com.opos.mobad.template.cmn.baseview.c cVar = this.j;
        if (cVar != null) {
            cVar.removeAllViews();
        }
    }

    public static aa a(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        return new aa(context, i, aVar, aVar2, true);
    }

    public static aa b(Context context, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        return new aa(context, i, aVar, aVar2, false);
    }

    private void p() {
        com.opos.mobad.template.cmn.baseview.b bVar = new com.opos.mobad.template.cmn.baseview.b(this.h);
        int a2 = com.opos.cmn.an.h.f.a.a(this.h, 28.0f);
        LinearLayout linearLayout = new LinearLayout(this.h);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, a2);
        layoutParams.leftMargin = com.opos.cmn.an.h.f.a.a(this.h, 16.0f);
        layoutParams.rightMargin = com.opos.cmn.an.h.f.a.a(this.h, 12.0f);
        layoutParams.weight = 1.0f;
        bVar.addView(linearLayout, layoutParams);
        t a3 = t.a(this.h);
        this.n = a3;
        a3.setId(View.generateViewId());
        linearLayout.addView(this.n, new LinearLayout.LayoutParams(-2, a2));
        this.m = x.a(this.h);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, a2);
        layoutParams2.rightMargin = this.f;
        bVar.addView(this.m, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = this.b;
        this.j.addView(bVar, layoutParams3);
    }

    private void q() {
        com.opos.mobad.template.cmn.baseview.c cVar = new com.opos.mobad.template.cmn.baseview.c(this.h);
        this.q = cVar;
        cVar.setId(View.generateViewId());
        this.j.addView(this.q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        u uVar = this.o;
        if (uVar == null) {
            return;
        }
        uVar.removeAllViews();
        this.j.removeView(this.o);
        this.o = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        com.opos.mobad.template.d.c cVar = this.s;
        if (cVar != null && cVar.F == 1) {
            this.m.b();
            return;
        }
        this.n.setVisibility(8);
        this.m.setVisibility(4);
        e eVar = this.k;
        if (eVar != null) {
            eVar.setVisibility(8);
        }
        g gVar = this.C;
        if (gVar != null) {
            gVar.setVisibility(8);
        }
        com.opos.mobad.template.a.c cVar2 = this.B;
        if (cVar2 != null) {
            cVar2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (this.E == null) {
            com.opos.mobad.d.e.a aVar = new com.opos.mobad.d.e.a(this.h);
            this.E = aVar;
            aVar.a(new a.InterfaceC0932a() { // from class: com.opos.mobad.template.h.aa.6
                @Override // com.opos.mobad.d.e.a.InterfaceC0932a
                public void a(boolean z) {
                    if (aa.this.s == null) {
                        return;
                    }
                    if (!z) {
                        aa.this.l();
                        return;
                    }
                    aa.this.a(aa.this.w ? com.opos.mobad.template.h.a(aa.this.x, aa.this.s) : com.opos.mobad.template.h.a(aa.this.x));
                    aa.this.k();
                    if (aa.this.x == null || !(aa.this.x instanceof com.opos.mobad.template.e.c.d) || aa.this.x.c() == null || aa.this.x.c().getVisibility() == 0) {
                        return;
                    }
                    aa.this.x.c().setVisibility(0);
                }
            });
            this.E.a(new a.c() { // from class: com.opos.mobad.template.h.aa.7
                @Override // com.opos.mobad.d.e.a.c
                public void a(boolean z, boolean z2) {
                    com.opos.cmn.an.f.a.b("RewardVideoTemplate", "onViewVisibleWithoutFocus: " + z + ", " + z2);
                    Map<String, String> a2 = com.opos.mobad.template.h.a(aa.this.x);
                    a2.put("isVisibleRect", String.valueOf(z));
                    a2.put("isAttached", String.valueOf(z2));
                    aa.this.b(a2);
                }
            }, c());
        }
        if (this.j.indexOfChild(this.E) < 0) {
            this.j.addView(this.E, new RelativeLayout.LayoutParams(0, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        e eVar = this.k;
        if (eVar != null) {
            eVar.setVisibility(0);
        }
        g gVar = this.C;
        if (gVar != null) {
            gVar.setVisibility(0);
        }
        this.n.setVisibility(0);
    }

    @Override // com.opos.mobad.template.a
    public View c() {
        return this.j;
    }

    @Override // com.opos.mobad.template.j.a
    public boolean f() {
        com.opos.cmn.an.f.a.b("RewardVideoTemplate", "start countdown...");
        this.l.c();
        com.opos.mobad.template.e.c.a aVar = this.x;
        if (aVar == null || !(aVar instanceof com.opos.mobad.template.e.c.d)) {
            return true;
        }
        aVar.h();
        return true;
    }

    private void b(com.opos.mobad.d.d.a aVar, boolean z) {
        c(aVar, z);
        p();
    }

    private void c(int i) {
        int a2;
        int i2;
        if (!this.z) {
            if (i == 2) {
                com.opos.mobad.template.d.a aVar = this.s.u;
                boolean z = (aVar == null || TextUtils.isEmpty(aVar.f8863a) || TextUtils.isEmpty(aVar.b)) ? false : true;
                if (z) {
                    com.opos.mobad.template.a.c cVar = new com.opos.mobad.template.a.c(this.h, Color.parseColor("#66FFFFFF"));
                    this.B = cVar;
                    cVar.setId(View.generateViewId());
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams.addRule(5);
                    layoutParams.addRule(12);
                    layoutParams.topMargin = com.opos.cmn.an.h.f.a.a(this.h, 8.0f);
                    this.B.setGravity(3);
                    this.q.addView(this.B, layoutParams);
                    i2 = 198;
                } else {
                    i2 = 176;
                }
                this.C = g.a(this.h, this.i);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.h, 144.0f));
                if (z) {
                    layoutParams2.addRule(2, this.B.getId());
                } else {
                    layoutParams2.addRule(12);
                }
                this.q.addView(this.C, layoutParams2);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.h, i2));
                layoutParams3.addRule(12);
                layoutParams3.addRule(14);
                int a3 = com.opos.cmn.an.h.f.a.a(this.h, 16.0f);
                this.q.setPadding(a3, 0, a3, a3 * 2);
                this.j.updateViewLayout(this.q, layoutParams3);
            } else {
                this.k = e.a(this.h, this.w, true, this.i);
                int a4 = this.w ? -1 : com.opos.cmn.an.h.f.a.a(this.h, 360.0f);
                this.q.addView(this.k, new RelativeLayout.LayoutParams(a4, -1));
                int a5 = com.opos.cmn.an.h.f.a.a(this.h, 62.0f);
                if (this.v || this.w) {
                    this.k.setBackgroundResource(R.drawable.opos_mobad_drawable_reward_no_radius_bottom_bg);
                    a2 = 0;
                } else {
                    a2 = com.opos.cmn.an.h.f.a.a(this.h, 16.0f);
                    a5 = a5 + a2 + com.opos.cmn.an.h.f.a.a(this.h, 4.0f);
                }
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(a4, a5);
                layoutParams4.addRule(12);
                layoutParams4.addRule(14);
                this.q.setPadding(0, 0, 0, a2);
                this.j.updateViewLayout(this.q, layoutParams4);
            }
            this.z = true;
        }
        com.opos.mobad.template.a.c cVar2 = this.B;
        if (cVar2 != null) {
            com.opos.mobad.template.d.a aVar2 = this.s.u;
            cVar2.a(aVar2.f8863a, aVar2.b);
            this.B.a(this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        com.opos.mobad.template.d.c cVar = this.s;
        if (cVar == null || this.u) {
            return;
        }
        long j2 = cVar.C;
        if (j2 <= 0 || j >= j2) {
            this.u = true;
            this.m.a();
        }
    }

    private void b(com.opos.mobad.template.d.c cVar) {
        this.k.a(cVar.k, cVar.j, cVar.b, cVar.f8864a, this.i);
        this.k.a(cVar.p, cVar.q, cVar.e, cVar.g, cVar.f, cVar.h, cVar.i);
        this.k.a(cVar);
        com.opos.mobad.template.d.e eVar = cVar.k;
        if (eVar == null || TextUtils.isEmpty(eVar.f8865a)) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.l.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.q.getLayoutParams();
            if (this.w) {
                layoutParams.bottomMargin = com.opos.cmn.an.h.f.a.a(this.h, 66.0f);
                layoutParams2.height = com.opos.cmn.an.h.f.a.a(this.h, 66.0f);
                return;
            }
            layoutParams2.height = com.opos.cmn.an.h.f.a.a(this.h, 82.0f);
            com.opos.mobad.template.e.c.a aVar = this.x;
            if (aVar == null || !(aVar instanceof com.opos.mobad.template.e.c.e) || !aVar.e() || this.x.c() == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.x.c().getLayoutParams();
            int b = com.opos.cmn.an.h.f.a.b(this.h);
            if (b > 0) {
                layoutParams3.height = b - layoutParams2.height;
            } else {
                layoutParams3.height = -2;
                layoutParams3.topMargin = com.opos.cmn.an.h.f.a.a(this.h, 13.0f);
            }
        }
    }

    private void c(com.opos.mobad.d.d.a aVar, boolean z) {
        this.p = new com.opos.mobad.template.cmn.baseview.c(this.h);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.l = ab.a(this.h, aVar);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        if (z) {
            layoutParams2.bottomMargin = com.opos.cmn.an.h.f.a.a(this.h, 62.0f);
        }
        if (z && !this.v) {
            layoutParams2.topMargin = com.opos.cmn.an.h.f.a.a(this.h, 94.0f);
            aVar.c(1);
        }
        this.p.addView(this.l, layoutParams2);
        this.j.addView(this.p, layoutParams);
    }

    private void a(com.opos.mobad.d.d.a aVar, boolean z) {
        this.j = new com.opos.mobad.template.cmn.baseview.c(this.h);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.j.setId(View.generateViewId());
        this.j.setBackgroundColor(Color.parseColor("#000000"));
        this.j.setLayoutParams(layoutParams);
        this.j.setVisibility(8);
        b(aVar, z);
        q();
        b(z);
        com.opos.mobad.template.cmn.p pVar = new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.h.aa.4
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                aa.this.h(view, iArr);
            }
        };
        this.j.setOnClickListener(pVar);
        this.j.setOnTouchListener(pVar);
        this.j.a(new com.opos.mobad.template.cmn.baseview.f() { // from class: com.opos.mobad.template.h.aa.5
            @Override // com.opos.mobad.template.cmn.baseview.f
            public void a(View view, int i, boolean z2) {
                com.opos.cmn.an.f.a.a("RewardVideoTemplate", "onMockEventIntercepted->clickMockEvent:" + i + ";disAllowClick:" + z2 + ";view:" + view.getClass().getName());
                aa.this.a(view, i, z2);
            }
        });
        if (Build.VERSION.SDK_INT >= 29) {
            this.j.setForceDarkAllowed(false);
        }
    }

    private void b(boolean z) {
        this.o = z ? u.a(this.h) : u.b(this.h);
        this.j.addView(this.o, new RelativeLayout.LayoutParams(-1, -1));
    }

    private void c(com.opos.mobad.template.d.c cVar) {
        this.n.a(cVar.q, cVar.B);
        this.m.a(cVar.A);
    }

    @Override // com.opos.mobad.template.j.a, com.opos.mobad.template.a
    public void a(a.InterfaceC0977a interfaceC0977a) {
        super.a(interfaceC0977a);
        this.m.a(this.F);
        this.l.a(this.F);
        this.n.a(this.F);
        u uVar = this.o;
        if (uVar != null) {
            uVar.a(this.F);
        }
        this.m.a(new x.a() { // from class: com.opos.mobad.template.h.aa.3
            @Override // com.opos.mobad.template.h.x.a
            public void a(int i) {
                aa.this.l.a(i);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        if (r6.x.c() != null) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.opos.mobad.template.d.b r7) {
        /*
            r6 = this;
            boolean r0 = r6.y
            if (r0 != 0) goto Lcc
            com.opos.mobad.template.e.a.i r0 = com.opos.mobad.template.e.a.i.a()
            android.content.Context r1 = r6.h
            int r2 = r6.e()
            com.opos.mobad.template.e.a r3 = r7.L
            com.opos.mobad.template.e.c.a r0 = r0.a(r1, r2, r3)
            r6.x = r0
            if (r0 != 0) goto L19
            return
        L19:
            com.opos.mobad.template.h.aa$8 r1 = new com.opos.mobad.template.h.aa$8
            r1.<init>()
            r0.a(r1)
            com.opos.mobad.template.e.c.a r0 = r6.x
            boolean r1 = r0 instanceof com.opos.mobad.template.e.c.e
            r2 = 14
            if (r1 == 0) goto L7b
            boolean r0 = r6.w
            r1 = -2
            if (r0 == 0) goto L39
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            r0.<init>(r1, r1)
            r1 = 13
            r0.addRule(r1)
            goto L63
        L39:
            android.content.Context r0 = r6.h
            int r0 = com.opos.cmn.an.h.f.a.b(r0)
            if (r0 <= 0) goto L51
            android.widget.RelativeLayout$LayoutParams r3 = new android.widget.RelativeLayout$LayoutParams
            android.content.Context r4 = r6.h
            r5 = 1119354880(0x42b80000, float:92.0)
            int r4 = com.opos.cmn.an.h.f.a.a(r4, r5)
            int r0 = r0 - r4
            r3.<init>(r1, r0)
            r0 = r3
            goto L60
        L51:
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            r0.<init>(r1, r1)
            android.content.Context r1 = r6.h
            r3 = 1090519040(0x41000000, float:8.0)
            int r1 = com.opos.cmn.an.h.f.a.a(r1, r3)
            r0.topMargin = r1
        L60:
            r0.addRule(r2)
        L63:
            com.opos.mobad.template.e.c.a r1 = r6.x
            boolean r1 = r1.e()
            if (r1 == 0) goto Lc9
            com.opos.mobad.template.e.c.a r1 = r6.x
            android.view.View r1 = r1.c()
            if (r1 == 0) goto Lc9
            com.opos.mobad.template.e.c.a r1 = r6.x
            com.opos.mobad.template.cmn.baseview.f r2 = r6.G
            r1.a(r2)
            goto Lbe
        L7b:
            boolean r0 = r0 instanceof com.opos.mobad.template.e.c.d
            if (r0 == 0) goto Lc9
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            android.content.Context r1 = r6.h
            r3 = 1110966272(0x42380000, float:46.0)
            int r1 = com.opos.cmn.an.h.f.a.a(r1, r3)
            r3 = -1
            r0.<init>(r3, r1)
            boolean r1 = r6.w
            if (r1 == 0) goto L9c
            android.content.Context r1 = r6.h
            r3 = 1102577664(0x41b80000, float:23.0)
        L95:
            int r1 = com.opos.cmn.an.h.f.a.a(r1, r3)
            r0.bottomMargin = r1
            goto La1
        L9c:
            android.content.Context r1 = r6.h
            r3 = 1093664768(0x41300000, float:11.0)
            goto L95
        La1:
            com.opos.mobad.template.cmn.baseview.c r1 = r6.q
            int r1 = r1.getId()
            r3 = 2
            r0.addRule(r3, r1)
            r0.addRule(r2)
            com.opos.mobad.template.e.c.a r1 = r6.x
            boolean r1 = r1.e()
            if (r1 == 0) goto Lc9
            com.opos.mobad.template.e.c.a r1 = r6.x
            android.view.View r1 = r1.c()
            if (r1 == 0) goto Lc9
        Lbe:
            com.opos.mobad.template.cmn.baseview.c r1 = r6.j
            com.opos.mobad.template.e.c.a r2 = r6.x
            android.view.View r2 = r2.c()
            r1.addView(r2, r0)
        Lc9:
            r0 = 1
            r6.y = r0
        Lcc:
            com.opos.mobad.template.e.c.a r0 = r6.x
            if (r0 == 0) goto Ld7
            com.opos.mobad.template.e.b.a r7 = com.opos.mobad.template.e.b.a.a(r7)
            r0.a(r7)
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.template.h.aa.a(com.opos.mobad.template.d.b):void");
    }

    private void a(com.opos.mobad.template.d.c cVar) {
        c(cVar);
        if (this.g == 2) {
            this.C.a(cVar);
            this.C.a(this.F);
        } else {
            e eVar = this.k;
            if (eVar != null) {
                eVar.a(this.F);
                b(cVar);
            }
        }
        a((com.opos.mobad.template.d.b) cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.opos.mobad.template.d.c cVar, com.opos.mobad.d.d.a aVar) {
        if (this.f9353a != null) {
            this.p.setBackground(new BitmapDrawable(this.f9353a));
        } else {
            af.a(aVar, cVar.M.f8865a, new af.a() { // from class: com.opos.mobad.template.h.aa.9
                @Override // com.opos.mobad.template.cmn.af.a
                public void a() {
                }

                @Override // com.opos.mobad.template.cmn.af.a
                public void a(Bitmap bitmap) {
                    if (aa.this.n() == 8) {
                        return;
                    }
                    aa aaVar = aa.this;
                    aaVar.f9353a = com.opos.mobad.template.cmn.f.a(aaVar.h, bitmap, 75, 0.25f, 56.0f);
                    com.opos.mobad.d.c.c.c(new Runnable() { // from class: com.opos.mobad.template.h.aa.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (aa.this.n() == 8) {
                                return;
                            }
                            aa.this.p.setBackground(new BitmapDrawable(aa.this.f9353a));
                        }
                    });
                }
            });
        }
    }

    @Override // com.opos.mobad.template.a
    public void a(com.opos.mobad.template.d.f fVar) {
        if (fVar == null) {
            com.opos.cmn.an.f.a.a("RewardVideoTemplate", "data is null");
        } else {
            com.opos.mobad.template.d.c b = fVar.b();
            if (b != null) {
                if (!TextUtils.isEmpty(b.M.f8865a) && this.s == null) {
                    this.l.a(b);
                }
                this.s = b;
                com.opos.mobad.template.cmn.baseview.c cVar = this.j;
                if (cVar != null && cVar.getVisibility() != 0) {
                    this.j.setVisibility(0);
                }
                if (this.w && com.opos.mobad.template.h.a(b)) {
                    this.g = 2;
                    c(2);
                } else {
                    c(0);
                }
                a(b);
                return;
            }
            com.opos.cmn.an.f.a.d("RewardVideoTemplate", "render with data null");
        }
        a(1);
    }

    private void a(boolean z) {
        Context context;
        float f = 16.0f;
        if (z) {
            this.b = com.opos.cmn.an.h.f.a.a(this.h, 49.0f);
            context = this.h;
        } else {
            this.b = com.opos.cmn.an.h.f.a.a(this.h, 16.0f);
            context = this.h;
            f = 24.0f;
        }
        this.f = com.opos.cmn.an.h.f.a.a(context, f);
    }
}
