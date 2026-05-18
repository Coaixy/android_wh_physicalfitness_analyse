package com.kwad.components.ad.draw.a;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public static void a(SceneImpl sceneImpl, String str) {
        try {
            com.kwad.sdk.commercial.c.d(com.kwad.sdk.commercial.d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).b(BusinessType.AD_DRAW).P("ad_sdk_draw_params_monitor", "method_name").A(a.aM().o(str).setPosId(sceneImpl.getPosId())));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void b(SceneImpl sceneImpl) {
        a(a.aM().s(1).t(sceneImpl.getAdNum()).setPosId(sceneImpl.getPosId()), false);
    }

    public static void h(AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        a(a.aM().u(com.kwad.sdk.core.response.b.a.bi(eM)).p(com.kwad.sdk.core.response.b.a.M(eM)).x(adTemplate.adStyle).s(4).setAdTemplate(adTemplate), true);
    }

    public static void i(AdTemplate adTemplate) {
        a(a.aM().s(6).setAdTemplate(adTemplate), false);
    }

    public static void b(SceneImpl sceneImpl, int i, long j) {
        a(a.aM().s(5).e(j).t(i).setPosId(sceneImpl.getPosId()), false);
    }

    public static void b(AdTemplate adTemplate, long j, String str) {
        a(a.aM().s(8).f(j).setAdTemplate(adTemplate).setErrorMsg(str), true);
    }

    public static void a(SceneImpl sceneImpl, int i, long j) {
        a(a.aM().s(2).g(j).t(i).setPosId(sceneImpl.getPosId()), false);
    }

    public static void b(AdTemplate adTemplate, int i, int i2) {
        a(a.aM().s(10).v(i).w(i2).setAdTemplate(adTemplate), false);
    }

    public static void a(SceneImpl sceneImpl, int i, String str, long j) {
        try {
            com.kwad.sdk.commercial.c.d(com.kwad.sdk.commercial.d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(0.01d).b(BusinessType.AD_DRAW).P("ad_sdk_draw_load", "status").A(a.aM().s(3).g(j).t(0).setPosId(sceneImpl.getPosId()).setErrorCode(i).setErrorMsg(str)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(AdTemplate adTemplate, long j, int i, int i2, boolean z) {
        try {
            com.kwad.sdk.commercial.c.d(com.kwad.sdk.commercial.d.Ij().dm(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).g(z ? 0.01d : 0.001d).b(BusinessType.AD_DRAW).P("ad_sdk_draw_load", "status").A(a.aM().s(7).f(j).v(i).w(i2).setAdTemplate(adTemplate)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(AdTemplate adTemplate, int i, int i2) {
        a(a.aM().s(9).v(i).w(i2).setAdTemplate(adTemplate), false);
    }

    private static void a(com.kwad.sdk.commercial.c.a aVar, boolean z) {
        try {
            com.kwad.sdk.commercial.c.d(com.kwad.sdk.commercial.d.Ij().dm(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).g(z ? 1.0d : 0.001d).b(BusinessType.AD_DRAW).P("ad_sdk_draw_load", "status").A(aVar));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
