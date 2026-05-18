package com.yfanads.android.core;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.alibaba.idst.nui.FileUtil;
import com.huawei.hms.framework.common.BundleUtil;
import com.yfanads.android.YFAdsManager;
import com.yfanads.android.b;
import com.yfanads.android.callback.AdCoreAction;
import com.yfanads.android.callback.AdsControlCallback;
import com.yfanads.android.callback.AdsSpotCallback;
import com.yfanads.android.callback.BaseAdListener;
import com.yfanads.android.callback.BaseAdapterEvent;
import com.yfanads.android.callback.BaseExpAdListener;
import com.yfanads.android.callback.OnResultListener;
import com.yfanads.android.core.c;
import com.yfanads.android.core.i;
import com.yfanads.android.db.d;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.model.DataStatue;
import com.yfanads.android.model.EventData;
import com.yfanads.android.model.ExpView;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.model.StrategyModel;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.model.YFAdType;
import com.yfanads.android.upload.b;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFListUtils;
import com.yfanads.android.utils.YFLog;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class i implements AdCoreAction, BaseAdapterEvent {
    private c adsControl;
    private AdsSpotCallback adsSpotCallback;
    private String requestId;
    private final String tag;

    public class a implements OnResultListener<StrategyModel> {
        public a() {
        }

        @Override // com.yfanads.android.callback.OnResultListener
        public final void onFailed(int i, String str) {
            YFLog.traceDebug("toGetData onFailed " + i + " req:" + i.this.requestId);
            i.this.onAdFailed(YFAdError.parseErr(YFAdError.ERROR_NET_ERROR, str));
        }

        @Override // com.yfanads.android.callback.OnResultListener
        public final void onSuccess(StrategyModel strategyModel) {
            YFLog.traceDebug("toGetData onSuccess req:" + i.this.requestId);
            i.this.startAds(strategyModel);
        }
    }

    public i(Context context, BaseAdListener baseAdListener) {
        String str = "[" + getClass().getSimpleName() + "] ";
        this.tag = str;
        try {
            com.yfanads.android.strategy.d dVar = new com.yfanads.android.strategy.d(context, str, baseAdListener);
            this.adsControl = dVar;
            this.requestId = dVar.g();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.tag);
            sb.append(" FCAdsBaseSpot ");
            f.a(e, sb);
        }
    }

    private boolean isInterstitialAd() {
        return getAType() == YFAdType.INTR.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAds$0(DataStatue dataStatue) {
        onAdFailed(YFAdError.parseErr(dataStatue.getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAds$1(StrategyModel strategyModel, AdsSpotCallback adsSpotCallback) {
        adsSpotCallback.loadResult(strategyModel.getBindInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ BaseAdapterEvent lambda$startAds$2() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void lambda$startAds$3(final com.yfanads.android.model.StrategyModel r4) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.core.i.lambda$startAds$3(com.yfanads.android.model.StrategyModel):void");
    }

    private void report(String str, String str2) {
        EventData eventData = new EventData();
        eventData.eId = Util.getRandomUuid();
        eventData.rId = str;
        eventData.eType = YFAdsConst.ReportETypeValue.FLOW_FAIL.getValue();
        eventData.aType = getAType();
        eventData.t = Util.getCurrentTime();
        eventData.cd = str2;
        boolean z = com.yfanads.android.upload.b.e;
        b.a.f12572a.a(eventData);
    }

    private void reportStartLoadEvent(String str) {
        boolean z = com.yfanads.android.upload.b.e;
        com.yfanads.android.upload.b bVar = b.a.f12572a;
        YFAdsConst.ReportETypeValue reportETypeValue = YFAdsConst.ReportETypeValue.ADS_LOAD_START;
        int value = reportETypeValue.getValue();
        bVar.getClass();
        if (com.yfanads.android.upload.b.a(value)) {
            return;
        }
        YFLog.debug(this.tag + " reportStartLoadEvent req:" + this.requestId + ",eventId:" + reportETypeValue.getValue());
        EventData eventData = new EventData();
        eventData.eId = Util.getRandomUuid();
        eventData.rId = this.requestId;
        eventData.adId = str;
        eventData.eType = reportETypeValue.getValue();
        eventData.aType = getAType();
        eventData.t = Util.getCurrentTime();
        bVar.a(eventData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startAds(final StrategyModel strategyModel) {
        Util.EXECUTOR.submit(new Runnable() { // from class: sp1
            @Override // java.lang.Runnable
            public final void run() {
                i.this.lambda$startAds$3(strategyModel);
            }
        });
    }

    @Override // com.yfanads.android.callback.BaseAdapterEvent
    public void adapterDidClicked(SdkSupplier sdkSupplier, boolean z) {
        if (this.adsControl == null) {
            h.a(new StringBuilder(), this.tag, "adapterDidClicked adsControl is null");
            return;
        }
        StringBuilder sb = new StringBuilder("adapterDidClicked ");
        sb.append(sdkSupplier);
        sb.append("|needCallback:");
        sb.append(z);
        sb.append("|req:");
        g.a(sb, this.requestId);
        if (!z) {
            setStopLooperByClick(true);
            return;
        }
        setStopLooperByClick(true);
        BaseAdListener baseAdListener = ((com.yfanads.android.strategy.d) this.adsControl).f12568a;
        if (baseAdListener == null) {
            YFLog.error("adapterDidClicked adListener is null");
            return;
        }
        try {
            if (baseAdListener instanceof BaseExpAdListener) {
                ((BaseExpAdListener) baseAdListener).onAdClicked((ExpView) sdkSupplier.getCustom());
            } else {
                baseAdListener.onAdClicked();
            }
        } catch (Exception e) {
            YFLog.error("adapterDidClicked " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override // com.yfanads.android.callback.BaseAdapterEvent
    public void adapterDidClosed(SdkSupplier sdkSupplier) {
        if (this.adsControl == null) {
            h.a(new StringBuilder(), this.tag, "adapterDidClosed adsControl is null");
            return;
        }
        StringBuilder sb = new StringBuilder("adapterDidClosed ");
        sb.append(sdkSupplier);
        sb.append("|req:");
        g.a(sb, this.requestId);
        BaseAdListener baseAdListener = ((com.yfanads.android.strategy.d) this.adsControl).f12568a;
        if (baseAdListener == null) {
            YFLog.error("adapterDidClosed adListener is null");
            return;
        }
        try {
            setStopLooperByClick(false);
            if (baseAdListener instanceof BaseExpAdListener) {
                ((BaseExpAdListener) baseAdListener).onAdClosed((ExpView) sdkSupplier.getCustom());
            } else {
                baseAdListener.onAdClosed();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.yfanads.android.callback.BaseAdapterEvent
    public void adapterDidExposure(SdkSupplier sdkSupplier) {
        c cVar = this.adsControl;
        if (cVar == null) {
            h.a(new StringBuilder(), this.tag, "adapterDidExposure adsControl is null");
            return;
        }
        c.a aVar = ((com.yfanads.android.strategy.d) cVar).w;
        if (aVar != null) {
            aVar.a();
        }
        StringBuilder sb = new StringBuilder("adapterDidExposure ");
        sb.append(sdkSupplier);
        sb.append("|req:");
        g.a(sb, this.requestId);
        BaseAdListener baseAdListener = ((com.yfanads.android.strategy.d) this.adsControl).f12568a;
        if (baseAdListener == null) {
            YFLog.error("adapterDidExposure adListener is null");
            return;
        }
        try {
            if (baseAdListener instanceof BaseExpAdListener) {
                ((BaseExpAdListener) baseAdListener).onAdExposure((ExpView) sdkSupplier.getCustom());
            } else {
                baseAdListener.onAdExposure();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.yfanads.android.callback.BaseAdapterEvent
    public void adapterRenderFailed(SdkSupplier sdkSupplier) {
        if (this.adsControl == null) {
            h.a(new StringBuilder(), this.tag, "adapterRenderFailed adsControl is null");
            return;
        }
        StringBuilder sb = new StringBuilder("adapterRenderFailed ");
        sb.append(sdkSupplier);
        sb.append("|req:");
        g.a(sb, this.requestId);
        BaseAdListener baseAdListener = ((com.yfanads.android.strategy.d) this.adsControl).f12568a;
        if (baseAdListener == null) {
            YFLog.error("adapterRenderFailed adListener is null");
            return;
        }
        try {
            if (baseAdListener instanceof BaseExpAdListener) {
                ((BaseExpAdListener) baseAdListener).onAdRenderFailed((ExpView) sdkSupplier.getCustom());
            } else {
                baseAdListener.onAdRenderFailed();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void closeAds() {
        c cVar = this.adsControl;
        if (cVar instanceof com.yfanads.android.strategy.d) {
            com.yfanads.android.strategy.d dVar = (com.yfanads.android.strategy.d) cVar;
            dVar.getClass();
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(dVar.b);
                sb.append(" forceCloseTopPushAd ");
                BaseChanelAdapter baseChanelAdapter = dVar.i;
                sb.append(baseChanelAdapter != null ? Integer.valueOf(baseChanelAdapter.getCType()) : "");
                YFLog.debug(sb.toString());
                BaseChanelAdapter baseChanelAdapter2 = dVar.i;
                if (baseChanelAdapter2 == null || baseChanelAdapter2.getCType() != YFAdType.TOPPUSH.getValue()) {
                    return;
                }
                dVar.i.closeAds();
            } catch (Exception e) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(dVar.b);
                sb2.append(" forceCloseTopPushAd exception: ");
                f.a(e, sb2);
            }
        }
    }

    @Override // com.yfanads.android.callback.AdCoreAction
    public void destroy() {
        try {
            YFLog.traceDebug(this.tag + " ad destroy req:" + this.requestId);
            c cVar = this.adsControl;
            if (cVar != null) {
                ((com.yfanads.android.strategy.d) cVar).d();
                this.adsControl = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean findReadyAd() {
        c cVar = this.adsControl;
        if (cVar == null) {
            return false;
        }
        com.yfanads.android.strategy.d dVar = (com.yfanads.android.strategy.d) cVar;
        String str = "广告瀑布流findReadyAd 主动调用超时 req:" + dVar.n;
        YFLog.traceDebug(str);
        d.a(new StringBuilder(), dVar.b, str);
        String str2 = dVar.n;
        int value = YFAdsConst.ReportETypeValue.CHECK_AD_READY.getValue();
        YFAdType yFAdType = YFAdType.NONE;
        dVar.a(value, yFAdType.getValue(), str2, null);
        StrategyModel strategyModel = dVar.k;
        if (strategyModel != null) {
            strategyModel.setTotalTimeout(true);
        }
        if (dVar.i != null) {
            YFLog.high(dVar.b + "findReadyAd 主动调用超时 has already success req:" + dVar.n);
            return false;
        }
        e.a(new StringBuilder(), dVar.b, " check ads load");
        com.yfanads.android.strategy.a aVar = dVar.p;
        if (aVar == null || !aVar.a()) {
            com.yfanads.android.strategy.f fVar = dVar.q;
            if (fVar != null && fVar.a()) {
                String str3 = "findReadyAd 主动调用超时 check ads load success in bidding, return req:" + dVar.n;
                YFLog.traceDebug(str3);
                YFLog.high(dVar.b + str3);
                dVar.c();
            } else {
                if (!dVar.a()) {
                    YFLog.traceDebug("findReadyAd 主动调用超时 ad is null, return req:" + dVar.n);
                    dVar.g = YFAdError.parseErr(YFAdError.ERROR_TOTAL_TIMEOUT);
                    dVar.a(YFAdsConst.ReportETypeValue.CHECK_AD_READY_NULL.getValue(), yFAdType.getValue(), dVar.n, YFAdError.ERROR_TOTAL_TIMEOUT);
                    dVar.a(true, true);
                    return false;
                }
                String str4 = "findReadyAd 主动调用超时 check ads load success in list, return req:" + dVar.n;
                YFLog.traceDebug(str4);
                YFLog.high(dVar.b + str4);
                dVar.c();
            }
        } else {
            String str5 = "findReadyAd 主动调用超时 check ads load success in parallel, return req:" + dVar.n;
            YFLog.traceDebug(str5);
            YFLog.high(dVar.b + str5);
            dVar.c();
        }
        return true;
    }

    public int getAType() {
        return 0;
    }

    public int getCurrentType() {
        c cVar = this.adsControl;
        if (cVar != null) {
            return ((com.yfanads.android.strategy.d) cVar).f;
        }
        return 0;
    }

    @Override // com.yfanads.android.callback.AdCoreAction
    public long getEcpm() {
        if (!InitUtils.isEpsOpen()) {
            YFLog.high("ecpm not support.");
            return 0L;
        }
        c cVar = this.adsControl;
        if (cVar != null) {
            return ((com.yfanads.android.strategy.d) cVar).r;
        }
        return 0L;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public boolean isReady() {
        c cVar = this.adsControl;
        if (cVar == null) {
            return false;
        }
        try {
            BaseChanelAdapter baseChanelAdapter = ((com.yfanads.android.strategy.d) cVar).i;
            if (baseChanelAdapter != null) {
                return baseChanelAdapter.isReady();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            f.a(e, new StringBuilder("isReady ads exception "));
            return false;
        }
    }

    public boolean isSupportShopMall() {
        return this.adsControl != null;
    }

    @Override // com.yfanads.android.callback.AdCoreAction
    public void loadOnly(final String str) {
        boolean z;
        com.yfanads.android.b bVar = b.a.f12520a;
        synchronized (bVar) {
            z = bVar.b == 1;
        }
        if (z) {
            h.a(new StringBuilder(), this.tag, " loadOnly SDK has no init, return failed");
        } else if (bVar.a()) {
            bVar.f12519a.add(new b.InterfaceC1184b() { // from class: vp1
                @Override // com.yfanads.android.b.InterfaceC1184b
                public final void a() {
                    i.this.lambda$loadOnly$4(str);
                }
            });
        } else {
            lambda$loadOnly$4(str);
        }
    }

    public void logSupplier(String str, SdkSupplier sdkSupplier) {
        c cVar = this.adsControl;
        if (cVar != null) {
            YFLog.high(((com.yfanads.android.strategy.d) cVar).b + BundleUtil.UNDERLINE_TAG + str + "_, sdkSupplier = " + sdkSupplier);
        }
    }

    @Deprecated
    public void onActivityResult(int i, int i2) {
        YFLog.warn("onActivityResult call, but not");
    }

    public void onAdFailed(YFAdError yFAdError) {
        if (this.adsControl == null) {
            h.a(new StringBuilder(), this.tag, "onAdFailed adsControl is null");
            return;
        }
        YFLog.traceDebug("onAdFailed " + yFAdError);
        BaseAdListener baseAdListener = ((com.yfanads.android.strategy.d) this.adsControl).f12568a;
        if (baseAdListener == null) {
            YFLog.error("onAdFailed adListener is null");
            return;
        }
        try {
            if (baseAdListener instanceof BaseExpAdListener) {
                ((BaseExpAdListener) baseAdListener).onAdFailed(yFAdError);
            } else {
                baseAdListener.onAdFailed(yFAdError);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setAdType(YFAdType yFAdType) {
        c cVar = this.adsControl;
        if (cVar != null) {
            ((com.yfanads.android.strategy.d) cVar).j = yFAdType;
        }
    }

    public void setAdsFailCallback(AdsControlCallback adsControlCallback) {
        c cVar = this.adsControl;
        if (cVar != null) {
            ((com.yfanads.android.strategy.d) cVar).x = adsControlCallback;
        }
    }

    public void setAdsSpotCallback(AdsSpotCallback adsSpotCallback) {
        this.adsSpotCallback = adsSpotCallback;
    }

    public void setStopLooperByClick(boolean z) {
        if (this.adsControl == null || !isInterstitialAd()) {
            return;
        }
        ((com.yfanads.android.strategy.d) this.adsControl).z = z;
    }

    public void showAds(Activity activity) {
        c cVar = this.adsControl;
        if (cVar != null) {
            ((com.yfanads.android.strategy.d) cVar).a(activity, new int[0]);
        }
    }

    /* renamed from: startLoad, reason: merged with bridge method [inline-methods] */
    public void lambda$loadOnly$4(String str) {
        YFLog.traceDebug("toGetData start req:" + this.requestId + ", adId:" + str + ", appId:" + YFAdsManager.getInstance().getYFAdsConfig().getAppId() + FileUtil.FILE_EXTENSION_SEPARATOR);
        reportStartLoadEvent(str);
        d.a.f12530a.a(str, new a(), this.requestId, YFAdsManager.getInstance().getYFAdsConfig());
    }

    public void showAds(Activity activity, ViewGroup viewGroup) {
        com.yfanads.android.strategy.d dVar;
        BaseChanelAdapter baseChanelAdapter;
        c cVar = this.adsControl;
        if (cVar == null || (baseChanelAdapter = (dVar = (com.yfanads.android.strategy.d) cVar).i) == null) {
            return;
        }
        SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
        YFLog.traceDebug("showAds " + sDKSupplier + "|req:" + dVar.n + "|act:" + activity);
        dVar.i.show(activity, viewGroup);
        if (sDKSupplier == null || !sDKSupplier.isFromCache()) {
            return;
        }
        com.yfanads.android.db.d dVar2 = d.a.f12530a;
        String adId = sDKSupplier.getAdId();
        BaseChanelAdapter baseChanelAdapter2 = dVar.i;
        List list = (List) dVar2.f12529a.get(adId);
        if (YFListUtils.isEmpty(list)) {
            YFLog.high("DataManager cache has no");
        } else {
            boolean remove = list.remove(baseChanelAdapter2);
            dVar2.f12529a.put(adId, list);
            SdkSupplier sDKSupplier2 = baseChanelAdapter2.getSDKSupplier();
            if (com.yfanads.android.db.d.a(sDKSupplier2)) {
                dVar2.b.remove(sDKSupplier2);
            }
            YFLog.high("DataManager removeCache statue " + remove);
        }
        StringBuilder sb = new StringBuilder("remove [cache] ");
        sb.append(sDKSupplier);
        sb.append("|req:");
        g.a(sb, dVar.n);
    }
}
