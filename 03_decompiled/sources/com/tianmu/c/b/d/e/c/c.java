package com.tianmu.c.b.d.e.c;

import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.smtt.sdk.TbsListener;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.biz.widget.EnvelopeView;
import com.tianmu.biz.widget.n;
import com.tianmu.c.g.a0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends com.tianmu.c.b.d.e.c.a {
    private RelativeLayout S;
    protected FrameLayout T;
    protected View U;
    private int V;
    private int W;
    protected int X;
    protected int Y;
    protected boolean Z;
    private com.tianmu.biz.widget.e a0;
    protected int b0;
    protected int c0;
    protected int d0;
    protected int e0;
    private ObjectAnimator f0;
    private ObjectAnimator g0;
    private ObjectAnimator h0;
    private int i0;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final c f10518a;

        public a(c cVar) {
            this.f10518a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10518a.J();
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final c f10519a;

        public b(c cVar) {
            this.f10519a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = this.f10519a;
            cVar.a(cVar.v ? z.a(160) : -1);
        }
    }

    /* renamed from: com.tianmu.c.b.d.e.c.c$c, reason: collision with other inner class name */
    public class RunnableC1073c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final c f10520a;

        public RunnableC1073c(c cVar) {
            this.f10520a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.f10520a.U;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    public c(com.tianmu.c.b.d.e.a aVar, InterstitialAdInfo interstitialAdInfo) {
        super(aVar, interstitialAdInfo);
        this.V = 48;
    }

    private void H() {
        int i = this.V + 10;
        this.i0 = i;
        RelativeLayout relativeLayout = this.S;
        a(relativeLayout, relativeLayout, this.T, i, 10, g());
    }

    private void I() {
        View findViewById = this.r.findViewById(a0.i);
        EnvelopeView envelopeView = (EnvelopeView) this.r.findViewById(a0.j);
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        int i = this.c;
        this.X = i;
        int i2 = (i * 253) / 357;
        this.Y = i2;
        layoutParams.width = i;
        layoutParams.height = i2;
        findViewById.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) envelopeView.getLayoutParams();
        int i3 = this.c;
        layoutParams2.width = i3;
        layoutParams2.height = (i3 * TbsListener.ErrorCode.INCR_UPDATE_FAIL) / 357;
        layoutParams2.bottomMargin = z.a(this.W);
        envelopeView.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        RelativeLayout relativeLayout;
        FrameLayout frameLayout = this.T;
        if (frameLayout == null) {
            return;
        }
        Property property = View.Y;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z.a(this.V), 0.0f, z.a(this.V));
        this.f0 = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.f0.setRepeatCount(0);
        this.f0.setDuration(600L);
        this.f0.start();
        n nVar = this.m;
        if (nVar != null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nVar, (Property<n, Float>) property, z.a(this.i0), z.a(this.i0) - z.a(this.V), z.a(this.i0));
            this.g0 = ofFloat2;
            ofFloat2.setInterpolator(new LinearInterpolator());
            this.g0.setRepeatCount(0);
            this.g0.setDuration(600L);
            this.g0.start();
        }
        if (!this.Z || (relativeLayout = this.A) == null) {
            return;
        }
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(relativeLayout, (Property<RelativeLayout, Float>) property, relativeLayout.getY(), this.A.getY() - z.a(this.V), this.A.getY());
        this.h0 = ofFloat3;
        ofFloat3.setInterpolator(new LinearInterpolator());
        this.h0.setRepeatCount(0);
        this.h0.setDuration(600L);
        this.h0.start();
    }

    private void K() {
        ObjectAnimator objectAnimator = this.f0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.f0 = null;
        }
        ObjectAnimator objectAnimator2 = this.g0;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
            this.g0 = null;
        }
        ObjectAnimator objectAnimator3 = this.h0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
            this.h0 = null;
        }
    }

    public double C() {
        return this.v ? 0.8d : 0.6d;
    }

    public void D() {
        InterstitialStyleBean interstitialStyleBean;
        View view;
        InterstitialAdInfo interstitialAdInfo = this.p;
        int C = (interstitialAdInfo == null || interstitialAdInfo.getAdData() == null) ? 0 : this.p.getAdData().C();
        if (C != 6) {
            interstitialStyleBean = new InterstitialStyleBean();
            interstitialStyleBean.setTipsSize(15);
            interstitialStyleBean.setTipsColor("#ff333333");
            interstitialStyleBean.setShade(false);
            interstitialStyleBean.setTipsMargin(0);
            interstitialStyleBean.setTipsStyle(Typeface.DEFAULT_BOLD);
        } else {
            interstitialStyleBean = null;
        }
        InterstitialStyleBean interstitialStyleBean2 = interstitialStyleBean;
        boolean z = this.v;
        int i = this.B;
        a(z ? (int) (i * 0.6d) : i / 2, "#000000", interstitialStyleBean2, z ? 70 : 86, !z, false);
        if ((C != 1 && C != 2 && C != 5) || this.z == null || (view = this.U) == null) {
            return;
        }
        view.setVisibility(0);
        new Handler().postDelayed(new RunnableC1073c(this), this.D);
    }

    public void E() {
        int c = z.c();
        int C = (int) (c * C());
        this.d = C;
        this.c = (C * 357) / TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_NOTSUPPORT;
        int i = (c - C) / 2;
        z.b(i);
        this.W = z.b(i);
    }

    public void F() {
        this.b0 = this.c - z.a(34);
        this.c0 = this.d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.S.getLayoutParams();
        layoutParams.width = this.b0;
        layoutParams.height = this.c0 + z.a(this.V);
        this.S.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.T.getLayoutParams();
        int i = this.b0;
        this.d0 = i;
        int i2 = this.c0;
        this.e0 = i2;
        layoutParams2.width = i;
        layoutParams2.height = i2;
        this.T.setLayoutParams(layoutParams2);
    }

    public void G() {
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo == null) {
            return;
        }
        if (interstitialAdInfo.isVideo()) {
            View mediaView = this.p.getMediaView(this.T, new ViewGroup.LayoutParams(-1, -1), 0);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 16;
            this.T.setBackgroundResource(com.tianmu.c.g.b.q);
            this.T.addView(mediaView, layoutParams);
            return;
        }
        ImageView imageView = new ImageView(this.s);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.T.addView(imageView);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        a(imageView);
    }

    public void a(int i, String str, float f) {
        int i2;
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo == null || interstitialAdInfo.getAdData() == null) {
            return;
        }
        int a2 = z.a(47);
        if (this.v) {
            a2 = z.a(30);
        }
        com.tianmu.biz.widget.e eVar = new com.tianmu.biz.widget.e(this.e.getContext(), str + this.p.getAdData().P());
        this.a0 = eVar;
        a((View) eVar);
        this.a0.a(-1, -2);
        this.a0.setBg(com.tianmu.c.g.b.B);
        this.a0.setFontSize(f);
        this.a0.setMinHeight(a2);
        if (i > 0) {
            this.a0.setLeftLogo(i);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(8, this.g.getId());
        layoutParams.addRule(5, this.g.getId());
        layoutParams.addRule(7, this.g.getId());
        layoutParams.addRule(14);
        if (this.v) {
            layoutParams.leftMargin = z.a(22);
            layoutParams.rightMargin = z.a(22);
            i2 = 23;
        } else {
            layoutParams.leftMargin = z.a(35);
            layoutParams.rightMargin = z.a(35);
            i2 = 33;
        }
        layoutParams.bottomMargin = z.a(i2);
        this.e.addView(this.a0, layoutParams);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public ViewGroup h() {
        return this.f;
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public ViewGroup i() {
        return this.e;
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public View m() {
        return this.r;
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void o() {
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) this.s.getSystemService("layout_inflater")).inflate(a0.f10568a, (ViewGroup) this.q, false);
        this.r = viewGroup;
        this.e = (RelativeLayout) viewGroup.findViewById(a0.b);
        this.f = (ViewGroup) this.r.findViewById(a0.c);
        this.g = (RelativeLayout) this.r.findViewById(a0.d);
        this.S = (RelativeLayout) this.r.findViewById(a0.e);
        this.T = (FrameLayout) this.r.findViewById(a0.f);
        this.i = (AdTargetView) this.r.findViewById(a0.g);
        this.A = (RelativeLayout) this.r.findViewById(a0.k);
        this.U = this.r.findViewById(a0.l);
        a((ViewGroup) this.e);
        if (this.v) {
            this.f10511a = (this.b * 9) / 16;
            this.V = 18;
            this.r.findViewById(a0.h).setVisibility(8);
        }
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void t() {
        super.t();
        K();
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void v() {
        this.a0.a();
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo == null || interstitialAdInfo.getAdData() == null) {
            return;
        }
        this.a0.setActionText(this.p.getAdData().P());
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void x() {
        int i;
        if (!p()) {
            this.e.setBackgroundColor(Color.parseColor("#ffffff"));
        }
        E();
        I();
        F();
        InterstitialAdInfo interstitialAdInfo = this.p;
        float f = 20.0f;
        if (((interstitialAdInfo == null || interstitialAdInfo.getAdData() == null) ? 0 : this.p.getAdData().C()) == 6) {
            i = com.tianmu.c.g.b.w;
            if (this.v) {
                f = 14.0f;
            }
        } else {
            i = -1;
        }
        a(i, "", f);
        this.B = this.c;
        this.C = this.d;
        D();
        if (!this.v) {
            a();
        }
        H();
        new Handler().postDelayed(new a(this), 1000L);
        new Handler().postDelayed(new b(this), 100L);
        if (r()) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            if (this.v) {
                layoutParams.addRule(11);
                layoutParams.addRule(12);
                layoutParams.bottomMargin = z.a(80);
            } else {
                int i2 = a0.d;
                layoutParams.addRule(3, i2);
                layoutParams.addRule(7, i2);
                layoutParams.topMargin = z.a(9);
            }
            layoutParams.rightMargin = z.a(9);
            a(this.r, layoutParams);
        }
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void z() {
        super.z();
        G();
    }
}
