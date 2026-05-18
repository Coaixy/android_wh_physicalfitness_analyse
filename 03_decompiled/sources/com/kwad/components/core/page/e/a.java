package com.kwad.components.core.page.e;

import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.kwad.components.core.proxy.f;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.b;
import com.kwad.components.core.video.k;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.contentalliance.a.a.b;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.b.h;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.a.c;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.kwad.components.core.n.a.a {
    private String Cd;
    private boolean Cf = false;
    private final List<j.a> Cg = new ArrayList();
    private OfflineOnAudioConflictListener Ci = new OfflineOnAudioConflictListener() { // from class: com.kwad.components.core.page.e.a.1
        @Override // com.kwad.components.offline.api.core.api.OfflineOnAudioConflictListener
        public final void onAudioBeOccupied() {
            a.a(a.this, true);
            if (a.this.MQ != null) {
                a.this.MQ.setAudioEnabled(false);
            }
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
    private b MQ;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private DetailVideoView mDetailVideoView;
    private KsVideoPlayConfig mVideoPlayConfig;
    private VideoPlayerStatus mVideoPlayerStatus;
    private boolean qq;
    private m qs;

    public a(@NonNull final AdTemplate adTemplate, @NonNull DetailVideoView detailVideoView, KsVideoPlayConfig ksVideoPlayConfig) {
        this.mVideoPlayConfig = ksVideoPlayConfig;
        this.mAdTemplate = adTemplate;
        Context context = detailVideoView.getContext();
        this.mContext = context;
        this.mVideoPlayerStatus = adTemplate.mVideoPlayerStatus;
        this.Cd = k.j(context, adTemplate);
        this.mDetailVideoView = detailVideoView;
        this.MQ = new b(detailVideoView, adTemplate);
        bs();
        m mVar = new m() { // from class: com.kwad.components.core.page.e.a.2
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayError(int i, int i2) {
                super.onMediaPlayError(i, i2);
                com.kwad.components.core.p.a.vK().g(adTemplate, i, i2);
            }
        };
        this.qs = mVar;
        this.MQ.c(mVar);
        this.MQ.a(new c.e() { // from class: com.kwad.components.core.page.e.a.3
            @Override // com.kwad.sdk.core.video.a.c.e
            public final void a(c cVar) {
                try {
                    a.this.MQ.start();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
        com.kwad.components.core.t.a.aN(this.mContext).a(this.Ci);
    }

    private void bs() {
        this.MQ.a(new b.a(this.mAdTemplate).dO(this.Cd).dP(h.b(e.eN(this.mAdTemplate))).a(this.mVideoPlayerStatus).b(com.kwad.sdk.contentalliance.a.a.a.ci(this.mAdTemplate)).IC(), this.mDetailVideoView);
        KsVideoPlayConfig ksVideoPlayConfig = this.mVideoPlayConfig;
        if (ksVideoPlayConfig != null) {
            setAudioEnabled(ksVideoPlayConfig.isVideoSoundEnable(), false);
        }
        this.MQ.prepareAsync();
    }

    private void pause() {
        SceneImpl sceneImpl;
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate.mXiaomiAppStoreDetailViewOpen && (sceneImpl = adTemplate.mAdScene) != null && sceneImpl.getAdStyle() == 2) {
            return;
        }
        this.MQ.pause();
    }

    private void resume() {
        this.MQ.resume();
    }

    private void setAudioEnabled(boolean z, boolean z2) {
        this.qq = z;
        this.MQ.setAudioEnabled(z);
    }

    @Override // com.kwad.components.core.n.a.a
    public final void c(f fVar) {
        resume();
    }

    @Override // com.kwad.components.core.n.a.a
    public final void d(f fVar) {
        pause();
    }

    @Override // com.kwad.components.core.n.a.a
    public final void hf() {
        this.Cf = false;
        if (this.MQ.xl() == null) {
            bs();
        }
    }

    @Override // com.kwad.components.core.n.a.a
    public final void hg() {
        this.Cf = false;
        com.kwad.components.core.video.b bVar = this.MQ;
        if (bVar != null) {
            bVar.d(this.qs);
            this.MQ.release();
        }
    }

    @MainThread
    public final void release() {
        com.kwad.components.core.video.b bVar = this.MQ;
        if (bVar != null) {
            bVar.clear();
            this.MQ.release();
        }
        com.kwad.components.core.t.a.aN(this.mContext).b(this.Ci);
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.Cf = true;
        return true;
    }

    @MainThread
    public final void b(l lVar) {
        if (lVar == null) {
            return;
        }
        this.MQ.d(lVar);
    }

    @MainThread
    public final void a(l lVar) {
        if (lVar == null) {
            return;
        }
        this.MQ.c(lVar);
    }
}
