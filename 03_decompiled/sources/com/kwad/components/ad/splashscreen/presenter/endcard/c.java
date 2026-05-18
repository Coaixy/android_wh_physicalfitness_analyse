package com.kwad.components.ad.splashscreen.presenter.endcard;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.splashscreen.widget.CloseCountDownView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.adlog.a;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c extends com.kwad.components.ad.splashscreen.presenter.e implements View.OnClickListener, com.kwad.sdk.widget.d {
    private CloseCountDownView Je;
    private ViewGroup Jf;
    private ViewGroup Jg;
    private ImageView Jh;
    private TextView Ji;
    private TextView Jj;
    private SplashEndLandView Jk;
    private CloseCountDownView.a Jl = new CloseCountDownView.a() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.c.1
        @Override // com.kwad.components.ad.splashscreen.widget.CloseCountDownView.a
        public final void ej() {
            a.C0779a c0779a = new a.C0779a();
            com.kwad.components.ad.splashscreen.monitor.a.mo().ak(c.this.Hc.mAdTemplate);
            if (c.this.Hc.mTimerHelper != null) {
                c0779a.duration = c.this.Hc.mTimerHelper.getTime();
            }
            com.kwad.sdk.core.adlog.c.b(c.this.Hc.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().dT(1).b(c0779a).eb(6), (JSONObject) null);
            c.this.Hc.mj();
        }

        @Override // com.kwad.components.ad.splashscreen.widget.CloseCountDownView.a
        public final void mw() {
            a.C0779a c0779a = new a.C0779a();
            if (c.this.Hc.mTimerHelper != null) {
                c0779a.duration = c.this.Hc.mTimerHelper.getTime();
            }
            com.kwad.sdk.core.adlog.c.b(c.this.Hc.mAdTemplate, new com.kwad.sdk.core.adlog.c.b().dT(14).b(c0779a).eb(6), (JSONObject) null);
            c.this.Hc.mn();
        }
    };

    private void w(View view) {
        if (view == this.Jf) {
            this.Hc.c(2, view.getContext(), 104, 2);
            return;
        }
        if (view == this.Jg) {
            this.Hc.c(2, view.getContext(), 26, 1);
            return;
        }
        if (view == this.Jh) {
            this.Hc.c(2, view.getContext(), 15, 2);
        } else if (view == this.Ji) {
            this.Hc.c(2, view.getContext(), 16, 2);
        } else if (view == this.Jj) {
            this.Hc.c(2, view.getContext(), 17, 2);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        if (this.Jk == null) {
            SplashEndLandView splashEndLandView = (SplashEndLandView) findViewById(R.id.ksad_splash_end_card_native_dialog_root);
            this.Jk = splashEndLandView;
            this.Je = splashEndLandView.getCloseView();
            this.Jf = this.Jk.getGiftBoxView();
            this.Jg = this.Jk.getActionBarView();
            this.Jh = this.Jk.getAppIcon();
            this.Ji = this.Jk.getAppName();
            this.Jj = this.Jk.getAppDesc();
        }
        this.Je.setOnViewClickListener(this.Jl);
        this.Jg.setOnClickListener(this);
        new com.kwad.sdk.widget.h(this.Jg.getContext(), this.Jg, this);
        if (com.kwad.sdk.core.response.b.b.dH(com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate))) {
            this.Jf.setOnClickListener(this);
            this.Jh.setOnClickListener(this);
            this.Ji.setOnClickListener(this);
            this.Jj.setOnClickListener(this);
            new com.kwad.sdk.widget.h(this.Jg.getContext(), this.Jf, this);
            new com.kwad.sdk.widget.h(this.Jg.getContext(), this.Jh, this);
            new com.kwad.sdk.widget.h(this.Jg.getContext(), this.Ji, this);
            new com.kwad.sdk.widget.h(this.Jg.getContext(), this.Jj, this);
        }
    }

    @Override // com.kwad.sdk.widget.d
    public final void b(View view) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        w(view);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.widget.d
    public final void a(View view) {
        w(view);
    }
}
