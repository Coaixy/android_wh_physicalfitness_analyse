package com.kwad.components.ad.splashscreen.monitor;

import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.d;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.l;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: com.kwad.components.ad.splashscreen.monitor.a$a, reason: collision with other inner class name */
    public static class C0681a {
        private static final a GP = new a();
    }

    private static SplashMonitorInfo ag(@NonNull AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        return new SplashMonitorInfo().setPreloadId(com.kwad.sdk.core.response.b.a.bd(eM)).setCreativeId(com.kwad.sdk.core.response.b.a.L(eM)).setMaterialType(com.kwad.sdk.core.response.b.a.bg(eM) ? 1 : 2).setAdTemplate(adTemplate);
    }

    private static void d(com.kwad.sdk.commercial.c.a aVar) {
        if (l.Gq().Fw()) {
            com.kwad.sdk.commercial.c.d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_splash_callback", "callback_type").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        }
    }

    private static void e(com.kwad.sdk.commercial.c.a aVar) {
        if (l.Gq().Fw()) {
            com.kwad.sdk.commercial.c.d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_splash_action", "action_type").b(BusinessType.AD_SPLASH).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        }
    }

    public static a mo() {
        return C0681a.GP;
    }

    public final void ah(@NonNull AdTemplate adTemplate) {
        d(ag(adTemplate).setCallbackType(2));
    }

    public final void ai(@NonNull AdTemplate adTemplate) {
        d(ag(adTemplate).setCallbackType(5));
    }

    public final void aj(@NonNull AdTemplate adTemplate) {
        e(ag(adTemplate).setActionType(1));
    }

    public final void ak(@NonNull AdTemplate adTemplate) {
        e(ag(adTemplate).setActionType(2));
    }

    public final void t(long j) {
        d(new SplashMonitorInfo().setCallbackType(4).setPosId(j));
    }

    public final void v(@NonNull AdTemplate adTemplate) {
        d(ag(adTemplate).setCallbackType(1));
    }

    public final void w(@NonNull AdTemplate adTemplate) {
        d(ag(adTemplate).setCallbackType(3));
    }
}
