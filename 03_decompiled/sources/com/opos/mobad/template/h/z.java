package com.opos.mobad.template.h;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.opos.mobad.template.a;
import com.opos.mobad.template.cmn.af;
import com.opos.mobad.template.h.a;
import com.opos.mobad.template.h.x;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class z extends com.opos.mobad.template.cmn.baseview.c implements a {
    private boolean A;
    private View B;
    private Bitmap C;
    private View D;
    private AnimatorSet E;
    private ProgressBar F;
    private com.opos.mobad.template.cmn.q G;
    private Runnable H;

    /* renamed from: a, reason: collision with root package name */
    protected Context f9483a;
    protected com.opos.mobad.d.a b;
    protected a.InterfaceC0977a c;
    protected a.InterfaceC0994a d;
    protected com.opos.mobad.d.d.a e;
    protected com.opos.mobad.template.cmn.baseview.b f;
    protected RelativeLayout g;
    protected com.opos.mobad.template.d.c h;
    protected View i;
    protected t j;
    protected LinearLayout.LayoutParams l;
    protected LinearLayout m;
    protected x n;
    protected LinearLayout.LayoutParams o;
    protected d p;
    protected RelativeLayout q;
    protected boolean r;
    public boolean s;
    protected u t;
    protected int u;
    protected RelativeLayout v;
    protected View w;
    protected boolean x;
    protected com.opos.mobad.template.cmn.p y;
    private Handler z;

    /* renamed from: com.opos.mobad.template.h.z$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9488a;

        static {
            int[] iArr = new int[com.opos.mobad.template.cmn.t.values().length];
            f9488a = iArr;
            try {
                iArr[com.opos.mobad.template.cmn.t.RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9488a[com.opos.mobad.template.cmn.t.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9488a[com.opos.mobad.template.cmn.t.PAUSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9488a[com.opos.mobad.template.cmn.t.COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9488a[com.opos.mobad.template.cmn.t.RENDERFIRSTFRAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9488a[com.opos.mobad.template.cmn.t.BUFFERINGSTART.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9488a[com.opos.mobad.template.cmn.t.BUFFERINGEND.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public z(Context context, com.opos.mobad.d.a aVar, com.opos.mobad.d.d.a aVar2, boolean z) {
        this(context, aVar, aVar2, z, 0);
    }

    private void h() {
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View view = new View(this.f9483a);
        this.D = view;
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.D);
        this.g = new RelativeLayout(this.f9483a);
        this.g.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        f();
        b();
        this.q = new RelativeLayout(this.f9483a);
        addView(this.q, new RelativeLayout.LayoutParams(-1, -1));
        i();
        d();
        int i = this.u;
        if (i == 2 || i == 3) {
            e();
        }
        if (this.u == 3) {
            a((RelativeLayout) this);
        }
    }

    private void i() {
        this.B = new ProgressBar(this.f9483a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f9483a, 20.0f), com.opos.cmn.an.h.f.a.a(this.f9483a, 29.0f));
        layoutParams.addRule(13);
        this.B.setVisibility(0);
        addView(this.B, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j() {
        if (0 == this.e.c()) {
            return 0;
        }
        return (int) Math.min(100L, Math.max(0L, (this.e.d() * 100) / this.e.c()));
    }

    @Override // com.opos.mobad.template.h.a
    public View a() {
        return this;
    }

    @Override // com.opos.mobad.template.h.a
    public a b_(com.opos.mobad.template.cmn.baseview.f fVar) {
        a(fVar);
        return this;
    }

    public void e() {
        com.opos.mobad.template.cmn.m.a(this.f9483a, this, true);
    }

    public void f() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f9483a);
        this.g = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        View view = new View(this.f9483a);
        this.w = view;
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        int alphaComponent = ColorUtils.setAlphaComponent(-16777216, 76);
        this.w.setBackgroundColor(alphaComponent);
        this.g.addView(this.w);
        com.opos.mobad.d.d.a aVar = this.e;
        if (aVar != null) {
            this.i = aVar.b();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.addRule(13);
            layoutParams.addRule(12);
            this.i.setBackgroundColor(alphaComponent);
            this.g.addView(this.i, layoutParams);
        }
        addView(this.g);
    }

    public void g() {
        com.opos.mobad.template.d.c cVar = this.h;
        if (cVar == null || cVar.F != 1) {
            this.E = new AnimatorSet();
            Interpolator create = PathInterpolatorCompat.create(0.3f, 0.0f, 0.2f, 1.0f);
            this.E.setDuration(500L);
            this.E.setInterpolator(create);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.g, "alpha", 1.0f, 0.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.p, "alpha", 1.0f, 0.0f);
            this.E.play(ofFloat).with(ofFloat2).with(ObjectAnimator.ofFloat(this.f, "alpha", 1.0f, 0.0f));
            this.E.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        this.r = false;
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Bitmap bitmap = this.C;
        if (bitmap != null) {
            bitmap.recycle();
            this.C = null;
        }
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.end();
        }
        this.z.removeCallbacks(this.H);
        this.r = true;
        super.onDetachedFromWindow();
    }

    public z(Context context, com.opos.mobad.d.a aVar, com.opos.mobad.d.d.a aVar2, boolean z, int i) {
        super(context);
        this.u = 0;
        this.x = false;
        this.H = new Runnable() { // from class: com.opos.mobad.template.h.z.4
            @Override // java.lang.Runnable
            public void run() {
                com.opos.mobad.d.d.a aVar3;
                z zVar = z.this;
                if (zVar.r || zVar.d == null || (aVar3 = zVar.e) == null) {
                    return;
                }
                long d = aVar3.d();
                long c = z.this.e.c();
                z.this.d.a(d, c);
                z.this.a(d);
                z.this.a(d, c);
                if (z.this.F != null) {
                    z.this.F.setProgress(z.this.j());
                }
                z.this.z.postDelayed(this, 1000L);
            }
        };
        this.f9483a = context.getApplicationContext();
        this.b = aVar;
        this.s = z;
        this.e = aVar2;
        this.u = i;
        this.z = new Handler(Looper.getMainLooper());
        h();
    }

    @Override // com.opos.mobad.template.h.a
    public a b(com.opos.mobad.template.cmn.p pVar) {
        View view = this.i;
        if (view != null) {
            com.opos.mobad.template.cmn.p.a(view, pVar);
        }
        return this;
    }

    @Override // com.opos.mobad.template.h.a
    public a c(com.opos.mobad.template.cmn.p pVar) {
        int i;
        RelativeLayout relativeLayout = this.v;
        if (relativeLayout != null && ((i = this.u) == 1 || i == 2 || i == 3)) {
            com.opos.mobad.template.cmn.p.a(relativeLayout, pVar);
        }
        return this;
    }

    public void d() {
        u a2 = u.a(this.f9483a);
        this.t = a2;
        addView(a2);
    }

    @Override // com.opos.mobad.template.h.a
    public a a(Bitmap bitmap) {
        d dVar = this.p;
        if (dVar != null) {
            dVar.a(bitmap);
        }
        return this;
    }

    public void b() {
        x a2;
        int i = this.u;
        if (i == 1 || i == 2 || i == 3) {
            this.v = new RelativeLayout(this.f9483a);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(com.opos.cmn.an.h.f.a.a(this.f9483a, 56.0f), com.opos.cmn.an.h.f.a.a(this.f9483a, 94.0f));
            layoutParams.addRule(11);
            this.v.setLayoutParams(layoutParams);
            this.v.setVisibility(8);
            addView(this.v);
        }
        com.opos.mobad.template.cmn.baseview.b bVar = new com.opos.mobad.template.cmn.baseview.b(this.f9483a);
        this.f = bVar;
        bVar.setBackgroundColor(-16777216);
        this.f.setLayoutParams(new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.f9483a, 94.0f)));
        this.f.setId(View.generateViewId());
        if (this.u == 3) {
            this.j = t.a(this.f9483a, 1);
            a2 = x.a(this.f9483a, 1);
        } else {
            this.j = t.a(this.f9483a);
            a2 = x.a(this.f9483a);
        }
        this.n = a2;
        int a3 = com.opos.cmn.an.h.f.a.a(this.f9483a, 28.0f);
        int a4 = com.opos.cmn.an.h.f.a.a(this.f9483a, 16.0f);
        this.m = new LinearLayout(this.f9483a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, a3);
        this.l = layoutParams2;
        layoutParams2.gravity = 80;
        layoutParams2.leftMargin = a4;
        layoutParams2.bottomMargin = a4;
        layoutParams2.rightMargin = com.opos.cmn.an.h.f.a.a(this.f9483a, 12.0f);
        this.l.weight = 1.0f;
        this.m.addView(this.j, new LinearLayout.LayoutParams(-2, a3));
        this.n.setId(View.generateViewId());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, a3);
        this.o = layoutParams3;
        layoutParams3.gravity = 80;
        layoutParams3.rightMargin = a4;
        layoutParams3.bottomMargin = a4;
        this.n.a(new x.a() { // from class: com.opos.mobad.template.h.z.1
            @Override // com.opos.mobad.template.h.x.a
            public void a(int i2) {
                com.opos.mobad.d.d.a aVar = z.this.e;
                if (aVar == null) {
                    return;
                }
                aVar.a(i2 == 1 ? 1.0f : 0.0f);
            }
        });
        this.f.addView(this.m, this.l);
        this.f.addView(this.n, this.o);
        addView(this.f);
    }

    public void c() {
        this.p = this.s ? this.u == 3 ? new l(this.f9483a, this.b) : new m(this.f9483a, this.b) : (this.u == 0 && com.opos.mobad.template.h.a(this.h)) ? new k(this.f9483a, this.b) : new j(this.f9483a, this.b);
        this.q.addView(this.p);
        this.x = true;
    }

    @Override // com.opos.mobad.template.h.a
    public a a(a.InterfaceC0977a interfaceC0977a) {
        if (interfaceC0977a != null) {
            this.c = interfaceC0977a;
            this.n.a(interfaceC0977a);
            this.j.a(this.c);
            d dVar = this.p;
            if (dVar != null) {
                dVar.a(interfaceC0977a);
            }
            u uVar = this.t;
            if (uVar != null) {
                uVar.a(interfaceC0977a);
            }
        }
        return this;
    }

    public void b(Bitmap bitmap) {
        this.C = bitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        final Bitmap a2 = com.opos.mobad.template.cmn.f.a(this.f9483a, this.C, 75, 0.25f, 60.0f);
        com.opos.mobad.d.c.c.c(new Runnable() { // from class: com.opos.mobad.template.h.z.3
            @Override // java.lang.Runnable
            public void run() {
                z zVar = z.this;
                if (zVar.r) {
                    return;
                }
                zVar.D.setBackground(new BitmapDrawable(a2));
            }
        });
    }

    public a a(com.opos.mobad.template.cmn.p pVar) {
        this.y = pVar;
        return this;
    }

    @Override // com.opos.mobad.template.h.a
    public a a(com.opos.mobad.template.cmn.q qVar) {
        this.G = qVar;
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
    
        if (r7 != null) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
    
        return r6;
     */
    @Override // com.opos.mobad.template.h.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.opos.mobad.template.h.a a(com.opos.mobad.template.cmn.t r7) {
        /*
            r6 = this;
            int[] r0 = com.opos.mobad.template.h.z.AnonymousClass5.f9488a
            int r7 = r7.ordinal()
            r7 = r0[r7]
            r0 = 8
            r1 = 0
            switch(r7) {
                case 1: goto L8e;
                case 2: goto L4d;
                case 3: goto L3e;
                case 4: goto L2c;
                case 5: goto L1e;
                case 6: goto L17;
                case 7: goto L10;
                default: goto Le;
            }
        Le:
            goto L9c
        L10:
            android.view.View r7 = r6.B
        L12:
            r7.setVisibility(r0)
            goto L9c
        L17:
            android.view.View r7 = r6.B
            r7.setVisibility(r1)
            goto L9c
        L1e:
            com.opos.mobad.template.d.c r7 = r6.h
            if (r7 == 0) goto L9c
            com.opos.mobad.template.d.e r7 = r7.M
            if (r7 == 0) goto L9c
            java.lang.String r7 = r7.f8865a
            r6.a(r7)
            goto L9c
        L2c:
            android.widget.ProgressBar r7 = r6.F
            if (r7 == 0) goto L33
            r7.setVisibility(r0)
        L33:
            android.os.Handler r7 = r6.z
            java.lang.Runnable r0 = r6.H
            r7.removeCallbacks(r0)
            r6.g()
            goto L9c
        L3e:
            android.widget.ProgressBar r7 = r6.F
            if (r7 == 0) goto L45
            r7.setVisibility(r1)
        L45:
            android.os.Handler r7 = r6.z
            java.lang.Runnable r0 = r6.H
            r7.removeCallbacks(r0)
            goto L9c
        L4d:
            android.widget.ProgressBar r7 = r6.F
            if (r7 == 0) goto L59
            r7.setProgress(r1)
            android.widget.ProgressBar r7 = r6.F
            r7.setVisibility(r1)
        L59:
            android.os.Handler r7 = r6.z
            java.lang.Runnable r2 = r6.H
            r7.removeCallbacks(r2)
            android.os.Handler r7 = r6.z
            java.lang.Runnable r2 = r6.H
            r7.post(r2)
            com.opos.mobad.template.h.a$a r7 = r6.d
            com.opos.mobad.d.d.a r2 = r6.e
            long r2 = r2.c()
            r4 = 0
            r7.a(r4, r2)
            com.opos.mobad.d.d.a r7 = r6.e
            long r2 = r7.c()
            r4 = 5000(0x1388, double:2.4703E-320)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 >= 0) goto L81
            r1 = 1
        L81:
            r6.a(r1)
            android.view.View r7 = r6.B
            r7.setVisibility(r0)
            com.opos.mobad.template.h.u r7 = r6.t
            if (r7 == 0) goto L9c
            goto L12
        L8e:
            android.widget.ProgressBar r7 = r6.F
            if (r7 == 0) goto L95
            r7.setVisibility(r1)
        L95:
            android.os.Handler r7 = r6.z
            java.lang.Runnable r0 = r6.H
            r7.post(r0)
        L9c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.template.h.z.a(com.opos.mobad.template.cmn.t):com.opos.mobad.template.h.a");
    }

    @Override // com.opos.mobad.template.h.a
    public a a(com.opos.mobad.template.d.c cVar) {
        this.h = cVar;
        if (cVar != null) {
            this.j.a(cVar.q, cVar.B);
            this.n.a(cVar.A);
            if (!this.x) {
                c();
            }
            d dVar = this.p;
            if (dVar != null) {
                dVar.a(cVar);
                a.InterfaceC0977a interfaceC0977a = this.c;
                if (interfaceC0977a != null) {
                    this.p.a(interfaceC0977a);
                }
                com.opos.mobad.template.cmn.p pVar = this.y;
                if (pVar != null) {
                    this.p.a(pVar);
                }
                com.opos.mobad.template.cmn.q qVar = this.G;
                if (qVar != null) {
                    this.p.a(qVar);
                }
                com.opos.mobad.template.cmn.baseview.f fVar = this.k;
                if (fVar != null) {
                    this.p.a(fVar);
                }
            }
        }
        return this;
    }

    @Override // com.opos.mobad.template.h.a
    public a a(a.InterfaceC0994a interfaceC0994a) {
        this.d = interfaceC0994a;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        com.opos.mobad.template.d.c cVar = this.h;
        if (cVar == null || this.A) {
            return;
        }
        long j2 = cVar.C;
        if (j2 <= 0 || j >= j2) {
            this.A = true;
            this.n.a();
            RelativeLayout relativeLayout = this.v;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
        }
    }

    public void a(long j, long j2) {
        d dVar = this.p;
        if (dVar != null) {
            dVar.a(j, j2);
        }
    }

    private void a(RelativeLayout relativeLayout) {
        ProgressBar progressBar = new ProgressBar(this.f9483a);
        this.F = progressBar;
        progressBar.setId(View.generateViewId());
        af.a(this.F, "mOnlyIndeterminate", new Boolean(false));
        this.F.setIndeterminate(false);
        this.F.setProgressDrawable(new ClipDrawable(new ColorDrawable(-1), 3, 1));
        this.F.setBackgroundColor(Color.argb(77, 255, 255, 255));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, com.opos.cmn.an.h.f.a.a(this.f9483a, 2.0f));
        layoutParams.addRule(12);
        this.F.setVisibility(0);
        if (relativeLayout != null) {
            relativeLayout.addView(this.F, layoutParams);
        }
    }

    private void a(String str) {
        com.opos.mobad.d.d.a aVar;
        if (TextUtils.isEmpty(str) || (aVar = this.e) == null) {
            return;
        }
        af.a(aVar, str, new af.a() { // from class: com.opos.mobad.template.h.z.2
            @Override // com.opos.mobad.template.cmn.af.a
            public void a() {
            }

            @Override // com.opos.mobad.template.cmn.af.a
            public void a(Bitmap bitmap) {
                z.this.b(bitmap);
            }
        });
    }

    public void a(boolean z) {
        d dVar;
        if (this.e == null || (dVar = this.p) == null) {
            return;
        }
        dVar.a(z);
    }
}
