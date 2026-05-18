package com.kwad.components.ad.splashscreen.d;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.kwad.components.ad.k.b;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.contentalliance.a.a.b;
import com.kwad.sdk.core.j.c;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.a.c;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.cb;
import com.kwad.sdk.utils.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends b implements c {
    private String Cd;
    private final List<j.a> Cg;
    private OfflineOnAudioConflictListener Ci;
    public int Hi;
    private boolean Kg;
    public long Kh;
    private Context mContext;
    private KsVideoPlayConfig mVideoPlayConfig;
    private VideoPlayerStatus mVideoPlayerStatus;
    private boolean qq;

    public a(@NonNull AdTemplate adTemplate, @NonNull final DetailVideoView detailVideoView, KsVideoPlayConfig ksVideoPlayConfig) {
        super(adTemplate, detailVideoView);
        this.Cg = new ArrayList();
        this.Ci = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.ad.splashscreen.d.a.1
            @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
            public final void onAudioBeOccupied() {
                synchronized (a.this.Cg) {
                    try {
                        Iterator it = a.this.Cg.iterator();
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
                synchronized (a.this.Cg) {
                    try {
                        Iterator it = a.this.Cg.iterator();
                        while (it.hasNext()) {
                            ((j.a) it.next()).onAudioBeReleased();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.mVideoPlayConfig = ksVideoPlayConfig;
        this.mContext = detailVideoView.getContext();
        String bd = com.kwad.sdk.core.response.b.a.bd(e.eM(adTemplate));
        this.mVideoPlayerStatus = adTemplate.mVideoPlayerStatus;
        e.eM(adTemplate);
        this.Hi = h.af(adTemplate) ? 2 : 1;
        File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(bd);
        if (cM != null && cM.exists()) {
            this.Cd = cM.getAbsolutePath();
        }
        this.MQ.a(new c.e() { // from class: com.kwad.components.ad.splashscreen.d.a.2
            @Override // com.kwad.sdk.core.video.a.c.e
            public final void a(com.kwad.sdk.core.video.a.c cVar) {
                com.kwad.sdk.core.d.c.d("SplashPlayModule", " onPrepared");
                detailVideoView.post(new bi() { // from class: com.kwad.components.ad.splashscreen.d.a.2.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        com.kwad.components.ad.splashscreen.monitor.b.mq();
                        AdTemplate adTemplate2 = a.this.mAdTemplate;
                        a aVar = a.this;
                        com.kwad.components.ad.splashscreen.monitor.b.a(adTemplate2, 1, aVar.Hi, 2, elapsedRealtime - aVar.Kh, elapsedRealtime - aVar.mAdTemplate.showTime);
                        boolean a2 = cb.a(detailVideoView, 50, true);
                        com.kwad.sdk.core.d.c.d("SplashPlayModule", " onPrepared" + a2);
                        if (a2) {
                            a.this.MQ.start();
                        }
                    }
                });
            }
        });
        com.kwad.components.core.t.a.aN(this.mContext).a(this.Ci);
    }

    private void bs() {
        com.kwad.sdk.contentalliance.a.a.b IC = new b.a(this.mAdTemplate).a(this.mVideoPlayerStatus).dO(this.Cd).dP(com.kwad.sdk.core.response.b.h.b(e.eN(this.mAdTemplate))).b(com.kwad.sdk.contentalliance.a.a.a.ci(this.mAdTemplate)).IC();
        this.Kh = SystemClock.elapsedRealtime();
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.e(this.mAdTemplate, 1, this.Hi);
        this.MQ.a(IC, this.mDetailVideoView);
        KsVideoPlayConfig ksVideoPlayConfig = this.mVideoPlayConfig;
        if (ksVideoPlayConfig != null) {
            setAudioEnabled(ksVideoPlayConfig.isVideoSoundEnable(), false);
        }
        this.MQ.prepareAsync();
    }

    public final void ah(boolean z) {
        this.Kg = true;
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        resume();
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        pause();
    }

    public final long getCurrentPosition() {
        return this.MQ.getCurrentPosition();
    }

    public final void nB() {
        if (this.MQ.xl() == null) {
            bs();
        }
        this.MQ.start();
    }

    @Override // com.kwad.components.ad.k.b, com.kwad.components.ad.k.a
    public final void release() {
        super.release();
        com.kwad.components.core.t.a.aN(this.mContext).b(this.Ci);
    }

    @Override // com.kwad.components.ad.k.b, com.kwad.components.ad.k.a
    public final void resume() {
        super.resume();
        if (this.qq && this.Kg) {
            com.kwad.components.core.t.a.aN(this.mContext).bd(false);
            if (com.kwad.components.core.t.a.aN(this.mContext).wC()) {
                this.qq = false;
                setAudioEnabled(false, false);
            }
        }
    }

    @Override // com.kwad.components.ad.k.a
    public final void setAudioEnabled(boolean z, boolean z2) {
        this.qq = z;
        if (z && z2) {
            com.kwad.components.core.t.a.aN(this.mContext).bd(true);
        }
        this.MQ.setAudioEnabled(z);
    }

    public final void a(j.a aVar) {
        this.Cg.add(aVar);
    }

    public final void b(j.a aVar) {
        this.Cg.remove(aVar);
    }
}
