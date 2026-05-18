package com.kwad.components.ad.fullscreen.c.a;

import android.view.View;
import android.widget.ImageView;
import com.kwad.components.ad.reward.g;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.b implements View.OnClickListener {
    private ImageView kk;
    private j.a kl = new j.a() { // from class: com.kwad.components.ad.fullscreen.c.a.c.1
        @Override // com.kwad.sdk.utils.j.a
        public final void onAudioBeOccupied() {
            if (c.this.kk == null || com.kwad.components.ad.reward.a.b.hJ()) {
                return;
            }
            c.this.kk.post(new bi() { // from class: com.kwad.components.ad.fullscreen.c.a.c.1.1
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    c.this.kk.setSelected(false);
                    c.this.tM.sc.setAudioEnabled(false, false);
                }
            });
        }

        @Override // com.kwad.sdk.utils.j.a
        public final void onAudioBeReleased() {
        }
    };

    /* renamed from: do, reason: not valid java name */
    private void m90do() {
        this.kk.setVisibility(0);
        g gVar = this.tM;
        KsVideoPlayConfig ksVideoPlayConfig = gVar.mVideoPlayConfig;
        if (!gVar.sa && com.kwad.components.core.t.a.aN(getContext()).wC()) {
            this.kk.setSelected(false);
            this.tM.e(false, false);
        } else if (ksVideoPlayConfig != null) {
            this.kk.setSelected(ksVideoPlayConfig.isVideoSoundEnable());
            this.tM.e(ksVideoPlayConfig.isVideoSoundEnable(), ksVideoPlayConfig.isVideoSoundEnable());
        } else {
            this.kk.setSelected(true);
            this.tM.e(true, true);
        }
        this.tM.sc.a(this.kl);
    }

    @Override // com.kwad.components.ad.reward.presenter.b, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        m90do();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.kk) {
            this.tM.sc.setAudioEnabled(!r0.isSelected(), true);
            this.kk.setSelected(!r3.isSelected());
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        ImageView imageView = (ImageView) findViewById(R.id.ksad_video_sound_switch);
        this.kk = imageView;
        imageView.setOnClickListener(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.tM.sc.b(this.kl);
    }
}
