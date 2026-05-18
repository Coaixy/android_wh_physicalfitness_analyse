package com.kwad.components.core.innerEc.logger;

import com.kwad.sdk.core.d.c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.crash.b;
import com.kwai.adclient.kscommerciallogger.model.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static void a(InnerEcEvent innerEcEvent) {
        try {
            InnerEcEvent copyFrom = InnerEcEvent.copyFrom(innerEcEvent);
            copyFrom.status = 10;
            e(copyFrom);
        } catch (Exception unused) {
        }
    }

    public static void aL(AdTemplate adTemplate) {
        try {
            e(InnerEcEvent.createCommonEvent(adTemplate, 1));
        } catch (Throwable th) {
            b.u(th);
        }
    }

    public static void aM(AdTemplate adTemplate) {
        try {
            e(InnerEcEvent.createCommonEvent(adTemplate, 4));
        } catch (Exception unused) {
        }
    }

    public static void aN(AdTemplate adTemplate) {
        try {
            e(InnerEcEvent.createCommonEvent(adTemplate, 5));
        } catch (Exception unused) {
        }
    }

    public static void aO(AdTemplate adTemplate) {
        try {
            e(InnerEcEvent.createCommonEvent(adTemplate, 8));
        } catch (Exception unused) {
        }
    }

    public static void aP(AdTemplate adTemplate) {
        try {
            e(InnerEcEvent.createCommonEvent(adTemplate, 8001));
        } catch (Exception unused) {
        }
    }

    public static void aQ(AdTemplate adTemplate) {
        try {
            e(InnerEcEvent.createCommonEvent(adTemplate, 8002));
        } catch (Exception unused) {
        }
    }

    public static void aR(AdTemplate adTemplate) {
        try {
            e(InnerEcEvent.createCommonEvent(adTemplate, 8003));
        } catch (Exception unused) {
        }
    }

    public static void aS(AdTemplate adTemplate) {
        try {
            e(InnerEcEvent.createCommonEvent(adTemplate, 9));
        } catch (Exception unused) {
        }
    }

    public static void b(InnerEcEvent innerEcEvent) {
        try {
            InnerEcEvent copyFrom = InnerEcEvent.copyFrom(innerEcEvent);
            copyFrom.status = 11;
            e(copyFrom);
        } catch (Exception unused) {
        }
    }

    public static void c(InnerEcEvent innerEcEvent) {
        try {
            InnerEcEvent copyFrom = InnerEcEvent.copyFrom(innerEcEvent);
            copyFrom.status = 12;
            e(copyFrom);
        } catch (Exception unused) {
        }
    }

    public static void d(AdTemplate adTemplate, boolean z) {
        try {
            InnerEcEvent createAdClickEvent = InnerEcEvent.createAdClickEvent(adTemplate);
            createAdClickEvent.clickUserNowCancel = z;
            e(createAdClickEvent);
        } catch (Exception unused) {
        }
    }

    private static void e(InnerEcEvent innerEcEvent) {
        try {
            c.w("InnerEcCLogger", "reportInnerEcEvent:" + innerEcEvent);
            com.kwad.sdk.commercial.c.b(false, (com.kwad.sdk.commercial.c.a) innerEcEvent, d.btT);
        } catch (Exception unused) {
        }
    }

    public static void f(AdTemplate adTemplate, int i) {
        try {
            InnerEcError createCommonError = InnerEcError.createCommonError(adTemplate, 1);
            createCommonError.errorCode = i;
            a(createCommonError);
        } catch (Exception unused) {
        }
    }

    public static void g(AdTemplate adTemplate, int i) {
        try {
            InnerEcError createCommonError = InnerEcError.createCommonError(adTemplate, 2);
            createCommonError.errorCode = i;
            a(createCommonError);
        } catch (Exception unused) {
        }
    }

    public static void h(AdTemplate adTemplate, String str) {
        try {
            InnerEcEvent createCommonEvent = InnerEcEvent.createCommonEvent(adTemplate, 5001);
            createCommonEvent.authType = str;
            e(createCommonEvent);
        } catch (Exception unused) {
        }
    }

    public static void i(AdTemplate adTemplate, String str) {
        try {
            InnerEcEvent createCommonEvent = InnerEcEvent.createCommonEvent(adTemplate, 6);
            createCommonEvent.authType = str;
            e(createCommonEvent);
        } catch (Exception unused) {
        }
    }

    public static void j(AdTemplate adTemplate, String str) {
        try {
            InnerEcEvent createCommonEvent = InnerEcEvent.createCommonEvent(adTemplate, 7);
            createCommonEvent.authType = str;
            e(createCommonEvent);
        } catch (Exception unused) {
        }
    }

    public static void k(AdTemplate adTemplate, String str) {
        try {
            InnerEcError createCommonError = InnerEcError.createCommonError(adTemplate, 3);
            createCommonError.errorMsg = str;
            a(createCommonError);
        } catch (Exception unused) {
        }
    }

    public static void l(AdTemplate adTemplate, String str) {
        try {
            InnerEcError createCommonError = InnerEcError.createCommonError(adTemplate, 1);
            createCommonError.errorUrl = str;
            a(createCommonError);
        } catch (Exception unused) {
        }
    }

    public static void a(InnerEcError innerEcError, int i) {
        try {
            InnerEcError copyFrom = InnerEcError.copyFrom(innerEcError);
            copyFrom.status = 5;
            copyFrom.errorCode = i;
            a(copyFrom);
        } catch (Exception unused) {
        }
    }

    public static void d(InnerEcEvent innerEcEvent) {
        try {
            InnerEcEvent copyFrom = InnerEcEvent.copyFrom(innerEcEvent);
            copyFrom.status = 13;
            e(copyFrom);
        } catch (Exception unused) {
        }
    }

    public static void f(AdTemplate adTemplate, int i, String str) {
        try {
            InnerEcError createCommonError = InnerEcError.createCommonError(adTemplate, 2);
            createCommonError.errorCode = i;
            createCommonError.errorMsg = str;
            a(createCommonError);
        } catch (Exception unused) {
        }
    }

    private static void a(InnerEcError innerEcError) {
        try {
            c.w("InnerEcCLogger", "reportInnerEcError:" + innerEcError);
            com.kwad.sdk.commercial.c.b(true, (com.kwad.sdk.commercial.c.a) innerEcError, d.btT);
        } catch (Exception unused) {
        }
    }
}
