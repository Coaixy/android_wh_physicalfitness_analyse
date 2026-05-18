package com.tianmu.ad;

import android.content.Context;
import android.os.Handler;
import com.tianmu.ad.bean.InterstitialAdInfo;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.listener.InterstitialAdListener;
import com.tianmu.c.b.b.a;
import com.tianmu.c.d.e;
import com.tianmu.c.j.f;
import com.tianmu.c.j.l;
import com.tianmu.c.o.b;
import com.tianmu.c.p.r;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class InterstitialAd extends a<InterstitialAdListener> {
    private static int s = 5;
    private static int t = 3;
    private static int u = 100;
    private static int v = 1;
    private b n;
    private f o;
    private InterstitialAdInfo p;
    private boolean q;
    private int r;

    public InterstitialAd(Context context) {
        super(context);
    }

    @Override // com.tianmu.c.b.b.a
    public e a() {
        this.o = r.L().a(getPosId());
        b bVar = new b(this, this.f10493a);
        this.n = bVar;
        return bVar;
    }

    @Override // com.tianmu.c.b.b.a
    public String getAdType() {
        return "interstitial";
    }

    @Override // com.tianmu.c.b.b.a
    public int getRenderType() {
        return 0;
    }

    @Override // com.tianmu.c.b.b.a
    public void initAdInfo(l lVar) {
        InterstitialAdInfo interstitialAdInfo = new InterstitialAdInfo(lVar, getListener(), this, getAdPosId().j(), this.n);
        this.p = interstitialAdInfo;
        interstitialAdInfo.setMute(this.q);
        this.p.setShowDirection(this.j);
        this.p.setAutoCloseSecond(this.r);
        this.n.onAdReceive(this.p);
        b();
    }

    public void loadAd(String str) {
        super.loadAd(str, 1);
    }

    @Override // com.tianmu.c.b.b.a
    public void onAdClose(com.tianmu.c.b.b.b bVar) {
        e eVar = this.h;
        if (eVar != null && !eVar.a((e) bVar)) {
            this.h.onAdExpose(bVar);
        }
        super.onAdClose(bVar);
    }

    @Override // com.tianmu.c.b.b.a
    public void onAdFailed(TianmuError tianmuError) {
        super.onAdFailed(tianmuError);
        b();
    }

    @Override // com.tianmu.c.b.b.a
    public void release() {
        super.release();
        Handler handler = this.f10493a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f10493a = null;
        }
        InterstitialAdInfo interstitialAdInfo = this.p;
        if (interstitialAdInfo != null) {
            interstitialAdInfo.release();
            this.p = null;
        }
    }

    public void setAutoClose(boolean z) {
        this.r = z ? s + v : 0;
    }

    public void setMute(boolean z) {
        this.q = z;
    }

    public void setSensorDisable(boolean z) {
        this.i = z;
    }

    public void setShowDirection(int i) {
        this.j = i;
    }

    @Override // com.tianmu.c.b.b.a
    public void startLoopLoadAd() {
        b bVar = this.n;
        if (bVar != null) {
            bVar.a(this.o, getCount());
        }
    }

    public void setAutoClose(boolean z, int i) {
        int i2;
        if (z) {
            int i3 = t;
            if (i < i3) {
                i = i3;
            }
            int i4 = u;
            if (i > i4) {
                i = i4;
            }
            i2 = v + i;
        } else {
            i2 = 0;
        }
        this.r = i2;
    }
}
