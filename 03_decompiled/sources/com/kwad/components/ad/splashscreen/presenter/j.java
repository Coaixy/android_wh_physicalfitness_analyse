package com.kwad.components.ad.splashscreen.presenter;

import android.os.SystemClock;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class j extends e {
    /* JADX INFO: Access modifiers changed from: private */
    public void dc() {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate);
        a(new b(), true);
        a(new c(), true);
        if (com.kwad.sdk.core.response.b.a.bg(eM)) {
            a(new d(), true);
            a(new t(), true);
        } else {
            a(new h(), true);
        }
        if (this.Hc.Gv) {
            a(new s(), true);
        } else {
            boolean dU = com.kwad.sdk.core.response.b.b.dU(eM);
            boolean dY = com.kwad.sdk.core.response.b.b.dY(eM);
            boolean eg = com.kwad.sdk.core.response.b.b.eg(eM);
            if (com.kwad.sdk.core.response.b.b.ea(eM)) {
                a(new q(), true);
            } else if (dU) {
                a(new o(), true);
            } else if (dY) {
                a(new m(), true);
            } else if (eg) {
                a(new s(), true);
            } else {
                a(new s(), true);
            }
        }
        if (com.kwad.sdk.core.response.b.a.aT(eM)) {
            a(new f(), true);
        }
        if (!this.Hc.bT) {
            a(new com.kwad.components.ad.splashscreen.presenter.playcard.b(), true);
        }
        a(new a(), true);
        a(new g(), true);
        try {
            com.kwad.components.ad.splashscreen.h hVar = this.Hc;
            if (hVar.mStartRenderTime > 0) {
                com.kwad.sdk.commercial.convert.d.b(com.kwad.sdk.core.response.b.e.eG(hVar.mAdTemplate), 1, SystemClock.elapsedRealtime() - this.Hc.mStartRenderTime);
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.j.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                j.this.dc();
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        findViewById(R.id.splash_play_card_view).setVisibility(0);
    }
}
