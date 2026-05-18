package com.kwad.components.ad.nativead.d;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.k.b;
import com.kwad.components.ad.nativead.g;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.l.a;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.m;
import com.kwad.components.core.widget.a.c;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.contentalliance.a.a.b;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.b.h;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.a.c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.o;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends b {
    private KsAdVideoPlayConfig bZ;
    private OfflineOnAudioConflictListener cI;
    private boolean cw;
    private a.b fK;
    private c fn;
    private final com.kwad.sdk.core.j.c fv;
    private boolean hasNoCache;
    private final AdInfo mAdInfo;
    private Context mContext;
    private boolean qq;
    private boolean qr;
    private m qs;
    private int qt;
    private long qu;

    public a(@NonNull final AdTemplate adTemplate, c cVar, @NonNull DetailVideoView detailVideoView, @Nullable KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        super(adTemplate, detailVideoView);
        this.hasNoCache = false;
        this.fv = new com.kwad.sdk.core.j.c() { // from class: com.kwad.components.ad.nativead.d.a.4
            @Override // com.kwad.sdk.core.j.c
            public final void bt() {
                com.kwad.components.core.l.a.tl().a(a.this.getCurrentVoiceItem());
                a.this.fQ();
            }

            @Override // com.kwad.sdk.core.j.c
            public final void bu() {
                com.kwad.components.core.l.a.tl().c(a.this.fK);
                a.this.pause();
            }
        };
        this.cI = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.nativead.d.a.6
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                a.c(a.this, false);
                a.this.setAudioEnabled(false);
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
            }
        };
        if (cVar == null) {
            View view = (View) detailVideoView.getParent();
            cVar = new g(view == null ? detailVideoView : view);
        }
        this.fn = cVar;
        AdInfo eM = e.eM(this.mAdTemplate);
        this.mAdInfo = eM;
        if (!(ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) || ((KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig).getVideoSoundValue() == 0) {
            this.qq = com.kwad.sdk.core.response.b.a.cf(eM);
        } else {
            this.qq = ksAdVideoPlayConfig.isVideoSoundEnable();
        }
        this.bZ = ksAdVideoPlayConfig;
        this.mContext = detailVideoView.getContext();
        if (ksAdVideoPlayConfig != null) {
            try {
                this.hasNoCache = ksAdVideoPlayConfig.isNoCache();
            } catch (Throwable th) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th);
            }
        }
        m mVar = new m() { // from class: com.kwad.components.ad.nativead.d.a.1
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayError(int i, int i2) {
                super.onMediaPlayError(i, i2);
                com.kwad.components.core.p.a.vK().g(adTemplate, i, i2);
            }
        };
        this.qs = mVar;
        this.MQ.c(mVar);
        bs();
        this.MQ.a(new c.e() { // from class: com.kwad.components.ad.nativead.d.a.2
            @Override // com.kwad.sdk.core.video.a.c.e
            public final void a(com.kwad.sdk.core.video.a.c cVar2) {
                try {
                    if (a.this.fR() && a.this.fn.af() && a.this.fP()) {
                        a.this.MQ.a(com.kwad.sdk.contentalliance.a.a.a.ci(a.this.mAdTemplate));
                        com.kwad.components.core.l.a.tl().a(a.this.getCurrentVoiceItem());
                        a.this.MQ.start(a.this.qu);
                    }
                } catch (Throwable th2) {
                    ServiceProvider.reportSdkCaughtException(th2);
                }
            }
        });
    }

    public static /* synthetic */ int a(a aVar, int i) {
        aVar.qt = 3;
        return 3;
    }

    private void bs() {
        this.MQ.a(new b.a(this.mAdTemplate).dO(e.eO(this.mAdTemplate)).dP(h.b(e.eN(this.mAdTemplate))).a(this.mAdTemplate.mVideoPlayerStatus).bD(this.hasNoCache).b(com.kwad.sdk.contentalliance.a.a.a.ci(this.mAdTemplate)).IC(), true, true, this.mDetailVideoView);
        setAudioEnabled(h(this.qq));
        if (fR()) {
            this.MQ.prepareAsync();
            com.kwad.components.core.t.a.aN(this.mContext).a(this.cI);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fP() {
        int i = this.qt;
        return (i == 3 || i == 2) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fQ() {
        int i = this.qt;
        if (i == 1) {
            start();
            return;
        }
        if (i == 2) {
            pause();
        } else if (i != 3) {
            resume();
        } else {
            stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fR() {
        if (this.qr) {
            return true;
        }
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.bZ;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 1) {
                return aq.isNetworkConnected(this.mContext);
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 2) {
                return aq.isWifiConnected(this.mContext);
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 3) {
                return false;
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
                return aq.isWifiConnected(this.mContext) || (kSAdVideoPlayConfigImpl.isDataFlowAutoStart() && aq.isMobileConnected(this.mContext));
            }
        }
        if (com.kwad.sdk.core.response.b.a.ch(this.mAdInfo) && aq.isNetworkConnected(this.mContext)) {
            return true;
        }
        return com.kwad.sdk.core.response.b.a.ci(this.mAdInfo) && aq.isWifiConnected(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a.b getCurrentVoiceItem() {
        if (this.fK == null) {
            this.fK = new a.b(new a.c() { // from class: com.kwad.components.ad.nativead.d.a.5
                @Override // com.kwad.components.core.l.a.c
                public final void bF() {
                    a aVar = a.this;
                    aVar.setAudioEnabled(aVar.h(aVar.qq));
                }
            });
        }
        return this.fK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAudioEnabled(boolean z) {
        this.MQ.setAudioEnabled(z);
    }

    private void start() {
        if (this.qr) {
            resume();
        } else {
            fS();
        }
    }

    private void stop() {
        this.MQ.complete();
    }

    public final void V(int i) {
        this.qt = i;
        if (this.fn.af()) {
            fQ();
        }
    }

    public final void bo() {
        o.fp(this.mAdTemplate);
        if (this.MQ.xl() == null) {
            bs();
        }
        if (fR() && this.fn.af()) {
            this.MQ.a(com.kwad.sdk.contentalliance.a.a.a.ci(this.mAdTemplate));
            com.kwad.components.core.l.a.tl().a(getCurrentVoiceItem());
            this.MQ.start(this.qu);
        }
        this.MQ.c(new m() { // from class: com.kwad.components.ad.nativead.d.a.3
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayCompleted() {
                super.onMediaPlayCompleted();
                a.this.qu = 0L;
                a.a(a.this, 3);
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayProgress(long j, long j2) {
                if (j != 0) {
                    a.this.qu = j2;
                }
            }
        });
        this.fn.a(this.fv);
    }

    public final void bq() {
        o.fn(this.mAdTemplate);
        this.fn.b(this.fv);
        this.MQ.release();
        com.kwad.components.core.l.a.tl().c(this.fK);
        com.kwad.components.core.t.a.aN(this.mContext).b(this.cI);
    }

    public final void fS() {
        this.qr = true;
        this.mAdInfo.isAllowVideoAutoPlay = true;
        if (this.fn.af()) {
            o.fo(this.mAdTemplate);
            this.MQ.a(com.kwad.sdk.contentalliance.a.a.a.ci(this.mAdTemplate));
            com.kwad.components.core.l.a.tl().a(getCurrentVoiceItem());
            this.MQ.start(this.qu);
        }
    }

    @Override // com.kwad.components.ad.k.b, com.kwad.components.ad.k.a
    public final void resume() {
        com.kwad.components.core.l.a.tl().a(getCurrentVoiceItem());
        setAudioEnabled(h(this.qq));
        if (fR()) {
            this.MQ.start(this.qu);
        }
    }

    public static /* synthetic */ boolean c(a aVar, boolean z) {
        aVar.cw = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(boolean z) {
        if (!z) {
            return false;
        }
        if (this.fK != null) {
            com.kwad.components.core.l.a.tl();
            if (!com.kwad.components.core.l.a.b(this.fK)) {
                return false;
            }
        }
        if (!com.kwad.sdk.core.config.e.hJ()) {
            return !com.kwad.components.core.t.a.aN(this.mContext).wD() ? com.kwad.components.core.t.a.aN(this.mContext).bd(false) : !com.kwad.components.core.t.a.aN(this.mContext).wC();
        }
        if (!this.cw) {
            this.cw = com.kwad.components.core.t.a.aN(this.mContext).bd(true);
        }
        return this.cw;
    }
}
