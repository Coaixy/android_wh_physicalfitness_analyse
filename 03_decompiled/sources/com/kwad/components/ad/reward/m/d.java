package com.kwad.components.ad.reward.m;

import android.content.Context;
import androidx.annotation.MainThread;
import com.kwad.components.ad.reward.g;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.k;
import com.kwad.components.core.video.m;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.contentalliance.a.a.b;
import com.kwad.sdk.core.response.b.h;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.a.c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.components.ad.k.b implements g.a {
    private String Cd;
    private AtomicBoolean Ce;
    private boolean Cf;
    private final List<j.a> Cg;
    private final List<Object> Ch;
    private OfflineOnAudioConflictListener Ci;
    private Context mContext;
    private KsVideoPlayConfig mVideoPlayConfig;
    private VideoPlayerStatus mVideoPlayerStatus;
    private boolean nm;
    private boolean qq;
    private m qs;
    private g tM;

    public d(g gVar, DetailVideoView detailVideoView) {
        super(gVar.mAdTemplate, detailVideoView);
        this.Ce = new AtomicBoolean(false);
        this.Cf = false;
        this.nm = false;
        this.Cg = new ArrayList();
        this.Ch = new ArrayList();
        this.Ci = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.reward.m.d.1
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                d.a(d.this, true);
                if (d.this.MQ != null) {
                    d.this.MQ.setAudioEnabled(false);
                }
                synchronized (d.this.Cg) {
                    try {
                        Iterator it = d.this.Cg.iterator();
                        while (it.hasNext()) {
                            ((j.a) it.next()).onAudioBeOccupied();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeReleased() {
                synchronized (d.this.Cg) {
                    try {
                        Iterator it = d.this.Cg.iterator();
                        while (it.hasNext()) {
                            ((j.a) it.next()).onAudioBeReleased();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.tM = gVar;
        this.mContext = gVar.mContext;
        this.mVideoPlayConfig = gVar.mVideoPlayConfig;
        this.mVideoPlayerStatus = this.mAdTemplate.mVideoPlayerStatus;
        this.Cd = getVideoUrl();
    }

    private void bs() {
        if (ll()) {
            return;
        }
        this.MQ.a(new b.a(this.mAdTemplate).dO(this.Cd).dP(h.b(com.kwad.sdk.core.response.b.e.eN(this.mAdTemplate))).a(this.mVideoPlayerStatus).b(com.kwad.sdk.contentalliance.a.a.a.ci(this.mAdTemplate)).IC(), this.mDetailVideoView);
        KsVideoPlayConfig ksVideoPlayConfig = this.mVideoPlayConfig;
        if (ksVideoPlayConfig != null) {
            setAudioEnabled(ksVideoPlayConfig.isVideoSoundEnable(), false);
        }
        this.MQ.prepareAsync();
    }

    private String getVideoUrl() {
        return ll() ? "" : k.j(this.mContext, this.mAdTemplate);
    }

    private boolean ll() {
        return com.kwad.sdk.core.response.b.a.cW(com.kwad.sdk.core.response.b.e.eM(this.mAdTemplate));
    }

    private void stop() {
        pause();
        this.nm = true;
    }

    @Override // com.kwad.components.ad.k.b, com.kwad.components.ad.k.a
    public final long getPlayDuration() {
        if (this.Ce.get()) {
            return super.getPlayDuration();
        }
        return 0L;
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hk() {
        this.Cf = false;
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hl() {
        if (this.nm) {
            return;
        }
        resume();
        if (this.qq || (com.kwad.components.ad.reward.a.b.hJ() && this.Cf)) {
            com.kwad.components.core.t.a.aN(this.mContext).bd(com.kwad.components.ad.reward.a.b.hJ());
            if (com.kwad.components.ad.reward.a.b.hJ() && this.Cf) {
                this.Cf = false;
                this.qq = true;
                setAudioEnabled(true, false);
            } else {
                if (this.tM.sa || !com.kwad.components.core.t.a.aN(this.mContext).wC()) {
                    return;
                }
                this.qq = false;
                setAudioEnabled(false, false);
            }
        }
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hm() {
        pause();
    }

    @Override // com.kwad.components.ad.reward.g.a
    public final void hn() {
        com.kwad.components.core.video.b bVar;
        this.Cf = false;
        if (!this.Ce.get() || (bVar = this.MQ) == null) {
            return;
        }
        bVar.d(this.qs);
        this.MQ.release();
    }

    public final void lj() {
        if (this.Ce.get()) {
            return;
        }
        this.Ce.set(true);
        bs();
        m mVar = new m() { // from class: com.kwad.components.ad.reward.m.d.2
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayError(int i, int i2) {
                super.onMediaPlayError(i, i2);
                com.kwad.components.core.p.a.vK().g(d.this.mAdTemplate, i, i2);
            }
        };
        this.qs = mVar;
        this.MQ.c(mVar);
        this.MQ.a(new c.e() { // from class: com.kwad.components.ad.reward.m.d.3
            @Override // com.kwad.sdk.core.video.a.c.e
            public final void a(com.kwad.sdk.core.video.a.c cVar) {
                try {
                    com.kwad.sdk.core.c.b.LQ();
                    if (com.kwad.sdk.core.c.b.isAppOnForeground()) {
                        d.this.MQ.start();
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
        this.MQ.start();
        com.kwad.components.core.t.a.aN(this.mContext).a(this.Ci);
    }

    public final void lk() {
        Iterator<Object> it = this.Ch.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // com.kwad.components.ad.k.b, com.kwad.components.ad.k.a
    public final void pause() {
        if (!this.Ce.get() || this.MQ == null || ll()) {
            return;
        }
        super.pause();
    }

    @Override // com.kwad.components.ad.k.b, com.kwad.components.ad.k.a
    @MainThread
    public final void release() {
        super.release();
        com.kwad.components.core.t.a.aN(this.mContext).b(this.Ci);
    }

    @Override // com.kwad.components.ad.k.b, com.kwad.components.ad.k.a
    public final void resume() {
        this.nm = false;
        if (!this.Ce.get() || this.MQ == null || ll() || g.b(this.tM)) {
            return;
        }
        super.resume();
    }

    @Override // com.kwad.components.ad.k.a
    public final void setAudioEnabled(boolean z, boolean z2) {
        this.qq = z;
        if (!this.Ce.get() || this.MQ == null) {
            return;
        }
        if (z && z2) {
            com.kwad.components.core.t.a.aN(this.mContext).bd(true);
        }
        this.MQ.setAudioEnabled(z);
    }

    @Override // com.kwad.components.ad.k.a
    @Deprecated
    public final void skipToEnd() {
        com.kwad.components.core.video.b bVar;
        if (!this.Ce.get() || (bVar = this.MQ) == null) {
            return;
        }
        bVar.onPlayStateChanged(9);
        stop();
    }

    public static /* synthetic */ boolean a(d dVar, boolean z) {
        dVar.Cf = true;
        return true;
    }

    public final void b(j.a aVar) {
        this.Cg.remove(aVar);
    }

    public final void a(j.a aVar) {
        this.Cg.add(aVar);
    }
}
