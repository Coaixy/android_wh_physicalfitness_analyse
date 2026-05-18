package com.kwad.components.ad.reward.presenter.platdetail.a;

import android.view.View;
import android.widget.TextView;
import com.kwad.components.core.video.m;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.bi;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.b implements View.OnClickListener {
    private m jL = new m() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.b.1
        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, long j2) {
            b.this.k(j2);
        }
    };
    private TextView kg;
    private long ki;
    private com.kwad.components.core.e.d.d mApkDownloadHelper;

    /* renamed from: do, reason: not valid java name */
    private void m96do() {
        this.mApkDownloadHelper = this.tM.mApkDownloadHelper;
        this.ki = com.kwad.sdk.core.response.b.d.ey(this.mAdTemplate);
        this.tM.sc.a(this.jL);
    }

    private void dp() {
        if (this.kg.getVisibility() == 0) {
            return;
        }
        this.kg.setText(com.kwad.sdk.core.response.b.d.ez(this.mAdTemplate));
        this.kg.setVisibility(0);
        this.kg.setOnClickListener(this);
        this.kg.post(new bi() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.b.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                b.this.dq();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dq() {
        this.tM.C("native_id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(long j) {
        if (j >= this.ki) {
            dp();
        }
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        m96do();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.kg) {
            this.tM.a(1, view.getContext(), 40, 1, this.tM.sc.getPlayDuration());
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R.id.ksad_detail_call_btn);
        this.kg = textView;
        textView.setContentDescription("topBarCallLabel");
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.sc.b(this.jL);
        this.kg.setVisibility(8);
    }
}
