package com.kwad.components.ad.nativead.b;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f extends com.kwad.components.ad.nativead.a.a implements View.OnClickListener, View.OnTouchListener {
    private TextView el;
    private ImageView gD;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    @Nullable
    private com.kwad.components.core.e.d.d mApkDownloadHelper;
    private ViewGroup pP;
    private TextView pQ;
    private MotionEvent pR;
    private KsAppDownloadListener pS = new com.kwad.sdk.core.download.a.a() { // from class: com.kwad.components.ad.nativead.b.f.2
        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFailed() {
            f.this.pQ.setText(com.kwad.sdk.core.response.b.a.aI(f.this.mAdInfo));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFinished() {
            f.this.pQ.setText(com.kwad.sdk.core.response.b.a.cF(f.this.mAdTemplate));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onIdle() {
            f.this.pQ.setText(com.kwad.sdk.core.response.b.a.aI(f.this.mAdInfo));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onInstalled() {
            f.this.pQ.setText(com.kwad.sdk.core.response.b.a.af(f.this.mAdInfo));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onProgressUpdate(int i) {
        }
    };

    private void T(int i) {
        com.kwad.components.ad.nativead.d.a aVar;
        a.C0705a b = new a.C0705a(getContext()).aF(this.mAdTemplate).aD(i).b(this.mApkDownloadHelper);
        com.kwad.components.ad.nativead.a.b bVar = this.py;
        com.kwad.components.core.e.d.a.a(b.A((bVar == null || (aVar = bVar.pz) == null) ? 0L : aVar.getPlayDuration()).a(new a.b() { // from class: com.kwad.components.ad.nativead.b.f.3
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                com.kwad.sdk.core.adlog.c.a(f.this.mAdTemplate, 2, f.this.py.pt.getTouchCoords());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fD() {
        KSImageLoader.loadAppIcon(this.gD, com.kwad.sdk.core.response.b.a.ct(this.mAdInfo), this.mAdTemplate, 12);
        this.el.setText(com.kwad.sdk.core.response.b.a.az(this.mAdInfo));
        this.pQ.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            dVar.b(this.pS);
        }
        this.pP.setOnClickListener(this);
        this.pP.setOnTouchListener(this);
        this.pP.setVisibility(0);
        this.el.setVisibility(0);
        this.pQ.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fE() {
        try {
            this.el.setVisibility(8);
            this.pQ.setVisibility(8);
            this.pP.setVisibility(8);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void fF() {
        com.kwad.components.core.e.d.a.a(new a.C0705a(getContext()).aF(this.py.mAdTemplate).b(this.py.mApkDownloadHelper).A(this.py.pz.getPlayDuration()).a(new a.b() { // from class: com.kwad.components.ad.nativead.b.f.4
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                com.kwad.sdk.core.adlog.c.a(f.this.py.mAdTemplate, 153, f.this.py.pt.getTouchCoords());
            }
        }));
    }

    private void n(View view) {
        if (view == this.pP) {
            fF();
            notifyAdClick();
        }
    }

    private void notifyAdClick() {
        ViewGroup viewGroup = this.pP;
        if (viewGroup != null) {
            this.py.pf.m(viewGroup);
        }
    }

    @Override // com.kwad.components.ad.nativead.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        AdTemplate adTemplate = this.py.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.mApkDownloadHelper = this.py.mApkDownloadHelper;
        m mVar = new m() { // from class: com.kwad.components.ad.nativead.b.f.1
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayCompleted() {
                try {
                    f.this.fD();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                    com.kwad.components.core.d.a.reportSdkCaughtException(th);
                }
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                f.this.fE();
            }
        };
        this.mVideoPlayStateListener = mVar;
        this.py.pz.b((l) mVar);
        ViewGroup viewGroup = this.pP;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.py.pF) {
            if (view == this.pP) {
                T(2);
                notifyAdClick();
            } else if (view == this.pQ) {
                T(1);
                notifyAdClick();
            }
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.pP = (ViewGroup) findViewById(R.id.ksad_video_complete_app_container);
        this.gD = (ImageView) findViewById(R.id.ksad_app_icon);
        this.el = (TextView) findViewById(R.id.ksad_app_name);
        this.pQ = (TextView) findViewById(R.id.ksad_app_download);
        com.kwad.components.ad.nativead.a.a.a(this.pP, "NativePlayEndAppPresenter: R.id.ksad_video_complete_app_container is null");
        com.kwad.components.ad.nativead.a.a.a(this.gD, "NativePlayEndAppPresenter: R.id.ksad_app_icon is null");
        com.kwad.components.ad.nativead.a.a.a(this.el, "NativePlayEndAppPresenter: R.id.ksad_app_name is null");
        com.kwad.components.ad.nativead.a.a.a(this.pQ, "NativePlayEndAppPresenter: R.id.ksad_app_download is null");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.pR = MotionEvent.obtain(motionEvent);
        } else if (action == 1 || action == 3) {
            if (com.kwad.sdk.utils.b.a(this.pR, motionEvent)) {
                if (this.py.pE && com.kwad.sdk.utils.b.a(this.pR, motionEvent, this.mAdTemplate)) {
                    n(view);
                }
                z = true;
            }
            this.pR = null;
        }
        return z;
    }

    @Override // com.kwad.components.ad.nativead.a.a, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            dVar.c(this.pS);
        }
    }
}
