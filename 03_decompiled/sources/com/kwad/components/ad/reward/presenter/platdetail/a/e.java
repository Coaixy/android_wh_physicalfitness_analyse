package com.kwad.components.ad.reward.presenter.platdetail.a;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.e.g;
import com.kwad.components.ad.reward.e.j;
import com.kwad.components.ad.reward.e.n;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.as;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e extends com.kwad.components.ad.reward.presenter.b implements j {
    private g mPlayEndPageListener = new com.kwad.components.ad.reward.e.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.e.1
        @Override // com.kwad.components.ad.reward.e.g
        public final void cX() {
            e.this.jK();
        }
    };
    private View zs;
    private View zt;
    private ImageView zu;

    public e() {
        a(new com.kwad.components.ad.reward.presenter.platdetail.a());
        a(new com.kwad.components.ad.reward.presenter.d.a());
    }

    private void jJ() {
        if (!this.tM.st) {
            this.zt.setVisibility(8);
        }
        this.zs.setVisibility(0);
        getContext();
        if (com.kwad.components.ad.reward.g.O(this.tM.mAdTemplate) && as.VD()) {
            this.zu.setVisibility(8);
        }
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void a(PlayableSource playableSource, @Nullable n nVar) {
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.zs.setVisibility(0);
        this.zt.setVisibility(8);
        this.tM.b(this.mPlayEndPageListener);
        com.kwad.components.ad.reward.a.gn().a(this);
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dm() {
        jJ();
    }

    @Override // com.kwad.components.ad.reward.e.j
    public final void dn() {
        jK();
    }

    public final void jK() {
        if (this.tM.st) {
            this.zs.setVisibility(8);
        } else {
            this.zs.setVisibility(8);
            this.zt.setVisibility(0);
        }
        getContext();
        if (com.kwad.components.ad.reward.g.O(this.tM.mAdTemplate) && as.VD()) {
            this.zu.setVisibility(0);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.zs = findViewById(R.id.ksad_play_detail_top_toolbar);
        this.zt = findViewById(R.id.ksad_play_end_top_toolbar);
        this.zu = (ImageView) findViewById(R.id.ksad_blur_end_cover);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        jJ();
        this.tM.c(this.mPlayEndPageListener);
        com.kwad.components.ad.reward.a.gn().b(this);
        this.zt.setVisibility(8);
    }
}
