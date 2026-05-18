package com.tianmu.ad;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.tianmu.ad.bean.BannerAdInfo;
import com.tianmu.ad.entity.AdSize;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.listener.BannerAdListener;
import com.tianmu.biz.listener.g;
import com.tianmu.c.b.b.a;
import com.tianmu.c.d.e;
import com.tianmu.c.j.f;
import com.tianmu.c.j.l;
import com.tianmu.c.p.r;
import com.tianmu.c.p.s;
import com.tianmu.config.ErrorConfig;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class BannerAd extends a<BannerAdListener> {
    private ViewGroup n;
    private long o;
    private com.tianmu.c.b.d.a p;
    private Handler q;
    private com.tianmu.c.o.a r;
    private f s;
    private boolean t;
    private AdSize u;

    public BannerAd(@NonNull Context context) {
        super(context);
        this.o = 0L;
        this.q = new Handler(Looper.getMainLooper());
        this.n = new FrameLayout(context);
        this.t = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x000c, code lost:
    
        if (r3 > 120) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setAutoRefresh(int r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L4
            r3 = 0
            goto Lf
        L4:
            r0 = 15
            if (r3 >= r0) goto La
        L8:
            r3 = r0
            goto Lf
        La:
            r0 = 120(0x78, float:1.68E-43)
            if (r3 <= r0) goto Lf
            goto L8
        Lf:
            int r3 = r3 * 1000
            long r0 = (long) r3
            r2.o = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.ad.BannerAd.setAutoRefresh(int):void");
    }

    @Override // com.tianmu.c.b.b.a
    public e a() {
        f a2 = r.L().a(getPosId());
        this.s = a2;
        this.u = a2 != null ? a2.a() : new AdSize(640, 100);
        f fVar = this.s;
        setAutoRefresh(fVar != null ? fVar.d() : 0);
        com.tianmu.c.o.a aVar = new com.tianmu.c.o.a(this, this.q);
        this.r = aVar;
        return aVar;
    }

    @Override // com.tianmu.c.b.b.a
    public String getAdType() {
        return "banner";
    }

    public long getAutoRefresh() {
        return this.o;
    }

    public ViewGroup getContainer() {
        return this.n;
    }

    @Override // com.tianmu.c.b.b.a
    public int getRenderType() {
        return 0;
    }

    @Override // com.tianmu.c.b.b.a
    public void initAdInfo(l lVar) {
        BannerAdInfo bannerAdInfo = new BannerAdInfo(lVar, this.r);
        com.tianmu.c.b.d.a aVar = new com.tianmu.c.b.d.a(this, this.u, this.t);
        this.p = aVar;
        aVar.a(bannerAdInfo);
        bannerAdInfo.setAdView(this.p);
        onAdReceive(bannerAdInfo);
        b();
    }

    public void loadAd(String str) {
        super.loadAd(str, 1);
    }

    @Override // com.tianmu.c.b.b.a
    public void onAdFailed(TianmuError tianmuError) {
        super.onAdFailed(tianmuError);
        b();
    }

    public void onAdReceive(BannerAdInfo bannerAdInfo) {
        com.tianmu.c.o.a aVar = this.r;
        if (aVar != null) {
            aVar.onAdReceive(bannerAdInfo);
        }
    }

    public void pause() {
        com.tianmu.c.b.d.a aVar;
        if (getAutoRefresh() <= 0 || (aVar = this.p) == null) {
            return;
        }
        aVar.k();
    }

    @Override // com.tianmu.c.b.b.a
    public void release() {
        super.release();
        Handler handler = this.q;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.q = null;
        }
        com.tianmu.c.b.d.a aVar = this.p;
        if (aVar != null) {
            aVar.f();
            this.p = null;
        }
    }

    public void requestAutoRefreshAd() {
        if (!s.i().e()) {
            a(true);
        } else {
            s.i().b((g) null);
            onAdFailed(new TianmuError(ErrorConfig.LOCAL_KEYS_EXPIRE_AD_EMPTY_ERROR, "返回的广告数据为空"));
        }
    }

    public void resume() {
        com.tianmu.c.b.d.a aVar;
        if (getAutoRefresh() <= 0 || (aVar = this.p) == null) {
            return;
        }
        aVar.l();
    }

    @Override // com.tianmu.c.b.b.a
    public void startLoopLoadAd() {
        com.tianmu.c.o.a aVar = this.r;
        if (aVar != null) {
            aVar.a(this.s, 1);
        }
    }

    @Deprecated
    public BannerAd(@NonNull Context context, @NonNull ViewGroup viewGroup) {
        super(context);
        this.o = 0L;
        this.q = new Handler(Looper.getMainLooper());
        this.n = viewGroup;
        this.t = true;
    }

    @Override // com.tianmu.c.b.b.a
    public void setListener(BannerAdListener bannerAdListener) {
        super.setListener((BannerAd) bannerAdListener);
    }
}
