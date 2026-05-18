package com.kwad.components.ad.reward.presenter.c;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.kwad.components.ad.reward.g;
import com.kwad.components.ad.reward.model.EcOrderCardStyle;
import com.kwad.components.ad.reward.monitor.c;
import com.kwad.components.ad.reward.monitor.d;
import com.kwad.components.ad.reward.presenter.b;
import com.kwad.components.core.video.j;
import com.kwad.components.core.video.m;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends b {
    private List<Integer> cr;
    private AdInfo mAdInfo;
    private m wp;
    private final j xO = new j();
    private long sH = 0;
    private Handler iS = new Handler(Looper.getMainLooper());
    private boolean xP = true;
    private volatile boolean eL = false;
    private Runnable xQ = new Runnable() { // from class: com.kwad.components.ad.reward.presenter.c.a.1
        @Override // java.lang.Runnable
        public final void run() {
            if (a.this.xO.xR()) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - a.this.xO.xT();
                int xU = a.this.xO.xS().xU();
                a.this.tM.a(elapsedRealtime, a.this.xO.xS().xV(), xU);
            } else if (a.this.xP) {
                a.this.tM.a(5000L, 5000L, 1);
            }
            com.kwad.components.core.p.a.vK().bb(a.this.mAdTemplate);
        }
    };
    private m wq = new m() { // from class: com.kwad.components.ad.reward.presenter.c.a.2
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            a.this.iO();
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayPaused() {
            super.onMediaPlayPaused();
            a.this.xO.xQ();
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            a.this.c(j2);
            a.this.sH = j2;
            a.this.xO.xQ();
            a.a(a.this, false);
            a.this.tM.sH = j2;
            if (a.this.eL) {
                return;
            }
            a.b(a.this, true);
            com.kwad.components.core.p.a.vK().a(a.this.mAdTemplate, System.currentTimeMillis(), 1);
            d.b(a.this.tM.sr, a.this.mAdTemplate, a.this.tM.mPageEnterTime);
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            a.this.ji();
        }
    };
    private m jL = new m() { // from class: com.kwad.components.ad.reward.presenter.c.a.3
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayCompleted() {
            a.this.iO();
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayError(int i, int i2) {
            super.onMediaPlayError(i, i2);
            d.a(a.this.tM.sr, a.this.tM.mAdTemplate, a.this.tM.sQ, i, i2);
            c.c(a.this.tM.sr, a.this.mAdTemplate);
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayPaused() {
            super.onMediaPlayPaused();
            a.this.xO.xQ();
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            a.this.c(j2);
            a.this.sH = j2;
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayStart() {
            super.onMediaPlayStart();
            a.this.ji();
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlaying() {
            super.onMediaPlaying();
            a.this.xO.xQ();
            a.a(a.this, false);
            if (a.this.eL) {
                return;
            }
            a.b(a.this, true);
            com.kwad.components.core.p.a.vK().a(a.this.mAdTemplate, System.currentTimeMillis(), 1);
            d.b(a.this.tM.sr, a.this.mAdTemplate, a.this.tM.mPageEnterTime);
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.l
        public final void onVideoPlayBufferingPaused() {
            super.onVideoPlayBufferingPaused();
            a.this.xO.xP();
            a.this.iS.removeCallbacks(a.this.xQ);
            a.this.iS.postDelayed(a.this.xQ, 5000L);
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.l
        public final void onVideoPlayBufferingPlaying() {
            super.onVideoPlayBufferingPlaying();
            a.this.xO.xP();
            a.this.iS.removeCallbacks(a.this.xQ);
            a.this.iS.postDelayed(a.this.xQ, 5000L);
        }
    };

    private void checkExposure() {
        AdInfo adInfo = this.mAdInfo;
        long j = adInfo.adRewardInfo.callBackStrategyInfo.impressionCheckMs;
        if (j <= 0 || com.kwad.sdk.core.response.b.a.ak(adInfo) <= 5000) {
            return;
        }
        this.iS.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.c.a.4
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.components.ad.reward.m.a(1, a.this.tM);
            }
        }, j);
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        AdInfo eM = e.eM(this.mAdTemplate);
        this.mAdInfo = eM;
        this.cr = com.kwad.sdk.core.response.b.a.bt(eM);
        if (this.tM.sc.ln()) {
            this.wp = this.wq;
        } else {
            this.wp = this.jL;
        }
        this.tM.sc.a(this.wp);
        this.iS.postDelayed(this.xQ, 5000L);
    }

    public final void iO() {
        g gVar = this.tM;
        if (!gVar.sr || !gVar.sw) {
            com.kwad.sdk.core.adlog.c.g(this.mAdTemplate, gVar.mReportExtData);
        }
        this.xO.xQ();
    }

    public final void ji() {
        this.eL = false;
        EcOrderCardStyle createFromAdInfo = EcOrderCardStyle.createFromAdInfo(this.mAdInfo);
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        if (createFromAdInfo != null) {
            a.C0779a c0779a = new a.C0779a();
            c0779a.aKy = String.valueOf(createFromAdInfo.getValue());
            bVar.b(c0779a);
        }
        if (!this.mAdTemplate.mPvReported) {
            checkExposure();
        }
        com.kwad.components.ad.reward.j.b.a(true, this.mAdTemplate, null, bVar);
        com.kwad.sdk.core.adlog.c.f(this.mAdTemplate, this.tM.mReportExtData);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.iS.removeCallbacksAndMessages(null);
        this.tM.sc.b(this.wp);
        j.a xS = this.xO.xS();
        com.kwad.components.core.p.a.vK().a(this.tM.mAdTemplate, this.sH, xS.xV(), xS.xU());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(long j) {
        int ceil = (int) Math.ceil(j / 1000.0f);
        List<Integer> list = this.cr;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Integer num : this.cr) {
            if (ceil >= num.intValue()) {
                com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, ceil, this.tM.mReportExtData);
                this.cr.remove(num);
                return;
            }
        }
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.xP = false;
        return false;
    }

    public static /* synthetic */ boolean b(a aVar, boolean z) {
        aVar.eL = true;
        return true;
    }
}
