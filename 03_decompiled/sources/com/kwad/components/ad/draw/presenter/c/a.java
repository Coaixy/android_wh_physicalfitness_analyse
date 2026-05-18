package com.kwad.components.ad.draw.presenter.c;

import androidx.annotation.Nullable;
import com.kwad.components.ad.draw.view.playend.DrawVideoTailFrame;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.draw.b.a {

    @Nullable
    private com.kwad.components.ad.l.b dM;
    private DrawVideoTailFrame fi;
    private l mVideoPlayStateListener = new m() { // from class: com.kwad.components.ad.draw.presenter.c.a.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayCompleted() {
            super.onMediaPlayCompleted();
            if (a.this.dM == null || !a.this.dM.aW()) {
                a.this.bn();
            } else {
                a.this.fi.setVisibility(8);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void bn() {
        this.fi.bW();
        this.fi.setVisibility(0);
    }

    @Override // com.kwad.components.ad.draw.b.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.draw.b.b bVar = this.dG;
        this.dM = bVar.dM;
        this.fi.j(bVar.mAdTemplate);
        this.fi.setAdBaseFrameLayout(this.dG.mRootContainer);
        this.fi.setApkDownloadHelper(this.dG.mApkDownloadHelper);
        this.fi.setVisibility(8);
        this.fi.setAdInteractionListener(this.dG.f1do);
        this.dG.dI.b(this.mVideoPlayStateListener);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.fi = (DrawVideoTailFrame) findViewById(R.id.ksad_video_tail_frame);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.dG.dI.a(this.mVideoPlayStateListener);
        this.fi.release();
    }
}
