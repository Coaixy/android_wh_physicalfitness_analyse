package com.kwad.components.ad.nativead.b;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.video.l;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.bw;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.nativead.a.a implements View.OnClickListener {
    private KsAdVideoPlayConfig bZ;
    private AdInfo mAdInfo;
    private ViewGroup pG;
    private ImageView pH;
    private TextView pI;

    public a(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        this.bZ = ksAdVideoPlayConfig;
    }

    private boolean e(AdInfo adInfo) {
        if (adInfo.isAllowVideoAutoPlay) {
            return true;
        }
        if (!aq.isNetworkConnected(getContext())) {
            return false;
        }
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.bZ;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 1) {
                return true;
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 2) {
                return aq.isWifiConnected(getContext());
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 3) {
                return false;
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
                return aq.isWifiConnected(getContext()) || (kSAdVideoPlayConfigImpl.isDataFlowAutoStart() && aq.isMobileConnected(getContext()));
            }
        }
        if (com.kwad.sdk.core.response.b.a.ch(adInfo)) {
            return true;
        }
        return com.kwad.sdk.core.response.b.a.ci(adInfo) && aq.isWifiConnected(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fB() {
        if (this.pG.getVisibility() != 0) {
            return;
        }
        this.pG.setVisibility(8);
    }

    @Override // com.kwad.components.ad.nativead.a.a, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.py.mAdTemplate);
        this.mAdInfo = eM;
        if (e(eM)) {
            this.pG.setVisibility(8);
        } else {
            this.pI.setText(bw.at(com.kwad.sdk.core.response.b.a.N(this.mAdInfo) * 1000));
            this.pH.setOnClickListener(this);
            this.py.mAdTemplate.mVideoPlayerStatus.mVideoPlayerBehavior = 2;
            this.pG.setVisibility(0);
        }
        m mVar = new m() { // from class: com.kwad.components.ad.nativead.b.a.1
            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlayStart() {
                super.onMediaPlayStart();
                a.this.fB();
            }

            @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
            public final void onMediaPlaying() {
                super.onMediaPlaying();
                a.this.fB();
            }
        };
        this.mVideoPlayStateListener = mVar;
        this.py.pz.b((l) mVar);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.pH) {
            this.py.pz.fS();
            this.mAdInfo.isAllowVideoAutoPlay = true;
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.pG = (ViewGroup) findViewById(R.id.ksad_data_flow_container);
        this.pH = (ImageView) findViewById(R.id.ksad_data_flow_play_btn);
        this.pI = (TextView) findViewById(R.id.ksad_data_flow_play_tip);
    }
}
