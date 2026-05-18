package com.kwad.components.ad.reward.presenter.d.b;

import android.view.View;
import com.kwad.components.ad.reward.g;
import com.kwad.components.ad.reward.presenter.f;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.b implements View.OnClickListener, c {
    private View zL;
    private boolean zM;
    private final Runnable zN = new Runnable() { // from class: com.kwad.components.ad.reward.presenter.d.b.b.1
        @Override // java.lang.Runnable
        public final void run() {
            if (b.this.getActivity() == null || b.this.getActivity().isFinishing()) {
                return;
            }
            b.this.jW();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void jW() {
        com.kwad.sdk.core.d.c.d("RewardPlayEndCloseBtn", "showPageCloseBtn mPlayEndH5ShowSuccess: " + this.tM.sV + ", needHideCloseButton: " + this.zM);
        if (this.tM.sV && this.zM) {
            return;
        }
        this.zL.setVisibility(0);
        this.zL.setAlpha(0.0f);
        this.zL.animate().alpha(1.0f).setDuration(500L).start();
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.zM = com.kwad.sdk.core.response.b.b.et(e.eM(this.tM.mAdTemplate));
    }

    @Override // com.kwad.components.ad.reward.presenter.d.b.c
    public final void jV() {
        g gVar = this.tM;
        if (gVar.sE) {
            return;
        }
        long j = gVar.sP;
        if (j == 0) {
            this.zN.run();
        } else {
            by.runOnUiThreadDelay(this.zN, j);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.zL) {
            PlayableSource gW = this.tM.gW();
            if (gW == null || !(gW.equals(PlayableSource.PENDANT_CLICK_NOT_AUTO) || gW.equals(PlayableSource.PENDANT_CLICK_AUTO) || gW.equals(PlayableSource.PENDANT_AUTO) || gW.equals(PlayableSource.ACTIONBAR_CLICK))) {
                f.v(this.tM);
            } else {
                com.kwad.components.ad.reward.a.gn().go();
            }
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        View findViewById = findViewById(R.id.ksad_end_close_btn);
        this.zL = findViewById;
        findViewById.setOnClickListener(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.zL.setVisibility(8);
        by.c(this.zN);
    }
}
