package com.opos.mobad.g.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.opos.mobad.g.a.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private Context f8279a;
    private LinearLayout b;
    private k c;
    private int d;
    private int e;
    private a h;
    private volatile boolean f = false;
    private volatile boolean g = false;
    private Animation.AnimationListener i = new Animation.AnimationListener() { // from class: com.opos.mobad.g.a.b.1
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            com.opos.mobad.service.c.a(new Runnable() { // from class: com.opos.mobad.g.a.b.1.1
                @Override // java.lang.Runnable
                public void run() {
                    b.this.i();
                }
            });
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    };

    public class a implements k.a {

        /* renamed from: a, reason: collision with root package name */
        k.a f8282a;

        public a(k.a aVar) {
            this.f8282a = aVar;
        }

        @Override // com.opos.mobad.g.a.k.a
        public void a(int i, int i2) {
            b.this.e = i2;
            b.this.d = i;
            b.this.f = true;
            k.a aVar = this.f8282a;
            if (aVar != null) {
                aVar.a(i, i2);
            }
        }
    }

    public b(Context context, com.opos.mobad.ad.a.a aVar, k.a aVar2) {
        this.f8279a = context.getApplicationContext();
        this.b = new LinearLayout(this.f8279a);
        int b = com.opos.cmn.an.h.f.a.b(this.f8279a);
        int a2 = com.opos.cmn.an.h.f.a.a(this.f8279a, 60.0f);
        this.d = b;
        this.e = a2;
        if (aVar == null || aVar.f7970a < 0 || aVar.b < 0) {
            this.c = new k(this.f8279a, new k.b(b, b / 2, b / a2));
        } else {
            this.c = new k(this.f8279a, new k.b(b, b / 2, aVar.f7970a / aVar.b));
        }
        a aVar3 = new a(aVar2);
        this.h = aVar3;
        this.c.a(aVar3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.b.addView(this.c, layoutParams);
        this.b.setGravity(81);
        e();
        FrameLayout frameLayout = new FrameLayout(this.f8279a);
        FrameLayout frameLayout2 = new FrameLayout(this.f8279a);
        this.c.addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        this.c.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
    }

    private void d() {
        if (this.f) {
            e();
            this.f = false;
        }
    }

    private void e() {
        if (this.c != null) {
            f();
            this.c.setInAnimation(g());
            this.c.setOutAnimation(h());
        }
    }

    private void f() {
        k kVar = this.c;
        if (kVar != null) {
            if (kVar.getInAnimation() != null) {
                this.c.getInAnimation().setAnimationListener(null);
                this.c.getInAnimation().cancel();
            }
            if (this.c.getOutAnimation() != null) {
                this.c.getOutAnimation().cancel();
            }
        }
    }

    private Animation g() {
        TranslateAnimation translateAnimation = new TranslateAnimation(this.d, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(1000L);
        translateAnimation.setAnimationListener(this.i);
        return translateAnimation;
    }

    private Animation h() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, this.d * (-1), 0.0f, 0.0f);
        translateAnimation.setDuration(1000L);
        return translateAnimation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        k kVar = this.c;
        if (kVar == null || kVar.getNextView() == null) {
            return;
        }
        ((ViewGroup) this.c.getNextView()).removeAllViews();
    }

    public boolean c() {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null && linearLayout.isShown() && com.opos.cmn.i.k.a(this.f8279a) && this.b.hasWindowFocus()) {
            com.opos.cmn.an.f.a.b("BannerShowPresenter", "isBannerShown");
            return true;
        }
        com.opos.cmn.an.f.a.b("BannerShowPresenter", "isBanner not Shown");
        return false;
    }

    public View a() {
        return this.b;
    }

    public void b() {
        this.g = true;
        this.c.a(null);
        this.b.removeAllViews();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.view.View r6) {
        /*
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "show banner view:"
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "BannerShowPresenter"
            com.opos.cmn.an.f.a.b(r1, r0)
            if (r6 == 0) goto L74
            boolean r0 = r5.g
            if (r0 == 0) goto L1d
            goto L74
        L1d:
            r5.d()
            com.opos.mobad.g.a.k r0 = r5.c
            android.view.View r0 = r0.getCurrentView()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r1 = r0.getChildCount()
            r2 = 0
            if (r1 <= 0) goto L3e
            android.view.View r1 = r0.getChildAt(r2)
            if (r1 == r6) goto L3e
            com.opos.mobad.g.a.k r0 = r5.c
            android.view.View r0 = r0.getNextView()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r2 = 1
        L3e:
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r3 = -1
            r4 = -2
            r1.<init>(r3, r4)
            r3 = 17
            r1.gravity = r3
            android.view.ViewParent r3 = r6.getParent()
            if (r3 == 0) goto L67
            android.view.ViewParent r3 = r6.getParent()
            if (r3 == r0) goto L6d
            android.view.ViewParent r3 = r6.getParent()
            boolean r3 = r3 instanceof android.view.ViewGroup
            if (r3 != 0) goto L5e
            return
        L5e:
            android.view.ViewParent r3 = r6.getParent()
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            r3.removeView(r6)
        L67:
            r0.removeAllViews()
            r0.addView(r6, r1)
        L6d:
            if (r2 == 0) goto L74
            com.opos.mobad.g.a.k r6 = r5.c
            r6.showNext()
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.g.a.b.a(android.view.View):void");
    }
}
