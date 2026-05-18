package com.kwad.components.ad.splashscreen.presenter;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class q extends e {
    private KsSplashSlidePathView HG;
    private double HM;
    private AdMatrixInfo.SplashSlideInfo HN;
    private com.kwad.components.ad.splashscreen.e.a Hv;
    private com.kwad.components.core.e.d.d Is;
    private TextView Iv;
    private ImageView Iw;
    private com.kwad.components.ad.splashscreen.widget.d Ix;
    private TextView ku;
    private AdInfo mAdInfo;
    private long mStartTime;

    private void initView() {
        AdMatrixInfo.SplashSlideInfo splashSlideInfo = this.mAdInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.slideInfo;
        this.HN = splashSlideInfo;
        this.HM = splashSlideInfo.convertDistance;
        int i = splashSlideInfo.style;
        com.kwad.components.ad.splashscreen.widget.d dVar = new com.kwad.components.ad.splashscreen.widget.d(getContext(), i);
        this.Ix = dVar;
        this.Iw.setImageDrawable(dVar);
        this.Iw.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.q.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                q.this.mP();
                if (q.this.Ix != null) {
                    q.this.Ix.start();
                }
            }
        });
        if (!TextUtils.isEmpty(this.HN.title)) {
            this.ku.setText(this.HN.title);
        } else if (i == 0) {
            this.ku.setText("向上滑动");
        } else if (i == 1) {
            this.ku.setText("向左滑动");
        } else if (i == 2) {
            this.ku.setText("向右滑动");
        }
        if (!TextUtils.isEmpty(this.HN.subtitle)) {
            this.Iv.setText(this.HN.subtitle);
        } else if (!com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            this.Iv.setText("跳转详情页或者第三方应用");
        } else {
            this.Iv.setText(com.kwad.components.ad.splashscreen.d.a(this.Hc.mAdTemplate, this.mAdInfo, this.Is.pZ(), 0));
        }
    }

    private void mN() {
        com.kwad.components.ad.splashscreen.e.a aVar = this.Hv;
        if (aVar != null) {
            aVar.setAdTemplate(this.Hc.mAdTemplate);
            return;
        }
        com.kwad.components.ad.splashscreen.e.a aVar2 = new com.kwad.components.ad.splashscreen.e.a(getContext(), this.Hc.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.presenter.q.4
            {
                super(r3);
            }

            @Override // com.kwad.components.ad.splashscreen.e.a
            public final void j(int i, String str) {
                q.this.Iv.setText(str);
            }
        };
        this.Hv = aVar2;
        this.Is.b(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mP() {
        if (this.HN != null) {
            com.kwad.sdk.core.adlog.c.d(this.Hc.mAdTemplate, (JSONObject) null, new com.kwad.sdk.core.adlog.c.b().ec(this.HN.style).dU(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME));
            com.kwad.components.core.webview.tachikoma.e.a.zz().cb(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        if (this.Hc == null) {
            return;
        }
        by.postOnUiThread(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.q.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                q.this.Hc.GE = SystemClock.elapsedRealtime() - q.this.mStartTime;
            }
        });
        this.mAdInfo = com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate);
        this.Is = this.Hc.mApkDownloadHelper;
        initView();
        if (com.kwad.sdk.core.response.b.a.aJ(this.mAdInfo)) {
            mN();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.mStartTime = SystemClock.elapsedRealtime();
        ViewStub viewStub = (ViewStub) findViewById(R.id.ksad_slide_layout);
        if (viewStub != null) {
            viewStub.inflate();
        }
        this.ku = (TextView) findViewById(R.id.ksad_splash_slide_title);
        this.Iv = (TextView) findViewById(R.id.ksad_splash_slide_actiontext);
        this.Iw = (ImageView) findViewById(R.id.ksad_splash_slideView);
        ViewStub viewStub2 = (ViewStub) findViewById(R.id.ksad_splash_slideTouchView);
        if (viewStub2 != null) {
            this.HG = (KsSplashSlidePathView) viewStub2.inflate();
        } else {
            this.HG = (KsSplashSlidePathView) findViewById(R.id.ksad_splash_slideview_root);
        }
        KsSplashSlidePathView ksSplashSlidePathView = this.HG;
        if (ksSplashSlidePathView != null) {
            ksSplashSlidePathView.setOnSlideTouchListener(new KsSplashSlidePathView.a() { // from class: com.kwad.components.ad.splashscreen.presenter.q.1
                @Override // com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.a
                public final void a(float f, float f2, float f3, float f4) {
                    q qVar;
                    com.kwad.components.ad.splashscreen.h hVar;
                    final float px2dip = com.kwad.sdk.c.a.a.px2dip(q.this.getContext(), (float) Math.sqrt(Math.pow(f3 - f, 2.0d) + Math.pow(f4 - f2, 2.0d)));
                    if (px2dip < q.this.HM || (hVar = (qVar = q.this).Hc) == null) {
                        return;
                    }
                    hVar.a(1, qVar.getContext(), 153, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.presenter.q.1.1
                        @Override // com.kwad.components.ad.splashscreen.h.a
                        public final void b(@NonNull com.kwad.sdk.core.adlog.c.b bVar) {
                            bVar.ec(q.this.HN.style);
                            bVar.ed((int) px2dip);
                        }
                    });
                }

                @Override // com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.a
                public final void c(MotionEvent motionEvent) {
                    q qVar;
                    com.kwad.components.ad.splashscreen.h hVar;
                    if (!com.kwad.components.ad.splashscreen.h.o(q.this.mAdInfo) || (hVar = (qVar = q.this).Hc) == null) {
                        return;
                    }
                    hVar.c(1, qVar.getContext(), 53, 2);
                }
            });
        }
    }
}
