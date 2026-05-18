package com.tianmu.c.b.d.e.c;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.c.g.c0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e extends f {

    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a, reason: collision with root package name */
        final e f10521a;

        public a(e eVar) {
            this.f10521a = eVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            FrameLayout frameLayout = this.f10521a.S;
            if (frameLayout == null) {
                return true;
            }
            ViewTreeObserver viewTreeObserver = frameLayout.getViewTreeObserver();
            if (!viewTreeObserver.isAlive()) {
                return true;
            }
            int a2 = z.a(120);
            int a3 = z.a(120);
            int a4 = z.a(50);
            this.f10521a.Y = z.d() - (a4 * 2);
            int c = z.c();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f10521a.g.getLayoutParams();
            e eVar = this.f10521a;
            layoutParams.width = eVar.Y;
            layoutParams.leftMargin = a4;
            layoutParams.rightMargin = a4;
            if (eVar.D()) {
                layoutParams.addRule(10);
                layoutParams.topMargin = a2;
            }
            this.f10521a.g.setLayoutParams(layoutParams);
            viewTreeObserver.removeOnPreDrawListener(this);
            int a5 = ((this.f10521a.Y - z.a(12)) * 16) / 9;
            int height = ((c - a2) - a3) - this.f10521a.W.getHeight();
            if (a5 > height) {
                a5 = height;
            }
            ViewGroup.LayoutParams layoutParams2 = this.f10521a.S.getLayoutParams();
            layoutParams2.height = a5;
            this.f10521a.S.setLayoutParams(layoutParams2);
            if (this.f10521a.r()) {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                int i = c0.c;
                layoutParams3.addRule(8, i);
                layoutParams3.addRule(7, i);
                layoutParams3.bottomMargin = z.a(80);
                layoutParams3.rightMargin = z.a(2);
                e eVar2 = this.f10521a;
                eVar2.a(eVar2.r, layoutParams3);
            }
            this.f10521a.C();
            e eVar3 = this.f10521a;
            if (eVar3.e != null && !eVar3.p()) {
                this.f10521a.e.setBackgroundColor(-1);
            }
            this.f10521a.a();
            e eVar4 = this.f10521a;
            ViewGroup viewGroup = eVar4.f;
            eVar4.b(viewGroup, viewGroup, 12, 12, eVar4.g());
            this.f10521a.a(-1);
            return true;
        }
    }

    public e(com.tianmu.c.b.d.e.a aVar, InterstitialAdInfo interstitialAdInfo) {
        super(aVar, interstitialAdInfo);
    }

    @Override // com.tianmu.c.b.d.e.c.f, com.tianmu.c.b.d.e.c.a
    public void A() {
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo == null || interstitialAdInfo.getAdData() == null) {
            return;
        }
        TianmuSDK.getInstance().getImageLoader().loadImage(this.s, this.p.getAdData().getAppIconUrl(), this.T);
        this.U.setText(this.p.getAdData().f());
        this.V.setText(this.p.getAdData().getAppName());
        if (this.p.isVideo()) {
            h1.a(this.S, this.p.getMediaView(this.S, new ViewGroup.LayoutParams(-1, -1), 0));
            return;
        }
        ImageView imageView = new ImageView(this.S.getContext());
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        TianmuSDK.getInstance().getImageLoader().loadImage(this.s, this.p.getAdData().getImageUrl(), imageView, this.t);
        this.S.addView(imageView);
    }

    @Override // com.tianmu.c.b.d.e.c.f, com.tianmu.c.b.d.e.c.a
    public void x() {
        this.S.getViewTreeObserver().addOnPreDrawListener(new a(this));
    }
}
