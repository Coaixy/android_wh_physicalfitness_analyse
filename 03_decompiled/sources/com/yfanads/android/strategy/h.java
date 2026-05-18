package com.yfanads.android.strategy;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yfanads.android.callback.UnionSdkResultListener;
import com.yfanads.android.core.BaseChanelAdapter;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.model.StrategyModel;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFListUtils;
import com.yfanads.android.utils.YFLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class h extends a implements UnionSdkResultListener {
    public final ArrayList f;
    public final CopyOnWriteArrayList g;
    public final ConcurrentHashMap h;
    public final CopyOnWriteArrayList i;
    public final AtomicInteger j;
    public int k;
    public long l;

    public h(String str, StrategyModel strategyModel, ConcurrentHashMap concurrentHashMap, j jVar, String str2) {
        super(str, strategyModel, concurrentHashMap, jVar, str2);
        this.f = new ArrayList();
        this.g = new CopyOnWriteArrayList();
        this.h = new ConcurrentHashMap();
        this.i = new CopyOnWriteArrayList();
        this.j = new AtomicInteger(0);
        this.k = 0;
    }

    @Override // com.yfanads.android.strategy.a
    public final boolean a() {
        return a("TotalTimeout", this.i, false);
    }

    public final void c() {
        this.f.clear();
        this.i.clear();
        this.g.clear();
        this.h.clear();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:20|(2:22|(6:63|64|(3:66|(1:68)|69)(1:72)|70|71|39))(1:74)|27|(5:29|(2:30|(2:32|(2:35|36)(1:34)))|37|38|39)|40|41|(1:43)(2:52|(1:54)(3:55|(1:57)|58))|44|(1:47)|48|(1:50)|51|37|38|39|18) */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0207, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x024a, code lost:
    
        r0.printStackTrace();
        r0 = new com.yfanads.android.core.j(r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.strategy.h.d():void");
    }

    @Override // com.yfanads.android.callback.UnionSdkResultListener
    public final void onResultFailed(BaseChanelAdapter baseChanelAdapter, YFAdError yFAdError) {
        boolean a2;
        CopyOnWriteArrayList copyOnWriteArrayList = this.i;
        SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
        String str = "load fail bt_" + this.k + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + sDKSupplier + "|t_" + baseChanelAdapter.getLogTime() + "|ec_" + yFAdError.code + "|em_" + yFAdError.msg + " req:" + this.e;
        YFLog.traceDebug("runParallel " + str);
        YFLog.high(this.f12564a + "onParallelResultFailed " + str);
        if (this.c.isTotalTimeout()) {
            com.yfanads.android.core.e.a(new StringBuilder(), this.f12564a, "onParallelResultFailed is timeout, return.");
            return;
        }
        copyOnWriteArrayList.add(baseChanelAdapter);
        if (sDKSupplier != null) {
            this.g.add(Integer.valueOf(sDKSupplier.index));
        }
        YFLog.high(this.f12564a + " onParallelResultFailed size = " + copyOnWriteArrayList.size() + " , " + this.f.size());
        if (this.i.size() != this.f.size()) {
            if (this.j.get() == -99) {
                return;
            }
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                SdkSupplier sdkSupplier = (SdkSupplier) it.next();
                if (sdkSupplier != null && !this.g.contains(Integer.valueOf(sdkSupplier.index))) {
                    int i = sdkSupplier.index;
                    this.j.set(i);
                    BaseChanelAdapter baseChanelAdapter2 = (BaseChanelAdapter) this.h.get(Integer.valueOf(i));
                    if (baseChanelAdapter2 != null) {
                        a(baseChanelAdapter2, true);
                        com.yfanads.android.core.e.a(new StringBuilder(), this.f12564a, "findShowAdapterIndex in successMap ");
                    }
                    YFLog.high(this.f12564a + " findShowAdapterIndex update showIndex " + sdkSupplier.index);
                    return;
                }
            }
            return;
        }
        StringBuilder sb = new StringBuilder("runParallel callback in batch ");
        sb.append(this.k);
        sb.append(" end t_");
        sb.append(System.currentTimeMillis() - this.l);
        sb.append(" req:");
        com.yfanads.android.core.g.a(sb, this.e);
        synchronized (this) {
            a2 = a("onParallelResultFailed", copyOnWriteArrayList, true);
        }
        if (a2) {
            YFLog.high(this.f12564a + " onParallelResultFailed has one show, return.");
            c();
            return;
        }
        if (this.f.size() != this.c.getParallelCnt()) {
            c();
            j jVar = this.b;
            if (jVar != null) {
                YFAdError parseErr = YFAdError.parseErr(YFAdError.ERROR_DATA_NULL);
                d dVar = (d) jVar;
                if (dVar.g != null) {
                    dVar.g = parseErr;
                }
                ((d) this.b).m();
                return;
            }
            return;
        }
        com.yfanads.android.core.e.a(new StringBuilder(), this.f12564a, "onParallelResultFailed start parallelSuppliers");
        if (!this.c.isSdkSupplierEmpty()) {
            YFLog.traceDebug("runParallel next batch req:" + this.e);
            d();
            return;
        }
        c();
        j jVar2 = this.b;
        if (jVar2 != null) {
            YFAdError parseErr2 = YFAdError.parseErr(YFAdError.ERROR_DATA_NULL);
            d dVar2 = (d) jVar2;
            if (dVar2.g != null) {
                dVar2.g = parseErr2;
            }
            ((d) this.b).m();
        }
    }

    @Override // com.yfanads.android.callback.UnionSdkResultListener
    public final void onResultSuccess(BaseChanelAdapter baseChanelAdapter) {
        boolean a2;
        CopyOnWriteArrayList copyOnWriteArrayList = this.i;
        boolean isTotalTimeout = this.c.isTotalTimeout();
        SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
        String str = "load success bt_" + this.k + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + sDKSupplier + "|t_" + baseChanelAdapter.getLogTime() + " req:" + this.e;
        YFLog.traceDebug("runParallel " + str);
        YFLog.high(this.f12564a + " onParallelResultSuccess " + str);
        if (isTotalTimeout) {
            com.yfanads.android.core.h.a(new StringBuilder(), this.f12564a, "onParallelResultSuccess is timeout, return.");
            return;
        }
        copyOnWriteArrayList.add(baseChanelAdapter);
        if (sDKSupplier != null) {
            this.h.put(Integer.valueOf(sDKSupplier.index), baseChanelAdapter);
        }
        YFLog.high(this.f12564a + " onParallelResultSuccess size = " + copyOnWriteArrayList.size() + " , " + this.f.size());
        if (sDKSupplier != null && sDKSupplier.index == this.j.get()) {
            YFLog.high(this.f12564a + " onParallelResultSuccess, showChannelAdapter showIndex = " + sDKSupplier.index);
            a(baseChanelAdapter, true);
        }
        if (this.i.size() == this.f.size()) {
            StringBuilder sb = new StringBuilder("runParallel callback in batch ");
            sb.append(this.k);
            sb.append(" end t_");
            sb.append(System.currentTimeMillis() - this.l);
            sb.append(" req:");
            com.yfanads.android.core.g.a(sb, this.e);
            synchronized (this) {
                a2 = a("onParallelResultSuccess", copyOnWriteArrayList, true);
            }
            YFLog.high(this.f12564a + " onParallelResultSuccess  showChannelAdapter = " + a2);
            c();
        }
    }

    @Override // com.yfanads.android.callback.UnionSdkResultListener
    public final void onTimeoutSuccess(BaseChanelAdapter baseChanelAdapter) {
        YFLog.debug(this.f12564a + "onTimeoutSuccess " + baseChanelAdapter);
    }

    public final synchronized boolean a(String str, CopyOnWriteArrayList copyOnWriteArrayList, boolean z) {
        try {
            LinkedList linkedList = new LinkedList();
            Iterator it = copyOnWriteArrayList.iterator();
            BaseChanelAdapter baseChanelAdapter = null;
            while (it.hasNext()) {
                BaseChanelAdapter baseChanelAdapter2 = (BaseChanelAdapter) it.next();
                SdkSupplier sDKSupplier = baseChanelAdapter2.getSDKSupplier();
                if (sDKSupplier != null && sDKSupplier.isLoadSuccess()) {
                    if (baseChanelAdapter2.isSupportCache()) {
                        linkedList.add(baseChanelAdapter2);
                    }
                    if (baseChanelAdapter == null || baseChanelAdapter.getSDKSupplier().ecpm < baseChanelAdapter2.getSDKSupplier().ecpm) {
                        baseChanelAdapter = baseChanelAdapter2;
                    }
                }
            }
            if (baseChanelAdapter != null && baseChanelAdapter.isSupportCache()) {
                linkedList.remove(baseChanelAdapter);
            }
            if (baseChanelAdapter == null) {
                YFLog.high(this.f12564a + str + " has not show adapter");
                a(str, linkedList);
                return false;
            }
            if (baseChanelAdapter.getSDKSupplier() != null && this.j.get() == -99) {
                YFLog.high(this.f12564a + str + " show adapter is show, return.");
                a(str, linkedList);
                return true;
            }
            YFLog.high(this.f12564a + str + ", show all index = " + baseChanelAdapter.getSDKSupplier().index);
            a(baseChanelAdapter, z);
            a(str, linkedList);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(BaseChanelAdapter baseChanelAdapter, boolean z) {
        j jVar;
        if (z && (jVar = this.b) != null) {
            ((d) jVar).c();
        }
        this.j.set(-99);
        SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
        StringBuilder sb = new StringBuilder("runParallel find ");
        sb.append(sDKSupplier);
        sb.append("|t_");
        sb.append(System.currentTimeMillis() - this.l);
        sb.append(" req:");
        com.yfanads.android.core.g.a(sb, this.e);
        j jVar2 = this.b;
        if (jVar2 != null) {
            ((d) jVar2).a(baseChanelAdapter, sDKSupplier);
        }
        baseChanelAdapter.reportSdk(YFAdsConst.ReportETypeValue.FLOW_PADDING.getValue());
        int value = YFAdsConst.ReportETypeValue.FLOW_PADDING_RT.getValue();
        if (InitUtils.isRTReport(value)) {
            baseChanelAdapter.reportSdk(value, true);
        }
    }

    public final void a(String str, LinkedList linkedList) {
        if (YFListUtils.isEmpty(linkedList)) {
            YFLog.high(this.f12564a + str + " addToCache empty");
            return;
        }
        StrategyModel strategyModel = this.c;
        if (strategyModel != null && strategyModel.getCacheMax() <= 0) {
            com.yfanads.android.core.e.a(new StringBuilder(), this.f12564a, " addCache cacheMax is zero, return.");
            return;
        }
        YFLog.high(this.f12564a + str + " addToCache ");
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            BaseChanelAdapter baseChanelAdapter = (BaseChanelAdapter) it.next();
            a(baseChanelAdapter, baseChanelAdapter.getSDKSupplier());
        }
    }
}
