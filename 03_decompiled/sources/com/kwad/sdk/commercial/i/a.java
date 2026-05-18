package com.kwad.sdk.commercial.i;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.d;
import com.kwad.sdk.commercial.e;
import com.kwad.sdk.core.c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.h;
import com.kwad.sdk.utils.ac;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static C0777a aJV;

    @KsJson
    /* renamed from: com.kwad.sdk.commercial.i.a$a, reason: collision with other inner class name */
    public static class C0777a extends com.kwad.sdk.core.response.a.a {
        public List<String> aJW;
    }

    private static C0777a Iu() {
        String Gb = ((h) ServiceProvider.get(h.class)).Gb();
        if (!TextUtils.isEmpty(Gb)) {
            aJV = (C0777a) ac.b(Gb, new c<C0777a>() { // from class: com.kwad.sdk.commercial.i.a.1
                private static C0777a Iv() {
                    return new C0777a();
                }

                @Override // com.kwad.sdk.core.c
                public final /* synthetic */ C0777a Iw() {
                    return Iv();
                }
            });
        }
        return aJV;
    }

    private static void a(AdTemplate adTemplate, b bVar) {
        a(adTemplate, false, bVar);
    }

    private static boolean dI(String str) {
        C0777a Iu;
        List<String> list;
        if (TextUtils.isEmpty(str) || (Iu = Iu()) == null || (list = Iu.aJW) == null) {
            return false;
        }
        for (String str2 : list) {
            if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public static void o(AdTemplate adTemplate, int i, String str) {
        try {
            a(adTemplate, b.Ix().dv(4).dw(i).dJ(str).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void p(AdTemplate adTemplate, int i, String str) {
        try {
            a(adTemplate, b.Ix().dv(1).dw(i).dJ(str).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static void a(AdTemplate adTemplate, boolean z, b bVar) {
        if (dI(bVar.aJP)) {
            return;
        }
        com.kwad.sdk.commercial.c.d(d.Ij().dm(z ? ILoggerReporter.Category.ERROR_LOG : ILoggerReporter.Category.APM_LOG).g(z ? 1.0d : 0.001d).b(e.bw(adTemplate)).P("ad_sdk_track_performance", "status").A(bVar));
    }

    public static void a(AdTemplate adTemplate, String str, String str2, String str3, String str4) {
        try {
            com.kwad.sdk.commercial.c.d(d.Ij().dm(ILoggerReporter.Category.ERROR_LOG).g(1.0d).b(e.bw(adTemplate)).P("ad_sdk_macro_check_performance", "error_name").A(com.kwad.sdk.commercial.h.a.It().dB(str).dD(str2).dE(str3).dC(str4).setAdTemplate(adTemplate)));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(AdTemplate adTemplate, int i, String str, int i2, int i3) {
        try {
            a(adTemplate, b.Ix().dv(2).dw(i).dJ(str).dx(i3).setErrorCode(i2).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static void a(AdTemplate adTemplate, int i, String str, String str2, int i2, String str3, int i3) {
        try {
            a(adTemplate, true, b.Ix().dv(3).dw(i).dJ(str).dK(str2).setErrorCode(i2).setErrorMsg(str3).dx(i3).setAdTemplate(adTemplate));
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}
