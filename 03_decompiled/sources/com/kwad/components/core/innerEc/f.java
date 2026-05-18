package com.kwad.components.core.innerEc;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.webkit.WebView;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.innerEc.a.j;
import com.kwad.components.core.innerEc.a.k;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.offline.api.adInnerEc.login.IAdInnerEcLoginBindListener;
import com.kwad.components.offline.api.core.adInnerEc.ExternalExitListener;
import com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcExternalModule;
import com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.IHostLivePlayer;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.ILiveBindOwner;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.ILivePluginProvider;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.model.PBHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.bz;
import com.kwad.sdk.wrapper.m;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    private static IAdInnerEcExternalModule Sl;
    private static PBHelper Sm;

    public static int G(a.C0705a c0705a) {
        if (c0705a.getAdTemplate().hasInnerEcFailed() || c0705a.pW()) {
            return com.kwad.components.core.e.d.a.a(c0705a);
        }
        return 14;
    }

    public static WebView a(Activity activity, YodaWebPageListener yodaWebPageListener, ExternalExitListener externalExitListener) {
        IAdInnerEcExternalModule b = b(activity.getApplication());
        if (b != null) {
            return b.createYodaWebViewAndInit(activity, yodaWebPageListener, externalExitListener);
        }
        return null;
    }

    public static boolean aG(AdTemplate adTemplate) {
        int ev = com.kwad.sdk.core.response.b.b.ev(adTemplate);
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(adTemplate);
        return (com.kwad.sdk.core.response.b.a.cX(eM) ? com.kwad.sdk.core.response.b.a.dE(eM) && com.kwad.components.core.innerEc.live.b.rt() : com.kwad.sdk.core.response.b.a.dE(eM)) && com.kwad.components.core.innerEc.local.a.be(ev);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0062 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int av(android.content.Context r3) {
        /*
            java.lang.Class<com.kwad.components.core.offline.a.a.a> r0 = com.kwad.components.core.offline.a.a.a.class
            com.kwad.sdk.components.b r0 = com.kwad.sdk.components.d.f(r0)     // Catch: java.lang.Throwable -> L2a
            com.kwad.components.core.offline.a.a.a r0 = (com.kwad.components.core.offline.a.a.a) r0     // Catch: java.lang.Throwable -> L2a
            if (r0 == 0) goto L63
            boolean r0 = r0.tq()     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L11
            goto L63
        L11:
            java.lang.String r0 = qX()     // Catch: java.lang.Throwable -> L2a
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L2a
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L2e
            boolean r0 = com.kwad.sdk.utils.au.dF(r3)     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L2c
            boolean r3 = com.kwad.sdk.utils.au.dG(r3)     // Catch: java.lang.Throwable -> L2a
            if (r3 == 0) goto L2e
            goto L2c
        L2a:
            r3 = move-exception
            goto L66
        L2c:
            r3 = r1
            goto L2f
        L2e:
            r3 = r2
        L2f:
            java.lang.String r0 = com.kwad.sdk.core.config.e.KM()     // Catch: java.lang.Throwable -> L2a
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L4e
            java.lang.String r0 = com.kwad.sdk.core.config.e.KN()     // Catch: java.lang.Throwable -> L2a
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L4e
            java.lang.String r0 = com.kwad.sdk.core.config.e.KP()     // Catch: java.lang.Throwable -> L2a
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L2a
            if (r0 != 0) goto L4e
            goto L4f
        L4e:
            r1 = r2
        L4f:
            if (r3 != 0) goto L56
            if (r1 != 0) goto L56
            r3 = 1001(0x3e9, float:1.403E-42)
            return r3
        L56:
            com.kwad.components.core.innerEc.e.qR()     // Catch: java.lang.Throwable -> L2a
            boolean r3 = com.kwad.components.core.innerEc.e.isReady()     // Catch: java.lang.Throwable -> L2a
            if (r3 != 0) goto L62
            r3 = 1002(0x3ea, float:1.404E-42)
            return r3
        L62:
            return r2
        L63:
            r3 = 1000(0x3e8, float:1.401E-42)
            return r3
        L66:
            com.kwad.sdk.crash.b.u(r3)
            r3 = 1003(0x3eb, float:1.406E-42)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.components.core.innerEc.f.av(android.content.Context):int");
    }

    private static boolean aw(Context context) {
        int dH = au.dH(context);
        int dI = au.dI(context);
        boolean aD = bz.aD(((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).getApiVersion(), "4.10.30");
        if (dH == 0 && dI == 0) {
            return false;
        }
        if (dH == 1 && aD) {
            return false;
        }
        return (dH == 0 && dI == 1 && aD) ? false : true;
    }

    public static void b(Application application, String str) {
        IAdInnerEcExternalModule b = b(application);
        com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "initEmotionSdk module: " + b);
        if (b != null) {
            b.initEmotionSdk(str);
            b.loadData(true);
        }
    }

    public static void g(Context context, AdTemplate adTemplate) {
        AdWebViewActivityProxy.launch(context, new AdWebViewActivityProxy.a.C0726a().aX(com.kwad.sdk.core.response.b.b.dh(adTemplate)).aU(adTemplate).bl(2).tZ());
    }

    public static void init() {
        b(com.kwad.sdk.core.c.b.LQ().getApplication());
    }

    public static PBHelper qU() {
        PBHelper pBHelper = Sm;
        if (pBHelper != null) {
            return pBHelper;
        }
        IAdInnerEcExternalModule b = b(com.kwad.sdk.core.c.b.LQ().getApplication());
        if (b != null) {
            Sm = b.createPBPaser();
        }
        return Sm;
    }

    public static Map<String, String> qV() {
        if (!e.qR().qS()) {
            com.kwad.sdk.core.d.c.w("SdkInnerECWrapper", "obtainEcModule user not login");
            return null;
        }
        IAdInnerEcExternalModule b = b(com.kwad.sdk.core.c.b.LQ().getApplication());
        if (b != null) {
            return b.getCurrentCookieMap();
        }
        com.kwad.sdk.core.d.c.w("SdkInnerECWrapper", "obtainEcModule is null");
        return null;
    }

    private static void qW() {
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new a() { // from class: com.kwad.components.core.innerEc.f.6
            @Override // com.kwad.components.core.innerEc.a, com.kwad.sdk.core.c.c
            /* renamed from: onActivityDestroyed */
            public final void b(Activity activity) {
                super.b(activity);
                if (f.Sl != null) {
                    f.Sl.onActivityDestroyed(activity);
                }
            }

            @Override // com.kwad.components.core.innerEc.a, com.kwad.sdk.core.c.c
            /* renamed from: onActivityPaused */
            public final void c(Activity activity) {
                super.c(activity);
                if (f.Sl != null) {
                    f.Sl.onActivityPaused(activity);
                }
            }

            @Override // com.kwad.components.core.innerEc.a, com.kwad.sdk.core.c.c
            /* renamed from: onActivityResumed */
            public final void d(Activity activity) {
                super.d(activity);
                if (f.Sl != null) {
                    f.Sl.onActivityResumed(activity);
                }
            }

            @Override // com.kwad.components.core.innerEc.a, com.kwad.sdk.core.c.c
            /* renamed from: onActivityStopped */
            public final void f(Activity activity) {
                super.b(activity);
                if (f.Sl != null) {
                    f.Sl.onActivityStopped(activity);
                }
            }
        });
    }

    private static String qX() {
        return (String) com.kwad.sdk.core.config.e.b(com.kwad.sdk.core.config.c.aPO);
    }

    public static IHostLivePlayer a(Application application, String str) {
        com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "createFullLivePlayer dataKey: " + str);
        IAdInnerEcExternalModule b = b(application);
        if (b == null) {
            return null;
        }
        IHostLivePlayer createLivePlayer = b.createLivePlayer(str);
        com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "createFullLivePlayer player: " + createLivePlayer);
        return createLivePlayer;
    }

    private static IAdInnerEcExternalModule b(Application application) {
        IAdInnerEcExternalModule iAdInnerEcExternalModule = Sl;
        if (iAdInnerEcExternalModule != null) {
            return iAdInnerEcExternalModule;
        }
        com.kwad.components.core.offline.a.a.a aVar = (com.kwad.components.core.offline.a.a.a) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.a.a.class);
        com.kwad.sdk.core.d.c.w("SdkInnerECWrapper", "adInnerEcComponents is: " + aVar);
        if (aVar == null && com.kwad.components.core.a.oF.booleanValue()) {
            ae.c((Context) application, "电商闭环离线组件未安装成功", 0);
            return null;
        }
        if (aVar != null) {
            com.kwad.sdk.core.d.c.w("SdkInnerECWrapper", "adInnerEcComponents hasInnerEcCompoReady: " + aVar.tq());
        }
        if (aVar == null) {
            com.kwad.sdk.core.d.c.w("SdkInnerECWrapper", " adInnerEcComponents is return null");
            return null;
        }
        IAdInnerEcExternalModule tr = aVar.tr();
        if (tr == null) {
            com.kwad.sdk.core.d.c.w("SdkInnerECWrapper", " getExternalComponents is return null");
            return null;
        }
        com.kwad.components.core.offline.b.a.a aVar2 = new com.kwad.components.core.offline.b.a.a();
        tr.setDebug(com.kwad.components.core.a.oF.booleanValue());
        try {
            com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "obtainEcModule setAdInnerEcHostProvider call " + aVar2.getApp());
            tr.setAdInnerEcHostProvider(aVar2);
            tr.initModule();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.w("SdkInnerECWrapper", "initModule error: " + th.getMessage());
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
        Sl = tr;
        qW();
        return tr;
    }

    public static ILiveBindOwner a(Application application, String str, String str2, ILivePluginProvider iLivePluginProvider) {
        IAdInnerEcExternalModule b = b(application);
        if (b != null) {
            return b.createLiveBindOwner(str, str2, iLivePluginProvider);
        }
        return null;
    }

    public static int a(Context context, final AdTemplate adTemplate, final a.C0705a c0705a) {
        com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "handleUserAuthCheck call");
        int av = av(context);
        if (av != 0) {
            if (adTemplate != null) {
                adTemplate.setHasInnerEcFailed(true);
            }
            com.kwad.components.core.innerEc.logger.a.f(adTemplate, av);
            return 3;
        }
        if (e.qR().qS()) {
            com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "handleUserAuthCheck hasUserLogin");
            com.kwad.components.core.innerEc.logger.a.aM(adTemplate);
            return 2;
        }
        com.kwad.components.core.innerEc.logger.a.aN(adTemplate);
        if (com.kwad.sdk.core.response.b.b.ew(adTemplate)) {
            com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "handleUserAuthCheck showAuthHintCard");
            com.kwad.components.core.innerEc.a.f.rh().a(adTemplate, new j() { // from class: com.kwad.components.core.innerEc.f.1
                @Override // com.kwad.components.core.innerEc.a.j
                public final void oI() {
                    a.C0705a c0705a2 = c0705a;
                    if (c0705a2 != null) {
                        c0705a2.aC(true);
                    }
                    by.runOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.f.1.3
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            f.G(c0705a);
                        }
                    });
                }

                @Override // com.kwad.components.core.innerEc.a.j
                public final void qZ() {
                    AdTemplate adTemplate2 = AdTemplate.this;
                    if (adTemplate2 != null) {
                        adTemplate2.setHasInnerEcFailed(true);
                    }
                    by.runOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.f.1.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            f.G(c0705a);
                        }
                    });
                }

                @Override // com.kwad.components.core.innerEc.a.j
                public final void ra() {
                    AdTemplate adTemplate2 = AdTemplate.this;
                    if (adTemplate2 != null) {
                        adTemplate2.setHasInnerEcFailed(true);
                    }
                    by.runOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.f.1.2
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            f.G(c0705a);
                        }
                    });
                }
            });
        } else {
            a(context, adTemplate, c0705a, new k() { // from class: com.kwad.components.core.innerEc.f.2
                @Override // com.kwad.components.core.innerEc.a.k
                public final void k(int i, String str) {
                    AdTemplate adTemplate2 = AdTemplate.this;
                    if (adTemplate2 != null) {
                        adTemplate2.setHasInnerEcFailed(true);
                    }
                    by.runOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.f.2.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            f.G(c0705a);
                        }
                    });
                }

                @Override // com.kwad.components.core.innerEc.a.k
                public final void oG() {
                }

                @Override // com.kwad.components.core.innerEc.a.k
                public final void oH() {
                }

                @Override // com.kwad.components.core.innerEc.a.k
                public final void oI() {
                    a.C0705a c0705a2 = c0705a;
                    if (c0705a2 != null) {
                        c0705a2.aC(true);
                    }
                    by.runOnUiThread(new bi() { // from class: com.kwad.components.core.innerEc.f.2.2
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            f.G(c0705a);
                        }
                    });
                }
            });
        }
        return 1;
    }

    public static void a(final Context context, final AdTemplate adTemplate, final a.C0705a c0705a, final k kVar) {
        com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "startAuthPage call");
        final String qX = qX();
        if (!TextUtils.isEmpty(qX) && aw(context)) {
            com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "startAuthPage startLoginWithKwaiClient");
            e.qR().a(m.getActivityFromContext(context), new IAdInnerEcLoginBindListener() { // from class: com.kwad.components.core.innerEc.f.3
                @Override // com.kwad.components.offline.api.adInnerEc.login.IAdInnerEcLoginBindListener
                public final void onCancel(boolean z, int i) {
                    com.kwad.sdk.core.adlog.c.a(AdTemplate.this, "reject", "app", i);
                    com.kwad.components.core.innerEc.local.a.g(AdTemplate.this, "app");
                    kVar.oI();
                    com.kwad.components.core.innerEc.logger.a.h(AdTemplate.this, "app");
                }

                @Override // com.kwad.components.offline.api.adInnerEc.login.IAdInnerEcLoginBindListener
                public final void onFailed(int i, String str, int i2) {
                    if (i == 10002) {
                        onCancel(false, i2);
                        return;
                    }
                    com.kwad.sdk.core.adlog.c.a(AdTemplate.this, "fail", "app", i2);
                    com.kwad.components.core.innerEc.local.a.f(AdTemplate.this, "app");
                    String str2 = "errorCode=" + i + ",errorMsg=" + str;
                    kVar.k(2000, str2);
                    com.kwad.components.core.innerEc.logger.a.f(AdTemplate.this, 2000, str2);
                }

                @Override // com.kwad.components.offline.api.adInnerEc.login.IAdInnerEcLoginBindListener
                public final void onSuccess(String str, final int i) {
                    com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "startAuthPage startAuthPage onSuccess");
                    com.kwad.components.core.innerEc.logger.a.i(AdTemplate.this, "app");
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    e.qR();
                    e.b(str, new c() { // from class: com.kwad.components.core.innerEc.f.3.1
                        @Override // com.kwad.components.core.innerEc.c
                        public final void a(InnerEcUserLoginBindInfo innerEcUserLoginBindInfo) {
                            com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "startAuthPage startCodebind onSuccess");
                            com.kwad.components.core.innerEc.logger.a.j(AdTemplate.this, "app");
                            com.kwad.sdk.core.adlog.c.a(AdTemplate.this, "success", "app", i);
                            com.kwad.components.core.innerEc.local.a.aO("app");
                            e.qR().b(innerEcUserLoginBindInfo);
                            kVar.oH();
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            AdTemplate adTemplate2 = AdTemplate.this;
                            adTemplate2.isDoAuth = true;
                            com.kwad.components.core.innerEc.qcpx.b.h(context, adTemplate2);
                            if (!com.kwad.sdk.core.response.b.e.fk(AdTemplate.this)) {
                                AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                                f.g(context, AdTemplate.this);
                            } else {
                                com.kwad.components.core.innerEc.live.b.c(com.kwad.sdk.core.c.b.LQ().getApplication());
                                AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                                com.kwad.components.core.innerEc.live.b.b(context, AdTemplate.this, c0705a);
                            }
                        }

                        @Override // com.kwad.components.core.innerEc.c
                        public final void qO() {
                            com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "startAuthPage startCode bind onFail");
                            com.kwad.sdk.core.adlog.c.a(AdTemplate.this, "fail", "app", i);
                            kVar.k(2001, "fail");
                            com.kwad.components.core.innerEc.logger.a.f(AdTemplate.this, 2001, "fail");
                            com.kwad.components.core.innerEc.local.a.f(AdTemplate.this, "app");
                        }
                    }, qX);
                }
            }, qX());
        } else {
            com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "startAuthPage startLoginWithH5");
            e.qR();
            e.a(context, adTemplate, new k() { // from class: com.kwad.components.core.innerEc.f.4
                @Override // com.kwad.components.core.innerEc.a.k
                public final void k(int i, String str) {
                    k kVar2 = kVar;
                    if (kVar2 != null) {
                        kVar2.k(i, str);
                    }
                    com.kwad.components.core.innerEc.logger.a.g(AdTemplate.this, i);
                }

                @Override // com.kwad.components.core.innerEc.a.k
                public final void oG() {
                    com.kwad.components.core.innerEc.logger.a.i(AdTemplate.this, "h5");
                    k kVar2 = kVar;
                    if (kVar2 != null) {
                        kVar2.oG();
                    }
                }

                @Override // com.kwad.components.core.innerEc.a.k
                public final void oH() {
                    com.kwad.components.core.innerEc.logger.a.j(AdTemplate.this, "h5");
                    k kVar2 = kVar;
                    if (kVar2 != null) {
                        kVar2.oH();
                    }
                    com.kwad.components.core.innerEc.qcpx.b.h(context, AdTemplate.this);
                    if (com.kwad.sdk.core.response.b.e.fk(AdTemplate.this)) {
                        com.kwad.components.core.innerEc.live.b.c(com.kwad.sdk.core.c.b.LQ().getApplication());
                        com.kwad.components.core.innerEc.live.b.b(context, AdTemplate.this, c0705a);
                    }
                }

                @Override // com.kwad.components.core.innerEc.a.k
                public final void oI() {
                    k kVar2 = kVar;
                    if (kVar2 != null) {
                        kVar2.oI();
                    }
                    com.kwad.components.core.innerEc.logger.a.h(AdTemplate.this, "h5");
                }
            });
        }
    }

    public static boolean a(String str, final c cVar) {
        Uri parse;
        if (TextUtils.isEmpty(com.kwad.sdk.core.config.e.KP()) || !str.contains(com.kwad.sdk.core.config.e.KP()) || (parse = Uri.parse(str)) == null) {
            return false;
        }
        String queryParameter = parse.getQueryParameter("code");
        if (!TextUtils.isEmpty(queryParameter)) {
            e.qR();
            e.b(queryParameter, new c() { // from class: com.kwad.components.core.innerEc.f.5
                @Override // com.kwad.components.core.innerEc.c
                public final void a(InnerEcUserLoginBindInfo innerEcUserLoginBindInfo) {
                    e.qR().b(innerEcUserLoginBindInfo);
                    c cVar2 = c.this;
                    if (cVar2 != null) {
                        cVar2.a(innerEcUserLoginBindInfo);
                    }
                }

                @Override // com.kwad.components.core.innerEc.c
                public final void qO() {
                    c cVar2 = c.this;
                    if (cVar2 != null) {
                        cVar2.qO();
                    }
                }
            }, com.kwad.sdk.core.config.e.KN());
            return true;
        }
        return false;
    }

    public static void a(Activity activity, String str, String str2, ResultReceiver resultReceiver) {
        IAdInnerEcExternalModule b = b(activity.getApplication());
        if (b != null) {
            b.startPay(activity, str, str2, resultReceiver);
        }
    }

    public static CharSequence a(Application application, CharSequence charSequence, float f) {
        IAdInnerEcExternalModule b = b(application);
        com.kwad.sdk.core.d.c.d("SdkInnerECWrapper", "generateBasicEmoji module is:" + b);
        if (b != null) {
            return b.generateBasicEmoji(charSequence, f);
        }
        return null;
    }
}
