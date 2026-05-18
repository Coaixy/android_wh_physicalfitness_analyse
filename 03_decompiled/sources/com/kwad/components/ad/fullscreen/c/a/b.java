package com.kwad.components.ad.fullscreen.c.a;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.kwad.components.ad.reward.g;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.b implements View.OnClickListener {
    private m jL = new m() { // from class: com.kwad.components.ad.fullscreen.c.a.b.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            b.this.k(j2);
        }
    };
    private TextView kg;
    private String kh;
    private long ki;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;

    /* renamed from: do, reason: not valid java name */
    private void m89do() {
        this.ki = com.kwad.sdk.core.response.b.d.ey(this.mAdTemplate);
        String ez = com.kwad.sdk.core.response.b.d.ez(this.mAdTemplate);
        this.kh = ez;
        if (TextUtils.isEmpty(ez)) {
            return;
        }
        g gVar = this.tM;
        this.mApkDownloadHelper = gVar.mApkDownloadHelper;
        gVar.sc.a(this.jL);
    }

    private void dp() {
        if (this.kg.getVisibility() == 0) {
            return;
        }
        this.kg.setText(com.kwad.sdk.core.response.b.d.ez(this.mAdTemplate));
        this.kg.setVisibility(0);
        this.kg.setOnClickListener(this);
        dq();
    }

    private void dq() {
        com.kwad.sdk.core.adlog.c.b(this.mAdTemplate, 18, this.tM.mReportExtData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(long j) {
        if (j >= this.ki) {
            dp();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdClick() {
        com.kwad.sdk.core.adlog.c.a(this.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().f(this.tM.mRootContainer.getTouchCoords()).dS(40), this.tM.mReportExtData);
        this.tM.sb.cW();
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        m89do();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.kg) {
            com.kwad.components.core.e.d.a.a(new a.C0705a(view.getContext()).aF(this.mAdTemplate).b(this.mApkDownloadHelper).aC(40).aB(1).as(false).an(this.tM.gP()).aD(1).a(new a.b() { // from class: com.kwad.components.ad.fullscreen.c.a.b.2
                @Override // com.kwad.components.core.e.d.a.b
                public final void onAdClicked() {
                    b.this.notifyAdClick();
                }
            }));
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.kg = (TextView) findViewById(R.id.ksad_detail_call_btn);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.kg = null;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        if (TextUtils.isEmpty(this.kh)) {
            return;
        }
        this.tM.sc.b(this.jL);
    }
}
