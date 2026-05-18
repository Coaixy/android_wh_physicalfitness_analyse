package com.kwad.components.ad.draw.presenter.b;

import android.view.ViewGroup;
import com.kwad.components.ad.draw.presenter.b.a;
import com.kwad.components.ad.draw.view.playcard.DrawCardApp;
import com.kwad.components.ad.draw.view.playcard.DrawCardH5;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.draw.b.a {
    private ViewGroup dU;
    private a.InterfaceC0641a eO = new a.InterfaceC0641a() { // from class: com.kwad.components.ad.draw.presenter.b.b.1
        @Override // com.kwad.components.ad.draw.presenter.b.a.InterfaceC0641a
        public final void aV() {
            b.this.aV();
        }
    };
    private DrawCardApp eR;
    private DrawCardH5 eS;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    /* JADX INFO: Access modifiers changed from: private */
    public void aV() {
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            aX();
        } else {
            aY();
        }
    }

    private void aX() {
        this.dU.setVisibility(8);
        this.eR.a(this.mAdTemplate, new DrawCardApp.a() { // from class: com.kwad.components.ad.draw.presenter.b.b.2
            @Override // com.kwad.components.ad.draw.view.playcard.DrawCardApp.a
            public final void ba() {
                b.this.dU.setVisibility(0);
            }

            @Override // com.kwad.components.ad.draw.view.playcard.DrawCardApp.a
            public final void bb() {
                b.this.aZ();
            }
        });
        this.eR.setVisibility(0);
        this.eR.bT();
    }

    private void aY() {
        this.dU.setVisibility(8);
        this.eS.a(this.mAdTemplate, new DrawCardH5.a() { // from class: com.kwad.components.ad.draw.presenter.b.b.3
            @Override // com.kwad.components.ad.draw.view.playcard.DrawCardH5.a
            public final void ba() {
                b.this.dU.setVisibility(0);
            }

            @Override // com.kwad.components.ad.draw.view.playcard.DrawCardH5.a
            public final void bb() {
                b.this.aZ();
            }
        });
        this.eS.setVisibility(0);
        this.eS.bT();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aZ() {
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, 29, this.dG.mRootContainer.getTouchCoords());
        KsDrawAd.AdInteractionListener adInteractionListener = this.dG.f1do;
        if (adInteractionListener != null) {
            adInteractionListener.onAdClicked();
        }
    }

    @Override // com.kwad.components.ad.draw.b.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        AdTemplate adTemplate = this.dG.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = e.eM(adTemplate);
        this.dG.dL.a(this.eO);
        this.eR.setVisibility(8);
        this.eS.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.dU = (ViewGroup) findViewById(R.id.ksad_ad_normal_container);
        this.eR = (DrawCardApp) findViewById(R.id.ksad_card_app_container);
        this.eS = (DrawCardH5) findViewById(R.id.ksad_card_h5_container);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.eR.release();
        this.eS.release();
        this.dG.dL.a((a.InterfaceC0641a) null);
    }
}
