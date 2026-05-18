package com.kwad.components.ad.splashscreen.presenter;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kwad.components.ad.splashscreen.widget.SkipView;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.j;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class t extends e implements com.kwad.sdk.core.j.c {
    private SkipView IP;
    private ImageView kk;
    private AdInfo mAdInfo;
    private volatile boolean IM = false;
    private boolean IN = false;
    private boolean IO = false;
    private j.a kl = new j.a() { // from class: com.kwad.components.ad.splashscreen.presenter.t.1
        @Override // com.kwad.sdk.utils.j.a
        public final void onAudioBeOccupied() {
            t.this.IM = false;
            if (t.this.kk != null) {
                t.this.kk.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.t.1.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        t tVar = t.this;
                        com.kwad.components.ad.splashscreen.d.a aVar = tVar.Hc.Gn;
                        if (aVar != null) {
                            aVar.setAudioEnabled(tVar.IM, false);
                        }
                        com.kwad.components.ad.splashscreen.h hVar = t.this.Hc;
                        if (hVar != null) {
                            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(hVar.mAdTemplate);
                            String str = t.this.IM ? eM.adSplashInfo.speakerIconUrl : eM.adSplashInfo.speakerMuteIconUrl;
                            if (TextUtils.isEmpty(str)) {
                                t.this.kk.setImageDrawable(t.this.getContext().getResources().getDrawable(R.drawable.ksad_splash_sound_selector));
                            } else {
                                KSImageLoader.loadImage(t.this.kk, str, t.this.Hc.mAdTemplate);
                            }
                            t.this.kk.setSelected(false);
                        }
                    }
                });
            }
        }

        @Override // com.kwad.sdk.utils.j.a
        public final void onAudioBeReleased() {
        }
    };
    private com.kwad.components.core.video.l IQ = new com.kwad.components.core.video.m() { // from class: com.kwad.components.ad.splashscreen.presenter.t.2
        private boolean IT = false;
        private String IU = com.kwad.sdk.core.config.e.a(com.kwad.components.ad.splashscreen.b.a.GK);

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayCompleted() {
            if (this.IT) {
                return;
            }
            t.this.Hc.mh();
            this.IT = true;
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayError(int i, int i2) {
            com.kwad.components.ad.splashscreen.h hVar;
            com.kwad.components.ad.splashscreen.h hVar2 = t.this.Hc;
            if (hVar2 != null && hVar2.Gn != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                com.kwad.components.ad.splashscreen.monitor.b.mq();
                com.kwad.components.ad.splashscreen.h hVar3 = t.this.Hc;
                AdTemplate adTemplate = hVar3.mAdTemplate;
                com.kwad.components.ad.splashscreen.d.a aVar = hVar3.Gn;
                com.kwad.components.ad.splashscreen.monitor.b.b(adTemplate, 1, aVar.Hi, 2, elapsedRealtime - aVar.Kh, elapsedRealtime - adTemplate.showTime);
            }
            if (t.this.IO || (hVar = t.this.Hc) == null) {
                return;
            }
            hVar.c(0, "onMediaPlayError");
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayPaused() {
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayProgress(long j, final long j2) {
            t.this.Hc.an(((int) j2) / 1000);
            final int min = Math.min(t.this.mAdInfo.adSplashInfo.videoDisplaySecond, ((int) j) / 1000);
            final String str = this.IU;
            t tVar = t.this;
            if (t.a(tVar, tVar.mAdInfo)) {
                t.this.IP.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.t.2.1
                    @Override // java.lang.Runnable
                    @SuppressLint({"SetTextI18n"})
                    public final void run() {
                        int i = (int) (((min * 1000) - j2) / 1000);
                        if (i <= 0) {
                            i = 1;
                        }
                        t.this.IP.ae(str + i);
                    }
                });
            }
            float f = j2 / 1000.0f;
            if (min <= 0 || f + 0.5d <= min - 1 || this.IT) {
                return;
            }
            t tVar2 = t.this;
            if (t.a(tVar2, tVar2.mAdInfo)) {
                t.this.Hc.mh();
                this.IT = true;
            }
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlayStart() {
            t tVar = t.this;
            com.kwad.components.ad.splashscreen.d.a aVar = tVar.Hc.Gn;
            if (aVar != null) {
                aVar.setAudioEnabled(tVar.IM, false);
            }
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.i
        public final void onMediaPlaying() {
            if (t.this.IN) {
                return;
            }
            t.this.Hc.ag(false);
            com.kwad.components.ad.splashscreen.d.a aVar = t.this.Hc.Gn;
            if (aVar != null) {
                aVar.ah(true);
                t tVar = t.this;
                tVar.Hc.Gn.setAudioEnabled(tVar.IM, true);
            }
            t.b(t.this, true);
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.l
        public final void onVideoPlayBufferingPaused() {
        }

        @Override // com.kwad.components.core.video.m, com.kwad.components.core.video.l
        public final void onVideoPlayBufferingPlaying() {
        }
    };

    private static boolean v(AdInfo adInfo) {
        return !com.kwad.sdk.core.response.b.a.cG(adInfo);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate);
        DetailVideoView detailVideoView = (DetailVideoView) this.Hc.mRootContainer.findViewById(R.id.ksad_splash_video_player);
        detailVideoView.setVisibility(0);
        if (com.kwad.sdk.core.response.b.a.dt(this.mAdInfo)) {
            a(detailVideoView);
        }
        com.kwad.components.ad.splashscreen.d.a aVar = this.Hc.Gn;
        if (aVar != null) {
            aVar.b(this.IQ);
        }
        this.Hc.Gp.a(this);
        this.IP = (SkipView) this.Hc.mRootContainer.findViewById(com.kwad.components.ad.splashscreen.e.c.A(this.mAdInfo) ? R.id.ksad_splash_skip_right_view : R.id.ksad_splash_skip_left_view);
        if (v(this.mAdInfo)) {
            a(this.IP, this.mAdInfo);
        }
        int i = this.mAdInfo.adSplashInfo.mute;
        if (i == 2) {
            this.IM = true;
        } else if (i != 3) {
            this.IM = false;
        } else {
            this.IM = com.kwad.sdk.utils.n.db(this.Hc.mRootContainer.getContext()) > 0;
        }
        if (com.kwad.components.core.t.a.aN(getContext()).wC()) {
            this.IM = false;
        }
        com.kwad.components.ad.splashscreen.d.a aVar2 = this.Hc.Gn;
        if (aVar2 != null) {
            aVar2.setAudioEnabled(this.IM, false);
            this.Hc.Gn.a(this.kl);
        }
        this.kk = (ImageView) this.Hc.mRootContainer.findViewById(R.id.ksad_splash_sound);
        if (com.kwad.components.ad.splashscreen.e.c.A(this.mAdInfo)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.kk.getLayoutParams();
            layoutParams.gravity = 51;
            this.kk.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.kk.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams.topMargin = com.kwad.sdk.c.a.a.a(this.kk.getContext(), 32.0f);
                marginLayoutParams.leftMargin = com.kwad.sdk.c.a.a.a(this.kk.getContext(), 16.0f);
            }
        }
        this.kk.setVisibility(0);
        String str = this.IM ? this.mAdInfo.adSplashInfo.speakerIconUrl : this.mAdInfo.adSplashInfo.speakerMuteIconUrl;
        if (TextUtils.isEmpty(str)) {
            this.kk.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ksad_splash_sound_selector));
        } else {
            KSImageLoader.loadImage(this.kk, str, this.Hc.mAdTemplate);
        }
        this.kk.setSelected(this.IM);
        this.kk.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.presenter.t.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                t.this.IM = !r4.IM;
                String str2 = t.this.IM ? t.this.mAdInfo.adSplashInfo.speakerIconUrl : t.this.mAdInfo.adSplashInfo.speakerMuteIconUrl;
                if (TextUtils.isEmpty(str2)) {
                    t.this.kk.setImageDrawable(t.this.getContext().getResources().getDrawable(R.drawable.ksad_splash_sound_selector));
                } else {
                    KSImageLoader.loadImage(t.this.kk, str2, t.this.Hc.mAdTemplate);
                }
                t.this.kk.setSelected(t.this.IM);
                t tVar = t.this;
                tVar.Hc.Gn.setAudioEnabled(tVar.IM, true);
            }
        });
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        com.kwad.components.ad.splashscreen.d.a aVar = this.Hc.Gn;
        if (aVar != null) {
            aVar.pause();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
        this.IO = true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        com.kwad.components.ad.splashscreen.d.a aVar = this.Hc.Gn;
        if (aVar != null) {
            aVar.a(this.IQ);
            this.Hc.Gn.b(this.kl);
        }
        if (this.IP.getHandler() != null) {
            this.IP.getHandler().removeCallbacksAndMessages(null);
        }
        this.Hc.Gp.b(this);
    }

    public static /* synthetic */ boolean a(t tVar, AdInfo adInfo) {
        return v(adInfo);
    }

    public static /* synthetic */ boolean b(t tVar, boolean z) {
        tVar.IN = true;
        return true;
    }

    private void a(final DetailVideoView detailVideoView) {
        final View findViewById = findViewById(R.id.splash_play_card_view);
        findViewById.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.t.3
            @Override // java.lang.Runnable
            public final void run() {
                float width = findViewById.getWidth();
                float height = findViewById.getHeight();
                if (width <= 0.0f || height <= 0.0f) {
                    return;
                }
                if (com.kwad.sdk.core.response.b.a.aZ(t.this.mAdInfo).videoWidth > 0) {
                    com.kwad.sdk.c.a.a.b(detailVideoView, r0.width, r0.height);
                }
            }
        });
    }

    private static void a(SkipView skipView, AdInfo adInfo) {
        skipView.setTimerBtnVisible(com.kwad.sdk.core.response.b.a.cJ(adInfo));
    }
}
