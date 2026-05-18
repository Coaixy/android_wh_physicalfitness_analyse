package com.kwad.components.ad.nativead.b;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends com.kwad.components.ad.nativead.a.a implements View.OnClickListener, View.OnTouchListener {
    private MotionEvent pR;
    private ViewGroup pW;
    private TextView pX;

    /* JADX INFO: Access modifiers changed from: private */
    public void fD() {
        try {
            this.pX.setText(com.kwad.sdk.core.response.b.a.aI(com.kwad.sdk.core.response.b.e.eM(this.py.mAdTemplate)));
            this.pW.setOnClickListener(this);
            this.pW.setOnTouchListener(this);
            this.pW.setVisibility(0);
            this.pX.setVisibility(0);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fE() {
        try {
            this.pW.setVisibility(8);
            this.pX.setVisibility(8);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void fF() {
        com.kwad.components.core.e.d.a.a(new a.C0705a(getContext()).aF(this.py.mAdTemplate).b(this.py.mApkDownloadHelper).A(this.py.pz.getPlayDuration()).a(new a.b() { // from class: com.kwad.components.ad.nativead.b.h.3
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                com.kwad.sdk.core.adlog.c.a(h.this.py.mAdTemplate, 153, h.this.py.pt.getTouchCoords());
            }
        }));
    }

    private void fI() {
        com.kwad.components.core.e.d.a.a(new a.C0705a(getContext()).aF(this.py.mAdTemplate).aD(2).a(new a.b() { // from class: com.kwad.components.ad.nativead.b.h.2
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                com.kwad.sdk.core.adlog.c.a(h.this.py.mAdTemplate, 2, h.this.py.pt.getTouchCoords());
            }
        }));
    }

    private void n(View view) {
        if (view == this.pW) {
            fF();
            notifyAdClick();
        }
    }

    private void notifyAdClick() {
        ViewGroup viewGroup = this.pW;
        if (viewGroup != null) {
            this.py.pf.m(viewGroup);
        }
    }

    @Override // com.kwad.components.ad.nativead.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        m mVar = new m() { // from class: com.kwad.components.ad.nativead.b.h.1
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayCompleted() {
                h.this.fD();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                h.this.fE();
            }
        };
        this.mVideoPlayStateListener = mVar;
        this.py.pz.b((l) mVar);
        ViewGroup viewGroup = this.pW;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.py.pF) {
            fI();
            notifyAdClick();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.pW = (ViewGroup) findViewById(R.id.ksad_video_complete_h5_container);
        this.pX = (TextView) findViewById(R.id.ksad_h5_open);
        com.kwad.components.ad.nativead.a.a.a(this.pW, "NativePlayEndH5Presenter: R.id.ksad_video_complete_h5_container is null");
        com.kwad.components.ad.nativead.a.a.a(this.pX, "NativePlayEndH5Presenter: R.id.ksad_h5_open is null");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.pR = MotionEvent.obtain(motionEvent);
        } else if (action == 1 || action == 3) {
            if (com.kwad.sdk.utils.b.a(this.pR, motionEvent)) {
                com.kwad.components.ad.nativead.a.b bVar = this.py;
                if (bVar.pE && (motionEvent2 = this.pR) != null && com.kwad.sdk.utils.b.a(motionEvent2, motionEvent, bVar.mAdTemplate)) {
                    n(view);
                }
                z = true;
            }
            this.pR = null;
        }
        return z;
    }
}
