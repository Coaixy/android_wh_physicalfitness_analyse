package com.yfanads.android.strategy;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.Toast;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yfanads.android.callback.AdsControlCallback;
import com.yfanads.android.callback.BaseAdListener;
import com.yfanads.android.callback.BaseAdapterEvent;
import com.yfanads.android.callback.BaseEnsureListener;
import com.yfanads.android.core.BaseChanelAdapter;
import com.yfanads.android.core.c;
import com.yfanads.android.custom.InterstitialCustomAdapter;
import com.yfanads.android.db.d;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.lifecycle.LifecycleListener;
import com.yfanads.android.lifecycle.LifecycleObserver;
import com.yfanads.android.model.EventData;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.model.StrategyModel;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.model.YFAdType;
import com.yfanads.android.template.TemplateRes;
import com.yfanads.android.upload.b;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFListUtils;
import com.yfanads.android.utils.YFLog;
import com.yfanads.android.utils.YFUtil;
import defpackage.tl1;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class d implements com.yfanads.android.core.c, j, LifecycleListener {
    public long A;

    /* renamed from: a, reason: collision with root package name */
    public BaseAdListener f12568a;
    public final String b;
    public SoftReference<Activity> c;
    public SoftReference<Activity> d;
    public Context e;
    public YFAdError g;
    public BaseChanelAdapter i;
    public YFAdType j;
    public StrategyModel k;
    public Runnable l;
    public Runnable m;
    public String n;
    public c.b o;
    public a p;
    public f q;
    public long r;
    public c.a w;
    public AdsControlCallback x;
    public Runnable y;
    public int f = -1;
    public final ConcurrentHashMap h = new ConcurrentHashMap();
    public int s = 0;
    public int t = 0;
    public boolean u = false;
    public boolean v = false;
    public boolean z = false;

    public d(Context context, String str, BaseAdListener baseAdListener) {
        a(Util.getRandomUuid());
        this.e = context.getApplicationContext();
        if (context instanceof Activity) {
            this.c = new SoftReference<>((Activity) context);
        }
        this.b = str + "|req:" + g() + "|>>";
        this.f12568a = baseAdListener;
        StringBuilder sb = new StringBuilder("init context = ");
        sb.append(context);
        YFLog.high(sb.toString());
    }

    public static void e(final Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        final String str = "即将播放下一条广告";
        Util.MAIN_HANDLER.post(new Runnable() { // from class: nl1
            @Override // java.lang.Runnable
            public final void run() {
                Toast.makeText(activity, str, 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i() {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.strategy.d.i():void");
    }

    public final void a(final Activity activity, int... iArr) {
        try {
            BaseChanelAdapter baseChanelAdapter = this.i;
            if (baseChanelAdapter != null) {
                final SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
                if (sDKSupplier != null && !Objects.equals(sDKSupplier.getReqId(), this.n)) {
                    sDKSupplier.setReqId(this.n);
                }
                StringBuilder sb = new StringBuilder("showAds ");
                sb.append(sDKSupplier != null ? sDKSupplier.toShortString() : "");
                sb.append("|req:");
                sb.append(this.n);
                sb.append("|act:");
                sb.append(activity);
                sb.append("|ct_");
                sb.append(this.s);
                sb.append(" this:");
                sb.append(this);
                YFLog.traceDebug(sb.toString());
                this.d = new SoftReference<>(activity);
                this.i.show(activity, iArr);
                if (sDKSupplier != null && sDKSupplier.isFromCache()) {
                    com.yfanads.android.db.d dVar = d.a.f12530a;
                    String adId = sDKSupplier.getAdId();
                    BaseChanelAdapter baseChanelAdapter2 = this.i;
                    List list = (List) dVar.f12529a.get(adId);
                    if (YFListUtils.isEmpty(list)) {
                        YFLog.high("DataManager cache has no");
                    } else {
                        boolean remove = list.remove(baseChanelAdapter2);
                        dVar.f12529a.put(adId, list);
                        SdkSupplier sDKSupplier2 = baseChanelAdapter2.getSDKSupplier();
                        if (com.yfanads.android.db.d.a(sDKSupplier2)) {
                            dVar.b.remove(sDKSupplier2);
                        }
                        YFLog.high("DataManager removeCache statue " + remove);
                    }
                    YFLog.traceDebug(this.i.hashCode() + " remove [cache] " + sDKSupplier + "|req:" + this.n);
                }
                this.w = new c.a() { // from class: pl1
                    @Override // com.yfanads.android.core.c.a
                    public final void a() {
                        com.yfanads.android.strategy.d.this.a(sDKSupplier, activity);
                    }
                };
            }
        } catch (Exception e) {
            com.yfanads.android.core.f.a(e, new StringBuilder("show ads exception "));
        }
    }

    public final boolean b(BaseChanelAdapter baseChanelAdapter) {
        if (baseChanelAdapter == null) {
            YFLog.warn(this.b + "isNextAdValidForLoop nextAdapter is null");
            return false;
        }
        SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
        if (sDKSupplier == null) {
            YFLog.warn(this.b + "isNextAdValidForLoop nextSupplier is null: ");
            return false;
        }
        if (!(baseChanelAdapter instanceof InterstitialCustomAdapter)) {
            YFLog.warn(this.b + "isNextAdValidForLoop nextAdapter is not inter: " + baseChanelAdapter.getClass().getSimpleName());
            return false;
        }
        if (!sDKSupplier.isInterNative()) {
            YFLog.warn(this.b + "isNextAdValidForLoop nextAdapter is not native: ");
            return false;
        }
        String templateKey = sDKSupplier.getTemplateKey(TemplateRes.INT_V_2);
        YFLog.debug(this.b + "isNextAdValidForLoop templateKey: " + templateKey + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + Objects.equals(templateKey, TemplateRes.INT_V_3));
        return Objects.equals(templateKey, TemplateRes.INT_V_3);
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void c(Activity activity) {
        try {
            YFLog.debug(this.b + "showAds showMaxCacheAds");
            if (this.u) {
                YFLog.debug(this.b + "App is in background, skip showMaxCacheAds ads");
                return;
            }
            if (this.z) {
                YFLog.debug(this.b + " showMaxCacheAds stopped by click, return");
                return;
            }
            if (this.s >= this.t) {
                YFLog.debug(this.b + " showMaxCacheAds interstitialLoopCount=" + this.s + " >= " + this.t);
                return;
            }
            BaseChanelAdapter baseChanelAdapter = this.i;
            if (baseChanelAdapter != null && (baseChanelAdapter.isHasClose() || this.i.isDestroy())) {
                YFLog.debug(this.b + " showMaxCacheAds onlyLoadAdapter isHasClose or isDestroy, return");
                return;
            }
            Runnable runnable = this.m;
            if (runnable != null) {
                YFUtil.MAIN_HANDLER.removeCallbacks(runnable);
            }
            LinkedHashMap b = b();
            if (b != null && !b.isEmpty()) {
                BaseChanelAdapter baseChanelAdapter2 = (BaseChanelAdapter) ((Map.Entry) b.entrySet().iterator().next()).getKey();
                if (!b(baseChanelAdapter2)) {
                    YFLog.debug(this.b + " showMaxCacheAds next ad is not valid for loop, return");
                    return;
                }
                BaseChanelAdapter baseChanelAdapter3 = this.i;
                if (baseChanelAdapter3 != null && (baseChanelAdapter3 instanceof InterstitialCustomAdapter)) {
                    ((InterstitialCustomAdapter) baseChanelAdapter3).closeAdsWithoutEvent();
                }
                this.i = baseChanelAdapter2;
                if (baseChanelAdapter2.getSDKSupplier() != null && !Objects.equals(baseChanelAdapter2.getSDKSupplier().getReqId(), this.n)) {
                    baseChanelAdapter2.getSDKSupplier().setReqId(this.n);
                }
                baseChanelAdapter2.reportSdk(YFAdsConst.ReportETypeValue.FLOW_PADDING.getValue());
                int value = YFAdsConst.ReportETypeValue.FLOW_PADDING_RT.getValue();
                if (InitUtils.isRTReport(value)) {
                    baseChanelAdapter2.reportSdk(value, true);
                }
                BaseChanelAdapter baseChanelAdapter4 = this.i;
                if (baseChanelAdapter4 != null) {
                    this.s++;
                    SdkSupplier sDKSupplier = baseChanelAdapter4.getSDKSupplier();
                    if (sDKSupplier != null) {
                        if (!Objects.equals(sDKSupplier.getReqId(), this.n)) {
                            YFLog.debug(this.b + " showMaxCacheAds set reqId to " + this.n);
                            sDKSupplier.setReqId(this.n);
                        }
                        if (sDKSupplier.isTimeOut()) {
                            YFLog.debug(this.b + " showMaxCacheAds supplier is time out, set adStatus to load success");
                            sDKSupplier.setAdStatus(1);
                        }
                        if (sDKSupplier.ecpm > 0) {
                            float factors = InitUtils.getFactors();
                            if (factors == 0.0f) {
                                factors = 1.0f;
                            }
                            this.r = Math.round(sDKSupplier.ecpm * factors);
                        }
                        this.f = YFUtil.toInt(sDKSupplier.getAdnId(), -1);
                    }
                    this.i.reportSdk(YFAdsConst.ReportETypeValue.SHOW_NEXT_INTERSTITIAL.getValue());
                    a(activity, 1);
                    return;
                }
                return;
            }
            YFLog.debug(this.b + " showMaxCacheAds supplierMap is empty, return");
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append(" showMaxCacheAds ");
            com.yfanads.android.core.f.a(e, sb);
        }
    }

    public final Context f() {
        SoftReference<Activity> softReference = this.c;
        if (softReference != null) {
            if (softReference.get() != null) {
                return this.c.get();
            }
            YFLog.warn(this.b + " Method GetContext Has GC, recovery.");
        }
        return this.e;
    }

    public final String g() {
        return this.n;
    }

    public final void h() {
        String str = "广告瀑布流超时 req:" + this.n + " delay:" + (System.currentTimeMillis() - this.A) + "ms";
        YFLog.traceDebug(str);
        com.yfanads.android.core.d.a(new StringBuilder(), this.b, str);
        StrategyModel strategyModel = this.k;
        if (strategyModel != null) {
            strategyModel.setTotalTimeout(true);
        }
        if (this.i != null) {
            YFLog.high(this.b + " has already success req:" + this.n);
            return;
        }
        com.yfanads.android.core.e.a(new StringBuilder(), this.b, " check ads load");
        a aVar = this.p;
        if (aVar != null && aVar.a()) {
            String str2 = " check ads load success in parallel, return req:" + this.n;
            YFLog.traceDebug(str2);
            com.yfanads.android.core.e.a(new StringBuilder(), this.b, str2);
            return;
        }
        f fVar = this.q;
        if (fVar != null && fVar.a()) {
            String str3 = " check ads load success in bidding, return req:" + this.n;
            YFLog.traceDebug(str3);
            com.yfanads.android.core.e.a(new StringBuilder(), this.b, str3);
            return;
        }
        if (!a()) {
            this.g = YFAdError.parseErr(YFAdError.ERROR_TOTAL_TIMEOUT);
            a(YFAdsConst.ReportETypeValue.FLOW_FAIL.getValue(), YFAdType.NONE.getValue(), this.n, YFAdError.ERROR_TOTAL_TIMEOUT);
            a(false, true);
            return;
        }
        String str4 = " check ads load success in list, return req:" + this.n;
        YFLog.traceDebug(str4);
        com.yfanads.android.core.e.a(new StringBuilder(), this.b, str4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r3.getSDKSupplier() == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r3.getSDKSupplier().isFromCache() == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        com.yfanads.android.utils.YFLog.debug(r6.b + "onAdapterDestroy cache adapter isn't destroy " + r3.getSDKSupplier());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j() {
        /*
            r6 = this;
            java.util.concurrent.ConcurrentHashMap r0 = r6.h
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L81
            java.lang.Object r1 = r0.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.util.concurrent.ConcurrentHashMap r2 = r6.h
            java.lang.Object r1 = r2.get(r1)
            java.util.List r1 = (java.util.List) r1
            boolean r2 = com.yfanads.android.utils.YFListUtils.isEmpty(r1)
            if (r2 == 0) goto L25
            goto La
        L25:
            java.util.Iterator r2 = r1.iterator()
        L29:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L7d
            java.lang.Object r3 = r2.next()
            com.yfanads.android.core.BaseChanelAdapter r3 = (com.yfanads.android.core.BaseChanelAdapter) r3
            if (r3 == 0) goto L4d
            com.yfanads.android.model.SdkSupplier r4 = r3.getSDKSupplier()
            if (r4 == 0) goto L4d
            com.yfanads.android.model.SdkSupplier r4 = r3.getSDKSupplier()
            boolean r4 = r4.isFromCache()
            if (r4 != 0) goto L4d
            java.lang.String r4 = "onAdapterDestroy ads adapter"
            r3.destroy(r4)
            goto L29
        L4d:
            if (r3 == 0) goto L29
            com.yfanads.android.model.SdkSupplier r4 = r3.getSDKSupplier()
            if (r4 == 0) goto L29
            com.yfanads.android.model.SdkSupplier r4 = r3.getSDKSupplier()
            boolean r4 = r4.isFromCache()
            if (r4 == 0) goto L29
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r6.b
            r4.append(r5)
            java.lang.String r5 = "onAdapterDestroy cache adapter isn't destroy "
            r4.append(r5)
            com.yfanads.android.model.SdkSupplier r3 = r3.getSDKSupplier()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.yfanads.android.utils.YFLog.debug(r3)
            goto L29
        L7d:
            r1.clear()
            goto La
        L81:
            java.util.concurrent.ConcurrentHashMap r0 = r6.h
            r0.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.strategy.d.j():void");
    }

    public final void k() {
        YFUtil.switchMainThread("onBiddingTotalFailed", new tl1(this));
    }

    public final void l() {
        this.g = YFAdError.parseErr(YFAdError.ERROR_EMPTY);
        a(true, false);
    }

    public final void m() {
        a(true, true);
    }

    public final void n() {
        s();
        if (this.k.isBFSerial()) {
            if (!this.k.hasBiddingList()) {
                q();
                return;
            }
            YFLog.traceDebug(this.b + " runBidding req:" + this.n);
            f fVar = new f(this.b, this.k, this.h, this, this.n);
            this.q = fVar;
            fVar.d();
            return;
        }
        try {
            YFLog.high(this.b + " strategy bp running");
            if (!this.k.hasSdkSupplier() && !this.k.hasBiddingList()) {
                YFLog.high(this.b + "strategy bp run empty");
                m();
            } else if (this.k.isAdControlEmpty()) {
                YFLog.error(this.b + "strategy bp adControl empty");
                m();
            } else if (this.k.getAdControl().isCParallelStrategyModel()) {
                p();
            } else {
                o();
            }
        } catch (Exception e) {
            YFLog.error(this.b + "selectSdkSupplier bp " + e.getMessage());
            this.g = YFAdError.parseErr(YFAdError.ERROR_SUPPLIER_SELECT);
            m();
        }
    }

    public final void o() {
        YFLog.traceDebug("runBParallel req:" + this.n);
        e eVar = new e(this.b, this.k, this.h, this, this.n);
        this.p = eVar;
        eVar.f();
    }

    @Override // com.yfanads.android.lifecycle.LifecycleListener
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.yfanads.android.lifecycle.LifecycleListener
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // com.yfanads.android.lifecycle.LifecycleListener
    public final void onActivityPaused(Activity activity) {
    }

    @Override // com.yfanads.android.lifecycle.LifecycleListener
    public final void onActivityResumed(Activity activity) {
    }

    @Override // com.yfanads.android.lifecycle.AbsLifecycleListener
    public final void onBackToBackground() {
        this.u = true;
        com.yfanads.android.core.d.a(new StringBuilder(), this.b, "pauseCarouselTasks");
        Runnable runnable = this.m;
        if (runnable != null) {
            YFUtil.MAIN_HANDLER.removeCallbacks(runnable);
            this.m = null;
        }
        Runnable runnable2 = this.y;
        if (runnable2 != null) {
            YFUtil.MAIN_HANDLER.removeCallbacks(runnable2);
            this.y = null;
        }
        this.v = true;
    }

    @Override // com.yfanads.android.lifecycle.AbsLifecycleListener
    public final void onBackToForeground() {
        BaseChanelAdapter baseChanelAdapter;
        this.u = false;
        try {
            if (!this.v || (baseChanelAdapter = this.i) == null || this.s >= this.t) {
                return;
            }
            if ((baseChanelAdapter instanceof InterstitialCustomAdapter) && baseChanelAdapter.getSDKSupplier() != null) {
                SdkSupplier sDKSupplier = this.i.getSDKSupplier();
                if (Objects.equals(sDKSupplier.getTemplateKey(TemplateRes.INT_V_2), TemplateRes.INT_V_3) && sDKSupplier.isInterNative()) {
                    SoftReference<Activity> softReference = this.d;
                    final Activity activity = softReference != null ? softReference.get() : null;
                    if (activity != null && !activity.isFinishing()) {
                        Runnable runnable = new Runnable() { // from class: ll1
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.yfanads.android.strategy.d.this.a(activity);
                            }
                        };
                        this.m = runnable;
                        YFUtil.MAIN_HANDLER.postDelayed(runnable, this.k.getCarouselInterval());
                        a(activity, this.k.getCarouselInterval() - 2000);
                    }
                    this.v = false;
                    return;
                }
            }
            YFLog.debug(this.b + " onBackToForeground resume carousel isn’t supportTopPush, return.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void p() {
        YFLog.traceDebug("runCBParallel req:" + this.n);
        g gVar = new g(this.b, this.k, this.h, this, this.n);
        this.p = gVar;
        gVar.i();
    }

    public final void q() {
        try {
            YFLog.high(this.b + " strategy running");
            if (this.k.isSdkSupplierEmpty()) {
                YFLog.high(this.b + "strategy run empty");
                m();
                return;
            }
            if (!this.k.isAdControlEmpty()) {
                r();
                return;
            }
            YFLog.error(this.b + "strategy adControl empty");
            m();
        } catch (Exception e) {
            YFLog.error(this.b + "selectSdkSupplier " + e.getMessage());
            this.g = YFAdError.parseErr(YFAdError.ERROR_SUPPLIER_SELECT);
            m();
        }
    }

    public final void r() {
        if (this.k.getAdControl().isSerialModel()) {
            YFLog.traceDebug("runSerial req:" + this.n);
            new i(this.b, this.k, this.h, this, this.n).c();
            return;
        }
        YFLog.traceDebug("runParallel req:" + this.n);
        h hVar = new h(this.b, this.k, this.h, this, this.n);
        this.p = hVar;
        hVar.d();
    }

    public final void s() {
        long totalReqTime = this.k.hasTotalReqTime() ? this.k.getTotalReqTime() : 5000L;
        this.A = System.currentTimeMillis();
        YFLog.high(this.b + " has total timeout " + totalReqTime);
        Runnable runnable = new Runnable() { // from class: ok1
            @Override // java.lang.Runnable
            public final void run() {
                com.yfanads.android.strategy.d.this.h();
            }
        };
        this.l = runnable;
        Handler handler = Util.MAIN_HANDLER;
        handler.removeCallbacks(runnable);
        handler.postDelayed(this.l, totalReqTime);
    }

    public final boolean t() {
        if (this.s >= this.t) {
            return false;
        }
        YFLog.debug(this.b + "isNeedInterstitialLooper carouselCountCheck: " + (this.k.getCarouselCount() > 0) + ", carouselCount: " + this.k.getCarouselCount());
        LinkedHashMap b = b();
        if (b != null && !b.isEmpty()) {
            return a((BaseChanelAdapter) ((Map.Entry) b.entrySet().iterator().next()).getKey());
        }
        com.yfanads.android.core.d.a(new StringBuilder(), this.b, "isNeedInterstitialLooper no next ads available");
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x014b, code lost:
    
        if (com.yfanads.android.model.YFAdsPhone.getInstance().isPhoneType(r8) == false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.yfanads.android.model.DataStatue u() {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.strategy.d.u():com.yfanads.android.model.DataStatue");
    }

    public final void c() {
        StrategyModel strategyModel = this.k;
        if (strategyModel == null || !strategyModel.hasTotalReqTime() || this.l == null) {
            return;
        }
        com.yfanads.android.core.d.a(new StringBuilder(), this.b, " clearTotalReqTimeout");
        Util.MAIN_HANDLER.removeCallbacks(this.l);
    }

    public final void e() {
        StrategyModel strategyModel = this.k;
        if (strategyModel != null && strategyModel.getAdControl() != null && (!this.k.isSdkSupplierEmpty() || !this.k.isBiddingEmpty())) {
            boolean z = com.yfanads.android.upload.b.e;
            com.yfanads.android.upload.b bVar = b.a.f12572a;
            StrategyModel strategyModel2 = this.k;
            String adId = strategyModel2 != null ? strategyModel2.getAdId() : "";
            StrategyModel strategyModel3 = this.k;
            String sectionID = strategyModel3 != null ? strategyModel3.getSectionID() : "";
            StrategyModel strategyModel4 = this.k;
            String abId = strategyModel4 != null ? strategyModel4.getAbId() : "";
            StrategyModel strategyModel5 = this.k;
            String gId = strategyModel5 != null ? strategyModel5.getGId() : "";
            String randomUuid = Util.getRandomUuid();
            int value = YFAdsConst.ReportETypeValue.FLOW_REQ.getValue();
            YFAdType yFAdType = YFAdType.NONE;
            int value2 = yFAdType.getValue();
            String str = this.n;
            bVar.getClass();
            if (!com.yfanads.android.upload.b.a(value)) {
                EventData eventData = new EventData();
                eventData.eId = randomUuid;
                eventData.t = Util.getCurrentTime();
                eventData.eType = value;
                eventData.aType = value2;
                eventData.rId = str;
                eventData.adId = adId;
                eventData.sId = sectionID;
                eventData.abId = abId;
                eventData.gId = gId;
                bVar.a(eventData);
            }
            int value3 = YFAdsConst.ReportETypeValue.FLOW_REQ_RT.getValue();
            if (InitUtils.isRTReport(value3)) {
                String randomUuid2 = Util.getRandomUuid();
                int value4 = yFAdType.getValue();
                String str2 = this.n;
                EventData eventData2 = new EventData();
                eventData2.eId = randomUuid2;
                eventData2.t = Util.getCurrentTime();
                eventData2.eType = value3;
                eventData2.aType = value4;
                eventData2.rId = str2;
                eventData2.adId = adId;
                eventData2.sId = sectionID;
                eventData2.abId = abId;
                eventData2.gId = gId;
                try {
                    bVar.b();
                    bVar.f12571a.d(eventData2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            YFUtil.switchMainThread("dispatchSuppliers", new BaseEnsureListener() { // from class: bl1
                @Override // com.yfanads.android.callback.BaseEnsureListener
                public final void ensure() {
                    com.yfanads.android.strategy.d.this.n();
                }
            });
            return;
        }
        YFUtil.switchMainThread("dispatchSuppliers", new BaseEnsureListener() { // from class: wk1
            @Override // com.yfanads.android.callback.BaseEnsureListener
            public final void ensure() {
                com.yfanads.android.strategy.d.this.l();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity) {
        BaseChanelAdapter baseChanelAdapter = this.i;
        if (baseChanelAdapter != null && (baseChanelAdapter.isHasClose() || this.i.isDestroy())) {
            com.yfanads.android.core.d.a(new StringBuilder(), this.b, " mToastNotificationRunnable isHasClose or isDestroy, return");
            return;
        }
        if (this.z) {
            com.yfanads.android.core.d.a(new StringBuilder(), this.b, " mToastNotificationRunnable stopped by click, return");
            return;
        }
        if (this.u) {
            com.yfanads.android.core.d.a(new StringBuilder(), this.b, "App is in background, skip showToast");
            return;
        }
        if (!t()) {
            YFLog.debug(this.b + "!shouldShowNextAdToast, skip showToast interstitialLoopCount:" + this.s + " max:" + this.t + " this:" + this);
            return;
        }
        e(activity);
    }

    public final LinkedHashMap b() {
        StrategyModel strategyModel = this.k;
        if (strategyModel == null) {
            return null;
        }
        List<SdkSupplier> copyWaterfall = strategyModel.getCopyWaterfall();
        List<SdkSupplier> biddingList = this.k.getBiddingList();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(copyWaterfall);
        arrayList.addAll(biddingList);
        if (YFListUtils.isEmpty(arrayList)) {
            return null;
        }
        LinkedHashMap a2 = a(arrayList);
        YFLog.debug(this.b + " checkStrategyFromCache size " + arrayList.size() + " , supplierMapCache size " + a2.size());
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SdkSupplier sdkSupplier, final Activity activity) {
        BaseChanelAdapter baseChanelAdapter = this.i;
        if ((baseChanelAdapter instanceof InterstitialCustomAdapter) && a(baseChanelAdapter)) {
            if (this.j == YFAdType.INTR) {
                LifecycleObserver.getInstance().registerLifecycleListener(this);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append(" Interstitial hasRealExposure ");
            sb.append(sdkSupplier != null ? sdkSupplier.toShortString() : "");
            sb.append("|req:");
            sb.append(this.n);
            YFLog.debug(sb.toString());
            a(activity, this.k.getCarouselInterval() - 2000);
            if (this.s < this.t) {
                Runnable runnable = new Runnable() { // from class: rl1
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.yfanads.android.strategy.d.this.c(activity);
                    }
                };
                this.m = runnable;
                YFUtil.MAIN_HANDLER.postDelayed(runnable, this.k.getCarouselInterval());
                return;
            }
            return;
        }
        YFLog.debug("isn't support interstitialLooper, return");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(YFAdError yFAdError) {
        BaseAdListener baseAdListener = this.f12568a;
        if (baseAdListener != null) {
            baseAdListener.onAdFailed(yFAdError);
        }
        try {
            AdsControlCallback adsControlCallback = this.x;
            if (adsControlCallback != null) {
                adsControlCallback.loadResult(false);
                this.x = null;
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append(" loadResult ");
            com.yfanads.android.core.f.a(e, sb);
        }
    }

    public final boolean a(BaseChanelAdapter baseChanelAdapter) {
        boolean z = false;
        boolean z2 = this.k.getCarouselCount() > 0;
        boolean z3 = baseChanelAdapter instanceof InterstitialCustomAdapter;
        boolean z4 = (baseChanelAdapter == null || baseChanelAdapter.getSDKSupplier() == null) ? false : true;
        boolean z5 = z4 && baseChanelAdapter.getSDKSupplier().isInterNative();
        boolean z6 = z4 && Objects.equals(z4 ? baseChanelAdapter.getSDKSupplier().getTemplateKey(TemplateRes.INT_V_2) : null, TemplateRes.INT_V_3);
        if (z2 && z3 && z4 && z5 && z6) {
            z = true;
        }
        YFLog.debug(this.b + "checkInterstitialLooperConditions final result: " + z + ", c: " + z2 + ", a: " + z3 + ", s: " + z4 + ", i: " + z5 + ", t: " + z6);
        return z;
    }

    public final void a(final Activity activity, long j) {
        long max = Math.max(0L, j);
        if (this.m != null) {
            YFUtil.MAIN_HANDLER.removeCallbacks(this.y);
        }
        Runnable runnable = new Runnable() { // from class: qk1
            @Override // java.lang.Runnable
            public final void run() {
                com.yfanads.android.strategy.d.this.b(activity);
            }
        };
        this.y = runnable;
        YFUtil.MAIN_HANDLER.postDelayed(runnable, max);
    }

    public final void d() {
        try {
            YFLog.high(this.b + " adControl start destroy");
            LifecycleObserver.getInstance().unRegisterLifecycleListener(this);
            this.s = 0;
            Runnable runnable = this.m;
            if (runnable != null) {
                YFUtil.MAIN_HANDLER.removeCallbacks(runnable);
            }
            Runnable runnable2 = this.y;
            if (runnable2 != null) {
                YFUtil.MAIN_HANDLER.removeCallbacks(runnable2);
            }
            this.w = null;
            this.z = false;
            if (!YFListUtils.isMapEmpty(this.h)) {
                j();
            }
            c();
            BaseChanelAdapter baseChanelAdapter = this.i;
            if (baseChanelAdapter != null) {
                baseChanelAdapter.destroy("ads control");
                this.i = null;
            }
            SoftReference<Activity> softReference = this.c;
            if (softReference != null && softReference.get() != null) {
                this.c.clear();
                this.c = null;
            }
            SoftReference<Activity> softReference2 = this.d;
            if (softReference2 != null && softReference2.get() != null) {
                this.d.clear();
                this.d = null;
            }
            if (this.e != null) {
                this.e = null;
            }
            if (this.o != null) {
                this.o = null;
            }
            if (this.f12568a != null) {
                this.f12568a = null;
            }
            a aVar = this.p;
            if (aVar != null) {
                aVar.b();
            }
        } catch (Exception e) {
            e.printStackTrace();
            com.yfanads.android.core.f.a(e, new StringBuilder("destroy exception "));
        }
    }

    public final boolean a() {
        SdkSupplier sdkSupplier;
        StrategyModel strategyModel = this.k;
        if (strategyModel == null) {
            return false;
        }
        List<SdkSupplier> sdkSupplierList = strategyModel.getSdkSupplierList();
        if (YFListUtils.isEmpty(sdkSupplierList)) {
            return false;
        }
        Iterator<SdkSupplier> it = sdkSupplierList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            sdkSupplier = it.next();
            if (sdkSupplier.isBidding()) {
                int adnIdValue = sdkSupplier.getAdnIdValue();
                List<BaseChanelAdapter> list = (List) this.h.get(Integer.valueOf(adnIdValue));
                if (list != null) {
                    for (BaseChanelAdapter baseChanelAdapter : list) {
                        if (Util.isStrEquals(sdkSupplier.getPotId(), baseChanelAdapter.getPotID())) {
                            YFLog.high(adnIdValue + " hasBiddingOrCache hit bidding list");
                            break;
                        }
                    }
                }
            } else if (sdkSupplier.isFromCache()) {
                baseChanelAdapter = d.a.f12530a.a(sdkSupplier.getAdId());
                if (sdkSupplier.isTimeOut()) {
                    sdkSupplier.setAdStatus(1);
                }
                com.yfanads.android.core.e.a(new StringBuilder(), this.b, " hasBiddingOrCache hit cache list");
            }
        }
        sdkSupplier = null;
        baseChanelAdapter = null;
        if (baseChanelAdapter == null) {
            return false;
        }
        a(baseChanelAdapter, sdkSupplier);
        baseChanelAdapter.reportSdk(YFAdsConst.ReportETypeValue.FLOW_PADDING.getValue());
        int value = YFAdsConst.ReportETypeValue.FLOW_PADDING_RT.getValue();
        if (InitUtils.isRTReport(value)) {
            baseChanelAdapter.reportSdk(value, true);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0060 A[Catch: Exception -> 0x0064, TryCatch #1 {Exception -> 0x0064, blocks: (B:3:0x000b, B:4:0x000f, B:6:0x0015, B:9:0x001e, B:12:0x0030, B:17:0x0038, B:24:0x0053, B:27:0x005a, B:29:0x0060, B:30:0x0066, B:38:0x004d, B:46:0x006f, B:47:0x007b, B:49:0x0081, B:19:0x003d, B:21:0x0043), top: B:2:0x000b, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.LinkedHashMap a(java.util.ArrayList r9) {
        /*
            r8 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 1
            java.util.Iterator r3 = r9.iterator()     // Catch: java.lang.Exception -> L64
        Lf:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Exception -> L64
            if (r4 == 0) goto L6f
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Exception -> L64
            com.yfanads.android.model.SdkSupplier r4 = (com.yfanads.android.model.SdkSupplier) r4     // Catch: java.lang.Exception -> L64
            if (r4 != 0) goto L1e
            goto Lf
        L1e:
            java.lang.String r5 = "INT_V_2"
            java.lang.String r5 = r4.getTemplateKey(r5)     // Catch: java.lang.Exception -> L64
            java.lang.String r6 = "INT_V_3"
            boolean r5 = java.util.Objects.equals(r5, r6)     // Catch: java.lang.Exception -> L64
            boolean r6 = r4.isFromCache()     // Catch: java.lang.Exception -> L64
            if (r6 == 0) goto Lf
            boolean r6 = r4.isInterNative()     // Catch: java.lang.Exception -> L64
            if (r6 == 0) goto Lf
            if (r5 == 0) goto Lf
            com.yfanads.android.db.d r5 = com.yfanads.android.db.d.a.f12530a     // Catch: java.lang.Exception -> L64
            r5.getClass()     // Catch: java.lang.Exception -> L64
            boolean r6 = com.yfanads.android.db.d.a(r4)     // Catch: java.lang.Exception -> L4c
            if (r6 == 0) goto L50
            java.util.concurrent.ConcurrentHashMap r5 = r5.b     // Catch: java.lang.Exception -> L4c
            java.lang.Object r5 = r5.get(r4)     // Catch: java.lang.Exception -> L4c
            com.yfanads.android.core.BaseChanelAdapter r5 = (com.yfanads.android.core.BaseChanelAdapter) r5     // Catch: java.lang.Exception -> L4c
            goto L51
        L4c:
            r5 = move-exception
            r5.printStackTrace()     // Catch: java.lang.Exception -> L64
        L50:
            r5 = 0
        L51:
            if (r5 == 0) goto Lf
            int r6 = r4.getAdStatus()     // Catch: java.lang.Exception -> L64
            r7 = -1
            if (r6 == r7) goto Lf
            boolean r6 = r4.isTimeOut()     // Catch: java.lang.Exception -> L64
            if (r6 == 0) goto L66
            r4.setAdStatus(r2)     // Catch: java.lang.Exception -> L64
            goto L66
        L64:
            r1 = move-exception
            goto L97
        L66:
            java.util.AbstractMap$SimpleEntry r6 = new java.util.AbstractMap$SimpleEntry     // Catch: java.lang.Exception -> L64
            r6.<init>(r5, r4)     // Catch: java.lang.Exception -> L64
            r1.add(r6)     // Catch: java.lang.Exception -> L64
            goto Lf
        L6f:
            il1 r3 = new il1     // Catch: java.lang.Exception -> L64
            r3.<init>()     // Catch: java.lang.Exception -> L64
            java.util.Collections.sort(r1, r3)     // Catch: java.lang.Exception -> L64
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L64
        L7b:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Exception -> L64
            if (r3 == 0) goto Le5
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Exception -> L64
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Exception -> L64
            java.lang.Object r4 = r3.getKey()     // Catch: java.lang.Exception -> L64
            com.yfanads.android.core.BaseChanelAdapter r4 = (com.yfanads.android.core.BaseChanelAdapter) r4     // Catch: java.lang.Exception -> L64
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Exception -> L64
            com.yfanads.android.model.SdkSupplier r3 = (com.yfanads.android.model.SdkSupplier) r3     // Catch: java.lang.Exception -> L64
            r0.put(r4, r3)     // Catch: java.lang.Exception -> L64
            goto L7b
        L97:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r8.b
            r3.append(r4)
            java.lang.String r4 = " checkAllStrategyFromCache exception: "
            r3.append(r4)
            java.lang.String r1 = r1.getMessage()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            com.yfanads.android.utils.YFLog.error(r1)
            java.util.Iterator r9 = r9.iterator()
        Lb8:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto Le5
            java.lang.Object r1 = r9.next()
            com.yfanads.android.model.SdkSupplier r1 = (com.yfanads.android.model.SdkSupplier) r1
            if (r1 == 0) goto Lb8
            boolean r3 = r1.isFromCache()
            if (r3 == 0) goto Lb8
            com.yfanads.android.db.d r3 = com.yfanads.android.db.d.a.f12530a
            java.lang.String r4 = r1.getAdId()
            com.yfanads.android.core.BaseChanelAdapter r3 = r3.a(r4)
            if (r3 == 0) goto Lb8
            boolean r4 = r1.isTimeOut()
            if (r4 == 0) goto Le1
            r1.setAdStatus(r2)
        Le1:
            r0.put(r3, r1)
            goto Lb8
        Le5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.strategy.d.a(java.util.ArrayList):java.util.LinkedHashMap");
    }

    public static /* synthetic */ int a(Map.Entry entry, Map.Entry entry2) {
        SdkSupplier sdkSupplier = (SdkSupplier) entry.getValue();
        SdkSupplier sdkSupplier2 = (SdkSupplier) entry2.getValue();
        if (sdkSupplier == null && sdkSupplier2 == null) {
            return 0;
        }
        if (sdkSupplier == null) {
            return 1;
        }
        if (sdkSupplier2 == null) {
            return -1;
        }
        return Long.compare(sdkSupplier2.ecpm, sdkSupplier.ecpm);
    }

    public final void a(int i, int i2, String str, String str2) {
        boolean z = com.yfanads.android.upload.b.e;
        com.yfanads.android.upload.b bVar = b.a.f12572a;
        bVar.getClass();
        if (com.yfanads.android.upload.b.a(i)) {
            return;
        }
        EventData eventData = new EventData();
        eventData.eId = Util.getRandomUuid();
        eventData.eType = i;
        eventData.t = Util.getCurrentTime();
        eventData.aType = i2;
        eventData.rId = str;
        StrategyModel strategyModel = this.k;
        if (strategyModel != null) {
            eventData.adId = strategyModel.getAdId();
        }
        if (!TextUtils.isEmpty(str2)) {
            eventData.cd = str2;
        }
        bVar.a(eventData);
    }

    public final void a(String str, int i, int i2) {
        boolean z = com.yfanads.android.upload.b.e;
        com.yfanads.android.upload.b bVar = b.a.f12572a;
        bVar.getClass();
        if (com.yfanads.android.upload.b.a(i)) {
            return;
        }
        EventData eventData = new EventData();
        eventData.eId = Util.getRandomUuid();
        eventData.eType = i;
        eventData.t = Util.getCurrentTime();
        eventData.aType = i2;
        eventData.rId = str;
        StrategyModel strategyModel = this.k;
        if (strategyModel != null) {
            eventData.adId = strategyModel.getAdId();
        }
        try {
            bVar.b();
            bVar.f12571a.d(eventData);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a(boolean z, boolean z2) {
        try {
            YFLog.debug(this.b + " onTotalFailed ,isClearTimeout:" + z + " ,report:" + z2 + ",req:" + this.n);
            if (z) {
                c();
            }
            if (this.g == null) {
                this.g = YFAdError.parseErr(YFAdError.ERROR_DATA_NULL, "");
            }
            if (z2) {
                YFAdType yFAdType = this.j;
                int type = yFAdType != null ? yFAdType.getType() : YFAdType.NONE.getValue();
                a(YFAdsConst.ReportETypeValue.FLOW_PADDING_FAIL.getValue(), type, this.n, null);
                int value = YFAdsConst.ReportETypeValue.FLOW_PADDING_FAIL_RT.getValue();
                if (InitUtils.isRTReport(value)) {
                    a(this.n, value, type);
                }
            }
            a(this.g);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append(" onTotalFailed exception ");
            com.yfanads.android.core.f.a(e, sb);
        }
    }

    public final BaseChanelAdapter a(Integer num) {
        try {
            c.b bVar = this.o;
            BaseAdapterEvent a2 = bVar == null ? null : bVar.a();
            if (a2 == null) {
                YFLog.error(this.b + " loadNewAdapter adsSpotCallback is null, return.");
                return null;
            }
            return c.a(num, this.j, a2);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append(" initAdapter ");
            com.yfanads.android.core.f.a(e, sb);
            return null;
        }
    }

    public final void a(final YFAdError yFAdError) {
        StringBuilder sb = new StringBuilder("adapterDidFail ");
        sb.append(yFAdError != null ? yFAdError.msg : "");
        sb.append(" req:");
        com.yfanads.android.core.g.a(sb, this.n);
        YFUtil.switchMainThread("adapterDidFail", new BaseEnsureListener() { // from class: fl1
            @Override // com.yfanads.android.callback.BaseEnsureListener
            public final void ensure() {
                com.yfanads.android.strategy.d.this.b(yFAdError);
            }
        });
    }

    public final void a(BaseChanelAdapter baseChanelAdapter, SdkSupplier sdkSupplier) {
        try {
            YFLog.traceDebug("adapterDidSuccess " + sdkSupplier + "|req:" + this.n);
            if (baseChanelAdapter != null && baseChanelAdapter.getSDKSupplier() != null) {
                baseChanelAdapter.getSDKSupplier().setBidSuccess(true);
            }
            this.i = baseChanelAdapter;
            this.s = 0;
            if (sdkSupplier.ecpm > 0) {
                float factors = InitUtils.getFactors();
                if (factors == 0.0f) {
                    factors = 1.0f;
                }
                this.r = Math.round(sdkSupplier.ecpm * factors);
            }
            this.f = YFUtil.toInt(sdkSupplier.getAdnId(), -1);
            BaseAdListener baseAdListener = this.f12568a;
            if (baseAdListener != null) {
                baseAdListener.onAdSuccess();
            }
            if (baseChanelAdapter != null) {
                baseChanelAdapter.didSuccess();
            }
            try {
                AdsControlCallback adsControlCallback = this.x;
                if (adsControlCallback != null) {
                    adsControlCallback.loadResult(true);
                    this.x = null;
                }
            } catch (Exception e) {
                YFLog.error(this.b + " loadResult " + e.getMessage());
            }
            Util.EXECUTOR.submit(new Runnable() { // from class: ck1
                @Override // java.lang.Runnable
                public final void run() {
                    com.yfanads.android.strategy.d.this.i();
                }
            });
        } catch (Exception e2) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append(" adapterDidSuccess ");
            com.yfanads.android.core.f.a(e2, sb);
        }
    }

    public final void a(SdkSupplier sdkSupplier, boolean z) {
        if (sdkSupplier != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append(" bidding updateData = ");
            sb.append(sdkSupplier.ecpm);
            sb.append(" req:");
            com.yfanads.android.core.g.a(sb, this.n);
            boolean z2 = com.yfanads.android.upload.b.e;
            b.a.f12572a.a(sdkSupplier, YFAdsConst.ReportETypeValue.ADS_BIDDING_INTERRUPT_START.getValue(), "");
            List<SdkSupplier> sdkSupplierList = this.k.getSdkSupplierList();
            if (!sdkSupplierList.isEmpty()) {
                Iterator<SdkSupplier> it = sdkSupplierList.iterator();
                while (it.hasNext()) {
                    if (it.next().ecpm <= sdkSupplier.ecpm) {
                        it.remove();
                    }
                }
            }
            if (z) {
                if (!sdkSupplierList.isEmpty()) {
                    if (!sdkSupplierList.get(sdkSupplierList.size() - 1).isFromCache()) {
                        sdkSupplierList.add(sdkSupplier);
                    }
                } else {
                    sdkSupplierList.add(sdkSupplier);
                }
            }
            this.k.setSdkSupplierList(sdkSupplierList);
            b.a.f12572a.a(sdkSupplier, YFAdsConst.ReportETypeValue.ADS_BIDDING_INTERRUPT_END.getValue(), "");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.b);
            sb2.append(" bidding updateData ");
            sb2.append(this.k.getSdkSupplierList());
            sb2.append(" req:");
            com.yfanads.android.core.g.a(sb2, this.n);
        }
        if (z) {
            YFUtil.switchMainThread("onBiddingTotalSuccess", new tl1(this));
        }
    }

    public final void a(String str) {
        this.n = str;
    }
}
