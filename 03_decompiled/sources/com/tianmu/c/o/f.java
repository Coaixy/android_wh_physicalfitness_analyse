package com.tianmu.c.o;

import android.os.Handler;
import com.tianmu.ad.SplashAd;
import com.tianmu.ad.bean.SplashAdInfo;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.listener.SplashAdListener;
import com.tianmu.biz.utils.f0;
import com.tianmu.biz.widget.o;
import com.tianmu.c.j.p;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f extends com.tianmu.c.d.d<p, SplashAdInfo, SplashAdListener, SplashAd> implements SplashAdListener {
    private boolean p;
    private boolean q;
    private SplashAdInfo r;
    private o s;

    public f(SplashAd splashAd, Handler handler) {
        super(splashAd, handler);
        this.p = true;
        this.q = false;
    }

    private void u() {
        if (this.p && this.q) {
            super.onAdClose(this.r);
        }
    }

    @Override // com.tianmu.c.d.e, com.tianmu.ad.base.BaseAdListener
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onAdClose(SplashAdInfo splashAdInfo) {
        this.q = true;
        u();
    }

    @Override // com.tianmu.c.d.e, com.tianmu.ad.base.BaseAdListener
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onAdExpose(SplashAdInfo splashAdInfo) {
        super.onAdExpose(splashAdInfo);
        if (splashAdInfo != null) {
            splashAdInfo.deleteAdCatch();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tianmu.c.d.c, com.tianmu.ad.listener.AdInfoListener
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onAdReceive(SplashAdInfo splashAdInfo) {
        if (!i() && splashAdInfo != null) {
            this.r = splashAdInfo;
            o oVar = new o((SplashAd) e(), this.r);
            this.s = oVar;
            this.r.setSplashAdView(oVar);
        }
        super.onAdReceive(this.r);
    }

    @Override // com.tianmu.c.d.e
    public boolean m() {
        return false;
    }

    @Override // com.tianmu.c.d.e
    public void o() {
        p pVar;
        if (this.r == null || c() == null || (pVar = (p) c().get(this.r)) == null) {
            return;
        }
        pVar.e();
    }

    @Override // com.tianmu.c.d.e, com.tianmu.ad.base.BaseAdListener
    public void onAdFailed(TianmuError tianmuError) {
        if (!j() || i() || com.tianmu.biz.utils.d.b(this.b)) {
            super.onAdFailed(tianmuError);
            f0.a(tianmuError.toString());
        } else {
            a(tianmuError);
        }
        if (tianmuError == null || this.r == null) {
            return;
        }
        if (tianmuError.getCode() == -3015 || tianmuError.getCode() == -3014) {
            this.r.deleteAdCatch();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tianmu.ad.listener.SplashAdListener
    public void onAdTick(long j) {
        if (e() == 0 || ((SplashAd) e()).getListener() == null) {
            return;
        }
        ((SplashAd) e()).getListener().onAdTick(j);
    }

    @Override // com.tianmu.c.d.e
    public void q() {
        this.r = null;
        o oVar = this.s;
        if (oVar != null) {
            oVar.e();
            this.s = null;
        }
        super.q();
    }

    @Override // com.tianmu.c.d.e
    public p a() {
        return new p();
    }

    @Override // com.tianmu.c.d.e, com.tianmu.ad.base.BaseAdListener
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onAdClick(SplashAdInfo splashAdInfo) {
        super.onAdClick(splashAdInfo);
        this.q = true;
    }

    @Override // com.tianmu.c.d.d
    public boolean a(p pVar) {
        return pVar != null && pVar.a();
    }
}
