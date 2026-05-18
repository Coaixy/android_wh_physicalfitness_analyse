package com.kwad.components.core.e.d;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.AdWebViewVideoActivityProxy;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.ag;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private static int F(AdInfo adInfo) {
        com.kwad.sdk.core.download.a.K(adInfo);
        return 3;
    }

    private static int a(a.C0705a c0705a, AdTemplate adTemplate, Context context) {
        AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.a.C0726a().aX(com.kwad.sdk.core.response.b.b.dh(adTemplate)).aU(adTemplate).aS(c0705a.pE()).bl(1).tZ());
        a.d(adTemplate, 14);
        return 14;
    }

    private static int b(a.C0705a c0705a) {
        Context context = c0705a.getContext();
        AdTemplate adTemplate = c0705a.getAdTemplate();
        AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.a.C0726a().aX(com.kwad.sdk.core.response.b.b.dh(adTemplate)).aU(adTemplate).aR(true).tZ());
        a.d(adTemplate, 20);
        return 20;
    }

    private static int d(final AdTemplate adTemplate, AdInfo adInfo) {
        i.execute(new bi() { // from class: com.kwad.components.core.e.d.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
            }
        });
        au.az(ServiceProvider.getContext(), com.kwad.sdk.core.response.b.a.aC(adInfo));
        return 6;
    }

    private static boolean j(a.C0705a c0705a) {
        AdTemplate adTemplate = c0705a.getAdTemplate();
        boolean l = com.kwad.sdk.utils.f.l(c0705a.getContext(), adTemplate);
        if (l) {
            t(c0705a);
            a.d(adTemplate, 11);
        }
        return l;
    }

    public static int q(a.C0705a c0705a) {
        e.aD(false);
        Context context = c0705a.getContext();
        AdTemplate adTemplate = c0705a.getAdTemplate();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if (c0705a.pH()) {
            return b(c0705a);
        }
        int F = e.F(c0705a);
        if (F == 1) {
            t(c0705a);
            return 13;
        }
        if (F == 2) {
            return 16;
        }
        int s = s(c0705a);
        if (s == 1) {
            return 12;
        }
        if (s == 2) {
            return 17;
        }
        if (!com.kwad.sdk.core.response.b.a.aJ(eM)) {
            if (adTemplate.isWebViewDownload) {
                int a2 = a(c0705a, adTemplate, eM);
                t(c0705a);
                adTemplate.isWebViewDownload = false;
                return a2;
            }
            if (j(c0705a)) {
                return 11;
            }
            t(c0705a);
            return a(c0705a, adTemplate, context);
        }
        if (c0705a.pT() == 2 || c0705a.pT() == 1) {
            c0705a.av(false);
            t(c0705a);
            return a(c0705a, adTemplate, eM);
        }
        if (!c0705a.pO() || !com.kwad.sdk.core.response.b.a.b(eM, com.kwad.sdk.core.config.e.JE()) || TextUtils.isEmpty(com.kwad.sdk.core.response.b.a.aW(eM)) || AdWebViewVideoActivityProxy.showingAdWebViewVideoActivity) {
            t(c0705a);
            c0705a.av(true);
            return a(c0705a, adTemplate, eM);
        }
        int u = c0705a.iq().u(c0705a);
        if (u == 0) {
            t(c0705a);
            return a(c0705a, adTemplate, context);
        }
        t(c0705a);
        a.d(adTemplate, u);
        return u;
    }

    private static int r(a.C0705a c0705a) {
        Context context = c0705a.getContext();
        AdTemplate adTemplate = c0705a.getAdTemplate();
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        if (com.kwad.sdk.utils.f.a(context, com.kwad.sdk.core.response.b.a.db(eM), adTemplate) || a(c0705a, adTemplate)) {
            return 11;
        }
        if (aq.isNetworkConnected(context)) {
            return F(eM);
        }
        ae.V(context, ag.dk(context));
        return 2;
    }

    private static int s(a.C0705a c0705a) {
        Context context = c0705a.getContext();
        AdTemplate adTemplate = c0705a.getAdTemplate();
        int f = f.f(context, adTemplate);
        if (f == 1) {
            t(c0705a);
            a.d(adTemplate, 12);
        }
        return f;
    }

    private static void t(a.C0705a c0705a) {
        if (c0705a.pD() != null) {
            try {
                c0705a.pD().onAdClicked();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    private static int a(a.C0705a c0705a, AdTemplate adTemplate, AdInfo adInfo) {
        int r;
        d iq = c0705a.iq();
        iq.qe();
        switch (adInfo.status) {
            case 0:
            case 1:
            case 5:
            case 6:
            case 7:
                r = r(c0705a);
                break;
            case 2:
            case 3:
            case 10:
            default:
                r = 0;
                break;
            case 4:
                r = iq.qm();
                break;
            case 8:
            case 9:
            case 11:
                r = iq.qj();
                break;
            case 12:
                r = d(adTemplate, adInfo);
                break;
        }
        a.d(c0705a.getAdTemplate(), r);
        return r;
    }

    private static boolean a(a.C0705a c0705a, AdTemplate adTemplate) {
        return com.kwad.sdk.utils.f.l(c0705a.getContext(), adTemplate);
    }
}
