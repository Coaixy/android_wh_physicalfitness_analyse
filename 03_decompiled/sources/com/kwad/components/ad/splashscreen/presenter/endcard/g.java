package com.kwad.components.ad.splashscreen.presenter.endcard;

import android.content.Context;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.am;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g {
    private float Jz;
    private Context mContext;

    public g(Context context, float f) {
        this.mContext = context;
        this.Jz = f;
    }

    private int g(Context context, int i) {
        return (int) (com.kwad.sdk.c.a.a.h(context, i) * this.Jz);
    }

    public final am na() {
        return new am(g(this.mContext, R.dimen.ksad_splash_endcard_title_iconw_land), g(this.mContext, R.dimen.ksad_splash_endcard_title_iconh_land));
    }

    public final am nb() {
        return new am(g(this.mContext, R.dimen.ksad_splash_endcard_gift_iconw_land), g(this.mContext, R.dimen.ksad_splash_endcard_gift_iconh_land));
    }

    public final am nc() {
        int g = g(this.mContext, R.dimen.ksad_splash_endcard_app_iconw_land);
        int g2 = g(this.mContext, R.dimen.ksad_splash_endcard_app_iconh_land);
        int g3 = g(this.mContext, R.dimen.ksad_splash_endcard_app_margin_top_land);
        am amVar = new am(g, g2);
        amVar.fO(g3);
        return amVar;
    }

    public final int nd() {
        return com.kwad.sdk.c.a.a.px2dip(this.mContext, (int) (g(this.mContext, R.dimen.ksad_splash_endcard_app_iconw_land) * 0.24f));
    }

    public final am ne() {
        return new am(g(this.mContext, R.dimen.ksad_splash_endcard_actionbar_iconw_land), g(this.mContext, R.dimen.ksad_splash_endcard_actionbar_iconh_land));
    }

    public final am nf() {
        int g = g(this.mContext, R.dimen.ksad_splash_endcard_appname_h_land);
        int g2 = g(this.mContext, R.dimen.ksad_splash_endcard_appname_margin_top_land);
        am amVar = new am(0, g);
        amVar.fO(g2);
        return amVar;
    }

    public final am ng() {
        return new am(0, g(this.mContext, R.dimen.ksad_splash_endcard_appver_h_land));
    }

    public final am nh() {
        int g = g(this.mContext, R.dimen.ksad_splash_endcard_appdesc_h_land);
        int g2 = g(this.mContext, R.dimen.ksad_splash_endcard_appdesc_margin_top_land);
        am amVar = new am(0, g);
        amVar.fO(g2);
        return amVar;
    }

    public final am ni() {
        int g = g(this.mContext, R.dimen.ksad_splash_endcard_close_root_h_land);
        int g2 = g(this.mContext, R.dimen.ksad_splash_endcard_close_root_margin_top_land);
        am amVar = new am(0, g);
        amVar.fO(g2);
        return amVar;
    }

    public final int nj() {
        return g(this.mContext, R.dimen.ksad_splash_endcard_appname_text_sp_land);
    }

    public final int nk() {
        return g(this.mContext, R.dimen.ksad_splash_endcard_appver_text_sp_land);
    }

    public final int nl() {
        return g(this.mContext, R.dimen.ksad_splash_endcard_appdesc_text_sp_land);
    }

    public final int nm() {
        return g(this.mContext, R.dimen.ksad_splash_endcard_ab_title_text_sp_land);
    }

    public final int nn() {
        return g(this.mContext, R.dimen.ksad_splash_endcard_ab_subtitle_text_sp_land);
    }
}
