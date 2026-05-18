package com.tianmu.c.b.d.g.b;

import androidx.annotation.NonNull;
import com.tianmu.ad.SplashAd;
import com.tianmu.ad.bean.SplashAdInfo;
import com.tianmu.c.d.g;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class a extends g<com.tianmu.c.b.d.g.a, SplashAd, SplashAdInfo> {
    protected int t;

    public a(@NonNull SplashAd splashAd, @NonNull SplashAdInfo splashAdInfo) {
        super(splashAd.getContext(), splashAd, splashAdInfo);
        this.t = -1;
    }

    public boolean g() {
        AD ad = this.n;
        return (ad == 0 || ((SplashAd) ad).getSkipView() == null) ? false : true;
    }

    public int getCloseBtnPosition() {
        int i = this.t;
        if (i != -1) {
            return i;
        }
        if (g() || ((SplashAd) this.n).getAdPosId() == null) {
            this.t = 0;
            return 0;
        }
        this.t = ((SplashAd) this.n).getAdPosId().e() == 2 ? !new Random().nextBoolean() ? 1 : 0 : ((SplashAd) this.n).getAdPosId().e();
        return this.t;
    }
}
