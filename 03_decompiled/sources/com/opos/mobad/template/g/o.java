package com.opos.mobad.template.g;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.heytap.msp.mobad.api.R;
import com.opos.mobad.d.e.a;
import com.opos.mobad.template.a;
import com.opos.mobad.template.cmn.aa;
import com.opos.mobad.template.g.ab;
import com.opos.mobad.template.g.ae;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o implements com.opos.mobad.template.a {
    private int b;
    private int e;
    private int f;
    private af g;
    private TextView h;
    private Context i;
    private a.InterfaceC0977a j;
    private int k;
    private ad l;
    private com.opos.mobad.template.cmn.w m;
    private RelativeLayout n;
    private s o;
    private ae p;
    private com.opos.mobad.template.cmn.aa q;
    private com.opos.mobad.d.a r;
    private com.opos.mobad.template.d.c t;
    private com.opos.mobad.template.e.c.a v;
    private com.opos.mobad.template.cmn.w x;
    private boolean y;

    /* renamed from: a, reason: collision with root package name */
    private volatile boolean f9270a = false;
    private int c = 328;
    private int d = 258;
    private boolean u = false;
    private boolean w = false;
    private Runnable z = new Runnable() { // from class: com.opos.mobad.template.g.o.1
        @Override // java.lang.Runnable
        public void run() {
            if (o.this.f9270a) {
                return;
            }
            int g = o.this.p.g();
            int h = o.this.p.h();
            if (o.this.j != null) {
                o.this.j.d(g, h);
            }
            o.this.p.f();
            o.this.s.postDelayed(this, 500L);
        }
    };
    private Handler s = new Handler(Looper.getMainLooper());

    private o(Context context, am amVar, int i, int i2, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        this.i = context;
        this.k = i2;
        this.r = aVar2;
        this.b = i;
        f();
        a(amVar, aVar);
        k();
        j();
    }

    public static o a(Context context, am amVar, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        return new o(context, amVar, 2, i, aVar, aVar2);
    }

    private void g() {
        TextView textView = new TextView(this.i);
        this.h = textView;
        textView.setTextColor(this.i.getResources().getColor(R.color.opos_mobad_description_color));
        this.h.setTextSize(1, 12.0f);
        this.h.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
        this.h.setSingleLine(true);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        this.h.setGravity(3);
        layoutParams.leftMargin = com.opos.cmn.an.h.f.a.a(this.i, 16.0f);
        layoutParams.rightMargin = com.opos.cmn.an.h.f.a.a(this.i, 48.0f);
        layoutParams.bottomMargin = com.opos.cmn.an.h.f.a.a(this.i, 8.0f);
        layoutParams.addRule(12);
        this.h.setVisibility(4);
        this.n.addView(this.h, layoutParams);
    }

    private void i() {
        this.o = this.b == 2 ? s.a(this.i, 2, true, this.r, true) : s.a(this.i, 2, false, this.r, true);
        this.o.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f, com.opos.cmn.an.h.f.a.a(this.i, 74.0f));
        this.o.setVisibility(4);
        this.m.addView(this.o, layoutParams);
    }

    private void j() {
        com.opos.mobad.d.e.a aVar = new com.opos.mobad.d.e.a(this.i);
        aVar.a(new a.InterfaceC0932a() { // from class: com.opos.mobad.template.g.o.7
            @Override // com.opos.mobad.d.e.a.InterfaceC0932a
            public void a(boolean z) {
                if (o.this.t == null) {
                    return;
                }
                if (z && !o.this.u) {
                    o.this.u = true;
                    if (o.this.j != null) {
                        o.this.j.a(com.opos.mobad.template.h.a(o.this.v));
                    }
                    if (o.this.v != null && o.this.v.c() != null) {
                        o.this.v.c().setVisibility(0);
                    }
                }
                com.opos.cmn.an.f.a.b("BlockBigImageVideo2", "BlockBigImageVideo2 onWindowVisibilityChanged：" + z);
                if (o.this.y) {
                    if (z) {
                        o.this.p.d();
                    } else {
                        o.this.p.e();
                    }
                }
            }
        });
        aVar.a(new a.c() { // from class: com.opos.mobad.template.g.o.8
            @Override // com.opos.mobad.d.e.a.c
            public void a(boolean z, boolean z2) {
                if (o.this.t == null) {
                    return;
                }
                if (o.this.j != null) {
                    Map<String, String> a2 = com.opos.mobad.template.h.a(o.this.v);
                    a2.put("isVisibleRect", String.valueOf(z));
                    a2.put("isAttached", String.valueOf(z2));
                    o.this.j.a(a2);
                }
                com.opos.cmn.an.f.a.b("BlockBigImageVideo2", "BlockBigImageVideo2 onViewVisibleWithoutFocus：" + z + ", " + z2);
            }
        }, c());
        this.m.addView(aVar, new RelativeLayout.LayoutParams(0, 0));
    }

    private void k() {
        this.n.setVisibility(0);
        this.o.setVisibility(0);
        ad adVar = this.l;
        if (adVar != null) {
            adVar.setVisibility(0);
        }
        af afVar = this.g;
        if (afVar != null) {
            afVar.setVisibility(0);
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    private boolean l() {
        return this.b == 3;
    }

    @Override // com.opos.mobad.template.a
    public View c() {
        return this.q;
    }

    @Override // com.opos.mobad.template.a
    public int e() {
        return this.k;
    }

    public static o b(Context context, am amVar, int i, com.opos.mobad.d.d.a aVar, com.opos.mobad.d.a aVar2) {
        return new o(context, amVar, 3, i, aVar, aVar2);
    }

    private void f() {
        this.c = com.opos.cmn.an.h.f.a.a(this.i, 328.0f);
        this.d = com.opos.cmn.an.h.f.a.a(this.i, 258.0f);
        this.e = com.opos.cmn.an.h.f.a.a(this.i, 258.0f);
        this.f = this.c;
    }

    private void h() {
        this.g = af.a(this.i, 15);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(15);
        this.g.setVisibility(4);
        com.opos.mobad.template.cmn.w wVar = new com.opos.mobad.template.cmn.w(this.i);
        this.x = wVar;
        wVar.a(com.opos.cmn.an.h.f.a.a(this.i, 14.0f));
        this.x.setId(View.generateViewId());
        this.x.setBackgroundColor(Color.parseColor("#8A42464C"));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.i, 44.0f), com.opos.cmn.an.h.f.a.a(this.i, 28.0f));
        layoutParams2.addRule(9);
        layoutParams2.addRule(10);
        layoutParams2.topMargin = com.opos.cmn.an.h.f.a.a(this.i, 12.0f);
        layoutParams2.leftMargin = com.opos.cmn.an.h.f.a.a(this.i, 12.0f);
        this.x.addView(this.g, layoutParams);
        this.x.setLayoutParams(layoutParams2);
        this.n.addView(this.x);
    }

    @Override // com.opos.mobad.template.a
    public void a() {
        if (this.f9270a) {
            com.opos.cmn.an.f.a.b("BlockBigImageVideo2", "current state has stop mDestroy = " + this.f9270a);
            return;
        }
        this.p.a();
        com.opos.mobad.template.e.c.a aVar = this.v;
        if (aVar != null) {
            aVar.i();
        }
    }

    @Override // com.opos.mobad.template.a
    public void d() {
        com.opos.cmn.an.f.a.b("BlockBigImageVideo2", "destroy");
        this.f9270a = true;
        this.p.c();
        this.t = null;
        this.s.removeCallbacks(this.z);
        com.opos.mobad.template.e.c.a aVar = this.v;
        if (aVar != null) {
            aVar.j();
        }
        com.opos.mobad.template.cmn.aa aaVar = this.q;
        if (aaVar != null) {
            aaVar.removeAllViews();
        }
    }

    private void a(com.opos.mobad.d.d.a aVar) {
        RelativeLayout relativeLayout = new RelativeLayout(this.i);
        this.n = relativeLayout;
        relativeLayout.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.c, this.d);
        this.n.setVisibility(4);
        if (this.n != null) {
            layoutParams.addRule(3, this.o.getId());
        }
        this.m.addView(this.n, layoutParams);
        b(aVar);
        g();
        h();
        com.opos.mobad.template.cmn.w wVar = new com.opos.mobad.template.cmn.w(this.i);
        wVar.setId(View.generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        layoutParams2.addRule(12);
        a(wVar);
        this.n.addView(wVar, layoutParams2);
    }

    @Override // com.opos.mobad.template.a
    public void b() {
        com.opos.cmn.an.f.a.b("BlockBigImageVideo2", "start countdown...");
        if (this.f9270a) {
            com.opos.cmn.an.f.a.b("BlockBigImageVideo2", "error state mDestroy " + this.f9270a);
            return;
        }
        this.p.b();
        com.opos.mobad.template.e.c.a aVar = this.v;
        if (aVar != null) {
            aVar.h();
        }
    }

    private void b(com.opos.mobad.d.d.a aVar) {
        this.p = ae.a(this.i, this.c, this.d, aVar);
        this.n.addView(this.p, new RelativeLayout.LayoutParams(this.c, this.d));
        this.p.a(new ae.a() { // from class: com.opos.mobad.template.g.o.6
            @Override // com.opos.mobad.template.g.ae.a
            public void a() {
                o.this.s.removeCallbacks(o.this.z);
                o.this.s.postDelayed(o.this.z, 500L);
            }

            @Override // com.opos.mobad.template.g.ae.a
            public void b() {
                o.this.s.removeCallbacks(o.this.z);
            }
        });
    }

    @Override // com.opos.mobad.template.a
    public void a(a.InterfaceC0977a interfaceC0977a) {
        this.j = interfaceC0977a;
        this.o.a(interfaceC0977a);
        this.p.a(interfaceC0977a);
        this.g.a(interfaceC0977a);
        this.g.a(new ab.a() { // from class: com.opos.mobad.template.g.o.3
            @Override // com.opos.mobad.template.g.ab.a
            public void a(int i) {
                o.this.p.a(i);
            }
        });
        ad adVar = this.l;
        if (adVar != null) {
            adVar.a(interfaceC0977a);
        }
    }

    private void a(com.opos.mobad.template.cmn.w wVar) {
        this.l = ad.a(this.i, 9, this.r);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = com.opos.cmn.an.h.f.a.a(this.i, 12.0f);
        this.l.setId(View.generateViewId());
        this.l.setVisibility(4);
        wVar.addView(this.l, layoutParams);
    }

    private void b(com.opos.mobad.template.d.c cVar) {
        s sVar = this.o;
        if (sVar != null) {
            sVar.a(cVar, this.r, this.f9270a);
        }
        af afVar = this.g;
        if (afVar != null) {
            afVar.a(cVar.A);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004d, code lost:
    
        if (r3 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x007f, code lost:
    
        r3.addView(r7.v.c(), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        if (r3 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.opos.mobad.template.d.b r8) {
        /*
            r7 = this;
            boolean r0 = r7.w
            if (r0 != 0) goto Ld6
            com.opos.mobad.template.e.a.i r0 = com.opos.mobad.template.e.a.i.a()
            android.content.Context r1 = r7.i
            int r2 = r7.e()
            com.opos.mobad.template.e.a r3 = r8.L
            com.opos.mobad.template.e.c.a r0 = r0.a(r1, r2, r3)
            r7.v = r0
            if (r0 != 0) goto L19
            return
        L19:
            com.opos.mobad.template.g.o$2 r1 = new com.opos.mobad.template.g.o$2
            r1.<init>()
            r0.a(r1)
            boolean r0 = r7.l()
            r1 = 10
            r2 = 9
            r3 = -2
            r4 = 1094713344(0x41400000, float:12.0)
            if (r0 == 0) goto L50
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            r0.<init>(r3, r3)
            android.content.Context r3 = r7.i
            int r3 = com.opos.cmn.an.h.f.a.a(r3, r4)
            r0.leftMargin = r3
            android.content.Context r3 = r7.i
            int r3 = com.opos.cmn.an.h.f.a.a(r3, r4)
            r0.topMargin = r3
            com.opos.mobad.template.e.c.a r3 = r7.v
            android.view.View r3 = r3.c()
            if (r3 == 0) goto L88
            android.widget.RelativeLayout r3 = r7.n
            if (r3 == 0) goto L88
            goto L7f
        L50:
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            android.content.Context r5 = r7.i
            r6 = 1105199104(0x41e00000, float:28.0)
            int r5 = com.opos.cmn.an.h.f.a.a(r5, r6)
            r0.<init>(r3, r5)
            r0.addRule(r2)
            r0.addRule(r1)
            android.content.Context r3 = r7.i
            int r3 = com.opos.cmn.an.h.f.a.a(r3, r4)
            r0.topMargin = r3
            android.content.Context r3 = r7.i
            int r3 = com.opos.cmn.an.h.f.a.a(r3, r4)
            r0.leftMargin = r3
            com.opos.mobad.template.e.c.a r3 = r7.v
            android.view.View r3 = r3.c()
            if (r3 == 0) goto L88
            android.widget.RelativeLayout r3 = r7.n
            if (r3 == 0) goto L88
        L7f:
            com.opos.mobad.template.e.c.a r5 = r7.v
            android.view.View r5 = r5.c()
            r3.addView(r5, r0)
        L88:
            com.opos.mobad.template.e.c.a r0 = r7.v
            android.view.View r0 = r0.c()
            r3 = 1
            if (r0 == 0) goto Ld4
            com.opos.mobad.template.cmn.w r0 = r7.x
            if (r0 == 0) goto Ld4
            com.opos.mobad.template.e.c.a r0 = r7.v
            android.view.View r0 = r0.c()
            int r5 = android.view.View.generateViewId()
            r0.setId(r5)
            com.opos.mobad.template.cmn.w r0 = r7.x
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.RelativeLayout$LayoutParams r0 = (android.widget.RelativeLayout.LayoutParams) r0
            r0.removeRule(r2)
            r0.removeRule(r1)
            com.opos.mobad.template.e.c.a r1 = r7.v
            android.view.View r1 = r1.c()
            int r1 = r1.getId()
            r0.addRule(r3, r1)
            android.content.Context r1 = r7.i
            r2 = 1090519040(0x41000000, float:8.0)
            int r1 = com.opos.cmn.an.h.f.a.a(r1, r2)
            r0.leftMargin = r1
            android.content.Context r1 = r7.i
            int r1 = com.opos.cmn.an.h.f.a.a(r1, r4)
            r0.topMargin = r1
            com.opos.mobad.template.cmn.w r1 = r7.x
            r1.setLayoutParams(r0)
        Ld4:
            r7.w = r3
        Ld6:
            com.opos.mobad.template.e.c.a r0 = r7.v
            if (r0 == 0) goto Le1
            com.opos.mobad.template.e.b.a r8 = com.opos.mobad.template.e.b.a.a(r8)
            r0.a(r8)
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.template.g.o.a(com.opos.mobad.template.d.b):void");
    }

    private void a(com.opos.mobad.template.d.c cVar) {
        b(cVar);
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(cVar.f8864a);
        }
    }

    @Override // com.opos.mobad.template.a
    public void a(com.opos.mobad.template.d.f fVar) {
        a.InterfaceC0977a interfaceC0977a;
        com.opos.mobad.template.d.c b = fVar.b();
        if (b == null) {
            com.opos.cmn.an.f.a.d("", "render with data null");
            a.InterfaceC0977a interfaceC0977a2 = this.j;
            if (interfaceC0977a2 != null) {
                interfaceC0977a2.a(1);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(b.M.f8865a) && this.t == null) {
            this.p.a(b);
        }
        if (this.t == null && (interfaceC0977a = this.j) != null) {
            interfaceC0977a.e();
        }
        this.t = b;
        this.y = ak.a(b);
        com.opos.mobad.template.cmn.aa aaVar = this.q;
        if (aaVar != null && aaVar.getVisibility() != 0) {
            this.q.setVisibility(0);
        }
        com.opos.mobad.template.cmn.w wVar = this.m;
        if (wVar != null && wVar.getVisibility() != 0) {
            this.m.setVisibility(0);
        }
        a(b);
        a((com.opos.mobad.template.d.b) b);
    }

    private void a(am amVar, com.opos.mobad.d.d.a aVar) {
        if (amVar == null) {
            amVar = am.a(this.i);
        }
        Context context = this.i;
        int i = amVar.f9151a;
        int i2 = amVar.b;
        int i3 = this.c;
        this.q = new com.opos.mobad.template.cmn.aa(context, new aa.a(i, i2, i3, i3 / this.e));
        com.opos.mobad.template.cmn.w wVar = new com.opos.mobad.template.cmn.w(this.i);
        this.m = wVar;
        wVar.a(com.opos.cmn.an.h.f.a.a(this.i, 14.0f));
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(this.c, this.e);
        layoutParams.width = this.c;
        layoutParams.height = this.e;
        this.m.setId(View.generateViewId());
        this.m.setBackgroundColor(this.i.getResources().getColor(R.color.opos_mobad_root_bg_color));
        this.m.setLayoutParams(layoutParams);
        this.m.setVisibility(8);
        this.q.addView(this.m, layoutParams);
        this.q.setLayoutParams(layoutParams);
        i();
        a(aVar);
        com.opos.mobad.template.cmn.p.a(this.m, new com.opos.mobad.template.cmn.p() { // from class: com.opos.mobad.template.g.o.4
            @Override // com.opos.mobad.template.cmn.p
            public void b(View view, int[] iArr) {
                if (o.this.j != null) {
                    o.this.j.h(view, iArr);
                }
            }
        });
        this.m.a(new com.opos.mobad.template.cmn.baseview.f() { // from class: com.opos.mobad.template.g.o.5
            @Override // com.opos.mobad.template.cmn.baseview.f
            public void a(View view, int i4, boolean z) {
                Log.e("BlockBigImageVideo2", "onMockEventIntercepted->clickMockEvent:" + i4 + ";disAllowClick:" + z + ";view:" + view.getClass().getName());
                if (o.this.j != null) {
                    o.this.j.a(view, i4, z);
                }
            }
        });
    }
}
