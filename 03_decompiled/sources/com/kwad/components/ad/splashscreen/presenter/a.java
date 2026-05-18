package com.kwad.components.ad.splashscreen.presenter;

import android.view.View;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends e implements com.kwad.sdk.widget.d {
    private View GR;
    private boolean GS;

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        this.Hc.c(1, view.getContext(), 53, 2);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar == null) {
            return;
        }
        this.GS = com.kwad.sdk.core.response.b.d.eB(hVar.mAdTemplate);
        boolean o = com.kwad.components.ad.splashscreen.h.o(com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate));
        this.GR.setVisibility(o ? 0 : 8);
        if (o) {
            new com.kwad.sdk.widget.h(this.GR.getContext(), this.GR, this);
        }
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
        com.kwad.sdk.core.d.c.d("FullScreenTouchConvertPresenter", "onSlide: enableSlickClick: " + this.GS);
        if (this.GS) {
            this.Hc.c(1, view.getContext(), 153, 2);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.GR = findViewById(R.id.ksad_splash_actionbar_full_screen);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }
}
