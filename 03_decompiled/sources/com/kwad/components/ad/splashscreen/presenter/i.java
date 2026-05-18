package com.kwad.components.ad.splashscreen.presenter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Vibrator;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.by;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class i extends e implements com.kwad.sdk.core.j.c {
    private static long nG = 400;
    private com.kwad.components.ad.splashscreen.e.a Hv;
    private Vibrator hh;

    private void mJ() {
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null) {
            com.kwad.components.ad.splashscreen.e.a aVar = this.Hv;
            if (aVar == null) {
                this.Hv = new com.kwad.components.ad.splashscreen.e.a(getContext(), this.Hc.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.presenter.i.1
                    {
                        super(r3);
                    }

                    @Override // com.kwad.components.ad.splashscreen.e.a
                    @SuppressLint({"SetTextI18n"})
                    public final void j(int i, String str) {
                        i.this.i(i, str);
                    }
                };
            } else {
                aVar.setAdTemplate(hVar.mAdTemplate);
            }
            com.kwad.components.core.e.d.d dVar = this.Hc.mApkDownloadHelper;
            if (dVar != null) {
                dVar.b(this.Hv);
            }
        }
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public void at() {
        super.at();
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar == null) {
            return;
        }
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(hVar.mAdTemplate);
        mG();
        mE();
        if (com.kwad.sdk.core.response.b.a.aJ(eM)) {
            mJ();
        }
        mF();
        fT();
        this.Hc.Gp.a(this);
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        if (this.Hc.Gs) {
            return;
        }
        mH();
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
        mI();
    }

    public abstract void fT();

    public abstract void i(int i, String str);

    public abstract void initView();

    public abstract void mE();

    public abstract void mF();

    public abstract void mG();

    public abstract void mH();

    public abstract void mI();

    public final void mK() {
        Context context = getContext();
        if (context != null) {
            this.hh = (Vibrator) context.getSystemService("vibrator");
        }
        by.a(getContext(), this.hh);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onCreate() {
        super.onCreate();
        initView();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onUnbind() {
        com.kwad.sdk.core.j.a aVar;
        super.onUnbind();
        com.kwad.components.ad.splashscreen.h hVar = this.Hc;
        if (hVar != null && (aVar = hVar.Gp) != null) {
            aVar.b(this);
        }
        mI();
        by.b(getContext(), this.hh);
    }
}
