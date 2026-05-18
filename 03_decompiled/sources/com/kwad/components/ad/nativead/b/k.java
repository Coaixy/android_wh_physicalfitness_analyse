package com.kwad.components.ad.nativead.b;

import android.widget.ProgressBar;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k extends com.kwad.components.ad.nativead.a.a {
    private ProgressBar qc;

    /* JADX INFO: Access modifiers changed from: private */
    public void U(int i) {
        this.qc.setProgress(i);
        if (this.qc.getVisibility() == 0) {
            return;
        }
        this.qc.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fK() {
        if (this.qc.getVisibility() != 0) {
            return;
        }
        this.qc.setVisibility(8);
    }

    @Override // com.kwad.components.ad.nativead.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.qc.setProgress(0);
        this.qc.setVisibility(8);
        m mVar = new m() { // from class: com.kwad.components.ad.nativead.b.k.1
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayCompleted() {
                k.this.fK();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayError(int i, int i2) {
                k.this.fK();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayProgress(long j, long j2) {
                k.this.U(j != 0 ? (int) ((j2 * 100.0f) / j) : 0);
            }
        };
        this.mVideoPlayStateListener = mVar;
        this.py.pz.b((l) mVar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.qc = (ProgressBar) findViewById(R.id.ksad_video_progress);
    }
}
