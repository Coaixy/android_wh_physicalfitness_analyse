package com.kwad.components.core.e.d;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.kwad.components.core.e.d.a;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.download.a.b;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.wrapper.m;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private static boolean QH = false;
    private static final b QI = new b() { // from class: com.kwad.components.core.e.d.e.4
        long QP;

        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
        public final void onBackToBackground() {
            super.onBackToBackground();
            this.QP = System.currentTimeMillis();
        }

        @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
        public final void onBackToForeground() {
            super.onBackToForeground();
            if (this.QP != 0) {
                com.kwad.sdk.core.adlog.c.n(getAdTemplate(), System.currentTimeMillis() - this.QP);
            }
            com.kwad.sdk.core.c.b.LQ();
            com.kwad.sdk.core.c.b.b((com.kwad.sdk.core.c.c) e.QI);
            setAdTemplate(null);
            this.QP = 0L;
        }
    };

    public static int F(a.C0705a c0705a) {
        Context context = c0705a.getContext();
        final AdTemplate adTemplate = c0705a.getAdTemplate();
        String b = b(c0705a, adTemplate);
        if (TextUtils.isEmpty(b)) {
            return 0;
        }
        final AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        final String a2 = a(b, c0705a, eM);
        return com.kwad.sdk.core.download.a.b.a(context, a2, new b.a() { // from class: com.kwad.components.core.e.d.e.2
            @Override // com.kwad.sdk.core.download.a.b.a
            public final void aJ(int i) {
            }

            @Override // com.kwad.sdk.core.download.a.b.a
            public final void onError(Throwable th) {
                com.kwad.sdk.commercial.e.a.d(AdTemplate.this, a2, by.y(th));
            }

            @Override // com.kwad.sdk.core.download.a.b.a
            public final void onPreStart() {
                com.kwad.sdk.commercial.e.a.n(AdTemplate.this, a2);
            }

            @Override // com.kwad.sdk.core.download.a.b.a
            public final void onStart() {
                com.kwad.sdk.commercial.e.a.p(AdTemplate.this, a2);
            }

            @Override // com.kwad.sdk.core.download.a.b.a
            public final void onSuccess() {
                com.kwad.sdk.commercial.e.a.q(AdTemplate.this, a2);
            }

            @Override // com.kwad.sdk.core.download.a.b.a
            public final void qs() {
                com.kwad.sdk.commercial.e.a.o(AdTemplate.this, a2);
            }

            @Override // com.kwad.sdk.core.download.a.b.a
            public final boolean qt() {
                return com.kwad.sdk.core.response.b.a.cp(eM);
            }
        });
    }

    public static int a(final a.C0705a c0705a, int i) {
        Context context = c0705a.getContext();
        final AdTemplate adTemplate = c0705a.getAdTemplate();
        String b = b(c0705a, adTemplate);
        if (TextUtils.isEmpty(b)) {
            return 0;
        }
        final AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        Activity activityFromContext = m.getActivityFromContext(context);
        if (activityFromContext == null || !com.kwad.sdk.core.response.b.a.W(eM) || c0705a.pB()) {
            final String a2 = a(b, c0705a, eM);
            final int i2 = 1;
            return com.kwad.sdk.core.download.a.b.a(context, a2, new b.a() { // from class: com.kwad.components.core.e.d.e.1
                @Override // com.kwad.sdk.core.download.a.b.a
                public final void aJ(int i3) {
                    a.C0705a c0705a2 = a.C0705a.this;
                    if (c0705a2.Ql == null) {
                        c0705a2.Ql = new a.C0779a();
                    }
                    a.C0705a c0705a3 = a.C0705a.this;
                    c0705a3.Ql.aKT = c0705a3.pB() ? 2 : 1;
                    com.kwad.sdk.core.adlog.c.a pM = a.C0705a.this.pM();
                    if (qt()) {
                        if (pM.Ql == null) {
                            pM.Ql = new a.C0779a();
                        }
                        pM.Ql.aKE = true;
                    }
                    pM.aLI = i3;
                    com.kwad.sdk.core.adlog.c.a(adTemplate, "", i2, pM);
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final void onError(Throwable th) {
                    com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
                    aVar.Ql = new a.C0779a();
                    if (qt()) {
                        aVar.Ql.aKE = true;
                    }
                    aVar.Ql.aKT = a.C0705a.this.pB() ? 2 : 1;
                    com.kwad.sdk.core.adlog.c.d(adTemplate, "", i2, aVar);
                    com.kwad.sdk.commercial.e.a.d(adTemplate, a2, by.y(th));
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final void onPreStart() {
                    a.C0705a c0705a2 = a.C0705a.this;
                    if (c0705a2.Ql == null) {
                        c0705a2.Ql = new a.C0779a();
                    }
                    a.C0705a c0705a3 = a.C0705a.this;
                    c0705a3.Ql.aKT = c0705a3.pB() ? 2 : 1;
                    com.kwad.sdk.core.adlog.c.a pM = a.C0705a.this.pM();
                    if (qt()) {
                        if (pM.Ql == null) {
                            pM.Ql = new a.C0779a();
                        }
                        pM.Ql.aKE = true;
                    }
                    com.kwad.sdk.core.adlog.c.b(adTemplate, "", i2, pM);
                    com.kwad.sdk.commercial.e.a.n(adTemplate, a2);
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final void onStart() {
                    com.kwad.components.core.proxy.launchdialog.e.vI().aW(adTemplate);
                    e.QI.setAdTemplate(adTemplate);
                    com.kwad.sdk.core.c.b.LQ();
                    com.kwad.sdk.core.c.b.a(e.QI);
                    com.kwad.sdk.core.adlog.c.aKW = e.ap(a2);
                    com.kwad.sdk.commercial.e.a.p(adTemplate, a2);
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final void onSuccess() {
                    a.C0705a c0705a2 = a.C0705a.this;
                    if (c0705a2.Ql == null) {
                        c0705a2.Ql = new a.C0779a();
                    }
                    a.C0705a c0705a3 = a.C0705a.this;
                    c0705a3.Ql.aKT = c0705a3.pB() ? 2 : 1;
                    com.kwad.sdk.core.adlog.c.a pM = a.C0705a.this.pM();
                    if (qt()) {
                        if (pM.Ql == null) {
                            pM.Ql = new a.C0779a();
                        }
                        pM.Ql.aKE = true;
                    }
                    com.kwad.sdk.commercial.e.a.q(adTemplate, a2);
                    com.kwad.sdk.core.adlog.c.c(adTemplate, "", i2, pM);
                    e.a(adTemplate, a2, i2, a.C0705a.this.Ql.aKT);
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final void qs() {
                    com.kwad.sdk.commercial.e.a.o(adTemplate, a2);
                }

                @Override // com.kwad.sdk.core.download.a.b.a
                public final boolean qt() {
                    return com.kwad.sdk.core.response.b.a.cp(eM);
                }
            });
        }
        c0705a.aA(1);
        com.kwad.components.core.e.e.e.a(activityFromContext, c0705a);
        return 2;
    }

    public static void aD(boolean z) {
        com.kwad.sdk.core.adlog.c.aKX = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void aE(boolean z) {
        QH = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject ap(String str) {
        try {
            return new JSONObject(Uri.parse(str).getQueryParameter("universeClientInfo"));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String l(String str, String str2) {
        Uri.Builder appendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("returnBack", "liveunion_" + ServiceProvider.getAppId());
        if (TextUtils.isEmpty(str2)) {
            str2 = "0";
        }
        return appendQueryParameter.appendQueryParameter("back_url", str2).toString();
    }

    private static boolean qq() {
        return QH;
    }

    private static String b(a.C0705a c0705a, AdTemplate adTemplate) {
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        for (AdInfo.AdConversionInfo.DeeplinkItemInfo deeplinkItemInfo : eM.adConversionInfo.deeplinkConf) {
            boolean contains = deeplinkItemInfo.areaConf.contains(Integer.valueOf(c0705a.eb()));
            boolean contains2 = deeplinkItemInfo.sceneConf.contains(Integer.valueOf(c0705a.pF()));
            if ((contains && contains2) || ((contains && deeplinkItemInfo.sceneConf.size() == 0) || (contains2 && deeplinkItemInfo.areaConf.size() == 0))) {
                if (!TextUtils.isEmpty(deeplinkItemInfo.url)) {
                    return deeplinkItemInfo.url + eM.adConversionInfo.deeplinkExtra;
                }
            }
        }
        return com.kwad.sdk.core.response.b.a.cY(eM);
    }

    private static String a(String str, a.C0705a c0705a, AdInfo adInfo) {
        AdTemplate adTemplate = c0705a.getAdTemplate();
        if (com.kwad.sdk.core.response.b.a.bq(adInfo)) {
            str = b(c0705a, adInfo, str);
        }
        if (com.kwad.sdk.core.response.b.a.cW(adInfo)) {
            str = a(c0705a, adInfo, str);
        }
        return ((com.kwad.sdk.core.response.b.a.cO(adInfo) || com.kwad.sdk.core.response.b.a.cU(adInfo)) && adTemplate.mAdScene != null) ? a(str, c0705a.getContext(), adTemplate.mAdScene) : str;
    }

    private static String b(a.C0705a c0705a, AdInfo adInfo, String str) {
        long j = c0705a.getAdTemplate().getmCurPlayTime();
        if (j > 0) {
            j = Math.max(j - com.kwad.sdk.core.response.b.a.br(adInfo), 0L);
        }
        return Uri.parse(str).buildUpon().appendQueryParameter("playStartTime", String.valueOf(j)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(final AdTemplate adTemplate, final String str, final int i, final int i2) {
        if (qq()) {
            return;
        }
        aE(true);
        int JF = com.kwad.sdk.core.config.e.JF();
        com.kwad.sdk.core.config.e.JG();
        int abs = Math.abs(JF);
        if (abs > 0) {
            by.a(new Runnable() { // from class: com.kwad.components.core.e.d.e.3
                @Override // java.lang.Runnable
                public final void run() {
                    e.aE(false);
                    com.kwad.sdk.core.c.b.LQ();
                    if (com.kwad.sdk.core.c.b.isAppOnForeground()) {
                        return;
                    }
                    com.kwad.sdk.core.adlog.c.d(AdTemplate.this, "", i, i2);
                    com.kwad.sdk.commercial.e.a.r(AdTemplate.this, str);
                }
            }, null, abs * 1000);
        } else {
            aE(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(com.kwad.components.core.e.d.a.C0705a r3, com.kwad.sdk.core.response.model.AdInfo r4, java.lang.String r5) {
        /*
            boolean r0 = com.kwad.sdk.core.response.b.a.bn(r4)
            if (r0 != 0) goto L7
            return r5
        L7:
            java.util.concurrent.Callable r0 = r3.pA()
            if (r0 == 0) goto L14
            java.lang.Object r0 = r0.call()     // Catch: java.lang.Exception -> L14
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L14
            goto L15
        L14:
            r0 = 0
        L15:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L1f
            java.lang.String r0 = r3.pz()
        L1f:
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r1 = "__simpleItemId__"
            java.lang.String r2 = "__itemId__"
            if (r3 == 0) goto L3c
            boolean r3 = r5.contains(r2)
            if (r3 != 0) goto L37
            boolean r3 = r5.contains(r1)
            if (r3 == 0) goto L36
            goto L37
        L36:
            return r5
        L37:
            java.lang.String r3 = com.kwad.sdk.core.response.b.a.cY(r4)
            return r3
        L3c:
            long r3 = com.kwad.components.core.e.b.a.ak(r0)     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L45
            goto L46
        L45:
            r3 = r0
        L46:
            java.lang.String r4 = r5.replaceAll(r2, r0)
            java.lang.String r3 = r4.replaceAll(r1, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.core.e.d.e.a(com.kwad.components.core.e.d.a$a, com.kwad.sdk.core.response.model.AdInfo, java.lang.String):java.lang.String");
    }

    private static String a(String str, Context context, SceneImpl sceneImpl) {
        if (sceneImpl == null) {
            return "";
        }
        int i = 0;
        if (!au.aw(context, "com.smile.gifmaker") && au.aw(context, "com.kuaishou.nebula")) {
            i = 3;
        }
        String backUrl = sceneImpl.getBackUrl();
        return a(str, i, TextUtils.isEmpty(backUrl) ? "" : backUrl);
    }

    private static String a(String str, int i, String str2) {
        return TextUtils.isEmpty(str2) ? str : (i == 0 || i == 3) ? l(str, str2) : str;
    }
}
