package com.kwad.components.ad.reward.presenter.platdetail.a;

import android.view.View;
import android.widget.ImageView;
import com.kwad.components.ad.reward.g;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d extends com.kwad.components.ad.reward.presenter.b implements View.OnClickListener {
    private ImageView kk;
    private ImageView zo;
    private j.a kl = new j.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.d.1
        @Override // com.kwad.sdk.utils.j.a
        public final void onAudioBeOccupied() {
            if (d.this.kk == null || com.kwad.components.ad.reward.a.b.hJ()) {
                return;
            }
            d.this.kk.post(new bi() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.d.1.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    d.this.kk.setSelected(false);
                    d.this.tM.sc.setAudioEnabled(false, false);
                }
            });
        }

        @Override // com.kwad.sdk.utils.j.a
        public final void onAudioBeReleased() {
        }
    };
    private com.kwad.components.ad.reward.m.c zp = new com.kwad.components.ad.reward.m.c() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.d.2
        @Override // com.kwad.components.ad.reward.m.c
        public final void jI() {
            d.this.jG();
        }
    };

    /* renamed from: do, reason: not valid java name */
    private void m98do() {
        ImageView imageView;
        int i = 8;
        if (iI()) {
            this.kk.setVisibility(8);
            imageView = this.zo;
        } else {
            this.kk.setVisibility(g.P(this.mAdTemplate) ? 8 : 0);
            imageView = this.zo;
            if (g.P(this.mAdTemplate)) {
                i = 0;
            }
        }
        imageView.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jG() {
        g gVar = this.tM;
        KsVideoPlayConfig ksVideoPlayConfig = gVar.mVideoPlayConfig;
        boolean z = true;
        if (!gVar.sa && com.kwad.components.core.t.a.aN(getContext()).wC()) {
            this.zo.setSelected(true);
            this.tM.e(false, false);
            z = false;
        } else if (ksVideoPlayConfig != null) {
            z = ksVideoPlayConfig.isVideoSoundEnable();
            this.zo.setSelected(ksVideoPlayConfig.isVideoSoundEnable());
            this.tM.e(ksVideoPlayConfig.isVideoSoundEnable(), ksVideoPlayConfig.isVideoSoundEnable());
        } else {
            this.zo.setSelected(true);
            this.tM.e(true, true);
        }
        this.kk.setSelected(z);
        this.tM.sc.setAudioEnabled(z, false);
    }

    private void jH() {
        this.kk.setOnClickListener(this);
        this.zo.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.tM.a(this.zp);
        this.tM.sc.a(this.kl);
        m98do();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.kk) {
            this.tM.sc.setAudioEnabled(!r0.isSelected(), true);
            this.kk.setSelected(!r3.isSelected());
        } else {
            if (view == this.zo) {
                this.tM.sc.setAudioEnabled(!r0.isSelected(), true);
                this.zo.setSelected(!r3.isSelected());
            }
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.kk = (ImageView) findViewById(R.id.ksad_video_sound_switch);
        this.zo = (ImageView) findViewById(R.id.ksad_reward_deep_task_sound_switch);
        jH();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.sc.b(this.kl);
        this.tM.b(this.zp);
    }
}
