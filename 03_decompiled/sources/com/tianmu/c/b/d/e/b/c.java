package com.tianmu.c.b.d.e.b;

import android.view.View;
import androidx.annotation.NonNull;
import com.tianmu.ad.InterstitialAd;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.c.b.b.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c extends e<InterstitialAd, InterstitialAdInfo> {
    private com.tianmu.c.k.a p;

    public c(@NonNull InterstitialAd interstitialAd) {
        super(interstitialAd);
    }

    @Override // com.tianmu.c.b.b.e
    public void e() {
        E e = this.n;
        if (e != 0 && ((InterstitialAdInfo) e).getAdInfoStatus() != null) {
            ((InterstitialAdInfo) this.n).getAdInfoStatus().c(true);
        }
        super.e();
    }

    @Override // com.tianmu.c.b.b.e
    public void f() {
        super.f();
        h();
    }

    @Override // com.tianmu.c.b.b.e
    public void g() {
        com.tianmu.c.k.a aVar = new com.tianmu.c.k.a(this);
        this.p = aVar;
        aVar.a(this);
    }

    @Override // com.tianmu.c.b.b.e
    public View getClickView() {
        return this;
    }

    public void h() {
        com.tianmu.c.k.a aVar = this.p;
        if (aVar != null) {
            aVar.c();
            this.p = null;
        }
    }
}
