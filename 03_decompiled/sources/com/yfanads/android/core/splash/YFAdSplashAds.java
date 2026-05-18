package com.yfanads.android.core.splash;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yfanads.android.callback.AdsSpotCallback;
import com.yfanads.android.callback.BaseEnsureListener;
import com.yfanads.android.core.i;
import com.yfanads.android.core.shop.YFAdShopMallAds;
import com.yfanads.android.core.shop.YFShopMallListener;
import com.yfanads.android.core.splash.YFAdSplashAds;
import com.yfanads.android.libs.AbsCallback;
import com.yfanads.android.lifecycle.LifecycleListener;
import com.yfanads.android.lifecycle.LifecycleObserver;
import com.yfanads.android.model.BindInfo;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.model.YFAdType;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.ScreenUtil;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;
import com.yfanads.android.utils.YFUtil;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class YFAdSplashAds extends i implements YFSplashSetting {
    private static final String shopMallTag = "YFAdShopMallAds";
    private static final String tag = "YFAdInterstitialAds";
    private View bottomView;
    private final Context context;
    private boolean isCustom;
    private boolean isShopMallLoadFail;
    private YFAdShopMallAdsLifecycleListener lifecycleListener;
    private YFSplashListener listener;
    private YFAdShopMallAds shopMallAds;
    private String showActivityName;
    private String showShopMallActivityName;
    private int[] wSize;

    public static class YFAdShopMallAdsLifecycleListener extends AbsCallback<YFAdSplashAds> implements LifecycleListener {
        private final String showActivityName;

        public YFAdShopMallAdsLifecycleListener(YFAdSplashAds yFAdSplashAds, String str) {
            super(yFAdSplashAds);
            this.showActivityName = str;
        }

        @Override // com.yfanads.android.lifecycle.LifecycleListener
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // com.yfanads.android.lifecycle.LifecycleListener
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // com.yfanads.android.lifecycle.LifecycleListener
        public void onActivityPaused(Activity activity) {
        }

        @Override // com.yfanads.android.lifecycle.LifecycleListener
        public void onActivityResumed(Activity activity) {
            StringBuilder sb = new StringBuilder("YFAdShopMallAds onActivityResumed ");
            sb.append(activity != null ? activity.getLocalClassName() : "");
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            sb.append(this.showActivityName);
            YFLog.high(sb.toString());
            if (get() != null) {
                get().showShopMallAds(activity);
            }
        }

        @Override // com.yfanads.android.lifecycle.AbsLifecycleListener
        public void onBackToBackground() {
        }

        @Override // com.yfanads.android.lifecycle.AbsLifecycleListener
        public void onBackToForeground() {
        }
    }

    public static class YFAdShopMallListener extends AbsCallback<YFAdSplashAds> implements YFShopMallListener {
        public YFAdShopMallListener(YFAdSplashAds yFAdSplashAds) {
            super(yFAdSplashAds);
        }

        @Override // com.yfanads.android.callback.BaseAdListener
        public void onAdClicked() {
            YFLog.high("YFAdShopMallAds onAdClicked ");
        }

        @Override // com.yfanads.android.callback.BaseAdListener
        public void onAdClosed() {
            YFLog.high("YFAdShopMallAds onAdClosed ");
            if (get() != null) {
                get().onShopMallClosed();
            }
        }

        @Override // com.yfanads.android.callback.BaseAdListener
        public void onAdExposure() {
            YFLog.high("YFAdShopMallAds onAdExposure ");
            if (get() != null) {
                get().unRegisterLifecycleListener();
            }
        }

        @Override // com.yfanads.android.callback.BaseAdListener
        public void onAdFailed(YFAdError yFAdError) {
            YFLog.high("YFAdShopMallAds yfAdError " + yFAdError);
            if (get() != null) {
                get().onShopMallFailed();
            }
        }

        @Override // com.yfanads.android.callback.BaseAdListener
        public void onAdRenderFailed() {
            YFLog.high("YFAdShopMallAds onAdRenderFailed ");
            if (get() != null) {
                get().unRegisterLifecycleListener();
            }
        }

        @Override // com.yfanads.android.callback.BaseAdListener
        public void onAdSuccess() {
            Activity currentActivity = LifecycleObserver.getInstance().getCurrentActivity();
            YFLog.high("YFAdShopMallAds onAdSuccess " + (currentActivity != null ? currentActivity.getLocalClassName() : ""));
            if (get() != null) {
                get().showShopMallAds(currentActivity);
            }
        }
    }

    public YFAdSplashAds(Context context, YFSplashListener yFSplashListener) {
        super(context, yFSplashListener);
        this.wSize = new int[]{0, 0};
        this.isShopMallLoadFail = false;
        this.listener = yFSplashListener;
        this.context = context.getApplicationContext();
        try {
            setAdType(YFAdType.SPLASH);
            this.wSize = ScreenUtil.getScreenSize(context, true);
        } catch (Throwable th) {
            YFLog.error("YFAdSplashAds init error " + th.getMessage());
        }
    }

    private void handleShopMallAds(String str) {
        YFLog.high("YFAdShopMallAds adId:" + str + " aType:" + getAType());
        if (getAType() != YFAdType.SPLASH.getValue()) {
            return;
        }
        Map<String, Object> ads = InitUtils.getAds();
        if (ads == null || !ads.containsKey(str)) {
            YFLog.high("YFAdShopMallAds tpId is null");
            return;
        }
        final String str2 = (String) ads.get(str);
        YFUtil.switchMainThread(tag, new BaseEnsureListener() { // from class: i91
            @Override // com.yfanads.android.callback.BaseEnsureListener
            public final void ensure() {
                YFAdSplashAds.this.lambda$handleShopMallAds$2(str2);
            }
        });
        YFLog.high("YFAdShopMallAds tpId is " + str2);
    }

    private boolean isShowShopMallAds(String str) {
        return !TextUtils.isEmpty(this.showShopMallActivityName) ? str.endsWith(this.showShopMallActivityName) : (TextUtils.isEmpty(this.showActivityName) || this.showActivityName.equals(str) || YFAdsConst.isInWhiteList(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAds$1(Activity activity, ViewGroup viewGroup) {
        super.showAds(activity, viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startLoad$0(String str, BindInfo bindInfo) {
        YFLog.debug("loadResult adId:" + str);
        handleShopMallAds(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onShopMallClosed() {
        YFAdShopMallAds yFAdShopMallAds = this.shopMallAds;
        if (yFAdShopMallAds != null) {
            yFAdShopMallAds.destroy();
        }
        unRegisterLifecycleListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onShopMallFailed() {
        this.isShopMallLoadFail = true;
        unRegisterLifecycleListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showShopMallAds(Activity activity) {
        if (activity == null) {
            YFLog.error("YFAdShopMallAds showShopMallAds activity is null");
            return;
        }
        if (!isShowShopMallAds(activity.getLocalClassName())) {
            YFLog.debug("YFAdShopMallAds showShopMallAds activity is not show");
            return;
        }
        if (isSupportShopMall() && this.shopMallAds.isReady()) {
            YFLog.debug("YFAdShopMallAds showShopMallAds is " + activity.getLocalClassName());
            this.shopMallAds.showAds(activity);
            unRegisterLifecycleListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: startShopMallAds, reason: merged with bridge method [inline-methods] */
    public void lambda$handleShopMallAds$2(String str) {
        YFAdShopMallAds yFAdShopMallAds = this.shopMallAds;
        if (yFAdShopMallAds != null) {
            yFAdShopMallAds.destroy();
        }
        YFAdShopMallAds yFAdShopMallAds2 = new YFAdShopMallAds(this.context, new YFAdShopMallListener(this));
        this.shopMallAds = yFAdShopMallAds2;
        yFAdShopMallAds2.loadOnly(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unRegisterLifecycleListener() {
        if (this.lifecycleListener != null) {
            LifecycleObserver.getInstance().unRegisterLifecycleListener(this.lifecycleListener);
        }
    }

    private void waitForShopMall(Activity activity) {
        String localClassName = activity != null ? activity.getLocalClassName() : "";
        this.showActivityName = localClassName;
        this.lifecycleListener = new YFAdShopMallAdsLifecycleListener(this, localClassName);
        LifecycleObserver.getInstance().registerLifecycleListener(this.lifecycleListener);
    }

    @Override // com.yfanads.android.core.i, com.yfanads.android.callback.AdCoreAction
    public void destroy() {
        super.destroy();
        if (this.listener != null) {
            this.listener = null;
        }
    }

    @Override // com.yfanads.android.core.i
    public int getAType() {
        return 1;
    }

    @Override // com.yfanads.android.core.splash.YFSplashSetting
    public View getBottomView() {
        return this.bottomView;
    }

    @Override // com.yfanads.android.core.splash.YFSplashSetting
    public int[] getSize() {
        return this.wSize;
    }

    @Override // com.yfanads.android.core.splash.YFSplashSetting
    public boolean isCustom() {
        return this.isCustom;
    }

    @Override // com.yfanads.android.core.i
    public boolean isSupportShopMall() {
        return (this.shopMallAds == null || this.isShopMallLoadFail) ? false : true;
    }

    @Override // com.yfanads.android.core.i
    public void onAdFailed(YFAdError yFAdError) {
        YFSplashListener yFSplashListener = this.listener;
        if (yFSplashListener != null) {
            yFSplashListener.onAdFailed(yFAdError);
        }
    }

    public void setBottomView(View view) {
        this.bottomView = view;
    }

    public void setHeight(int i) {
        if (i == 0) {
            YFLog.debug("YFAdSplashAds set 0, auto");
            return;
        }
        this.isCustom = true;
        double d = i;
        int i2 = this.wSize[1];
        if (d < i2 * 0.75d) {
            YFLog.debug("YFAdSplashAds setHeight is low 75%, fix it");
            i = (int) (this.wSize[1] * 0.75d);
        } else if (i > i2) {
            YFLog.debug("YFAdSplashAds setHeight is high, fix it");
            i = this.wSize[1];
        }
        this.wSize[1] = i;
        YFLog.debug("YFAdSplashAds setHeight -- " + i);
    }

    public void setShopMallActivityName(String str) {
        this.showShopMallActivityName = str;
        YFLog.high("YFAdInterstitialAds setShopMallActivityName is " + str);
    }

    public void setWidth(int i) {
        if (i == 0) {
            YFLog.high("set 0, auto");
            return;
        }
        this.isCustom = true;
        double d = i;
        int i2 = this.wSize[0];
        if (d < i2 * 0.75d) {
            YFLog.debug("YFAdSplashAds setWidth is low 75%, fix it");
            i = (int) (this.wSize[0] * 0.75d);
        } else if (i > i2) {
            YFLog.debug("YFAdSplashAds setWidth is high, fix it");
            i = this.wSize[0];
        }
        this.wSize[0] = i;
        YFLog.debug("YFAdSplashAds setWidth -- " + i);
    }

    @Override // com.yfanads.android.core.i
    public void showAds(final Activity activity, final ViewGroup viewGroup) {
        try {
            YFLog.high("YFAdInterstitialAds showAds ");
            viewGroup.post(new Runnable() { // from class: h91
                @Override // java.lang.Runnable
                public final void run() {
                    YFAdSplashAds.this.lambda$showAds$1(activity, viewGroup);
                }
            });
            if (isSupportShopMall()) {
                waitForShopMall(activity);
            }
        } catch (Exception e) {
            YFLog.high("YFAdSplashAds showAds error " + e.getMessage());
        }
    }

    @Override // com.yfanads.android.core.i
    /* renamed from: startLoad */
    public void lambda$loadOnly$4(final String str) {
        setAdsSpotCallback(new AdsSpotCallback() { // from class: j91
            @Override // com.yfanads.android.callback.AdsSpotCallback
            public final void loadResult(BindInfo bindInfo) {
                YFAdSplashAds.this.lambda$startLoad$0(str, bindInfo);
            }
        });
        super.lambda$loadOnly$4(str);
    }
}
