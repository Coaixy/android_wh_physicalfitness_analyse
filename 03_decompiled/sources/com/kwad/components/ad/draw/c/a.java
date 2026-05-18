package com.kwad.components.ad.draw.c;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.ad.k.b;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.components.core.widget.a.c;
import com.kwad.sdk.contentalliance.a.a.b;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.b.h;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.video.a.c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.o;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends b {
    private long fm;
    private c fn;
    private com.kwad.sdk.contentalliance.a.a.a fo;
    private boolean fp;
    private boolean fq;
    private int fr;
    public boolean fs;
    public int ft;
    private boolean fu;
    private final com.kwad.sdk.core.j.c fv;
    private Context mContext;

    public a(@NonNull AdTemplate adTemplate, @NonNull c cVar, @NonNull DetailVideoView detailVideoView) {
        super(adTemplate, detailVideoView);
        this.fq = false;
        this.fr = -1;
        this.fs = true;
        this.ft = 0;
        this.fv = new com.kwad.sdk.core.j.c() { // from class: com.kwad.components.ad.draw.c.a.3
            @Override // com.kwad.sdk.core.j.c
            public final void bt() {
                if (a.this.fo == null) {
                    a aVar = a.this;
                    aVar.fo = com.kwad.sdk.contentalliance.a.a.a.ci(aVar.mAdTemplate);
                    a.this.MQ.a(a.this.fo);
                }
                if (a.this.fu || a.this.fp || !a.this.bp()) {
                    return;
                }
                a.this.resume();
            }

            @Override // com.kwad.sdk.core.j.c
            public final void bu() {
                a.this.pause();
            }
        };
        this.fm = com.kwad.sdk.core.response.b.a.ae(e.eM(this.mAdTemplate));
        this.fn = cVar;
        this.mContext = detailVideoView.getContext();
        bs();
        if (com.kwad.sdk.core.response.b.a.cg(e.eM(this.mAdTemplate))) {
            this.MQ.setVolume(0.0f, 0.0f);
            this.fq = true;
        }
        this.MQ.a(new c.e() { // from class: com.kwad.components.ad.draw.c.a.1
            @Override // com.kwad.sdk.core.video.a.c.e
            public final void a(com.kwad.sdk.core.video.a.c cVar2) {
                try {
                    a.this.start(o.fq(a.this.mAdTemplate));
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean bp() {
        int i = this.ft;
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            return this.fs;
        }
        return false;
    }

    private void bs() {
        this.MQ.a(new b.a(this.mAdTemplate).dO(e.eO(this.mAdTemplate)).dP(h.b(e.eN(this.mAdTemplate))).a(this.mAdTemplate.mVideoPlayerStatus).b(new com.kwad.sdk.contentalliance.a.a.a(this.mAdTemplate, System.currentTimeMillis())).IC(), this.mDetailVideoView);
        this.MQ.prepareAsync();
        if (this.fr != -1 || this.fq) {
            setVideoSound(!this.fq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void start(long j) {
        if (this.fn.af() && bp() && !this.fu) {
            this.MQ.a(new com.kwad.sdk.contentalliance.a.a.a(this.mAdTemplate, j));
            this.MQ.start();
        }
    }

    public final void bo() {
        long fq = o.fq(this.mAdTemplate);
        if (this.MQ.xl() == null) {
            bs();
        }
        start(fq);
        this.fn.a(this.fv);
        b((l) new m() { // from class: com.kwad.components.ad.draw.c.a.2
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayCompleted() {
                a.a(a.this, true);
            }
        });
    }

    public final void bq() {
        this.fo = null;
        this.fn.b(this.fv);
        this.MQ.release();
    }

    public final boolean br() {
        return this.fu;
    }

    @Override // com.kwad.components.ad.k.b, com.kwad.components.ad.k.a
    public final void resume() {
        super.resume();
        com.kwad.components.core.t.a.aN(this.mContext).bd(false);
    }

    public final void setVideoSound(boolean z) {
        com.kwad.components.core.video.b bVar = this.MQ;
        if (bVar == null) {
            return;
        }
        if (z) {
            bVar.setVolume(1.0f, 1.0f);
            this.fq = false;
        } else {
            bVar.setVolume(0.0f, 0.0f);
            this.fq = true;
        }
        this.fr = 1;
    }

    public final void g(boolean z) {
        this.fp = z;
    }

    public static /* synthetic */ boolean a(a aVar, boolean z) {
        aVar.fu = true;
        return true;
    }
}
