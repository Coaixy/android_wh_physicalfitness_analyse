package com.kwad.components.ad.splashscreen.presenter.endcard;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.components.ad.splashscreen.widget.CloseCountDownView;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.am;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class SplashEndLandView extends FrameLayout {
    private CloseCountDownView Je;
    private ViewGroup Jf;
    private ViewGroup Jg;
    private ImageView Jh;
    private TextView Ji;
    private TextView Jj;
    private ImageView Ju;
    private TextView Jv;
    private TextView Jw;
    private TextView Jx;
    private int Jy;
    private KsLogoView cE;

    public SplashEndLandView(@NonNull Context context) {
        super(context);
        this.Jy = 24;
    }

    private void b(AdTemplate adTemplate, AdInfo adInfo, com.kwad.components.core.e.d.d dVar) {
        if (dVar == null) {
            return;
        }
        String a2 = com.kwad.components.ad.splashscreen.d.a(adTemplate, adInfo, dVar.pZ(), 0);
        if (TextUtils.isEmpty(a2)) {
            this.Jw.setText(com.kwad.sdk.core.response.b.a.aI(adInfo));
        } else {
            this.Jw.setText(a2);
        }
    }

    public final void a(AdTemplate adTemplate, com.kwad.components.core.e.d.d dVar, float f) {
        a(new g(getContext(), f));
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        this.Jh.setImageResource(R.drawable.ksad_default_app_icon);
        com.kwad.sdk.core.d.c.d("SplashEndLandView", "bindView, appIconRadius: " + this.Jy);
        KSImageLoader.loadAppIcon(this.Jh, com.kwad.sdk.core.response.b.a.ct(eM), adTemplate, this.Jy);
        this.Ji.setText(com.kwad.sdk.core.response.b.a.cq(eM));
        this.Jj.setText(com.kwad.sdk.core.response.b.a.ay(eM));
        this.cE.bh(adTemplate);
        if (com.kwad.sdk.core.response.b.a.aJ(eM)) {
            b(adTemplate, eM, dVar);
        } else {
            this.Jw.setText("点击查看");
            this.Jx.setVisibility(0);
            this.Jx.setText("跳转详情页/第三方应用");
        }
        this.Je.a(eM, f);
    }

    public final void ad(String str) {
        TextView textView = this.Jw;
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    public final void bt() {
        CloseCountDownView closeCountDownView = this.Je;
        if (closeCountDownView != null) {
            closeCountDownView.bt();
        }
    }

    public final void bu() {
        CloseCountDownView closeCountDownView = this.Je;
        if (closeCountDownView != null) {
            closeCountDownView.bu();
        }
    }

    public ViewGroup getActionBarView() {
        return this.Jg;
    }

    public TextView getAppDesc() {
        return this.Jj;
    }

    public ImageView getAppIcon() {
        return this.Jh;
    }

    public TextView getAppName() {
        return this.Ji;
    }

    public CloseCountDownView getCloseView() {
        return this.Je;
    }

    public ViewGroup getGiftBoxView() {
        return this.Jf;
    }

    public final void mZ() {
        CloseCountDownView closeCountDownView = this.Je;
        if (closeCountDownView != null) {
            closeCountDownView.cq();
        }
    }

    public final void t(boolean z) {
        View.inflate(getContext(), z ? R.layout.ksad_splash_end_card_area_land : R.layout.ksad_splash_end_card_area, this);
        this.Ju = (ImageView) findViewById(R.id.ksad_ad_endcard_title_view);
        this.Jf = (ViewGroup) findViewById(R.id.ksad_splash_end_card_giftbox_view);
        this.Jh = (ImageView) findViewById(R.id.ksad_ad_endcard_icon);
        this.Ji = (TextView) findViewById(R.id.ksad_ad_endcard_appname);
        this.Jv = (TextView) findViewById(R.id.ksad_ad_endcard_appversion);
        this.Jj = (TextView) findViewById(R.id.ksad_ad_endcard_appdesc);
        this.cE = (KsLogoView) findViewById(R.id.ksad_ad_endcard_logo);
        this.Jw = (TextView) findViewById(R.id.ksad_ad_btn_title);
        this.Jx = (TextView) findViewById(R.id.ksad_ad_btn_sub_title);
        this.Je = (CloseCountDownView) findViewById(R.id.ksad_ad_endcard_close_root);
        this.Jg = (ViewGroup) findViewById(R.id.ksad_splash_endcard_actionbar);
    }

    public SplashEndLandView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Jy = 24;
    }

    public SplashEndLandView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Jy = 24;
    }

    @RequiresApi(api = 21)
    public SplashEndLandView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.Jy = 24;
    }

    private void a(g gVar) {
        am.a(this.Ju, gVar.na());
        am.a(this.Jf, gVar.nb());
        am.a(this.Jh, gVar.nc());
        am.a(this.Jg, gVar.ne());
        am.a(this.Ji, gVar.nf());
        am.a(this.Jv, gVar.ng());
        am.a(this.Jj, gVar.nh());
        am.a(this.Je, gVar.ni());
        TextView textView = this.Ji;
        if (textView != null) {
            textView.setTextSize(0, gVar.nj());
        }
        TextView textView2 = this.Jv;
        if (textView2 != null) {
            textView2.setTextSize(0, gVar.nk());
        }
        TextView textView3 = this.Jj;
        if (textView3 != null) {
            textView3.setTextSize(0, gVar.nl());
        }
        TextView textView4 = this.Jw;
        if (textView4 != null) {
            textView4.setTextSize(0, gVar.nm());
        }
        TextView textView5 = this.Jx;
        if (textView5 != null) {
            textView5.setTextSize(0, gVar.nn());
        }
        this.Jy = gVar.nd();
    }
}
