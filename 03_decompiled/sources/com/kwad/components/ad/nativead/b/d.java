package com.kwad.components.ad.nativead.b;

import android.view.View;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.aq;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.components.ad.nativead.a.a {
    private View pM;

    /* JADX INFO: Access modifiers changed from: private */
    public void fC() {
        if (this.pM.getVisibility() != 0) {
            return;
        }
        this.pM.setVisibility(8);
    }

    @Override // com.kwad.components.ad.nativead.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        if (aq.isNetworkConnected(this.pM.getContext())) {
            this.pM.setVisibility(8);
            return;
        }
        this.pM.setVisibility(0);
        m mVar = new m() { // from class: com.kwad.components.ad.nativead.b.d.1
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                d.this.fC();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlaying() {
                super.onMediaPlaying();
                d.this.fC();
            }
        };
        this.mVideoPlayStateListener = mVar;
        this.py.pz.b((l) mVar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.pM = findViewById(R.id.ksad_video_network_unavailable);
    }
}
