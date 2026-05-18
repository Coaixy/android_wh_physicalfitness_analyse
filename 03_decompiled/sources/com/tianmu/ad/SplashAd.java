package com.tianmu.ad;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import androidx.annotation.NonNull;
import com.tianmu.ad.bean.SplashAdInfo;
import com.tianmu.ad.error.TianmuError;
import com.tianmu.ad.listener.SplashAdListener;
import com.tianmu.c.b.b.a;
import com.tianmu.c.d.e;
import com.tianmu.c.j.l;
import com.tianmu.c.o.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SplashAd extends a<SplashAdListener> {
    private View n;
    private long o;
    private boolean p;
    private f q;
    private SplashAdInfo r;
    private boolean s;

    public SplashAd(@NonNull Context context) {
        super(context);
        this.o = 5000L;
        this.s = true;
    }

    @Override // com.tianmu.c.b.b.a
    public e a() {
        f fVar = new f(this, this.f10493a);
        this.q = fVar;
        return fVar;
    }

    @Override // com.tianmu.c.b.b.a
    public String getAdType() {
        return "splash";
    }

    public long getCountDownTime() {
        return this.o;
    }

    @Override // com.tianmu.c.b.b.a
    public int getRenderType() {
        return 0;
    }

    public View getSkipView() {
        return this.n;
    }

    @Override // com.tianmu.c.b.b.a
    public void initAdInfo(l lVar) {
        SplashAdInfo splashAdInfo = new SplashAdInfo(lVar, this.q);
        this.r = splashAdInfo;
        this.q.onAdReceive(splashAdInfo);
        b();
    }

    public boolean isImmersive() {
        return this.p;
    }

    public boolean isMute() {
        return this.s;
    }

    public void loadAd(String str) {
        super.loadAd(str, 1);
    }

    @Override // com.tianmu.c.b.b.a
    public void onAdFailed(TianmuError tianmuError) {
        super.onAdFailed(tianmuError);
        b();
    }

    public void onAdSkip(SplashAdInfo splashAdInfo) {
        f fVar = this.q;
        if (fVar != null) {
            fVar.onAdSkip(splashAdInfo);
        }
    }

    @Override // com.tianmu.c.b.b.a
    public void release() {
        super.release();
        Handler handler = this.f10493a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f10493a = null;
        }
        SplashAdInfo splashAdInfo = this.r;
        if (splashAdInfo != null) {
            splashAdInfo.release();
            this.r = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000c, code lost:
    
        if (r4 > 5000) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCountDownTime(long r4) {
        /*
            r3 = this;
            r0 = 3000(0xbb8, double:1.482E-320)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8
        L6:
            r4 = r0
            goto Lf
        L8:
            r0 = 5000(0x1388, double:2.4703E-320)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto Lf
            goto L6
        Lf:
            r0 = 500(0x1f4, double:2.47E-321)
            long r4 = r4 + r0
            r3.o = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.ad.SplashAd.setCountDownTime(long):void");
    }

    public void setImmersive(boolean z) {
        this.p = z;
    }

    public void setMute(boolean z) {
        this.s = z;
    }

    public void setSensorDisable(boolean z) {
        this.i = z;
    }

    @Override // com.tianmu.c.b.b.a
    public void startLoopLoadAd() {
        f fVar = this.q;
        if (fVar != null) {
            fVar.a(getAdPosId(), 1);
        }
    }

    public SplashAd(@NonNull Context context, @NonNull View view) {
        super(context);
        this.o = 5000L;
        this.s = true;
        this.n = view;
    }

    @Override // com.tianmu.c.b.b.a
    public void setListener(SplashAdListener splashAdListener) {
        super.setListener((SplashAd) splashAdListener);
    }
}
