package com.kwad.components.ad.draw.presenter.livecard;

import android.view.View;
import android.widget.TextView;
import com.kwad.components.offline.api.core.adlive.IAdLivePlayModule;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener;
import com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.draw.b.a implements View.OnClickListener {
    private IAdLivePlayModule dJ;
    private KSFrameLayout ej;
    private KsLiveAuthorView ek;
    private TextView el;
    private TextView em;
    private TextView en;
    private final AdLivePlayStateListener eo = new AdLivePlayStateListenerAdapter() { // from class: com.kwad.components.ad.draw.presenter.livecard.b.1
        @Override // com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListenerAdapter, com.kwad.components.offline.api.core.adlive.listener.AdLivePlayStateListener
        public final void onLivePlayEnd() {
            super.onLivePlayEnd();
            if (b.this.ej != null) {
                b.this.ej.setVisibility(0);
            }
        }
    };
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;

    private void aS() {
        this.dJ.registerAdLivePlayStateListener(this.eo);
        this.ej.setOnClickListener(this);
        this.ek.setOnClickListener(this);
        this.em.setOnClickListener(this);
        this.en.setOnClickListener(this);
        this.el.setOnClickListener(this);
    }

    private void initView() {
        KSFrameLayout kSFrameLayout = (KSFrameLayout) findViewById(R.id.ksad_draw_live_end);
        this.ej = kSFrameLayout;
        this.ek = (KsLiveAuthorView) kSFrameLayout.findViewById(R.id.ksad_draw_author_icon);
        this.el = (TextView) this.ej.findViewById(R.id.ksad_draw_live_end_app_name);
        this.en = (TextView) this.ej.findViewById(R.id.ksad_live_actionbar_btn);
        this.em = (TextView) this.ej.findViewById(R.id.ksad_draw_live_end_text);
        this.ek.j(this.dG.mAdTemplate);
        this.el.setText(com.kwad.sdk.core.response.b.a.cq(this.mAdInfo));
        this.em.setText(com.kwad.sdk.core.response.b.a.ay(this.mAdInfo));
        this.en.setText(com.kwad.sdk.core.response.b.a.aI(this.mAdInfo));
        this.ej.setVisibility(8);
    }

    @Override // com.kwad.components.ad.draw.b.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        com.kwad.components.ad.draw.b.b bVar = this.dG;
        this.dJ = bVar.dJ;
        AdTemplate adTemplate = bVar.mAdTemplate;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = e.eM(adTemplate);
        if (this.dJ == null) {
            return;
        }
        initView();
        aS();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.ej)) {
            this.dG.a(2, view.getContext(), 53, 2);
            return;
        }
        if (view.equals(this.ek)) {
            this.dG.a(2, view.getContext(), 15, 2);
            return;
        }
        if (view.equals(this.em)) {
            this.dG.a(2, view.getContext(), 17, 2);
        } else if (view.equals(this.el)) {
            this.dG.a(2, view.getContext(), 16, 2);
        } else if (view.equals(this.en)) {
            this.dG.a(2, view.getContext(), 26, 1);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        IAdLivePlayModule iAdLivePlayModule = this.dJ;
        if (iAdLivePlayModule == null) {
            return;
        }
        iAdLivePlayModule.unRegisterAdLivePlayStateListener(this.eo);
    }
}
