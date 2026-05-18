package com.kwad.components.ad.interstitial.f;

import androidx.annotation.Nullable;
import com.kwad.components.core.video.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e extends b implements a.c {
    private static long nh = 1000;
    private AdTemplate mAdTemplate;
    private c mp;

    @Nullable
    private a ni;
    private int nj;

    /* JADX INFO: Access modifiers changed from: private */
    public void P(int i) {
        c cVar = this.mp;
        com.kwad.components.ad.interstitial.h.d dVar = cVar.mq;
        if (dVar == null) {
            return;
        }
        if (i != 0) {
            dVar.b(true, i);
        } else {
            if (cVar.dX()) {
                return;
            }
            this.mp.c(getContext(), this.mAdTemplate);
            ex();
            c cVar2 = this.mp;
            cVar2.a(true, -1, cVar2.cx);
        }
    }

    private void ex() {
        com.kwad.sdk.core.video.videoview.a aVar = this.mp.cx;
        if (aVar != null) {
            aVar.release();
        }
        this.mp.lc.dismiss();
        this.mp.aa();
    }

    @Override // com.kwad.components.core.video.a.c
    public final void aq() {
    }

    @Override // com.kwad.components.core.video.a.c
    public final void ar() {
        if (this.mp.dX()) {
            return;
        }
        this.mp.c(getContext(), this.mAdTemplate);
        ex();
    }

    @Override // com.kwad.components.ad.interstitial.f.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.sdk.core.d.c.d("InterstitialPlayablePresenter", this + " onBind");
        c cVar = (c) Sr();
        this.mp = cVar;
        AdTemplate adTemplate = cVar.mAdTemplate;
        this.mAdTemplate = adTemplate;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        long j = eM.adInsertScreenInfo.autoCloseTime;
        if (j > 0) {
            this.nj = (int) Math.min(com.kwad.components.ad.interstitial.b.b.b(eM), j);
        } else {
            this.nj = com.kwad.components.ad.interstitial.b.b.b(eM);
        }
        com.kwad.components.ad.interstitial.h.d dVar = this.mp.mq;
        if (dVar != null) {
            dVar.b(true, this.nj);
        }
        if (com.kwad.sdk.core.response.b.a.bg(eM)) {
            this.ni = null;
            this.mp.a(this);
        } else {
            a aVar = new a(this, (byte) 0);
            this.ni = aVar;
            by.a(aVar, null, 1000L);
        }
    }

    @Override // com.kwad.components.core.video.a.c
    public final void d(long j) {
        P(this.nj - ((int) (j / 1000)));
    }

    @Override // com.kwad.components.ad.interstitial.f.b
    public final void dT() {
        super.dT();
        a aVar = this.ni;
        if (aVar != null) {
            aVar.s(false);
        }
    }

    @Override // com.kwad.components.ad.interstitial.f.b
    public final void dU() {
        super.dU();
        a aVar = this.ni;
        if (aVar != null) {
            aVar.s(true);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.sdk.core.d.c.d("InterstitialPlayablePresenter", this + " onUnbind");
        this.mp.b(this);
        a aVar = this.ni;
        if (aVar != null) {
            aVar.r(true);
            by.c(this.ni);
            this.ni = null;
        }
    }

    @Override // com.kwad.components.core.video.a.c
    public final void onVideoPlayStart() {
    }

    public class a implements Runnable {
        private int nk;
        private boolean nl;
        private boolean nm;

        private a() {
            this.nk = Integer.MIN_VALUE;
            this.nl = false;
            this.nm = false;
        }

        public final void r(boolean z) {
            this.nm = true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.nm) {
                return;
            }
            if (this.nl) {
                by.a(this, null, e.nh);
                return;
            }
            if (this.nk == Integer.MIN_VALUE) {
                this.nk = e.this.nj;
            }
            if (this.nk < 0) {
                return;
            }
            com.kwad.sdk.core.d.c.d("InterstitialPlayablePresenter", e.this.toString() + ", this: " + toString() + " PlayableTimerRunnable run : " + this.nk);
            e.this.P(this.nk);
            this.nk = this.nk + (-1);
            by.a(this, null, e.nh);
        }

        public final void s(boolean z) {
            this.nl = z;
        }

        public /* synthetic */ a(e eVar, byte b) {
            this();
        }
    }
}
