package com.tianmu.c.b.d.g.b;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.tianmu.TianmuSDK;
import com.tianmu.ad.SplashAd;
import com.tianmu.ad.bean.SplashAdInfo;
import com.tianmu.biz.utils.z;
import com.tianmu.c.b.b.e;
import com.tianmu.config.ErrorConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class b extends e<SplashAd, SplashAdInfo> {
    private com.tianmu.c.k.a p;

    public b(@NonNull SplashAd splashAd, @NonNull SplashAdInfo splashAdInfo) {
        super(splashAd);
        setAdInfo(splashAdInfo);
    }

    public abstract void a(int i, String str);

    @Override // com.tianmu.c.b.b.e
    public void f() {
        super.f();
        h();
    }

    @Override // com.tianmu.c.b.b.e
    public void g() {
        com.tianmu.c.k.a aVar = this.p;
        if (aVar != null) {
            aVar.a(this);
        }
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

    public void i() {
        h();
        this.p = TianmuSDK.getInstance().isFlutter() ? new com.tianmu.c.k.a(false, this) : new com.tianmu.c.k.a(this);
        g();
    }

    @Override // com.tianmu.c.b.b.e, com.tianmu.c.k.b
    public void onViewExpose() {
        int height = ((ViewGroup) getParent()).getHeight();
        int c = z.c();
        if (height / c < 0.75d) {
            a(ErrorConfig.SPLASH_AD_HEIGHT_ERROR, String.format(ErrorConfig.MSG_SPLASH_AD_HEIGHT_ERROR, Integer.valueOf(height), Integer.valueOf(c)));
        } else {
            super.onViewExpose();
        }
    }
}
