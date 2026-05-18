package com.tianmu.c.b.d.e.c;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.biz.bean.InterstitialStyleBean;
import com.tianmu.biz.utils.z;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class h extends d {
    public h(com.tianmu.c.b.d.e.a aVar, InterstitialAdInfo interstitialAdInfo) {
        super(aVar, interstitialAdInfo);
    }

    @Override // com.tianmu.c.b.d.e.c.d
    public void C() {
        a((int) (this.B * 0.6d), "", new InterstitialStyleBean(), 80, false, false);
    }

    @Override // com.tianmu.c.b.d.e.c.d, com.tianmu.c.b.d.e.c.a
    public void x() {
        int c = z.c() - z.a(52);
        this.C = c;
        this.B = (c * 9) / 16;
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        layoutParams.width = this.B;
        layoutParams.height = this.C;
        this.f.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.g.getLayoutParams();
        layoutParams2.width = this.B;
        layoutParams2.height = this.C;
        this.g.setVisibility(0);
        this.g.setLayoutParams(layoutParams2);
        if (this.e != null && !p()) {
            this.e.setBackgroundColor(-16777216);
        }
        C();
        RelativeLayout relativeLayout = this.g;
        a(relativeLayout, relativeLayout, 5, 5, g());
        a(this.g, 40, 30);
        a(40, 30);
        a(z.a(160));
        a(z.a(10), z.a(20), z.a(326));
    }
}
