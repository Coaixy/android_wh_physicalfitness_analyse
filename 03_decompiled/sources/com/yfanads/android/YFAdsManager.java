package com.yfanads.android;

import android.app.Application;
import android.content.Context;
import com.yfanads.android.YFAdsManager;
import com.yfanads.android.b;
import com.yfanads.android.callback.BaseEnsureListener;
import com.yfanads.android.libs.net.UrlConst;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.lifecycle.DialogManager;
import com.yfanads.android.lifecycle.LifecycleObserver;
import com.yfanads.android.upload.b;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.ReflectionUtils;
import com.yfanads.android.utils.ViewUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;
import com.yfanads.android.utils.YFUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class YFAdsManager {
    private Application application;
    private YFAdsConfig fcAdsConfig;
    boolean isInit;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public static final YFAdsManager f12446a = new YFAdsManager();
    }

    public static YFAdsManager getInstance() {
        return b.f12446a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$init$0(Application application, YFAdsConfig yFAdsConfig) {
        setParams(application, yFAdsConfig);
        com.yfanads.android.b bVar = b.a.f12520a;
        bVar.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        bVar.c = Util.getRandomUuid();
        synchronized (bVar) {
            bVar.b = 2;
        }
        InitUtils.initCache();
        YFLog.traceDebug("sdk start " + bVar.c);
        LifecycleObserver.getInstance().init(application);
        DialogManager.init(application);
        UrlConst.init(getInstance().getContext().getSharedPreferences("adsConfig", 0).getString("api", ""), getInstance().getContext().getSharedPreferences("adsConfig", 0).getString(UrlConst.TRACKER, ""));
        boolean z = com.yfanads.android.upload.b.e;
        com.yfanads.android.upload.b bVar2 = b.a.f12572a;
        String str = bVar.c;
        bVar2.getClass();
        try {
            bVar2.b = InitUtils.getElun();
            com.yfanads.android.upload.b.e = InitUtils.isEventOpen();
            YFLog.traceDebug("init report " + bVar2.b + " start req:" + str);
            bVar2.b();
            StringBuilder sb = new StringBuilder("init report success req:");
            sb.append(str);
            YFLog.traceDebug(sb.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        ViewUtils.init(application);
        getInstance().isInit = true;
        bVar.b(application, bVar.c, yFAdsConfig.getDevOaid(), currentTimeMillis);
    }

    private void setParams(Application application, YFAdsConfig yFAdsConfig) {
        this.application = application;
        this.fcAdsConfig = yFAdsConfig;
    }

    public boolean clearCache() {
        if (!isInitSuc()) {
            YFLog.error("sdk has not init, return false");
            return false;
        }
        YFAdsConst.AdSource adSource = YFAdsConst.AdSource.KS;
        if (!InitUtils.hasImpSDK(adSource.channel)) {
            return false;
        }
        YFLog.high("has sdk. start clear");
        return ReflectionUtils.clearCache(adSource.className, "deleteCache");
    }

    public Application getApplication() {
        return this.application;
    }

    public Context getContext() {
        Application application = this.application;
        if (application != null) {
            return application.getApplicationContext();
        }
        YFLog.info("[init] Application is null, attempting to recover context");
        Application recoverApplication = YFUtil.recoverApplication();
        if (recoverApplication != null) {
            this.application = recoverApplication;
            return recoverApplication.getApplicationContext();
        }
        YFLog.info("[init] All context recovery attempts failed. SDK must be properly initialized.");
        return null;
    }

    public YFAdsConfig getYFAdsConfig() {
        return this.fcAdsConfig;
    }

    public void init(final Application application, final YFAdsConfig yFAdsConfig) {
        YFLog.info("init start ");
        if (application == null || yFAdsConfig == null) {
            YFLog.error("init start application == null || fcAdsConfig == null");
            throw new RuntimeException("this FCAdsConfig class is not null");
        }
        YFLog.info("init start appId:" + yFAdsConfig.getAppId());
        if (!isInitSuc()) {
            YFUtil.switchMainThread("initSdk", new BaseEnsureListener() { // from class: k91
                @Override // com.yfanads.android.callback.BaseEnsureListener
                public final void ensure() {
                    YFAdsManager.this.lambda$init$0(application, yFAdsConfig);
                }
            });
            return;
        }
        if (getYFAdsConfig() != null) {
            getYFAdsConfig().setAppId(yFAdsConfig.getAppId());
        } else {
            setParams(application, yFAdsConfig);
        }
        YFLog.info("it's init success, return.");
    }

    public boolean isInitSuc() {
        return this.isInit;
    }

    private YFAdsManager() {
        this.isInit = false;
    }
}
