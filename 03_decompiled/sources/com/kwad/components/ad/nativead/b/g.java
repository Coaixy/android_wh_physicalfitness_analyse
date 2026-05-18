package com.kwad.components.ad.nativead.b;

import android.widget.ImageView;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g extends com.kwad.components.ad.nativead.a.a {
    private ImageView pU;

    /* JADX INFO: Access modifiers changed from: private */
    public void fG() {
        KSImageLoader.loadImage(this.pU, com.kwad.sdk.core.response.b.a.aa(com.kwad.sdk.core.response.b.e.eM(this.py.mAdTemplate)), this.py.mAdTemplate);
        this.pU.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fH() {
        if (this.pU.getVisibility() == 0) {
            this.pU.setVisibility(8);
        }
    }

    @Override // com.kwad.components.ad.nativead.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        m mVar = new m() { // from class: com.kwad.components.ad.nativead.b.g.1
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayCompleted() {
                g.this.fG();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                g.this.fH();
            }
        };
        this.mVideoPlayStateListener = mVar;
        this.py.pz.b((l) mVar);
        this.pU.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        ImageView imageView = (ImageView) findViewById(R.id.ksad_video_cover_image);
        this.pU = imageView;
        com.kwad.components.ad.nativead.a.a.a(imageView, "NativePlayEndCoverPresenter R.id.ksad_video_cover_image is null");
    }
}
