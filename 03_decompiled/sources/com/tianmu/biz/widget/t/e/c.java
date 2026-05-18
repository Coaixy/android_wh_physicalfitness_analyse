package com.tianmu.biz.widget.t.e;

import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.shimmer.ShimmerFrameLayout;
import com.tianmu.biz.widget.t.a;
import com.tianmu.c.g.i1;
import com.tianmu.c.g.v0;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends com.tianmu.biz.widget.t.a {
    private View i;
    private ShimmerFrameLayout j;
    private TranslateAnimation k;
    protected float l;
    protected int m;
    private boolean n;
    private boolean o;
    HashMap<String, Float> p;
    private boolean q;
    private Handler r;

    public class a implements Animation.AnimationListener {

        /* renamed from: a, reason: collision with root package name */
        final c f10483a;

        /* renamed from: com.tianmu.biz.widget.t.e.c$a$a, reason: collision with other inner class name */
        public class RunnableC1062a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final a f10484a;

            public RunnableC1062a(a aVar) {
                this.f10484a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f10484a.f10483a.n) {
                    return;
                }
                this.f10484a.f10483a.f();
            }
        }

        public a(c cVar) {
            this.f10483a = cVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (this.f10483a.n) {
                return;
            }
            this.f10483a.c();
            if (this.f10483a.r != null) {
                this.f10483a.r.postDelayed(new RunnableC1062a(this), 1000L);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public class b implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        final boolean f10485a;
        final c b;

        public b(c cVar, boolean z) {
            this.b = cVar;
            this.f10485a = z;
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0096, code lost:
        
            if ((r1 - r6) >= r3.l) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
        
            r3.e();
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00a2, code lost:
        
            if ((r6 - r1) >= r3.l) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00ab, code lost:
        
            if ((r7 - r0) >= r3.l) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00b4, code lost:
        
            if ((r0 - r7) >= r3.l) goto L28;
         */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
            /*
                r5 = this;
                com.tianmu.biz.widget.t.e.c r6 = r5.b
                java.util.HashMap<java.lang.String, java.lang.Float> r6 = r6.p
                if (r6 != 0) goto L8
                goto Lc8
            L8:
                int r6 = r7.getAction()
                java.lang.String r0 = "downY"
                java.lang.String r1 = "downX"
                if (r6 != 0) goto L30
                float r6 = r7.getX()
                float r2 = r7.getY()
                com.tianmu.biz.widget.t.e.c r3 = r5.b
                java.util.HashMap<java.lang.String, java.lang.Float> r3 = r3.p
                java.lang.Float r6 = java.lang.Float.valueOf(r6)
                r3.put(r1, r6)
                com.tianmu.biz.widget.t.e.c r6 = r5.b
                java.util.HashMap<java.lang.String, java.lang.Float> r6 = r6.p
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                r6.put(r0, r2)
            L30:
                int r6 = r7.getAction()
                r2 = 1
                if (r6 != r2) goto Lc8
                com.tianmu.biz.widget.t.e.c r6 = r5.b
                java.util.HashMap<java.lang.String, java.lang.Float> r6 = r6.p
                java.lang.Object r6 = r6.get(r1)
                java.lang.Float r6 = (java.lang.Float) r6
                float r6 = r6.floatValue()
                com.tianmu.biz.widget.t.e.c r1 = r5.b
                java.util.HashMap<java.lang.String, java.lang.Float> r1 = r1.p
                java.lang.Object r0 = r1.get(r0)
                java.lang.Float r0 = (java.lang.Float) r0
                float r0 = r0.floatValue()
                float r1 = r7.getX()
                float r7 = r7.getY()
                com.tianmu.biz.widget.t.e.c r3 = r5.b
                int r4 = r3.m
                if (r4 == r2) goto Lae
                r2 = 2
                if (r4 == r2) goto La5
                r2 = 3
                if (r4 == r2) goto L9c
                r2 = 4
                if (r4 == r2) goto L90
                r2 = 5
                if (r4 == r2) goto L6e
                goto Lb7
            L6e:
                float r2 = r1 - r6
                float r2 = java.lang.Math.abs(r2)
                com.tianmu.biz.widget.t.e.c r3 = r5.b
                float r3 = r3.l
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 >= 0) goto L8a
                float r2 = r7 - r0
                float r2 = java.lang.Math.abs(r2)
                com.tianmu.biz.widget.t.e.c r3 = r5.b
                float r3 = r3.l
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 < 0) goto Lb7
            L8a:
                com.tianmu.biz.widget.t.e.c r2 = r5.b
                r2.e()
                goto Lb7
            L90:
                float r2 = r1 - r6
                float r4 = r3.l
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 < 0) goto Lb7
            L98:
                r3.e()
                goto Lb7
            L9c:
                float r2 = r6 - r1
                float r4 = r3.l
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 < 0) goto Lb7
                goto L98
            La5:
                float r2 = r7 - r0
                float r4 = r3.l
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 < 0) goto Lb7
                goto L98
            Lae:
                float r2 = r0 - r7
                float r4 = r3.l
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 < 0) goto Lb7
                goto L98
            Lb7:
                boolean r2 = r5.f10485a
                if (r2 == 0) goto Lc8
                int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r6 != 0) goto Lc8
                int r6 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r6 != 0) goto Lc8
                com.tianmu.biz.widget.t.e.c r6 = r5.b
                r6.e()
            Lc8:
                r6 = 0
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tianmu.biz.widget.t.e.c.b.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    public c(Context context, boolean z, boolean z2) {
        super(context, z2);
        this.l = com.tianmu.c.a.f10490a;
        this.m = 1;
        this.p = new HashMap<>();
        this.r = new Handler();
        this.q = z;
        this.f = 150;
        d();
    }

    private void g() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, z.a(110), 0.0f);
        this.k = translateAnimation;
        translateAnimation.setDuration(800L);
        this.k.setAnimationListener(new a(this));
    }

    @Override // com.tianmu.biz.widget.t.a
    public void a() {
        super.a();
        Handler handler = this.r;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.r = null;
        }
        TranslateAnimation translateAnimation = this.k;
        if (translateAnimation != null) {
            translateAnimation.cancel();
            this.k = null;
        }
        HashMap<String, Float> hashMap = this.p;
        if (hashMap != null) {
            hashMap.clear();
            this.p = null;
        }
    }

    @Override // com.tianmu.biz.widget.t.a
    public void c() {
        if (this.o) {
            this.o = false;
            View view = this.i;
            if (view != null) {
                view.setVisibility(8);
            }
            ShimmerFrameLayout shimmerFrameLayout = this.j;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setVisibility(4);
                this.j.b();
            }
        }
    }

    public void d() {
        View inflate = ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(v0.f10624a, (ViewGroup) this, true);
        this.f10473a = inflate;
        this.i = inflate.findViewById(v0.b);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) this.f10473a.findViewById(v0.c);
        this.j = shimmerFrameLayout;
        if (this.q) {
            ViewGroup.LayoutParams layoutParams = shimmerFrameLayout.getLayoutParams();
            layoutParams.width = z.a(35);
            layoutParams.height = z.a(140);
            this.j.setLayoutParams(layoutParams);
            View findViewById = this.f10473a.findViewById(v0.d);
            ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
            layoutParams2.height = z.a(140);
            findViewById.setLayoutParams(layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = this.i.getLayoutParams();
            layoutParams3.width = z.a(70);
            layoutParams3.height = z.a(70);
            this.i.setLayoutParams(layoutParams3);
        }
        setInteractionTips(a(2, 21, this.g, i1.b));
        g();
    }

    public void e() {
        a.InterfaceC1059a interfaceC1059a = this.c;
        if (interfaceC1059a != null) {
            interfaceC1059a.a(this, 2, null);
        }
        c();
    }

    public void f() {
        if (this.o) {
            return;
        }
        this.o = true;
        View view = this.i;
        if (view != null && this.k != null) {
            view.setVisibility(0);
            this.i.startAnimation(this.k);
        }
        ShimmerFrameLayout shimmerFrameLayout = this.j;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setVisibility(0);
            this.j.a();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            this.n = false;
            f();
        } else {
            this.n = true;
            c();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 8) {
            this.n = true;
            c();
        } else {
            this.n = false;
            f();
        }
    }

    @Override // com.tianmu.biz.widget.t.a
    public void setShowActionBarUi(boolean z) {
        this.f = z ? 150 : 32;
    }

    public void setSwipeDirection(int i) {
        this.m = i;
    }

    public c(Context context, boolean z, boolean z2, String str) {
        super(context, z2);
        this.l = com.tianmu.c.a.f10490a;
        this.m = 1;
        this.p = new HashMap<>();
        this.r = new Handler();
        this.q = z;
        this.f = 150;
        this.g = str;
        d();
    }

    public void a(View view) {
        if (view != null) {
            view.setClickable(false);
            view.setOnTouchListener(null);
        }
    }

    public void a(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.setClickable(true);
        view.setOnTouchListener(new b(this, z));
    }
}
