package com.kwad.components.ad.nativead.b;

import android.text.TextUtils;
import android.widget.ImageView;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.nativead.a.a {
    private ImageView dQ;
    private com.kwad.sdk.core.response.model.b dR;
    private Runnable dS = new Runnable() { // from class: com.kwad.components.ad.nativead.b.b.2
        @Override // java.lang.Runnable
        public final void run() {
            com.kwad.sdk.c.a.a.d(b.this.dQ, b.this.dR.getWidth(), b.this.dR.getHeight());
            b.this.dQ.setImageDrawable(null);
            KSImageLoader.loadImage(b.this.dQ, b.this.dR.getUrl(), b.this.py.mAdTemplate);
        }
    };

    @Override // com.kwad.components.ad.nativead.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.sdk.core.response.model.b by = com.kwad.sdk.core.response.b.a.by(com.kwad.sdk.core.response.b.e.eM(this.py.mAdTemplate));
        this.dR = by;
        if (TextUtils.isEmpty(by.getUrl())) {
            return;
        }
        getRootView().post(this.dS);
        this.dQ.setVisibility(0);
        m mVar = new m() { // from class: com.kwad.components.ad.nativead.b.b.1
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlaying() {
                super.onMediaPlaying();
                if (b.this.dQ.getVisibility() == 0) {
                    b.this.dQ.setVisibility(8);
                }
            }
        };
        this.mVideoPlayStateListener = mVar;
        this.py.pz.b((l) mVar);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.dQ = (ImageView) findViewById(R.id.ksad_video_first_frame);
    }

    @Override // com.kwad.components.ad.nativead.a.a, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        getRootView().removeCallbacks(this.dS);
    }
}
