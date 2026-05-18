package com.kwad.components.ad.reward.presenter.f;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.e.j;
import com.kwad.components.ad.reward.e.n;
import com.kwad.components.ad.reward.g;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.components.core.webview.jshandler.az;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.b.e;
import com.kwad.sdk.R;
import com.kwad.sdk.components.t;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h extends g implements j, com.kwad.components.ad.reward.presenter.platdetail.actionbar.a {

    @Nullable
    private View AB;
    private boolean Ax;
    private boolean Ay;
    private az de;
    private boolean AC = false;
    private com.kwad.components.ad.reward.e.g mPlayEndPageListener = new com.kwad.components.ad.reward.e.a() { // from class: com.kwad.components.ad.reward.presenter.f.h.1
        @Override // com.kwad.components.ad.reward.e.g
        public final void cX() {
            h.this.AA.setVisibility(8);
        }
    };
    private g.a AE = new g.a() { // from class: com.kwad.components.ad.reward.presenter.f.h.2
        @Override // com.kwad.components.ad.reward.g.a
        public final void hk() {
            h.this.Ay = true;
        }

        @Override // com.kwad.components.ad.reward.g.a
        public final void hl() {
            h.this.Ay = true;
            h.this.kp();
        }

        @Override // com.kwad.components.ad.reward.g.a
        public final void hm() {
            h.this.Ay = false;
            if (h.this.de != null) {
                h.this.de.yB();
            }
        }

        @Override // com.kwad.components.ad.reward.g.a
        public final void hn() {
            h.this.Ay = false;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void kp() {
        az azVar = this.de;
        if (azVar == null || !this.Ay) {
            return;
        }
        if (this.Ax) {
            azVar.yA();
            return;
        }
        azVar.yw();
        this.de.yx();
        this.Ax = true;
    }

    private e.b ks() {
        return new e.b() { // from class: com.kwad.components.ad.reward.presenter.f.h.3
            @Override // com.kwad.components.core.webview.tachikoma.b.e.b
            public final int kt() {
                if (h.this.tM.sJ != null) {
                    return com.kwad.sdk.c.a.a.px2dip(h.this.getContext(), r0.dt());
                }
                if (h.this.AB == null) {
                    return 0;
                }
                return h.this.AB.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? com.kwad.sdk.c.a.a.px2dip(h.this.getContext(), h.this.AB.getHeight() + ((ViewGroup.MarginLayoutParams) r0).bottomMargin) : com.kwad.sdk.c.a.a.px2dip(h.this.getContext(), h.this.AB.getHeight());
            }
        };
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void a(PlayableSource playableSource, @Nullable n nVar) {
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.tM.a(this.AE);
        this.tM.f6461se.a(this);
        this.tM.b(this.mPlayEndPageListener);
        com.kwad.components.ad.reward.a.gn().a(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void az() {
        super.az();
        kp();
        this.AC = true;
        this.AA.setVisibility(0);
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dm() {
        if (this.AC) {
            this.AA.setVisibility(0);
        }
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dn() {
        if (this.AC) {
            this.AA.setVisibility(8);
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void f(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTKReaderScene() {
        return "tk_top_floor_bar";
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final String getTkTemplateId() {
        return com.kwad.sdk.core.response.b.b.ea(this.tM.mAdTemplate);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.g
    public final int je() {
        return R.id.ksad_js_topfloor;
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yy();
            this.de.yz();
        }
        super.onUnbind();
        this.tM.b(this.AE);
        this.tM.f6461se.b(this);
        this.tM.c(this.mPlayEndPageListener);
        com.kwad.components.ad.reward.a.gn().b(this);
        this.tM.a((com.kwad.components.core.webview.tachikoma.f.a) null);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(TKRenderFailReason tKRenderFailReason) {
        az azVar = this.de;
        if (azVar != null) {
            azVar.yy();
            this.de.yz();
        }
        this.AC = false;
        this.AA.setVisibility(8);
    }

    @Override // com.kwad.components.core.webview.tachikoma.j
    public final void a(ae.a aVar) {
        float bA = com.kwad.sdk.c.a.a.bA(getContext());
        float screenHeight = com.kwad.sdk.c.a.a.getScreenHeight(getContext());
        aVar.width = (int) ((com.kwad.sdk.c.a.a.getScreenWidth(getContext()) / bA) + 0.5f);
        aVar.height = (int) ((screenHeight / bA) + 0.5f);
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(t tVar, com.kwad.sdk.core.webview.b bVar) {
        super.a(tVar, bVar);
        tVar.c(new com.kwad.components.core.webview.tachikoma.b.e(ks()));
    }

    @Override // com.kwad.components.ad.reward.presenter.f.d, com.kwad.components.core.webview.tachikoma.j
    public final void a(az azVar) {
        super.a(azVar);
        this.de = azVar;
    }

    @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.a
    public final void a(RewardActionBarControl.ShowActionBarResult showActionBarResult, View view) {
        this.AB = view;
    }
}
