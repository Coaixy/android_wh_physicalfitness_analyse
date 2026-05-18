package com.yfanads.android.strategy;

import com.yfanads.android.core.BaseChanelAdapter;
import com.yfanads.android.db.d;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.model.StrategyModel;
import com.yfanads.android.upload.b;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f12564a;
    public final j b;
    public final StrategyModel c;
    public final Map<Integer, List<BaseChanelAdapter>> d;
    public final String e;

    public a(String str, StrategyModel strategyModel, ConcurrentHashMap concurrentHashMap, j jVar, String str2) {
        this.f12564a = str;
        this.c = strategyModel;
        this.d = concurrentHashMap;
        this.b = jVar;
        this.e = str2;
    }

    public final void a(BaseChanelAdapter baseChanelAdapter, SdkSupplier sdkSupplier) {
        if (baseChanelAdapter == null || sdkSupplier == null) {
            com.yfanads.android.core.e.a(new StringBuilder(), this.f12564a, "add [cache] adapter or supplier is null, return.");
            return;
        }
        if (!baseChanelAdapter.isSupportCache()) {
            com.yfanads.android.core.e.a(new StringBuilder(), this.f12564a, "add [cache] is not support, return. ");
            return;
        }
        if (baseChanelAdapter.isStartShow() || baseChanelAdapter.isExposure()) {
            com.yfanads.android.core.e.a(new StringBuilder(), this.f12564a, "[cache] has start show, do not add. ");
            return;
        }
        if (sdkSupplier.isBidding() && !sdkSupplier.isOverPrice()) {
            com.yfanads.android.core.e.a(new StringBuilder(), this.f12564a, "[cache] Bidding ecpm is too low, skip add. ");
            return;
        }
        StrategyModel strategyModel = this.c;
        if (strategyModel == null || strategyModel.getCacheMax() <= 0) {
            com.yfanads.android.core.e.a(new StringBuilder(), this.f12564a, "add [cache] cacheMax is zero, return.");
            return;
        }
        YFLog.traceDebug("add [cache] start " + sdkSupplier);
        com.yfanads.android.db.d dVar = d.a.f12530a;
        String adId = sdkSupplier.getAdId();
        int cacheMax = this.c.getCacheMax();
        dVar.getClass();
        try {
            if (baseChanelAdapter.getSDKSupplier() == null) {
                YFLog.high("DataManager current adapter is not support [cache], return. " + baseChanelAdapter.tag);
                return;
            }
            if (cacheMax <= 0) {
                YFLog.high("DataManageradd [cache] cacheMax is zero, return.");
                return;
            }
            List<BaseChanelAdapter> list = (List) dVar.f12529a.get(adId);
            if (list == null) {
                YFLog.high("DataManager has no [cache], new array list. ");
                list = new ArrayList<>();
            }
            boolean z = com.yfanads.android.upload.b.e;
            com.yfanads.android.upload.b bVar = b.a.f12572a;
            bVar.a(baseChanelAdapter.getSDKSupplier(), YFAdsConst.ReportETypeValue.ADS_CACHE_ADD.getValue(), "");
            YFLog.high("DataManager [cache] before " + list + "|cacheMax_" + cacheMax);
            if (list.isEmpty() || list.size() < cacheMax) {
                dVar.a(adId, baseChanelAdapter, list);
            } else if (dVar.a(baseChanelAdapter, list)) {
                dVar.a(adId, baseChanelAdapter, list);
            } else {
                YFLog.traceDebug("add [cache] fail, because max and lower price.");
                bVar.a(baseChanelAdapter.getSDKSupplier(), YFAdsConst.ReportETypeValue.ADS_CACHE_ADD_FAIL_FULL.getValue(), "");
            }
            YFLog.high("DataManager [cache] after " + list);
        } catch (Exception e) {
            YFLog.high("DataManager addCache exception" + e.getMessage());
            e.printStackTrace();
        }
    }

    public abstract boolean a();

    public void b() {
    }
}
