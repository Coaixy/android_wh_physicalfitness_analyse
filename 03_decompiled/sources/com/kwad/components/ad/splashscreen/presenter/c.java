package com.kwad.components.ad.splashscreen.presenter;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kwad.components.ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.components.ad.splashscreen.widget.SkipView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.br;
import com.kwad.sdk.utils.bx;
import com.kwad.sdk.utils.by;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends e implements com.kwad.sdk.core.j.c {
    private TextView GU;
    private com.kwad.components.ad.splashscreen.widget.b GV;
    private AdInfo.AdPreloadInfo GW;
    private boolean GX = false;
    private View GY;
    private AdInfo vY;

    private SplashSkipViewModel mr() {
        SplashSkipViewModel splashSkipViewModel = new SplashSkipViewModel();
        AdInfo adInfo = this.vY;
        AdInfo.AdSplashInfo adSplashInfo = adInfo.adSplashInfo;
        int i = adSplashInfo.imageDisplaySecond;
        if (i <= 0) {
            i = 5;
        }
        int min = Math.min(adSplashInfo.videoDisplaySecond, com.kwad.sdk.core.response.b.a.N(adInfo));
        if (com.kwad.sdk.core.response.b.a.bg(this.vY)) {
            i = min;
        }
        splashSkipViewModel.skipSecond = i;
        return splashSkipViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ms() {
        com.kwad.components.ad.splashscreen.monitor.a.mo().ak(this.Hc.mAdTemplate);
        this.Hc.mj();
        JSONObject jSONObject = new JSONObject();
        com.kwad.components.ad.splashscreen.d.a aVar = this.Hc.Gn;
        if (aVar != null) {
            try {
                jSONObject.put("duration", aVar.getCurrentPosition());
            } catch (JSONException e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        }
        a.C0779a c0779a = new a.C0779a();
        bx bxVar = this.Hc.mTimerHelper;
        if (bxVar != null) {
            c0779a.duration = bxVar.getTime();
        }
        com.kwad.sdk.core.adlog.c.b(this.Hc.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().dT(1).eb(22).b(c0779a), jSONObject);
    }

    private synchronized void mu() {
        if (!this.GX && this.GV != null) {
            if (com.kwad.sdk.core.response.b.a.cI(this.vY) && com.kwad.sdk.core.response.b.a.cJ(this.vY)) {
                com.kwad.sdk.core.adlog.c.b(this.Hc.mAdTemplate, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, (JSONObject) null);
                this.GX = true;
            }
        }
    }

    private void u(AdInfo adInfo) {
        findViewById(com.kwad.components.ad.splashscreen.e.c.A(adInfo) ? R.id.ksad_splash_right_top_root : R.id.ksad_splash_left_top_root).setVisibility(0);
    }

    private static boolean v(AdInfo adInfo) {
        return !com.kwad.sdk.core.response.b.a.cG(adInfo);
    }

    private void w(AdInfo adInfo) {
        this.GU = (TextView) findViewById(com.kwad.components.ad.splashscreen.e.c.A(adInfo) ? R.id.ksad_splash_preload_right_tips : R.id.ksad_splash_preload_left_tips);
        AdInfo.AdPreloadInfo adPreloadInfo = adInfo.adPreloadInfo;
        this.GW = adPreloadInfo;
        if (adPreloadInfo == null || br.isNullString(adPreloadInfo.preloadTips)) {
            this.GU.setVisibility(8);
        } else {
            this.GU.setVisibility(0);
            this.GU.setText(this.GW.preloadTips);
        }
    }

    private void x(AdInfo adInfo) {
        this.GY = findViewById(R.id.ksad_skip_view_area);
        if (!com.kwad.sdk.core.response.b.a.cH(adInfo) || adInfo.adSplashInfo.skipButtonPosition != 0) {
            this.GY.setVisibility(8);
            return;
        }
        this.GY.setVisibility(0);
        this.GY.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.splashscreen.presenter.c.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.this.ms();
            }
        });
        this.GY.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.c.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                ((View) c.this.GV).post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.c.3.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        int aq = c.this.GV.aq(35);
                        ViewGroup.LayoutParams layoutParams = c.this.GY.getLayoutParams();
                        layoutParams.width = aq + com.kwad.sdk.c.a.a.a(c.this.Hc.mRootContainer.getContext(), 66.0f);
                        c.this.GY.setLayoutParams(layoutParams);
                    }
                });
            }
        });
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    @SuppressLint({"SetTextI18n"})
    public final void at() {
        super.at();
        com.kwad.sdk.core.d.c.d("SkipAdPresenter", "onBind");
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate);
        this.vY = eM;
        u(eM);
        w(this.vY);
        if (v(this.vY)) {
            this.GV = (com.kwad.components.ad.splashscreen.widget.b) findViewById(com.kwad.components.ad.splashscreen.e.c.A(this.vY) ? R.id.ksad_splash_skip_right_view : R.id.ksad_splash_skip_left_view);
        } else {
            this.GV = (com.kwad.components.ad.splashscreen.widget.b) findViewById(com.kwad.components.ad.splashscreen.e.c.A(this.vY) ? R.id.ksad_splash_circle_skip_right_view : R.id.ksad_splash_circle_skip_left_view);
        }
        this.GV.a(mr(), this.vY);
        this.GV.setOnViewListener(new SkipView.a() { // from class: com.kwad.components.ad.splashscreen.presenter.c.1
            @Override // com.kwad.components.ad.splashscreen.widget.SkipView.a
            public final void ao(int i) {
                c.this.Hc.an(i);
            }

            @Override // com.kwad.components.ad.splashscreen.widget.SkipView.a
            public final void mv() {
                c.this.ms();
            }

            @Override // com.kwad.components.ad.splashscreen.widget.SkipView.a
            public final void mw() {
                c.this.mt();
            }
        });
        x(this.vY);
        this.Hc.Gp.a(this);
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        com.kwad.sdk.core.d.c.d("SkipAdPresenter", "onPageVisible");
        this.GV.C(this.vY);
        mu();
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        com.kwad.sdk.core.d.c.d("SkipAdPresenter", "onPageInvisible");
        this.GV.B(this.vY);
    }

    public final void mt() {
        this.Hc.mRootContainer.post(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.c.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (com.kwad.components.core.e.c.b.ps()) {
                    c.this.Hc.mRootContainer.postDelayed(this, 1000L);
                } else {
                    c.this.Hc.mh();
                }
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.Hc.Gp.b(this);
        by.postOnUiThread(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.c.4
            @Override // java.lang.Runnable
            public final void run() {
                if (c.this.GV != null) {
                    c.this.GV.cq();
                }
            }
        });
    }
}
