package com.tianmu.c.b.d.e.b;

import androidx.annotation.NonNull;
import com.tianmu.ad.InterstitialAd;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.c.d.g;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a extends g<com.tianmu.c.b.d.e.a, InterstitialAd, InterstitialAdInfo> {
    protected int t;

    public a(@NonNull InterstitialAd interstitialAd, @NonNull InterstitialAdInfo interstitialAdInfo) {
        super(interstitialAd.getContext(), interstitialAd, interstitialAdInfo);
        this.t = -1;
    }

    @Override // com.tianmu.c.d.g
    public void e() {
        super.e();
    }

    public int getCloseBtnPosition() {
        int i = this.t;
        if (i != -1) {
            return i;
        }
        AD ad = this.n;
        if (ad == 0 || ((InterstitialAd) ad).getAdPosId() == null) {
            this.t = 0;
            return 0;
        }
        this.t = ((InterstitialAd) this.n).getAdPosId().e() == 2 ? !new Random().nextBoolean() ? 1 : 0 : ((InterstitialAd) this.n).getAdPosId().e();
        return this.t;
    }
}
