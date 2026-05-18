package com.kwad.components.ad.splashscreen.presenter;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.cb;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k extends e implements com.kwad.sdk.core.j.c {
    private View HA;
    private View Hz;
    private ViewTreeObserver.OnGlobalLayoutListener qg;
    private boolean Hy = false;
    private boolean HB = false;

    private static boolean v(View view) {
        if (view == null) {
            return false;
        }
        com.kwad.sdk.core.c.b.LQ();
        if (!com.kwad.sdk.core.c.b.isEnable()) {
            return cb.a(view, 70, true);
        }
        com.kwad.sdk.core.c.b.LQ();
        return com.kwad.sdk.core.c.b.isAppOnForeground() && cb.a(view, 70, true);
    }

    @Override // com.kwad.components.ad.splashscreen.presenter.e, com.kwad.sdk.mvp.Presenter
    public final void at() {
        super.at();
        this.Hc.mAdTemplate.addStartTime = SystemClock.elapsedRealtime();
        this.Hc.Gp.a(this);
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.f(this.Hc.mAdTemplate, SystemClock.elapsedRealtime() - this.Hc.mAdTemplate.showStartTime);
        com.kwad.components.ad.splashscreen.monitor.b.mq();
        com.kwad.components.ad.splashscreen.monitor.b.as(this.Hc.mAdTemplate);
        if (com.kwad.sdk.core.response.b.a.cK(com.kwad.sdk.core.response.b.e.eM(this.Hc.mAdTemplate))) {
            this.Hc.U(getContext());
        }
        try {
            this.HA = getRootView();
            this.qg = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kwad.components.ad.splashscreen.presenter.k.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    try {
                        if (k.this.Hz == null || k.this.HA == null || k.this.Hz.getVisibility() != 0 || k.this.Hy) {
                            return;
                        }
                        k.a(k.this, true);
                        com.kwad.components.ad.splashscreen.monitor.b.mq();
                        com.kwad.components.ad.splashscreen.monitor.b.am(k.this.Hc.mAdTemplate);
                        k.this.HA.postDelayed(new bi() { // from class: com.kwad.components.ad.splashscreen.presenter.k.1.1
                            @Override // com.kwad.sdk.utils.bi
                            public final void doTask() {
                                if (k.this.HA.getVisibility() != 0) {
                                    com.kwad.components.ad.splashscreen.monitor.b.mq();
                                    com.kwad.components.ad.splashscreen.monitor.b.ap(k.this.Hc.mAdTemplate);
                                    return;
                                }
                                if (k.this.Hc.mAdTemplate.mPvReported) {
                                    com.kwad.components.ad.splashscreen.monitor.b.mq();
                                    com.kwad.components.ad.splashscreen.monitor.b.an(k.this.Hc.mAdTemplate);
                                    return;
                                }
                                if (k.this.Hc.Gp.Ad()) {
                                    com.kwad.components.ad.splashscreen.monitor.b.mq();
                                    com.kwad.components.ad.splashscreen.monitor.b.ao(k.this.Hc.mAdTemplate);
                                    return;
                                }
                                k kVar = k.this;
                                boolean a2 = k.a(kVar, kVar.HA);
                                boolean z = false;
                                if (k.this.Hz != null && k.this.Hz.getVisibility() == 0) {
                                    z = true;
                                }
                                com.kwad.components.ad.splashscreen.monitor.b.mq();
                                k kVar2 = k.this;
                                com.kwad.components.ad.splashscreen.monitor.b.a(kVar2.Hc.mAdTemplate, a2, z, kVar2.HB);
                            }
                        }, 1000L);
                    } catch (Throwable unused) {
                    }
                }
            };
            if (this.HA != null && getRootView().getParent() != null && (getRootView().getParent() instanceof View)) {
                View view = (View) getRootView().getParent();
                this.Hz = view;
                if (view.getViewTreeObserver() != null) {
                    this.Hz.getViewTreeObserver().addOnGlobalLayoutListener(this.qg);
                    return;
                }
                return;
            }
            if (this.HA == null) {
                com.kwad.components.ad.splashscreen.monitor.b.mq();
                com.kwad.components.ad.splashscreen.monitor.b.aq(this.Hc.mAdTemplate);
            } else {
                com.kwad.components.ad.splashscreen.monitor.b.mq();
                com.kwad.components.ad.splashscreen.monitor.b.ar(this.Hc.mAdTemplate);
            }
        } catch (Exception e) {
            ServiceProvider.reportSdkCaughtException(e);
        }
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bt() {
        this.Hc.U(getContext());
    }

    @Override // com.kwad.sdk.core.j.c
    public final void bu() {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.HB = true;
        this.Hc.Gp.b(this);
        View view = this.Hz;
        if (view != null && view.getViewTreeObserver() != null && this.qg != null) {
            this.Hz.getViewTreeObserver().removeOnGlobalLayoutListener(this.qg);
        }
        this.Hz = null;
    }

    public static /* synthetic */ boolean a(k kVar, View view) {
        return v(view);
    }

    public static /* synthetic */ boolean a(k kVar, boolean z) {
        kVar.Hy = true;
        return true;
    }
}
