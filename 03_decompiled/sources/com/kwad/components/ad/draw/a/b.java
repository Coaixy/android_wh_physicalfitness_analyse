package com.kwad.components.ad.draw.a;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    public static void a(AdTemplate adTemplate, long j) {
        AdInfo eM = e.eM(adTemplate);
        a(d.aN().y(2).z(com.kwad.sdk.core.response.b.a.bi(eM)).q(com.kwad.sdk.core.response.b.a.bf(eM)).h(j).setAdTemplate(adTemplate), false);
    }

    public static void g(AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        a(d.aN().y(1).z(com.kwad.sdk.core.response.b.a.bi(eM)).q(com.kwad.sdk.core.response.b.a.bf(eM)).setAdTemplate(adTemplate), false);
    }

    public static void a(AdTemplate adTemplate, long j, String str) {
        AdInfo eM = e.eM(adTemplate);
        a(d.aN().y(3).z(com.kwad.sdk.core.response.b.a.bi(eM)).q(com.kwad.sdk.core.response.b.a.bf(eM)).h(j).setAdTemplate(adTemplate).setErrorMsg(str), true);
    }

    private static void a(com.kwad.sdk.commercial.c.a aVar, boolean z) {
        try {
            com.kwad.sdk.commercial.c.d(com.kwad.sdk.commercial.d.Ij().dm(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).g(z ? 1.0d : 0.001d).b(BusinessType.AD_DRAW).P("ad_sdk_draw_material_load", "status").A(aVar));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
