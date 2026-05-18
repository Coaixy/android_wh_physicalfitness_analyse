package com.kwad.sdk.commercial.a;

import com.hihonor.adsdk.base.ErrorCode;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.c;
import com.kwad.sdk.commercial.d;
import com.kwad.sdk.commercial.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static void a(AdTemplate adTemplate, com.kwad.sdk.commercial.c.a aVar) {
        a(adTemplate, false, aVar);
    }

    public static void bA(AdTemplate adTemplate) {
        a(adTemplate, b.Ik().dk(5).setAdTemplate(adTemplate));
    }

    public static void bB(AdTemplate adTemplate) {
        i(adTemplate, ErrorCode.d.hnadsc, "");
    }

    public static void bC(AdTemplate adTemplate) {
        a(adTemplate, b.Ik().dk(7).dl(adTemplate.mInstallApkFormUser ? 1 : 2).setAdTemplate(adTemplate));
    }

    public static void bD(AdTemplate adTemplate) {
        int i = 2;
        b dl = b.Ik().dk(8).dl(adTemplate.mInstallApkFormUser ? 1 : 2);
        if (adTemplate.mInstallApkFromSDK) {
            i = 1;
        } else if (!adTemplate.mClickOpenAppStore) {
            i = 0;
        }
        a(adTemplate, dl.dm(i).setAdTemplate(adTemplate));
    }

    public static void bE(AdTemplate adTemplate) {
        a(adTemplate, b.Ik().dk(10).dm(adTemplate.mInstallApkFromSDK ? 1 : adTemplate.mClickOpenAppStore ? 2 : 0).setAdTemplate(adTemplate));
    }

    public static void by(AdTemplate adTemplate) {
        a(adTemplate, b.Ik().dk(3).setAdTemplate(adTemplate));
    }

    public static void bz(AdTemplate adTemplate) {
        a(adTemplate, b.Ik().dk(4).setAdTemplate(adTemplate));
    }

    public static void i(AdTemplate adTemplate, int i, String str) {
        a(adTemplate, true, b.Ik().dk(6).setAdTemplate(adTemplate).setErrorCode(i).setErrorMsg(str));
    }

    public static void j(AdTemplate adTemplate, int i, String str) {
        a(adTemplate, true, b.Ik().dk(9).dl(adTemplate.mInstallApkFormUser ? 1 : 2).setAdTemplate(adTemplate).setErrorCode(ErrorCode.d.hnadse).setErrorMsg(str));
    }

    public static void k(AdTemplate adTemplate, long j) {
        a(adTemplate, b.Ik().dk(2).au(j).setAdTemplate(adTemplate));
    }

    public static void x(AdTemplate adTemplate) {
        a(adTemplate, b.Ik().dk(1).setAdTemplate(adTemplate));
    }

    private static void a(AdTemplate adTemplate, boolean z, com.kwad.sdk.commercial.c.a aVar) {
        try {
            c.d(d.Ij().dm(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).g(z ? 1.0d : 0.1d).b(e.bw(adTemplate)).P("ad_sdk_download_performance", "status").A(aVar));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
