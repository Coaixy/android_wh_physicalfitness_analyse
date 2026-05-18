package com.kwad.sdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.kwad.components.core.request.h;
import com.kwad.components.core.t.t;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.library.solder.lib.i;
import com.kwad.sdk.api.KsInitCallback;
import com.kwad.sdk.api.KsLoadManager;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.loader.DynamicInstallReceiver;
import com.kwad.sdk.api.proxy.BaseProxyActivity;
import com.kwad.sdk.api.proxy.BaseProxyFragmentActivity;
import com.kwad.sdk.api.proxy.IComponentProxy;
import com.kwad.sdk.commercial.c;
import com.kwad.sdk.core.imageloader.ImageLoaderPerfUtil;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ad;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.at;
import com.kwad.sdk.utils.ba;
import com.kwad.sdk.utils.bf;
import com.kwad.sdk.utils.bj;
import com.kwad.sdk.utils.bv;
import com.kwad.sdk.utils.by;
import com.kwad.sdk.utils.q;
import java.io.File;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l {
    private volatile boolean aFD;
    private volatile boolean aFE;
    private volatile boolean aFF;
    private volatile Boolean aFG;
    private String aFH;
    private int aFI;
    private boolean aFJ;

    @Nullable
    private KsLoadManager aFK;
    private long aFL;
    private long aFM;
    private f aFN;
    private f aFO;
    private f aFP;
    private f aFQ;
    private volatile boolean aFR;
    private boolean aFS;
    private boolean aFT;
    private String aFU;
    private long alf;

    public static class a {
        private static final l aFZ = new l(0);
    }

    public /* synthetic */ l(byte b) {
        this();
    }

    private void GA() {
        try {
            com.kwad.sdk.components.d.init(getContext());
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private void GB() {
        try {
            com.kwad.components.core.offline.b.b.init(getContext());
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private void GC() {
        ai.ap(ServiceProvider.getContext(), this.aFU);
        this.aFU = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void GD() {
        try {
            Map<String, String> parseJSON2MapString = ad.parseJSON2MapString(com.kwad.sdk.core.config.c.aOV.getValue());
            for (String str : parseJSON2MapString.keySet()) {
                GlobalThreadPools.r(str, Integer.parseInt((String) requireNonNull(parseJSON2MapString.get(str))));
            }
            GlobalThreadPools.NL();
            com.kwad.sdk.core.config.c.aPP.getValue().booleanValue();
            GlobalThreadPools.NJ();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void GE() {
        GlobalThreadPools.NY().execute(new Runnable() { // from class: com.kwad.sdk.l.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    com.kwad.components.core.c.a.os().ou();
                } catch (Exception e) {
                    com.kwad.sdk.core.d.c.w("KSAdSDK", Log.getStackTraceString(e));
                }
            }
        });
    }

    private static void GF() {
        try {
            com.kwad.sdk.core.d.c.init(ServiceProvider.getSDKConfig().enableDebug);
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private static void GG() {
        try {
            com.kwad.sdk.wrapper.f.XH().init();
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private static void GH() {
        try {
            com.kwad.sdk.core.c.b.LQ().init(ServiceProvider.getContext());
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private void GI() {
        try {
            com.kwad.sdk.core.webview.b.a.Px().init(getContext());
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private void GJ() {
        try {
            com.kwad.sdk.core.network.idc.a.Mh().init(getContext());
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private static void GK() {
        try {
            com.kwad.sdk.core.download.a.bP(ServiceProvider.getContext());
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private void GL() {
        try {
            com.kwad.sdk.core.diskcache.a.bO(getContext());
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private static void GM() {
        try {
            t.wT().init();
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private static void GN() {
        com.kwad.components.core.q.b.we();
        com.kwad.components.core.q.b.f(com.kwad.sdk.core.config.e.Jv(), com.kwad.sdk.core.config.e.Jw());
    }

    private void GO() {
        try {
            bf.init(getContext());
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private static void GP() {
        try {
            com.kwad.sdk.app.b.HK().init();
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private void GQ() {
        try {
            com.kwad.library.solder.lib.i.a(new i.a() { // from class: com.kwad.sdk.l.4
                @Override // com.kwad.library.solder.lib.i.a
                public final boolean DS() {
                    return com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOb);
                }

                @Override // com.kwad.library.solder.lib.i.a
                public final void b(String str, File file) {
                    com.kwad.sdk.core.download.a.a(str, file, true);
                }

                @Override // com.kwad.library.solder.lib.i.a
                public final void f(String str, Throwable th) {
                    if (th instanceof Exception) {
                        com.kwad.sdk.core.network.idc.a.Mh().h(str, th);
                    }
                }

                @Override // com.kwad.library.solder.lib.i.a
                public final int getCorePoolSize() {
                    return com.kwad.sdk.core.config.e.Jy();
                }

                @Override // com.kwad.library.solder.lib.i.a
                public final int getMaxRetryCount() {
                    return com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOc);
                }
            });
        } catch (Throwable th) {
            n.s(th);
        }
    }

    public static l Gq() {
        return a.aFZ;
    }

    private synchronized boolean Gs() {
        return n.bj(getContext());
    }

    private void Gt() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.alf = elapsedRealtime;
        com.kwad.sdk.service.c.init();
        j.Fn();
        GF();
        GG();
        boolean Gr = Gr();
        new StringBuilder("initSDKModule enableInitStartMode: ").append(Gr);
        if (this.aFN == null) {
            this.aFN = f.ag(this.aFL);
        }
        if (!Gr) {
            this.aFN.report();
        }
        Gw();
        GJ();
        GK();
        GQ();
        GC();
        if (!Gr) {
            Gu();
            e((com.kwad.sdk.g.a) null);
        }
        Gy();
        GA();
        GB();
        GH();
        GO();
        GM();
        com.kwad.sdk.wrapper.l.Ol();
        Gx();
        com.kwad.sdk.core.h.a.Ol();
        if (!Gr) {
            com.kwad.sdk.a.a.c.Hh().Hj();
            com.kwad.components.core.p.a.vK().vL();
        }
        if (com.kwad.framework.a.a.oE.booleanValue()) {
            try {
                com.kwad.sdk.components.d.f(com.kwad.sdk.components.a.class);
            } catch (Exception unused) {
            }
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        com.kwad.sdk.core.d.c.d("KSAdSDK", "KSAdSDK init time:" + elapsedRealtime2);
        com.kwad.sdk.core.d.c.i("KSAdSDK", "SDK_VERSION_NAME: 5.1.20.1 TK_VERSION_CODE: 6.2.2 BRIDGE_VERSION: 1.3");
        if (this.aFO == null) {
            this.aFO = f.ah(elapsedRealtime2);
        }
        if (!Gr) {
            this.aFO.report();
        }
        if (Gq().aFM > 0) {
            m.ao(SystemClock.elapsedRealtime() - Gq().aFM);
        }
        a(ServiceProvider.getSDKConfig());
        this.aFD = true;
    }

    private void Gu() {
        com.kwad.sdk.mobileid.a.init(getContext());
    }

    private void Gv() {
        try {
            com.kwad.sdk.commercial.c.a(new c.a() { // from class: com.kwad.sdk.l.6
                @Override // com.kwad.sdk.commercial.c.a
                public final boolean GT() {
                    return com.kwad.sdk.core.config.e.b(com.kwad.sdk.core.config.c.aMQ);
                }

                @Override // com.kwad.sdk.commercial.c.a
                public final boolean GU() {
                    return com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aMP);
                }

                @Override // com.kwad.sdk.commercial.c.a
                public final JSONObject GV() {
                    return com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aNb);
                }

                @Override // com.kwad.sdk.commercial.c.a
                public final JSONObject GW() {
                    return com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aNc);
                }

                @Override // com.kwad.sdk.commercial.c.a
                public final String GX() {
                    return com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aPs);
                }

                @Override // com.kwad.sdk.commercial.c.a
                public final void j(String str, String str2, boolean z) {
                    com.kwad.components.core.p.a.vK().e(str, str2, false);
                }
            }, this.aFJ);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static void Gw() {
        try {
            com.kwad.sdk.components.c.init(ServiceProvider.getContext());
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private static void Gx() {
        try {
            com.kwad.components.core.proxy.launchdialog.e.vI().init(ServiceProvider.getContext());
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private static void Gy() {
        try {
            com.kwad.components.core.d.a.initAsync(ServiceProvider.getContext());
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private static void Gz() {
        try {
            com.kwad.components.core.d.a.am(ServiceProvider.getContext());
        } catch (Throwable th) {
            n.s(th);
        }
    }

    private static boolean bf(Context context) {
        String processName = ba.getProcessName(context);
        return !TextUtils.isEmpty(processName) && processName.endsWith("kssdk_remote");
    }

    public static String cR(String str) {
        return com.kwad.sdk.core.a.d.av(str);
    }

    public static String cS(String str) {
        return com.kwad.sdk.core.a.d.getResponseData(str);
    }

    public static void deleteCache() {
        com.kwad.sdk.core.diskcache.b.a.Lr().delete();
    }

    private void e(final com.kwad.sdk.g.a aVar) {
        try {
            com.kwad.components.core.request.h.a(new h.b() { // from class: com.kwad.sdk.l.11
                @Override // com.kwad.components.core.request.h.a
                public final void d(@NonNull SdkConfigData sdkConfigData) {
                    com.kwad.sdk.core.d.c.i("KSAdSDK", "onConfigRefresh()");
                    try {
                        l.this.e(sdkConfigData);
                        com.kwad.sdk.g.a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.accept(null);
                        }
                    } catch (Throwable th) {
                        com.kwad.components.core.d.a.reportSdkCaughtException(th);
                    }
                }

                @Override // com.kwad.components.core.request.h.a
                public final void vY() {
                    com.kwad.sdk.core.d.c.i("KSAdSDK", "onCacheLoaded()");
                    l.this.GD();
                }

                @Override // com.kwad.components.core.request.h.b
                public final void vZ() {
                    try {
                        com.kwad.sdk.g.a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.accept(null);
                        }
                    } catch (Throwable th) {
                        com.kwad.components.core.d.a.reportSdkCaughtException(th);
                    }
                }
            });
        } catch (Throwable th) {
            n.s(th);
        }
    }

    public static void f(@NonNull Map<String, String> map) {
        com.kwad.sdk.core.a.d.h(map);
    }

    public static String getAppId() {
        return ServiceProvider.getSDKConfig().appId;
    }

    public static JSONObject getAppInfo() {
        return com.kwad.sdk.core.request.model.a.Ni();
    }

    public static String getAppName() {
        return ServiceProvider.getSDKConfig().appName;
    }

    public static Context getContext() {
        return ServiceProvider.getContext();
    }

    public static JSONObject getDeviceInfo() {
        return com.kwad.sdk.core.request.model.b.Nk().toJson();
    }

    public static String getDid() {
        return bf.getDeviceId();
    }

    public static JSONObject getNetworkInfo() {
        return com.kwad.sdk.core.request.model.d.Nn().toJson();
    }

    public static String getSDKVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public static SdkConfig getSdkConfig() {
        return ServiceProvider.getSDKConfig();
    }

    public static boolean isDebugLogEnable() {
        return ServiceProvider.getSDKConfig().enableDebug;
    }

    public static <T> T newInstance(Class<T> cls) {
        try {
            return (T) com.kwad.sdk.service.c.h(cls).newInstance();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void pauseCurrentPlayer() {
        com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
    }

    public static void r(Throwable th) {
        ServiceProvider.reportSdkCaughtException(th);
    }

    private static <T> T requireNonNull(T t) {
        t.getClass();
        return t;
    }

    public static void resumeCurrentPlayer() {
        com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
    }

    public static void setLoadingLottieAnimation(boolean z, @RawRes int i) {
        com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
    }

    public static void setLoadingLottieAnimationColor(boolean z, @ColorInt int i) {
        com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
    }

    public static void setThemeMode(int i) {
        com.kwad.sdk.components.d.f(com.kwad.components.a.a.a.class);
    }

    public final boolean Ft() {
        return this.aFJ;
    }

    public final boolean Fu() {
        return this.aFR;
    }

    public final boolean Fv() {
        return this.aFS;
    }

    public final boolean Fw() {
        return this.aFD;
    }

    public final boolean GR() {
        return !Gr() ? this.aFD : this.aFD && this.aFE;
    }

    public final long GS() {
        return this.alf;
    }

    public final synchronized boolean Gr() {
        try {
        } catch (Throwable th) {
            Log.e("KSAdSDK", th.getMessage());
            th.printStackTrace();
        }
        if (Gs()) {
            return false;
        }
        if (this.aFG == null) {
            this.aFG = Boolean.valueOf(com.kwad.sdk.core.config.e.Gr());
        }
        if (!this.aFG.booleanValue()) {
            return false;
        }
        if (this.aFF) {
            return true;
        }
        this.aFF = IKsAdSDK.class.getDeclaredMethod("start", null) != null;
        new StringBuilder("enableInitStartMode return mApiHadStartMethod: ").append(this.aFF);
        return this.aFF;
    }

    @NonNull
    public final KsLoadManager getAdManager() {
        if (this.aFK == null) {
            this.aFK = new com.kwad.components.core.b();
        }
        return this.aFK;
    }

    public final String getApiVersion() {
        return this.aFH;
    }

    public final int getApiVersionCode() {
        return this.aFI;
    }

    public final synchronized void init(Context context, SdkConfig sdkConfig) {
        if (context != null && sdkConfig != null) {
            try {
            } finally {
            }
            if (!TextUtils.isEmpty(sdkConfig.appId)) {
                StringBuilder sb = new StringBuilder("init appId:");
                sb.append(sdkConfig.appId);
                sb.append("--mIsSdkInit:");
                sb.append(this.aFD);
                if (this.aFD) {
                    com.kwad.sdk.service.b.holderSdkConfig(sdkConfig);
                    return;
                }
                com.kwad.sdk.service.b.holderSdkConfig(sdkConfig);
                ServiceProvider.cI(context);
                if (bf(context)) {
                    new StringBuilder("intKSRemoteProcess appId=").append(sdkConfig.appId);
                    ServiceProvider.TT();
                    j.Fn();
                    GF();
                    this.aFD = true;
                } else {
                    try {
                        n.Ha();
                        Gt();
                        n.bi(context);
                    } catch (Throwable th) {
                        Log.e("KSAdSDK", "initSDKModule error", th);
                        String stackTraceString = Log.getStackTraceString(th);
                        n.a(th, stackTraceString);
                        a(sdkConfig, new e(10002, stackTraceString));
                        return;
                    }
                }
                return;
            }
        }
        Log.e("KSAdSDK", "KSAdSDK SDKInit:init error,please check appID and config item");
        a(sdkConfig, e.aFj);
    }

    public final <T extends IComponentProxy> T newComponentProxy(Class<?> cls, Object obj) {
        try {
            Class g = com.kwad.sdk.service.c.g(cls);
            if (g == null) {
                if (obj instanceof BaseProxyActivity) {
                    g = com.kwad.components.core.proxy.d.class;
                } else if (obj instanceof BaseProxyFragmentActivity) {
                    g = com.kwad.components.core.proxy.e.class;
                }
                com.kwad.components.core.d.a.reportSdkCaughtException(new RuntimeException("--getIsExternal:" + Ft() + "--mIsSdkInit:" + Fw() + "--componentClass" + cls));
            }
            return (T) g.newInstance();
        } catch (Exception e) {
            com.kwad.components.core.d.a.reportSdkCaughtException(e);
            com.kwad.sdk.core.d.c.printStackTrace(e);
            return null;
        }
    }

    public final void setAdxEnable(boolean z) {
        this.aFT = z;
    }

    public final void setApiVersion(String str) {
        this.aFH = str;
    }

    public final void setApiVersionCode(int i) {
        this.aFI = i;
    }

    public final void setAppTag(String str) {
        if (this.aFD) {
            ai.ap(ServiceProvider.getContext(), this.aFU);
        } else {
            this.aFU = str;
        }
    }

    public final void setInitStartTime(long j) {
        this.aFM = j;
        q.setInitStartTime(System.currentTimeMillis());
    }

    public final void setIsExternal(boolean z) {
        this.aFJ = z;
    }

    public final void setLaunchTime(long j) {
        this.aFL = j;
        q.setLaunchTime(j);
    }

    public final void setPersonalRecommend(boolean z) {
        this.aFR = z;
    }

    public final void setProgrammaticRecommend(boolean z) {
        this.aFS = z;
    }

    public final synchronized void start() {
        boolean z;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (this.aFP == null) {
                this.aFP = f.ai(this.aFL);
            }
            this.aFP.report();
            SdkConfig sDKConfig = ServiceProvider.getSDKConfig();
            if (Gr()) {
                z = false;
            } else {
                b(sDKConfig);
                z = true;
            }
            if (!this.aFD) {
                b(sDKConfig, e.aFk);
                z = true;
            }
            if (this.aFE) {
                b(sDKConfig);
                z = true;
            }
            if (!z) {
                Gu();
                e(new com.kwad.sdk.g.a() { // from class: com.kwad.sdk.l.1
                    @Override // com.kwad.sdk.g.a
                    public final void accept(Object obj) {
                    }
                });
                com.kwad.sdk.a.a.c.Hh().Hj();
                com.kwad.components.core.p.a.vK().vL();
                f fVar = this.aFN;
                if (fVar != null) {
                    fVar.report();
                }
                f fVar2 = this.aFO;
                if (fVar2 != null) {
                    fVar2.report();
                }
                this.aFE = true;
                b(sDKConfig);
            }
            com.kwad.sdk.utils.i.schedule(new Runnable() { // from class: com.kwad.sdk.l.5
                @Override // java.lang.Runnable
                public final void run() {
                    if (com.kwad.sdk.core.config.e.Kr()) {
                        com.kwad.sdk.resourceCache.b.cH(l.getContext());
                    }
                }
            }, com.kwad.sdk.core.config.e.Ks(), TimeUnit.SECONDS);
            if (this.aFQ == null) {
                this.aFQ = f.aj(SystemClock.elapsedRealtime() - elapsedRealtime);
            }
            this.aFP.report();
        } catch (Throwable th) {
            n.s(th);
        }
    }

    public final void unInit() {
        com.kwad.sdk.core.download.b.Lt().bR(getContext());
    }

    private l() {
        this.aFD = false;
        this.aFE = false;
        this.aFF = false;
        this.aFG = null;
        this.aFH = "";
        this.aFR = true;
        this.aFS = true;
        this.aFT = false;
    }

    private static void b(SdkConfig sdkConfig, final e eVar) {
        final KsInitCallback ksInitCallback;
        try {
            new StringBuilder("KSAdSDK notifyStartFail error: ").append(eVar.msg);
            if (sdkConfig == null || (ksInitCallback = sdkConfig.ksStartCallback) == null) {
                return;
            }
            by.postOnUiThread(new Runnable() { // from class: com.kwad.sdk.l.9
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        KsInitCallback ksInitCallback2 = KsInitCallback.this;
                        e eVar2 = eVar;
                        ksInitCallback2.onFail(eVar2.code, eVar2.msg);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static Object f(String str, Object... objArr) {
        try {
            if ("autoRT".equals(str)) {
                return -1;
            }
            if ("getAutoRevertTime".equals(str)) {
                return 10000;
            }
            boolean z = false;
            if ("TRANSFORM_API_HOST".equals(str)) {
                return com.kwad.sdk.core.network.idc.a.Mh().aa(objArr[0].toString(), "api");
            }
            if ("reportDynamicUpdate".equals(str)) {
                com.kwad.sdk.commercial.c.h((JSONObject) objArr[0]);
                return Boolean.TRUE;
            }
            if (!"enableDynamic".equals(str) || ServiceProvider.TU() == null) {
                if ("getThrowClassNotFoundSet".equals(str) && com.kwad.sdk.core.config.e.enableInflaterOptimize()) {
                    return com.kwad.sdk.core.config.e.KV();
                }
                return null;
            }
            if (ba.isInMainProcess(ServiceProvider.TU()) && com.kwad.framework.a.a.ayh.booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        } catch (Throwable th) {
            try {
                ServiceProvider.reportSdkCaughtException(th);
            } catch (Throwable unused) {
            }
            return null;
        }
    }

    private static void a(SdkConfig sdkConfig, final e eVar) {
        if (sdkConfig != null) {
            try {
                final KsInitCallback ksInitCallback = sdkConfig.ksInitCallback;
                if (ksInitCallback != null) {
                    by.postOnUiThread(new Runnable() { // from class: com.kwad.sdk.l.7
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                KsInitCallback ksInitCallback2 = KsInitCallback.this;
                                e eVar2 = eVar;
                                ksInitCallback2.onFail(eVar2.code, eVar2.msg);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(SdkConfigData sdkConfigData) {
        try {
            Gz();
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.e("KSAdSDK", Log.getStackTraceString(th));
        }
        Gv();
        GI();
        com.kwad.sdk.core.config.e.Fr();
        if ((com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aMO) && ba.isInMainProcess(ServiceProvider.TU())) || com.kwad.framework.a.a.oF.booleanValue()) {
            DynamicInstallReceiver.registerToApp(ServiceProvider.TU());
        }
        if (com.kwad.sdk.core.config.e.Kg()) {
            com.kwad.sdk.b.a.init(com.kwad.sdk.wrapper.m.XP());
        }
        GN();
        bj.init(getContext());
        com.kwad.components.core.a.a.oo().au();
        com.kwad.sdk.utils.h.a(getContext(), 30000L, new com.kwad.sdk.collector.h() { // from class: com.kwad.sdk.l.12
            @Override // com.kwad.sdk.collector.h
            public final void c(@NonNull JSONArray jSONArray) {
                com.kwad.components.core.p.a.vK().c(jSONArray);
            }
        });
        com.kwad.sdk.core.network.idc.a.Mh().a(com.kwad.sdk.core.config.e.Kh(), com.kwad.sdk.core.config.e.Ki());
        com.kwad.sdk.ip.direct.a.a(sdkConfigData.httpDnsInfo);
        bv.a(com.kwad.sdk.core.config.e.Kj(), com.kwad.sdk.core.config.e.Kk(), ServiceProvider.getContext());
        GP();
        GL();
        com.kwad.components.core.i.a.qM().at(getContext());
        com.kwad.sdk.crash.online.monitor.a.dA(com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOH));
        ImageLoaderPerfUtil.report();
        com.kwad.sdk.m.f.dA(com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOQ));
        at.VE().dA(com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOS));
        com.kwad.sdk.core.threads.c.dA(com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOU));
        com.kwad.sdk.monitor.b.Sn();
        com.kwad.sdk.wrapper.m.E(getContext(), ((Boolean) sdkConfigData.getAppConfigData(Boolean.FALSE, new com.kwad.sdk.g.b<JSONObject, Boolean>() { // from class: com.kwad.sdk.l.2
            private static Boolean g(JSONObject jSONObject) {
                return Boolean.valueOf(jSONObject.optBoolean("useContextClassLoader"));
            }

            @Override // com.kwad.sdk.g.b
            public final /* synthetic */ Boolean apply(JSONObject jSONObject) {
                return g(jSONObject);
            }
        })).booleanValue());
        com.kwad.sdk.kgeo.a.eS(com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aPm));
        try {
            com.kwad.components.core.webview.tachikoma.g.yG().init();
        } catch (Throwable th2) {
            com.kwad.components.core.d.a.reportSdkCaughtException(th2);
        }
        GE();
        try {
            com.kwad.sdk.f.a.a.QQ().init(com.kwad.sdk.core.config.e.a(com.kwad.sdk.core.config.c.aOR));
        } catch (Throwable th3) {
            com.kwad.components.core.d.a.reportSdkCaughtException(th3);
        }
        com.kwad.components.core.pfmonitor.d.aE(getContext());
    }

    private static void a(SdkConfig sdkConfig) {
        if (sdkConfig != null) {
            try {
                final KsInitCallback ksInitCallback = sdkConfig.ksInitCallback;
                if (ksInitCallback != null) {
                    by.b(new Runnable() { // from class: com.kwad.sdk.l.8
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (l.Gq().aFM > 0) {
                                    m.ap(SystemClock.elapsedRealtime() - l.Gq().aFM);
                                }
                                KsInitCallback.this.onSuccess();
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    try {
                        com.kwad.sdk.monitor.a.c(sdkConfig);
                    } catch (Throwable th) {
                        com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static void b(SdkConfig sdkConfig) {
        if (sdkConfig != null) {
            try {
                final KsInitCallback ksInitCallback = sdkConfig.ksStartCallback;
                if (ksInitCallback != null) {
                    by.b(new Runnable() { // from class: com.kwad.sdk.l.10
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                KsInitCallback.this.onSuccess();
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(String str, Map<String, String> map, String str2) {
        com.kwad.sdk.core.a.d.a(str, map, str2);
    }
}
