package com.tianmu.c.b.d.e.c;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.h1;
import com.tianmu.biz.utils.z;
import com.tianmu.biz.widget.AdTargetView;
import com.tianmu.c.g.b0;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d extends a {
    protected FrameLayout S;

    public d(com.tianmu.c.b.d.e.a aVar, InterstitialAdInfo interstitialAdInfo) {
        super(aVar, interstitialAdInfo);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void A() {
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo == null || interstitialAdInfo.getAdData() == null) {
            return;
        }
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

    public void C() {
        a(z.a(150), "", new InterstitialStyleBean(), 140, true, false);
    }

    public void a(int i, int i2, int i3) {
        if (q()) {
            a(this.r, i, i2, i3, 0L);
        }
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
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) this.s.getSystemService("layout_inflater")).inflate(b0.f10571a, (ViewGroup) this.q, false);
        this.r = viewGroup;
        this.e = (RelativeLayout) viewGroup.findViewById(b0.b);
        this.f = (ViewGroup) this.r.findViewById(b0.c);
        this.g = (RelativeLayout) this.r.findViewById(b0.d);
        this.S = (FrameLayout) this.r.findViewById(b0.e);
        this.i = (AdTargetView) this.r.findViewById(b0.f);
        this.A = (RelativeLayout) this.r.findViewById(b0.g);
    }

    @Override // com.tianmu.c.b.d.e.c.a
    public void x() {
        if (p()) {
            int d = z.d() - z.a(52);
            this.B = d;
            this.C = (d * 16) / 9;
            ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
            layoutParams.width = this.B;
            layoutParams.height = this.C;
            this.f.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.g.getLayoutParams();
            layoutParams2.width = this.B;
            layoutParams2.height = this.C;
            this.g.setVisibility(0);
            this.g.setLayoutParams(layoutParams2);
            if (!r()) {
                a(z.a(32) + ((z.c() - this.C) / 2), z.a(39), this.B);
            }
        } else {
            this.g.setVisibility(0);
            a(20, 20);
            this.B = z.d();
            this.C = z.c();
            a(z.a(60), z.a(20), -1);
        }
        if (r()) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            int i = b0.d;
            layoutParams3.addRule(6, i);
            layoutParams3.addRule(7, i);
            layoutParams3.topMargin = (this.C * 6) / 10;
            layoutParams3.rightMargin = z.a(9);
            a(this.r, layoutParams3);
        }
        C();
        a();
        a(this.g);
        a(-1, true, p() ? l() : z.a(50) + l(), z.a(10), z.a(10), 0, 3);
        ViewGroup viewGroup = this.g;
        a(viewGroup, viewGroup, p() ? 5 : 50, p() ? 5 : 30, g());
    }
}
