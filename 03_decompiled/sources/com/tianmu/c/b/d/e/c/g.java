package com.tianmu.c.b.d.e.c;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.g.b0;
import com.tianmu.c.g.d0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g extends com.tianmu.c.b.d.e.c.a {
    protected FrameLayout S;
    protected TextView T;

    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a, reason: collision with root package name */
        final g f10525a;

        public a(g gVar) {
            this.f10525a = gVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            FrameLayout frameLayout = this.f10525a.S;
            if (frameLayout == null) {
                return true;
            }
            ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
            if (!viewTreeObserver.isAlive()) {
                return true;
            }
            viewTreeObserver.removeOnPreDrawListener(this);
            int width = this.f10525a.S.getWidth();
            ViewGroup.LayoutParams layoutParams = this.f10525a.S.getLayoutParams();
            layoutParams.height = (width * 9) / 16;
            this.f10525a.S.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.f10525a.g.getLayoutParams();
            layoutParams2.width = width;
            this.f10525a.g.setLayoutParams(layoutParams2);
            g gVar = this.f10525a;
            gVar.B = width;
            gVar.C = gVar.g.getHeight() + z.a(20);
            if (this.f10525a.r()) {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                int i = d0.e;
                layoutParams3.addRule(3, i);
                layoutParams3.addRule(7, i);
                layoutParams3.topMargin = z.a(20);
                g gVar2 = this.f10525a;
                gVar2.a(gVar2.r, layoutParams3);
            } else {
                g gVar3 = this.f10525a;
                gVar3.a(gVar3.r, z.a(100), z.a(32), -1, 800L);
            }
            this.f10525a.C();
            g gVar4 = this.f10525a;
            if (gVar4.e != null && !gVar4.p()) {
                this.f10525a.e.setBackgroundColor(-1);
            }
            this.f10525a.a();
            g gVar5 = this.f10525a;
            ViewGroup viewGroup = gVar5.f;
            gVar5.a(viewGroup, viewGroup, 5, 5, gVar5.g());
            g gVar6 = this.f10525a;
            gVar6.a(gVar6.f);
            this.f10525a.a(-1);
            return true;
        }
    }

    public g(com.tianmu.c.b.d.e.a aVar, InterstitialAdInfo interstitialAdInfo) {
        super(aVar, interstitialAdInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        a(this.B / 2, "", new InterstitialStyleBean(), 100, true, true);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void A() {
        InterstitialAdInfo interstitialAdInfo;
        if (this.S == null || (interstitialAdInfo = this.p) == null) {
            return;
        }
        if (interstitialAdInfo.isVideo()) {
            h1.a(this.S, this.p.getMediaView(this.S));
            return;
        }
        ImageView imageView = new ImageView(this.S.getContext());
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        TianmuSDK.getInstance().getImageLoader().loadImage(this.S.getContext(), this.O, imageView, this.t);
        this.S.addView(imageView);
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
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) this.s.getSystemService("layout_inflater")).inflate(d0.b, (ViewGroup) this.q, false);
        this.r = viewGroup;
        this.e = (RelativeLayout) viewGroup.findViewById(d0.c);
        this.f = (ViewGroup) this.r.findViewById(d0.d);
        this.g = (RelativeLayout) this.r.findViewById(d0.e);
        this.S = (FrameLayout) this.r.findViewById(d0.f);
        this.k = (TextView) this.r.findViewById(d0.g);
        this.l = (TextView) this.r.findViewById(d0.h);
        this.i = (AdTargetView) this.r.findViewById(d0.j);
        TextView textView = (TextView) this.r.findViewById(d0.k);
        this.T = textView;
        a(textView);
        this.A = (RelativeLayout) this.r.findViewById(b0.g);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void x() {
        this.S.getViewTreeObserver().addOnPreDrawListener(new a(this));
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void y() {
        a(this.l, this.k);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void z() {
        super.z();
        this.T.setText(this.P);
    }
}
