package com.kwad.components.ad.draw.presenter;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.b.e;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.draw.b.a {
    private ImageView dQ;
    private com.kwad.sdk.core.response.model.b dR;
    private l mVideoPlayStateListener = new m() { // from class: com.kwad.components.ad.draw.presenter.b.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlaying() {
            super.onMediaPlaying();
            if (b.this.dQ.getVisibility() == 0) {
                b.this.dQ.setVisibility(8);
            }
        }
    };
    private Runnable dS = new Runnable() { // from class: com.kwad.components.ad.draw.presenter.b.2
        @Override // java.lang.Runnable
        public final void run() {
            int width = b.this.getRootView().getWidth();
            ViewGroup.LayoutParams layoutParams = b.this.dQ.getLayoutParams();
            int width2 = b.this.dR.getWidth();
            int height = b.this.dR.getHeight();
            if (width2 == 0 || height == 0 || height > width2) {
                layoutParams.width = -1;
                layoutParams.height = -1;
                b.this.dQ.setLayoutParams(layoutParams);
            } else {
                layoutParams.width = width;
                layoutParams.height = (int) ((height / (width2 * 1.0f)) * width);
                b.this.dQ.setLayoutParams(layoutParams);
                b.this.dQ.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
            b.this.dQ.setImageDrawable(null);
            KSImageLoader.loadImage(b.this.dQ, b.this.dR.getUrl(), b.this.dG.mAdTemplate);
        }
    };

    @Override // com.kwad.components.ad.draw.b.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.sdk.core.response.model.b by = com.kwad.sdk.core.response.b.a.by(e.eM(this.dG.mAdTemplate));
        this.dR = by;
        if (TextUtils.isEmpty(by.getUrl())) {
            return;
        }
        getRootView().post(this.dS);
        this.dQ.setVisibility(0);
        com.kwad.components.ad.draw.c.a aVar = this.dG.dI;
        if (aVar != null) {
            aVar.b(this.mVideoPlayStateListener);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.dQ = (ImageView) findViewById(R.id.ksad_video_first_frame);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        getRootView().removeCallbacks(this.dS);
        com.kwad.components.ad.draw.c.a aVar = this.dG.dI;
        if (aVar != null) {
            aVar.a(this.mVideoPlayStateListener);
        }
    }
}
