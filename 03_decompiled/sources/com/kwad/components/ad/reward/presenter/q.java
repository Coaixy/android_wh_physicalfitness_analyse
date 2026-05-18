package com.kwad.components.ad.reward.presenter;

import android.view.View;
import com.kwad.components.ad.reward.widget.KsToastView;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.by;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class q extends b {
    private KsToastView wG;
    private Runnable wJ;
    private float wx;
    private r wz;
    private boolean wH = false;
    private boolean wI = false;
    private boolean wK = false;
    private boolean wA = false;
    private com.kwad.components.ad.reward.e.g mPlayEndPageListener = new com.kwad.components.ad.reward.e.a() { // from class: com.kwad.components.ad.reward.presenter.q.1
        @Override // com.kwad.components.ad.reward.e.g
        public final void cX() {
            q.this.wG.setVisibility(8);
        }
    };

    public q(r rVar) {
        this.wz = rVar;
    }

    private synchronized void iP() {
        if (this.wA) {
            return;
        }
        com.kwad.sdk.core.adlog.c.d(this.tM.mAdTemplate, (JSONObject) null, new com.kwad.sdk.core.adlog.c.b().dU(192).az(this.tM.sc.getPlayDuration()));
        this.wA = true;
    }

    private void iU() {
        this.wJ = new Runnable() { // from class: com.kwad.components.ad.reward.presenter.q.3
            @Override // java.lang.Runnable
            public final void run() {
                if (q.this.wK) {
                    return;
                }
                if (q.this.wG != null) {
                    q.this.wG.setVisibility(8);
                }
                com.kwad.components.ad.reward.a.gn().a(PlayableSource.PENDANT_AUTO);
            }
        };
    }

    private void iV() {
        by.c(this.wJ);
        this.wJ = null;
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        if (this.wG == null) {
            KsToastView ksToastView = (KsToastView) findViewById(R.id.ksad_toast_view);
            this.wG = ksToastView;
            ksToastView.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.reward.presenter.q.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q.a(q.this, true);
                    q.this.wG.setVisibility(8);
                    com.kwad.components.ad.reward.a.gn().a(PlayableSource.PENDANT_CLICK_AUTO);
                }
            });
        }
        this.tM.b(this.mPlayEndPageListener);
    }

    public final void iS() {
        if (this.wI) {
            return;
        }
        iP();
        this.wI = true;
        this.wG.setVisibility(0);
        this.wG.ak(3);
        iU();
        by.a(this.wJ, null, 3000L);
    }

    public final void iT() {
        this.wI = false;
        this.wG.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.wx = com.kwad.components.ad.reward.a.b.hM();
        this.wH = com.kwad.components.ad.reward.a.b.hN() && com.kwad.components.ad.reward.a.b.hO();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        iV();
        this.tM.c(this.mPlayEndPageListener);
    }

    public static /* synthetic */ boolean a(q qVar, boolean z) {
        qVar.wK = true;
        return true;
    }
}
