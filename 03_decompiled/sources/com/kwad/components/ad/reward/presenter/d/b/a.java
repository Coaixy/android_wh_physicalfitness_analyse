package com.kwad.components.ad.reward.presenter.d.b;

import android.view.View;
import android.widget.TextView;
import com.kwad.components.ad.reward.g;
import com.kwad.components.core.e.d.a;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.components.ad.reward.presenter.b implements View.OnClickListener, c {
    private TextView zI;
    private TextView zJ;

    private void dq() {
        g gVar = this.tM;
        com.kwad.sdk.core.adlog.c.b(gVar.mAdTemplate, 17, gVar.mReportExtData);
    }

    private void jT() {
        String eA = com.kwad.sdk.core.response.b.d.eA(this.tM.mAdTemplate);
        if (this.tM.mScreenOrientation == 1) {
            this.zJ.setVisibility(8);
            this.zI.setText(eA);
            this.zI.setVisibility(0);
            this.zI.setOnClickListener(this);
        } else {
            this.zI.setVisibility(8);
            this.zJ.setText(eA);
            this.zJ.setVisibility(0);
            this.zJ.setOnClickListener(this);
        }
        dq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jU() {
        com.kwad.sdk.core.adlog.c.b dS = new com.kwad.sdk.core.adlog.c.b().f(this.tM.mRootContainer.getTouchCoords()).dS(39);
        g gVar = this.tM;
        com.kwad.components.ad.reward.j.b.a(gVar.mAdTemplate, "native_id", "endTopBar", dS, gVar.mReportExtData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdClick() {
        this.tM.sb.cW();
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
    }

    @Override // com.kwad.components.ad.reward.presenter.d.b.c
    public final void jV() {
        if (this.tM.sE) {
            return;
        }
        jT();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.zI || view == this.zJ) {
            com.kwad.components.core.e.d.a.a(new a.C0705a(view.getContext()).aF(this.tM.mAdTemplate).b(this.tM.mApkDownloadHelper).as(false).aD(1).a(new a.b() { // from class: com.kwad.components.ad.reward.presenter.d.b.a.1
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    a.this.jU();
                    a.this.notifyAdClick();
                }
            }));
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.zI = (TextView) findViewById(R.id.ksad_end_left_call_btn);
        this.zJ = (TextView) findViewById(R.id.ksad_end_right_call_btn);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.zI.setVisibility(8);
        this.zJ.setVisibility(8);
    }
}
