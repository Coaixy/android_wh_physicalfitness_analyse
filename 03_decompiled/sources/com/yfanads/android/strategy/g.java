package com.yfanads.android.strategy;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.yfanads.android.callback.UnionSdkResultListener;
import com.yfanads.android.core.BaseChanelAdapter;
import com.yfanads.android.core.c;
import com.yfanads.android.db.d;
import com.yfanads.android.libs.utils.NamedThreadFactory;
import com.yfanads.android.model.SdkSupplier;
import com.yfanads.android.model.StrategyModel;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.upload.b;
import com.yfanads.android.utils.InitUtils;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFListUtils;
import com.yfanads.android.utils.YFLog;
import defpackage.uo1;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class g extends a implements UnionSdkResultListener {
    public static final int z = Runtime.getRuntime().availableProcessors();
    public final CopyOnWriteArrayList f;
    public final CopyOnWriteArrayList g;
    public BaseChanelAdapter h;
    public BaseChanelAdapter i;
    public final CopyOnWriteArrayList j;
    public final CopyOnWriteArrayList k;
    public final AtomicInteger l;
    public String m;
    public boolean n;
    public final CopyOnWriteArraySet o;
    public final ConcurrentHashMap p;
    public long q;
    public String r;
    public int s;
    public ThreadPoolExecutor t;
    public final AtomicInteger u;
    public final AtomicBoolean v;
    public final AtomicBoolean w;
    public final AtomicBoolean x;
    public final int y;

    public g(String str, StrategyModel strategyModel, ConcurrentHashMap concurrentHashMap, j jVar, String str2) {
        super(str, strategyModel, concurrentHashMap, jVar, str2);
        this.f = new CopyOnWriteArrayList();
        this.g = new CopyOnWriteArrayList();
        this.j = new CopyOnWriteArrayList();
        this.k = new CopyOnWriteArrayList();
        this.l = new AtomicInteger(0);
        this.o = new CopyOnWriteArraySet();
        this.p = new ConcurrentHashMap();
        this.w = new AtomicBoolean(false);
        this.x = new AtomicBoolean(false);
        this.u = new AtomicInteger(0);
        this.v = new AtomicBoolean(false);
        this.y = strategyModel.getParallelCnt();
    }

    public final boolean a(String str, SdkSupplier sdkSupplier) {
        BaseChanelAdapter a2 = d.a.f12530a.a(sdkSupplier.getAdId());
        if (a2 != null && sdkSupplier.isFromCache()) {
            SdkSupplier sDKSupplier = a2.getSDKSupplier();
            sDKSupplier.setFromCache(true);
            YFLog.high("CrossBPStrategyControl " + this.f12564a + PPSLabelView.Code + str + " hit [cache], show " + a2.tag + " , " + sDKSupplier);
            j jVar = this.b;
            if (jVar != null) {
                c.b bVar = ((d) jVar).o;
                a2.setAdsSpotListener(bVar == null ? null : bVar.a());
                if (sDKSupplier.isTimeOut()) {
                    YFLog.debug("CrossBPStrategyControl " + this.f12564a + PPSLabelView.Code + str + " hit [cache], but is timeout, change status to success.");
                    sDKSupplier.setAdStatus(1);
                }
                a2.resetCallBack();
                a2.setUnionSdkResultListener(this);
                a2.handleSucceed(false);
                return true;
            }
            YFLog.error("CrossBPStrategyControl " + this.f12564a + PPSLabelView.Code + str + " hit [cache], but strategyListener is null");
        }
        return false;
    }

    public final boolean b(String str, boolean z2) {
        if (!this.v.get()) {
            return a(str, h() ? this.h : this.i, z2);
        }
        com.yfanads.android.core.d.a(new StringBuilder("CrossBPStrategyControl "), this.f12564a, " maxAdapterToShow: already completed");
        return true;
    }

    public final BaseChanelAdapter c() {
        BaseChanelAdapter baseChanelAdapter = null;
        if (YFListUtils.isEmpty(this.j)) {
            return null;
        }
        Iterator it = this.j.iterator();
        long j = Long.MIN_VALUE;
        while (it.hasNext()) {
            BaseChanelAdapter baseChanelAdapter2 = (BaseChanelAdapter) it.next();
            SdkSupplier sDKSupplier = baseChanelAdapter2.getSDKSupplier();
            if (sDKSupplier != null) {
                long j2 = sDKSupplier.ecpm;
                if (j2 > j) {
                    baseChanelAdapter = baseChanelAdapter2;
                    j = j2;
                }
            }
        }
        return baseChanelAdapter;
    }

    public final void d() {
        int i;
        do {
            try {
                i = this.u.get();
                if (i < this.g.size() && !this.w.get() && !this.v.get()) {
                }
                YFLog.debug("CrossBPStrategyControl " + this.f12564a + " idx  " + i + " ,mParallelList.size() " + this.g.size() + " ,isCompleted " + this.v.get() + " ,isisParallelCompleted " + this.w.get() + " return.");
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        } while (!this.u.compareAndSet(i, i + 1));
        SdkSupplier sdkSupplier = (SdkSupplier) this.g.get(i);
        BaseChanelAdapter baseChanelAdapter = this.h;
        if (baseChanelAdapter != null && baseChanelAdapter.getEcpm() >= sdkSupplier.ecpm) {
            this.x.set(true);
            YFLog.debug("CrossBPStrategyControl " + this.f12564a + " idx  " + i + " ,mParallelList.size() " + this.g.size() + " ,maxBiddingAdapter.p_" + this.h.getEcpm() + " ,supplier.p_" + sdkSupplier.ecpm + " return.");
            return;
        }
        if (sdkSupplier.isFromCache() && a("parallel", sdkSupplier)) {
            YFLog.high("CrossBPStrategyControl " + this.f12564a + " adapter load parallel with [cache] " + sdkSupplier);
            return;
        }
        int adnIdValue = sdkSupplier.getAdnIdValue();
        List<BaseChanelAdapter> list = this.d.get(Integer.valueOf(adnIdValue));
        BaseChanelAdapter a2 = a(sdkSupplier, adnIdValue);
        if (!(a2 instanceof com.yfanads.android.core.j) && list != null) {
            list.add(a2);
            this.d.put(Integer.valueOf(adnIdValue), list);
        }
        a2.setUnionSdkResultListener(this);
        YFLog.traceDebug("CrossBPStrategyControl  runParallel load supplier " + sdkSupplier + "|hs_" + a2.hashCode() + " req:" + this.e);
        j jVar = this.b;
        a2.loadOnly(jVar != null ? ((d) jVar).f() : null);
    }

    public final boolean e() {
        BaseChanelAdapter baseChanelAdapter = this.h;
        if (baseChanelAdapter == null) {
            return false;
        }
        long ecpm = baseChanelAdapter.getEcpm();
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            SdkSupplier sdkSupplier = (SdkSupplier) it.next();
            if (!this.o.contains(Integer.valueOf(sdkSupplier.position))) {
                long j = sdkSupplier.ecpm;
                BaseChanelAdapter baseChanelAdapter2 = (BaseChanelAdapter) this.p.get(Integer.valueOf(sdkSupplier.position));
                if (baseChanelAdapter2 != null) {
                    j = baseChanelAdapter2.getEcpm();
                }
                if (j > ecpm) {
                    YFLog.debug("CrossBPStrategyControl isBiddingHigh: NOT HIGHEST");
                    return false;
                }
            }
        }
        YFLog.debug("CrossBPStrategyControl isBiddingHigh: HIGHEST");
        return true;
    }

    public final boolean f() {
        return this.s == this.f.size();
    }

    public final boolean g() {
        YFLog.debug("CrossBPStrategyControl isPSOver " + this.l.get() + " mParallelList.size() " + this.g.size() + " failList.size() " + this.o.size() + " pSucLoad.size() " + this.j.size());
        return this.j.size() + this.o.size() >= this.g.size();
    }

    public final boolean h() {
        if (this.h == null) {
            return false;
        }
        if (this.i == null) {
            return true;
        }
        YFLog.debug("CrossBPStrategyControl isShowBidding bp_" + this.h.getEcpm() + " pp_" + this.i.getEcpm());
        return this.h.getEcpm() >= this.i.getEcpm();
    }

    public final void i() {
        List<BaseChanelAdapter> list;
        if (this.c == null) {
            YFLog.error("CrossBPStrategyControl  runStrategy but mStrategyModel is null, return.");
            return;
        }
        this.q = System.currentTimeMillis();
        this.r = Thread.currentThread().getName();
        if (this.c.hasBiddingList()) {
            StringBuilder sb = new StringBuilder("CrossBPStrategyControl runBidding start in ");
            sb.append(this.r);
            sb.append(" req:");
            com.yfanads.android.core.g.a(sb, this.e);
            this.f.clear();
            this.k.clear();
            this.s = 0;
            this.f.addAll(this.c.getBiddingList());
            if (YFListUtils.isEmpty(this.f)) {
                com.yfanads.android.core.h.a(new StringBuilder("CrossBPStrategyControl "), this.f12564a, " runBidding, suppliers or parallel is empty, return.");
            } else {
                YFLog.debug("CrossBPStrategyControl " + this.f12564a + " runBidding size = " + this.f.size() + " , start ");
                Iterator it = this.f.iterator();
                while (it.hasNext()) {
                    SdkSupplier sdkSupplier = (SdkSupplier) it.next();
                    try {
                        int adnIdValue = sdkSupplier.getAdnIdValue();
                        BaseChanelAdapter a2 = a(sdkSupplier, adnIdValue);
                        if (sdkSupplier.isFromCache() && a("bidding", sdkSupplier)) {
                            YFLog.high("CrossBPStrategyControl " + this.f12564a + " adapter load bidding with [cache] " + sdkSupplier);
                        } else {
                            if (!(a2 instanceof com.yfanads.android.core.j) && (list = this.d.get(Integer.valueOf(adnIdValue))) != null) {
                                list.add(a2);
                                this.d.put(Integer.valueOf(adnIdValue), list);
                            }
                            a2.setUnionSdkResultListener(this);
                            YFLog.traceDebug("CrossBPStrategyControl runBidding load " + sdkSupplier + "|hs_" + a2.hashCode() + " req:" + this.e);
                            j jVar = this.b;
                            a2.loadOnly(jVar != null ? ((d) jVar).f() : null);
                        }
                    } catch (Exception e) {
                        com.yfanads.android.core.f.a(e, new StringBuilder("CrossBPStrategyControl handleBiddingRequest error: "));
                    }
                }
            }
        }
        if (this.c.hasSdkSupplier()) {
            j();
        } else {
            this.w.set(true);
            YFLog.debug("CrossBPStrategyControl  runStrategy but sdkSupplier is empty, return.");
        }
    }

    public final void j() {
        StringBuilder sb = new StringBuilder("CrossBPStrategyControl  runParallel start in thread:");
        sb.append(this.r);
        sb.append(" req:");
        com.yfanads.android.core.g.a(sb, this.e);
        this.g.clear();
        this.j.clear();
        this.p.clear();
        this.o.clear();
        this.u.set(0);
        this.l.set(0);
        this.g.addAll(this.c.getSdkSupplierList());
        if (YFListUtils.isEmpty(this.c.getSdkSupplierList()) || YFListUtils.isEmpty(this.g)) {
            if (this.h == null || !b("startParallel has bidding", true)) {
                com.yfanads.android.core.h.a(new StringBuilder("CrossBPStrategyControl "), this.f12564a, " runParallel, suppliers or parallel is empty, return.");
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
            return;
        }
        if (this.c.isTotalTimeout()) {
            com.yfanads.android.core.h.a(new StringBuilder("CrossBPStrategyControl "), this.f12564a, "runParallel is timeout, return.");
            return;
        }
        int i = ((SdkSupplier) this.g.get(0)).position;
        this.l.set(i);
        YFLog.debug("CrossBPStrategyControl " + this.f12564a + " setMaxEcpmShowIndex " + i);
        YFLog.high("CrossBPStrategyControl " + this.f12564a + " runParallel size = " + this.g.size() + " , start");
        try {
            ThreadPoolExecutor threadPoolExecutor = this.t;
            if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown()) {
                this.t.shutdownNow();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int min = Math.min(this.y + 2, z * 2);
        int max = Math.max(min + 5, 20);
        this.t = new ThreadPoolExecutor(min, max, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(16), new NamedThreadFactory("Waterfall"), new ThreadPoolExecutor.CallerRunsPolicy());
        YFLog.debug("CrossBPStrategyControl Waterfall executor initialized: core=" + min + ", max=" + max);
        for (int i2 = 0; i2 < Math.min(this.y, this.g.size()); i2++) {
            this.t.execute(new uo1(this));
        }
    }

    public final void k() {
        try {
            int i = this.u.get();
            if (a(i < this.g.size() ? (SdkSupplier) this.g.get(i) : null)) {
                return;
            }
            YFLog.debug("CrossBPStrategyControl onParallelFail 补位. currentIndex " + this.u);
            this.t.execute(new uo1(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.yfanads.android.callback.UnionSdkResultListener
    public final void onResultFailed(BaseChanelAdapter baseChanelAdapter, YFAdError yFAdError) {
        BaseChanelAdapter c;
        SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
        StringBuilder sb = new StringBuilder("CrossBPStrategyControl runBPStrategy load fail supplier ");
        sb.append(sDKSupplier);
        sb.append("|t_");
        sb.append(baseChanelAdapter.getLogTime());
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(yFAdError.toString());
        sb.append(" req:");
        com.yfanads.android.core.g.a(sb, this.e);
        if (sDKSupplier == null) {
            return;
        }
        if (this.c.isTotalTimeout()) {
            com.yfanads.android.core.h.a(new StringBuilder("CrossBPStrategyControl "), this.f12564a, "onBPResultFailed is timeout, return.");
            return;
        }
        if (sDKSupplier.isBidding()) {
            this.s++;
            YFLog.debug("CrossBPStrategyControl onBiddingFail: " + this.f12564a + " count=" + this.s + "/" + this.f.size() + " supplier " + sDKSupplier);
            if (f()) {
                if (this.i != null) {
                    a("onBiddingFail:hasMaxParallel", b(this.f12564a + " onBiddingFail:有最高并行广告", true));
                    return;
                }
                if (e()) {
                    a("onBiddingFail:isBiddingHigh", b(this.f12564a + " onBiddingFail:竞价广告最高", true));
                    return;
                }
                if (!this.c.hasSdkSupplier() && !this.w.get()) {
                    this.w.set(true);
                }
                YFLog.warn("CrossBPStrategyControl onBiddingFail: " + this.f12564a + " 无可展示广告 isParallelCompleted " + this.w.get());
                if (this.w.get()) {
                    a("onBiddingFail:bd&wf all over.", b(this.f12564a + " onBiddingFail:无可展示广告", true));
                    return;
                }
                return;
            }
            return;
        }
        if (this.w.get()) {
            YFLog.debug("CrossBPStrategyControl onParallelFail hasParallelCompleted, return.");
            return;
        }
        if (this.v.get()) {
            YFLog.debug("CrossBPStrategyControl onParallelFail hasCompleted, return.");
            return;
        }
        int i = sDKSupplier.position;
        this.o.add(Integer.valueOf(i));
        if (i == this.l.get()) {
            this.l.getAndIncrement();
            YFLog.debug("CrossBPStrategyControl onParallelFail. -- record new maxEcpmIndex=" + this.l.get() + " fail position " + i + " failList " + this.o.size());
        }
        if (!this.g.isEmpty() && !this.o.isEmpty()) {
            int i2 = this.l.get();
            CopyOnWriteArrayList copyOnWriteArrayList = this.g;
            int i3 = ((SdkSupplier) copyOnWriteArrayList.get(copyOnWriteArrayList.size() - 1)).position;
            YFLog.debug("CrossBPStrategyControl onParallelFail. update before maxEcpmIndex=" + i2 + " lastPos " + i3 + " failList " + this.o.size());
            while (i2 < i3 && this.o.contains(Integer.valueOf(i2))) {
                i2++;
            }
            this.l.set(i2);
            YFLog.debug("CrossBPStrategyControl onParallelFail. update after maxEcpmIndex=" + i2);
        }
        if (a("onParallelFail.successAds maxEcpmIndex=", " onParallelFail show index ", (SdkSupplier) null)) {
            YFLog.debug("CrossBPStrategyControl onParallelFail. -- hasFindCBPStrategyMax=" + this.l.get());
            return;
        }
        if (g()) {
            YFLog.debug("CrossBPStrategyControl onParallelFail. maxEcpmIndex=" + this.l.get() + " all ps over ");
            this.w.set(true);
            if (this.i == null && (!YFListUtils.isEmpty(this.j)) && (c = c()) != null) {
                this.i = c;
            }
            if (f()) {
                a("onParallelFail has max parallel show", b(this.f12564a + " onParallelFail bidding over and has max parallel", true));
                return;
            }
            return;
        }
        if (sDKSupplier.position == this.l.get()) {
            YFLog.debug("CrossBPStrategyControl onParallelFail. maxEcpmIndex=" + this.l.get() + " supplier.position == maxEcpmIndex.get() ");
            boolean z2 = this.i == null;
            Iterator it = this.g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    YFLog.warn("CrossBPStrategyControl " + this.f12564a + " findShowAdapterIndex: all positions failed");
                    break;
                }
                SdkSupplier sdkSupplier = (SdkSupplier) it.next();
                if (sdkSupplier != null) {
                    int i4 = sdkSupplier.position;
                    if (!this.o.contains(Integer.valueOf(i4))) {
                        this.l.set(i4);
                        YFLog.debug("CrossBPStrategyControl " + this.f12564a + " setMaxEcpmShowIndex " + i4);
                        BaseChanelAdapter baseChanelAdapter2 = (BaseChanelAdapter) this.p.get(Integer.valueOf(i4));
                        if (baseChanelAdapter2 != null && z2) {
                            this.i = baseChanelAdapter2;
                        }
                        YFLog.high("CrossBPStrategyControl " + this.f12564a + " findShowAdapterIndex update showIndex " + i4);
                    }
                }
            }
            if (f() && this.i != null) {
                boolean b = b(this.f12564a + " onParallelFail bidding over and index " + sDKSupplier.index + " fail", true);
                StringBuilder sb2 = new StringBuilder(" onParallelFail bidding over and index ");
                sb2.append(sDKSupplier.index);
                sb2.append(" fail");
                a(sb2.toString(), b);
            }
        } else if (f() && e()) {
            a(this.f12564a + " onParallelFail bidding higher other parallel", b(this.f12564a + " onParallelFail bidding higher other parallel", true));
        }
        if (this.x.get()) {
            YFLog.error("CrossBPStrategyControl onParallelFail. - isBiddingIntercept, return.");
        } else {
            k();
        }
    }

    @Override // com.yfanads.android.callback.UnionSdkResultListener
    public final void onResultSuccess(BaseChanelAdapter baseChanelAdapter) {
        BaseChanelAdapter c;
        if (baseChanelAdapter == null) {
            YFLog.error("CrossBPStrategyControl onCBPResultSuccess called with null adapter");
            return;
        }
        boolean isTotalTimeout = this.c.isTotalTimeout();
        SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
        StringBuilder sb = new StringBuilder("CrossBPStrategyControl runBPStrategy load success supplier ");
        sb.append(sDKSupplier);
        sb.append("|t_");
        sb.append(baseChanelAdapter.getLogTime());
        sb.append(" req:");
        com.yfanads.android.core.g.a(sb, this.e);
        if (sDKSupplier == null) {
            return;
        }
        if (isTotalTimeout) {
            com.yfanads.android.core.h.a(new StringBuilder("CrossBPStrategyControl "), this.f12564a, "onBPResultSuccess is timeout, return.");
            return;
        }
        if (sDKSupplier.isBidding()) {
            this.s++;
            if (sDKSupplier.isOverPrice()) {
                boolean z2 = com.yfanads.android.upload.b.e;
                b.a.f12572a.a(sDKSupplier, YFAdsConst.ReportETypeValue.BIDDING_HIGHER.getValue(), "");
                BaseChanelAdapter baseChanelAdapter2 = this.h;
                if (baseChanelAdapter2 == null || sDKSupplier.ecpm > baseChanelAdapter2.getEcpm()) {
                    this.h = baseChanelAdapter;
                }
            } else {
                com.yfanads.android.core.e.a(new StringBuilder("CrossBPStrategyControl "), this.f12564a, " Bidding ecpm is too low, skip.");
                boolean z3 = com.yfanads.android.upload.b.e;
                b.a.f12572a.a(sDKSupplier, YFAdsConst.ReportETypeValue.BIDDING_LOWER.getValue(), "");
            }
            this.k.add(baseChanelAdapter);
            YFLog.debug("CrossBPStrategyControl onBiddingSuccess: " + this.f12564a + " count=" + this.s + "/" + this.f.size() + " supplier " + sDKSupplier);
            if (f()) {
                if (this.i != null) {
                    a("onBiddingSuccess has maxParallel show", b(this.f12564a + " onBiddingSuccess bidding over and has max parallel.", true));
                    return;
                }
                if (e()) {
                    a("onBiddingSuccess is biddingHigh show", b(this.f12564a + " onBiddingSuccess bidding higher other parallel.", true));
                    return;
                }
                if (this.w.get()) {
                    a("onBiddingSuccess bidding over and no maxParallel show", b(this.f12564a + " onBiddingSuccess bidding over and no max parallel.", true));
                    return;
                }
                return;
            }
            return;
        }
        if (this.w.get()) {
            YFLog.debug("CrossBPStrategyControl onParallelSuccess hasParallelCompleted, return.");
        } else {
            if (!this.v.get()) {
                if (a("onParallelSuccess.successAds maxEcpmIndex=", " onParallelSuccess show index - ", sDKSupplier)) {
                    YFLog.error("CrossBPStrategyControl onParallelSuccess checkSuccessListForCurrentIndex, return.");
                    return;
                }
                if (sDKSupplier.position == this.l.get()) {
                    this.w.set(true);
                }
                if (this.w.get()) {
                    this.j.add(baseChanelAdapter);
                    this.p.put(Integer.valueOf(sDKSupplier.position), baseChanelAdapter);
                    this.i = baseChanelAdapter;
                    if (f()) {
                        a(this.f12564a + " onParallelSuccess show index -- " + sDKSupplier.index + ", and bidding over.", a(this.f12564a + " onParallelSuccess show index -- " + sDKSupplier.index + ", and bidding over.", h() ? this.h : this.i, true));
                    }
                } else {
                    YFLog.debug("CrossBPStrategyControl isHighPrioritySuccess maxEcpmIndex=" + this.l.get() + " supplier.index " + sDKSupplier.index);
                    if (sDKSupplier.index > this.l.get()) {
                        YFLog.debug("CrossBPStrategyControl onParallelSuccess maxEcpmIndex=" + this.l.get() + ",supplier.index " + sDKSupplier.index + " adapter " + baseChanelAdapter + " 存到已成功列表里.");
                        this.j.add(baseChanelAdapter);
                        this.p.put(Integer.valueOf(sDKSupplier.position), baseChanelAdapter);
                    }
                }
                if (!g()) {
                    if (f() && e()) {
                        a("onParallelSuccess bidding higher other parallel", b(this.f12564a + " onParallelSuccess bidding higher other parallel", true));
                        return;
                    }
                    return;
                }
                if (this.i == null && (!YFListUtils.isEmpty(this.j)) && (c = c()) != null) {
                    this.i = c;
                }
                if (f()) {
                    a("onParallelSuccess call pb over", b(this.f12564a + " onParallelSuccess call parallel and bidding both over", true));
                    return;
                }
                return;
            }
            YFLog.debug("CrossBPStrategyControl onParallelSuccess hasCompleted, return.");
        }
        if (!TextUtils.isEmpty(this.m) && sDKSupplier.getPotId() != null && this.m.equals(sDKSupplier.getPotId())) {
            YFLog.debug("CrossBPStrategyControl onParallelSuccess add [cache] this channelAdapter is showPotId, return ");
            return;
        }
        StrategyModel strategyModel = this.c;
        int cacheMax = strategyModel != null ? strategyModel.getCacheMax() : 0;
        if (cacheMax > 0) {
            a(baseChanelAdapter, sDKSupplier);
            return;
        }
        YFLog.high("CrossBPStrategyControl onParallelSuccess [cache] addToCache " + this.f12564a + " addToCache fail, It's cacheMax " + cacheMax);
        this.n = true;
    }

    @Override // com.yfanads.android.callback.UnionSdkResultListener
    public final void onTimeoutSuccess(BaseChanelAdapter baseChanelAdapter) {
        YFLog.debug(this.f12564a + "[cache] onTimeoutSuccess " + baseChanelAdapter);
        SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
        if (!TextUtils.isEmpty(this.m) && this.m.equals(sDKSupplier.getPotId())) {
            com.yfanads.android.core.d.a(new StringBuilder("CrossBPStrategyControl [cache] onTimeoutSuccess "), this.f12564a, " this channelAdapter is showPotId, return ");
            return;
        }
        if (baseChanelAdapter.isSupportCache() && !this.c.isTotalTimeout()) {
            a(baseChanelAdapter, sDKSupplier);
            return;
        }
        YFLog.debug("CrossBPStrategyControl " + this.f12564a + "[cache] onTimeoutSuccess this channelAdapter is not support cache or isTotalTimeout:" + this.c.isTotalTimeout() + " ,return ");
    }

    @Override // com.yfanads.android.strategy.a
    public final void b() {
        YFLog.debug("CrossBPStrategyControl destroy");
        try {
            YFLog.debug("CrossBPStrategyControl shutdown When the bidding&wf ends, terminate the thread");
            this.v.set(true);
            ThreadPoolExecutor threadPoolExecutor = this.t;
            if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown()) {
                this.t.shutdownNow();
            }
            this.t = null;
            this.f.clear();
            this.g.clear();
            this.j.clear();
            this.k.clear();
            this.o.clear();
            this.p.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final BaseChanelAdapter a(SdkSupplier sdkSupplier, int i) {
        try {
            j jVar = this.b;
            if (jVar == null) {
                YFLog.error("CrossBPStrategyControl " + i + " strategyListener is null");
                return new com.yfanads.android.core.j(sdkSupplier);
            }
            BaseChanelAdapter a2 = ((d) jVar).a(Integer.valueOf(i));
            if (a2 == null) {
                YFLog.error("CrossBPStrategyControl " + i + " adapter is null");
                return new com.yfanads.android.core.j(sdkSupplier);
            }
            StrategyModel strategyModel = this.c;
            if (strategyModel != null) {
                sdkSupplier.setCacheTimeout(strategyModel.getCacheTimeout());
                sdkSupplier.setCType(this.c.getCType());
            }
            sdkSupplier.setWaterfallTime();
            a2.setSDKSupplier(sdkSupplier);
            return a2;
        } catch (Exception e) {
            e.printStackTrace();
            return new com.yfanads.android.core.j(sdkSupplier);
        }
    }

    public final boolean a(String str, BaseChanelAdapter baseChanelAdapter, boolean z2) {
        com.yfanads.android.db.d dVar;
        SdkSupplier a2;
        BaseChanelAdapter a3;
        j jVar;
        if (!z2) {
            com.yfanads.android.db.d dVar2 = d.a.f12530a;
            SdkSupplier a4 = dVar2.a(this.e, this.c.getAdId());
            if (a4 != null) {
                BaseChanelAdapter a5 = dVar2.a(a4.getAdId());
                if (a5 == null) {
                    YFLog.debug("CrossBPStrategyControl Cached adapter is null for adId: " + a4.getAdId());
                } else {
                    if (baseChanelAdapter == null || a5.getEcpm() >= baseChanelAdapter.getEcpm()) {
                        a5.resetCallBack();
                        YFLog.debug("CrossBPStrategyControl Using cached adapter with higher eCPM: " + a5.getEcpm());
                        baseChanelAdapter = a5;
                    }
                    SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
                    if (sDKSupplier != null && sDKSupplier.isFromCache() && sDKSupplier.isTimeOut()) {
                        YFLog.debug("CrossBPStrategyControl " + this.f12564a + " tryUseCachedAdapterIfBetter hit [cache], but is timeout, change status to success.");
                        sDKSupplier.setAdStatus(1);
                    }
                }
            }
        } else if (baseChanelAdapter != null && baseChanelAdapter.isBidding() && (a2 = (dVar = d.a.f12530a).a(this.e, this.c.getAdId())) != null && a2.isBidding() && (a3 = dVar.a(a2.getAdId())) != null && a3.getEcpm() >= baseChanelAdapter.getEcpm()) {
            if (a3.getSDKSupplier().isTimeOut()) {
                a3.getSDKSupplier().setAdStatus(1);
            }
            a3.resetCallBack();
            YFLog.debug("CrossBPStrategyControl " + str + " showChannelAdapter use cache.");
            baseChanelAdapter = a3;
        }
        if (baseChanelAdapter == null) {
            YFLog.debug("CrossBPStrategyControl " + str + " showChannelAdapter but adapter is null.");
            j jVar2 = this.b;
            if (jVar2 != null) {
                YFAdError parseErr = YFAdError.parseErr(YFAdError.ERROR_DATA_NULL);
                d dVar3 = (d) jVar2;
                if (dVar3.g != null) {
                    dVar3.g = parseErr;
                }
                ((d) this.b).m();
            }
            YFLog.debug("CrossBPStrategyControl shutdown When the bidding&wf ends, terminate the thread");
            this.v.set(true);
            ThreadPoolExecutor threadPoolExecutor = this.t;
            if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown()) {
                this.t.shutdownNow();
            }
            this.t = null;
            return false;
        }
        if (z2 && (jVar = this.b) != null) {
            ((d) jVar).c();
        }
        YFLog.high("CrossBPStrategyControl  thread:" + Thread.currentThread().getName() + PPSLabelView.Code + str);
        SdkSupplier sDKSupplier2 = baseChanelAdapter.getSDKSupplier();
        YFLog.traceDebug("CrossBPStrategyControl runBParallel find " + sDKSupplier2 + "|t_" + (System.currentTimeMillis() - this.q) + " req:" + this.e);
        this.m = sDKSupplier2.getPotId();
        j jVar3 = this.b;
        if (jVar3 != null) {
            ((d) jVar3).a(baseChanelAdapter, sDKSupplier2);
        }
        baseChanelAdapter.reportSdk(YFAdsConst.ReportETypeValue.FLOW_PADDING.getValue());
        int value = YFAdsConst.ReportETypeValue.FLOW_PADDING_RT.getValue();
        if (InitUtils.isRTReport(value)) {
            baseChanelAdapter.reportSdk(value, true);
        }
        YFLog.debug("CrossBPStrategyControl shutdown When the bidding&wf ends, terminate the thread");
        this.v.set(true);
        ThreadPoolExecutor threadPoolExecutor2 = this.t;
        if (threadPoolExecutor2 != null && !threadPoolExecutor2.isShutdown()) {
            this.t.shutdownNow();
        }
        this.t = null;
        return true;
    }

    public final boolean a(SdkSupplier sdkSupplier) {
        if (sdkSupplier == null) {
            YFLog.debug("CrossBPStrategyControl 跳过补位:shouldSkipReplacement: nextSupplier is null. 原因：没有更多的并行广告位可供加载.");
            return true;
        }
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            SdkSupplier sDKSupplier = ((BaseChanelAdapter) it.next()).getSDKSupplier();
            if (sDKSupplier != null && sDKSupplier.ecpm > sdkSupplier.ecpm) {
                YFLog.debug("CrossBPStrategyControl hasHigherEcpmInSuccessList: 发现更高 eCPM 广告, 当前广告 eCPM=" + sdkSupplier.ecpm + ", 已成功广告 eCPM=" + sDKSupplier.ecpm);
                StringBuilder sb = new StringBuilder("CrossBPStrategyControl 跳过补位:shouldSkipReplacement: 已有更高eCPM广告. 原因：成功列表中存在比当前补位广告(");
                sb.append(sdkSupplier.ecpm);
                sb.append(")更高的eCPM值.");
                YFLog.debug(sb.toString());
                return true;
            }
        }
        BaseChanelAdapter baseChanelAdapter = this.h;
        if (baseChanelAdapter != null && baseChanelAdapter.getEcpm() >= sdkSupplier.ecpm) {
            YFLog.debug("CrossBPStrategyControl 跳过补位:shouldSkipReplacement: 高价Bidding拦截. 原因：当前Bidding的ecpm(" + this.h.getEcpm() + ") >= 下一个并行广告位ecpm(" + sdkSupplier.ecpm + ").");
            return true;
        }
        if (this.x.get()) {
            YFLog.debug("CrossBPStrategyControl 跳过补位:shouldSkipReplacement: Bidding已拦截补位请求. 原因：高优先级Bidding广告已经胜出.");
            return true;
        }
        if (this.w.get()) {
            YFLog.debug("CrossBPStrategyControl 跳过补位:shouldSkipReplacement: 并行流程已完成. 原因：最高ecpm广告位已经成功加载并展示.");
            return true;
        }
        if (this.v.get()) {
            YFLog.debug("CrossBPStrategyControl 跳过补位:shouldSkipReplacement: 策略已全部完成. 原因：竞价(Bidding)和瀑布流(WF)流程都已经结束.");
            return true;
        }
        if (this.u.get() < this.g.size()) {
            return false;
        }
        YFLog.debug("CrossBPStrategyControl 跳过补位:shouldSkipReplacement: currentIndex超出范围. 原因：当前索引(" + this.u.get() + ") >= 并行列表大小(" + this.g.size() + ").");
        return true;
    }

    @SuppressLint({"DefaultLocale"})
    public final boolean a(String str, String str2, SdkSupplier sdkSupplier) {
        int i = this.l.get();
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            BaseChanelAdapter baseChanelAdapter = (BaseChanelAdapter) it.next();
            SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
            if (sDKSupplier.position == i) {
                YFLog.debug(String.format("%s%s%d wf 竞价成功.", "CrossBPStrategyControl ", str, Integer.valueOf(i)));
                if (sDKSupplier.position == this.l.get()) {
                    this.w.set(true);
                }
                this.i = baseChanelAdapter;
                if (f()) {
                    String format = String.format("%s%s%d, and bidding over.", this.f12564a, str2, Integer.valueOf(sdkSupplier != null ? sdkSupplier.index : -1));
                    a(format, a(format, h() ? this.h : this.i, true));
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.yfanads.android.strategy.a
    public final boolean a() {
        BaseChanelAdapter c;
        if (this.i == null && (c = c()) != null) {
            this.i = c;
        }
        if (this.h == null && this.i == null) {
            return false;
        }
        boolean b = b(this.f12564a + "checkStrategy time out", false);
        a("checkStrategy totalTimeOut", b);
        return b;
    }

    public final void a(String str, CopyOnWriteArrayList copyOnWriteArrayList) {
        if (YFListUtils.isEmpty(copyOnWriteArrayList)) {
            return;
        }
        String a2 = com.yfanads.android.db.e.a("CrossBPStrategyControl [cache] ", str);
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            BaseChanelAdapter baseChanelAdapter = (BaseChanelAdapter) it.next();
            SdkSupplier sDKSupplier = baseChanelAdapter.getSDKSupplier();
            if (sDKSupplier != null) {
                if (!TextUtils.isEmpty(this.m) && sDKSupplier.getPotId() != null && this.m.equals(sDKSupplier.getPotId())) {
                    YFLog.debug(a2 + " this channelAdapter is showPotId, return ");
                } else if (baseChanelAdapter.isSupportCache()) {
                    a(baseChanelAdapter, sDKSupplier);
                } else {
                    YFLog.debug(a2 + " this channelAdapter is not support cache, return ");
                }
            }
        }
    }

    public final void a(String str, boolean z2) {
        if (this.n || !z2) {
            return;
        }
        if (YFListUtils.isEmpty(this.j) && YFListUtils.isEmpty(this.k)) {
            YFLog.error("CrossBPStrategyControl [cache] addToCache " + str + " load success list is empty, return. ");
            return;
        }
        StrategyModel strategyModel = this.c;
        int cacheMax = strategyModel != null ? strategyModel.getCacheMax() : 0;
        YFLog.high("CrossBPStrategyControl [cache] addToCache " + str + ", start addToCache " + this.j.size() + " totalCacheMax " + cacheMax + " pSucLoadList " + this.j);
        if (cacheMax <= 0) {
            this.n = true;
            return;
        }
        a("parallel addToCache " + str, this.j);
        a("bidding addToCache " + str, this.k);
        this.n = true;
    }
}
