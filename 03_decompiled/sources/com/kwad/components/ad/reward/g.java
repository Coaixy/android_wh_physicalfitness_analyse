package com.kwad.components.ad.reward;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.ad.reward.h;
import com.kwad.components.ad.reward.k.s;
import com.kwad.components.ad.reward.monitor.LivePlayMonitorType;
import com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.components.core.e.d.a;
import com.kwad.components.core.j.a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.tachikoma.d.e;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.core.response.model.TKAdLiveShopItemInfo;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.bx;
import com.kwad.sdk.utils.by;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g extends com.kwad.components.core.n.a {

    @Nullable
    public IAdLiveOfflineView dK;
    public boolean iP;
    private Handler iS;
    public boolean js;
    public AdResultData mAdResultData;

    @NonNull
    public com.kwad.components.ad.reward.e.d mAdRewardStepListener;

    @Nullable
    public com.kwad.components.core.e.d.d mApkDownloadHelper;
    public boolean mC;
    public boolean mCheckExposureResult;
    public long mPageEnterTime;

    @Nullable
    public JSONObject mReportExtData;
    private boolean mRewardVerifyCalled;

    @NonNull
    public AdBaseFrameLayout mRootContainer;
    public int mScreenOrientation;
    public long mStartRenderTime;
    public bx mTimerHelper;

    @NonNull
    public KsVideoPlayConfig mVideoPlayConfig;
    public int sA;
    public int sB;
    public boolean sC;

    @Nullable
    public com.kwad.components.ad.reward.n.p sD;
    public boolean sE;

    @Nullable
    private PlayableSource sF;
    private boolean sG;
    public long sH;
    private List<DialogInterface.OnDismissListener> sI;

    @Nullable
    public com.kwad.components.ad.reward.e.o sJ;
    public boolean sK;

    @Nullable
    public com.kwad.components.ad.reward.l.b.a sL;

    @Nullable
    public com.kwad.components.ad.reward.l.a.a sM;
    public int sN;
    private int sO;
    public long sP;
    public long sQ;
    public boolean sR;
    private boolean sS;
    private boolean sT;
    public boolean sU;
    public boolean sV;

    @NonNull
    public LoadStrategy sW;
    private RewardRenderResult sX;
    private List<a> sY;
    private List<b> sZ;
    public boolean sa;

    @NonNull
    public com.kwad.components.ad.reward.e.b sb;
    public com.kwad.components.ad.reward.m.e sc;

    @Nullable
    public com.kwad.components.core.playable.a sd;

    /* renamed from: se, reason: collision with root package name */
    @NonNull
    public RewardActionBarControl f6461se;

    @Nullable
    public j sf;

    @Nullable
    public com.kwad.components.ad.l.a sg;

    @Nullable
    public d sh;
    private final PriorityQueue<com.kwad.components.ad.reward.e.g> si;
    public final List<com.kwad.components.ad.reward.k.a> sj;
    private final List<s> sk;
    private final List<com.kwad.components.ad.reward.m.c> sl;
    public Set<com.kwad.components.ad.reward.e.e> sm;

    @Nullable
    private com.kwad.components.core.webview.tachikoma.f.a sn;
    private boolean so;
    private boolean sp;
    private boolean sq;
    public boolean sr;
    public boolean ss;
    public boolean st;
    public boolean su;
    private boolean sv;
    public boolean sw;
    public boolean sx;
    public List<Integer> sy;
    public int sz;
    private List<a.InterfaceC0720a> ta;
    private List<com.kwad.components.core.innerEc.live.base.f> tb;

    public interface a {
        void hk();

        void hl();

        void hm();

        void hn();
    }

    public interface b {
        boolean interceptPlayCardResume();
    }

    public g(com.kwad.components.core.n.b<?> bVar) {
        super(bVar);
        this.sa = false;
        this.si = new PriorityQueue<>();
        this.sj = new CopyOnWriteArrayList();
        this.sk = new CopyOnWriteArrayList();
        this.sl = new CopyOnWriteArrayList();
        this.sm = new HashSet();
        this.so = false;
        this.sp = false;
        this.sq = false;
        this.ss = false;
        this.st = false;
        this.su = false;
        this.sv = false;
        this.sw = false;
        this.mRewardVerifyCalled = false;
        this.sx = false;
        this.sy = new ArrayList();
        this.mCheckExposureResult = true;
        this.sz = 1;
        this.sA = 1;
        this.sB = 0;
        this.sC = false;
        this.sE = false;
        this.sF = null;
        this.sG = false;
        this.js = false;
        this.sI = new CopyOnWriteArrayList();
        this.iS = new Handler(Looper.getMainLooper());
        this.sK = false;
        this.sO = 2;
        this.sS = false;
        this.sT = false;
        this.sU = false;
        this.sV = false;
        this.sW = LoadStrategy.FULL_TK;
        this.sY = new CopyOnWriteArrayList();
        this.sZ = new CopyOnWriteArrayList();
        this.ta = new CopyOnWriteArrayList();
        this.tb = new CopyOnWriteArrayList();
        this.aaL.add(new com.kwad.components.core.n.a.a() { // from class: com.kwad.components.ad.reward.g.1
            @Override // com.kwad.components.core.n.a.a
            public final void c(com.kwad.components.core.proxy.f fVar) {
                g.this.gK();
            }

            @Override // com.kwad.components.core.n.a.a
            public final void d(com.kwad.components.core.proxy.f fVar) {
                g.this.gL();
            }

            @Override // com.kwad.components.core.n.a.a
            public final void hf() {
                g.this.gJ();
            }

            @Override // com.kwad.components.core.n.a.a
            public final void hg() {
                g.this.gM();
            }
        });
    }

    public static boolean N(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.b.e.m(adTemplate, com.kwad.components.ad.reward.a.b.l(com.kwad.sdk.core.response.b.e.eM(adTemplate)));
    }

    public static boolean O(AdTemplate adTemplate) {
        return com.kwad.sdk.core.response.b.e.O(adTemplate);
    }

    public static boolean P(AdTemplate adTemplate) {
        if (com.kwad.sdk.core.response.b.a.dc(com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
            return false;
        }
        return N(adTemplate) || O(adTemplate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gJ() {
        Iterator<a> it = this.sY.iterator();
        while (it.hasNext()) {
            it.next().hk();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gM() {
        Iterator<a> it = this.sY.iterator();
        while (it.hasNext()) {
            it.next().hn();
        }
    }

    private void gQ() {
        this.si.clear();
        com.kwad.components.core.e.d.d dVar = this.mApkDownloadHelper;
        if (dVar != null) {
            dVar.clear();
        }
        j jVar = this.sf;
        if (jVar != null) {
            jVar.release();
        }
        d dVar2 = this.sh;
        if (dVar2 != null) {
            dVar2.release();
        }
        Set<com.kwad.components.ad.reward.e.e> set = this.sm;
        if (set != null) {
            set.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gS() {
        try {
            int size = this.si.size();
            for (int i = 0; i < size; i++) {
                com.kwad.components.ad.reward.e.g poll = this.si.poll();
                if (poll != null) {
                    poll.cX();
                }
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    public static long h(AdInfo adInfo) {
        return com.kwad.sdk.core.response.b.a.ah(adInfo) * 1000;
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public final void A(boolean z) {
        this.sq = z;
        if (z) {
            gL();
        } else {
            gK();
        }
    }

    public final void B(boolean z) {
        this.sT = z;
    }

    public final void C(boolean z) {
        this.sG = true;
    }

    public final void D(boolean z) {
        this.sS = true;
    }

    public final void E(boolean z) {
        this.sp = z;
    }

    public final void F(boolean z) {
        this.so = z;
    }

    public final void G(final boolean z) {
        if (z != this.mRewardVerifyCalled) {
            a(this.sk, new com.kwad.sdk.g.a<s>() { // from class: com.kwad.components.ad.reward.g.11
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.g.a
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public void accept(s sVar) {
                    sVar.ac(z);
                }
            });
        }
        this.mRewardVerifyCalled = z;
    }

    public final void Z(int i) {
        this.sO = i;
    }

    public final void b(a aVar) {
        this.sY.remove(aVar);
    }

    public final void d(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.sI.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
    }

    public final void gK() {
        if (this.sq || this.so || this.sS) {
            return;
        }
        Iterator<b> it = this.sZ.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= it.next().interceptPlayCardResume();
        }
        if (z) {
            return;
        }
        Iterator<a> it2 = this.sY.iterator();
        while (it2.hasNext()) {
            it2.next().hl();
        }
    }

    public final void gL() {
        Iterator<a> it = this.sY.iterator();
        while (it.hasNext()) {
            it.next().hm();
        }
    }

    public final boolean gN() {
        return this.sq;
    }

    public final void gO() {
        a(this.sl, new com.kwad.sdk.g.a<com.kwad.components.ad.reward.m.c>() { // from class: com.kwad.components.ad.reward.g.5
            private static void c(com.kwad.components.ad.reward.m.c cVar) {
                cVar.jI();
            }

            @Override // com.kwad.sdk.g.a
            public final /* synthetic */ void accept(com.kwad.components.ad.reward.m.c cVar) {
                c(cVar);
            }
        });
    }

    @Nullable
    public final String gP() {
        TKAdLiveShopItemInfo tKAdLiveShopItemInfo = this.mAdTemplate.tkLiveShopItemInfo;
        if (tKAdLiveShopItemInfo == null) {
            return null;
        }
        return tKAdLiveShopItemInfo.itemId;
    }

    public final void gR() {
        if (isMainThread()) {
            gS();
        } else {
            this.iS.post(new bi() { // from class: com.kwad.components.ad.reward.g.6
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    g.this.gS();
                }
            });
        }
    }

    public final boolean gT() {
        return this.sT;
    }

    public final void gU() {
        com.kwad.components.core.webview.tachikoma.f.a aVar = this.sn;
        if (aVar == null) {
            return;
        }
        aVar.kr();
    }

    public final boolean gV() {
        return this.sv;
    }

    @Nullable
    public final PlayableSource gW() {
        return this.sF;
    }

    public final boolean gX() {
        return this.sG;
    }

    public final List<a.InterfaceC0720a> gY() {
        return this.ta;
    }

    public final RewardRenderResult gZ() {
        return this.sX;
    }

    public final boolean ha() {
        return RewardRenderResult.NEO_TK.equals(this.sX);
    }

    public final boolean hb() {
        return this.sS;
    }

    public final boolean hc() {
        return this.sp || this.so;
    }

    public final boolean hd() {
        return this.mRewardVerifyCalled;
    }

    public final void he() {
        long j = this.sQ;
        int i = j != 0 ? (int) (j / 1000) : 0;
        AdTemplate adTemplate = this.mAdTemplate;
        com.kwad.sdk.core.adlog.c.i(adTemplate, com.kwad.sdk.core.response.b.a.ai(com.kwad.sdk.core.response.b.e.eM(adTemplate)), i);
    }

    @Override // com.kwad.components.core.n.a, com.kwad.sdk.mvp.a
    public final void release() {
        gQ();
        com.kwad.components.ad.reward.m.e eVar = this.sc;
        if (eVar != null) {
            eVar.release();
        }
    }

    public static boolean g(AdInfo adInfo) {
        return com.kwad.sdk.core.response.b.b.g(adInfo) && !com.kwad.components.ad.reward.a.b.l(adInfo);
    }

    public final void C(String str) {
        int i = -1;
        try {
            if (com.kwad.sdk.core.config.e.FY()) {
                i = com.kwad.components.ad.reward.j.a.a(getActivity());
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
        com.kwad.components.ad.reward.j.b.a(this.mContext, this.mAdTemplate, str, i, this.mReportExtData);
    }

    public final void a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = com.kwad.sdk.core.response.b.c.r(adResultData);
    }

    public final void b(b bVar) {
        this.sZ.remove(bVar);
    }

    @MainThread
    public final void c(com.kwad.components.ad.reward.e.g gVar) {
        this.si.remove(gVar);
    }

    public final void e(final boolean z, final boolean z2) {
        if (this.sc.ln()) {
            by.runOnUiThreadDelay(new bi() { // from class: com.kwad.components.ad.reward.g.2
                @Override // com.kwad.sdk.utils.bi
                public final void doTask() {
                    com.kwad.components.ad.reward.f.a lo = g.this.sc.lo();
                    if (lo != null) {
                        lo.setAudioEnabled(z, z2);
                    }
                }
            }, 500L);
        }
    }

    private static com.kwad.components.ad.reward.k.a.b c(g gVar) {
        e.b bVar = new e.b();
        bVar.a(gVar.mAdResultData);
        bVar.bN(com.kwad.sdk.core.response.b.b.el(gVar.mAdTemplate));
        bVar.bo(false);
        bVar.bp(true);
        return com.kwad.components.ad.reward.k.a.b.a(gVar, bVar);
    }

    public final void b(com.kwad.components.ad.reward.k.a aVar) {
        this.sj.remove(aVar);
    }

    public final void d(@Nullable PlayableSource playableSource) {
        this.sF = playableSource;
    }

    private static com.kwad.components.ad.reward.k.a.b d(g gVar) {
        if (com.kwad.sdk.core.response.b.a.co(com.kwad.sdk.core.response.b.e.eM(gVar.mAdTemplate)) == 4 || com.kwad.sdk.core.response.b.a.co(com.kwad.sdk.core.response.b.e.eM(gVar.mAdTemplate)) == 3) {
            return c(gVar);
        }
        return null;
    }

    public final void a(a aVar) {
        this.sY.add(aVar);
    }

    public final void b(s sVar) {
        this.sk.remove(sVar);
    }

    public final void a(b bVar) {
        this.sZ.add(bVar);
    }

    public final void b(com.kwad.components.ad.reward.m.c cVar) {
        if (cVar != null) {
            this.sl.remove(cVar);
        }
    }

    public final void a(com.kwad.components.ad.reward.k.a aVar) {
        this.sj.add(aVar);
    }

    public final void b(com.kwad.components.core.innerEc.live.base.f fVar) {
        if (fVar != null) {
            this.tb.remove(fVar);
        }
    }

    public final void a(s sVar) {
        this.sk.add(sVar);
    }

    @MainThread
    public final void b(com.kwad.components.ad.reward.e.g gVar) {
        this.si.offer(gVar);
    }

    public final void a(com.kwad.components.ad.reward.m.c cVar) {
        if (cVar != null) {
            this.sl.add(cVar);
        }
    }

    public final void b(int i, Context context, int i2, int i3) {
        a(i, context, i2, i3, 0L, false, null);
    }

    public final void a(com.kwad.components.core.innerEc.live.base.f fVar) {
        if (fVar != null) {
            this.tb.add(fVar);
        }
    }

    public final void b(DialogInterface.OnDismissListener onDismissListener) {
        this.sI.remove(onDismissListener);
    }

    public static <T> void a(List<T> list, com.kwad.sdk.g.a<T> aVar) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                aVar.accept(it.next());
            }
        }
    }

    public final void b(com.kwad.components.ad.reward.c.b bVar) {
        com.kwad.components.ad.reward.c.a.ic().a(this.mAdTemplate, bVar);
    }

    public final void b(final com.kwad.components.core.j.c cVar) {
        final com.kwad.components.core.j.d O = com.kwad.components.ad.reward.e.f.O(this.mAdTemplate.getUniqueId());
        by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.g.10
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.components.core.j.d dVar = O;
                if (dVar != null) {
                    dVar.d(cVar);
                }
            }
        });
    }

    public final void a(LiveDetailReward liveDetailReward) {
        Iterator<com.kwad.components.core.innerEc.live.base.f> it = this.tb.iterator();
        while (it.hasNext()) {
            it.next().b(liveDetailReward);
        }
    }

    public final void a(long j, long j2, int i) {
        Iterator<com.kwad.components.ad.reward.e.e> it = this.sm.iterator();
        while (it.hasNext()) {
            it.next().ds();
        }
    }

    public final void b(a.InterfaceC0720a interfaceC0720a) {
        List<a.InterfaceC0720a> list = this.ta;
        if (list != null) {
            list.remove(interfaceC0720a);
        }
    }

    public static boolean b(g gVar) {
        return gVar.so;
    }

    public final void a(int i, Context context, int i2, int i3) {
        b(i, context, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(g gVar, h.c cVar, h.a aVar) {
        boolean b2 = b(gVar);
        com.kwad.sdk.core.d.c.d("RewardCallerContext", "showNativeCloseDialog isCloseDialogShowing: " + b2);
        if (b2) {
            return;
        }
        h.a(gVar.getActivity(), gVar.mAdTemplate, cVar, aVar);
    }

    public final void a(int i, Context context, int i2, int i3, long j) {
        a(1, context, 40, 1, j, false, null);
    }

    public final void a(int i, Context context, final int i2, int i3, long j, boolean z, final com.kwad.sdk.core.adlog.c.b bVar) {
        com.kwad.components.core.e.d.a.a(new a.C0705a(context).aF(this.mAdTemplate).b(this.mApkDownloadHelper).as(false).aD(i3).A(j).aC(i2).aB(i).an(gP()).a(new Callable<String>() { // from class: com.kwad.components.ad.reward.g.8
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* renamed from: hi, reason: merged with bridge method [inline-methods] */
            public String call() {
                com.kwad.components.ad.reward.m.e eVar = g.this.sc;
                if (eVar != null) {
                    return eVar.lo().getCurrentShowShopItemInfo().itemId;
                }
                return null;
            }
        }).a(new a.b() { // from class: com.kwad.components.ad.reward.g.7
            @Override // com.kwad.components.core.e.d.a.b
            public final void onAdClicked() {
                try {
                    g.this.a(i2, bVar);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, com.kwad.sdk.core.adlog.c.b bVar) {
        if (bVar == null) {
            bVar = new com.kwad.sdk.core.adlog.c.b();
        }
        bVar.dS(i);
        bVar.f(this.mRootContainer.getTouchCoords());
        com.kwad.components.ad.reward.j.b.a(this.mAdTemplate, (String) null, (String) null, bVar, this.mReportExtData);
        com.kwad.components.ad.reward.c.a.ic().c(this.mAdTemplate, com.kwad.components.ad.reward.c.b.STATUS_NONE);
        this.sb.cW();
    }

    public final void a(DialogInterface.OnDismissListener onDismissListener) {
        this.sI.add(onDismissListener);
    }

    public final void a(@Nullable com.kwad.components.ad.reward.e.o oVar) {
        this.sJ = oVar;
    }

    public final void a(com.kwad.components.core.webview.tachikoma.f.a aVar) {
        this.sn = aVar;
    }

    public final void a(final com.kwad.components.core.j.c cVar) {
        final com.kwad.components.core.j.d O = com.kwad.components.ad.reward.e.f.O(this.mAdTemplate.getUniqueId());
        by.runOnUiThread(new bi() { // from class: com.kwad.components.ad.reward.g.9
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.components.core.j.d dVar = O;
                if (dVar != null) {
                    dVar.c(cVar);
                }
            }
        });
    }

    public final void a(a.InterfaceC0720a interfaceC0720a) {
        List<a.InterfaceC0720a> list = this.ta;
        if (list != null) {
            list.add(interfaceC0720a);
        }
    }

    @Nullable
    public static com.kwad.components.core.j.c a(List<com.kwad.components.core.j.c> list, long j) {
        if (j >= 0 && list != null) {
            for (com.kwad.components.core.j.c cVar : list) {
                if (com.kwad.sdk.core.response.b.e.eW(cVar.getAdTemplate()) == j) {
                    return cVar;
                }
            }
        }
        return null;
    }

    public final void a(RewardRenderResult rewardRenderResult) {
        this.sX = rewardRenderResult;
    }

    public static void a(Context context, g gVar, ViewGroup viewGroup) {
        IAdLiveOfflineView iAdLiveOfflineView;
        AdInfo eM = com.kwad.sdk.core.response.b.e.eM(gVar.mAdTemplate);
        com.kwad.components.core.offline.a.c.a aVar = (com.kwad.components.core.offline.a.c.a) com.kwad.sdk.components.d.f(com.kwad.components.core.offline.a.c.a.class);
        if (aVar != null && aVar.tt() && com.kwad.sdk.core.response.b.a.cW(com.kwad.sdk.core.response.b.e.eM(gVar.mAdTemplate))) {
            try {
                iAdLiveOfflineView = com.kwad.components.ad.j.c.a(aVar, context, com.kwad.sdk.core.response.b.a.bj(eM) == 8 ? 1 : 0);
            } catch (Throwable th) {
                com.kwad.components.ad.reward.monitor.b.a(2, ServiceProvider.getAppId(), String.valueOf(com.kwad.sdk.core.response.b.a.cu(eM)), Long.valueOf(com.kwad.sdk.core.response.b.a.cw(eM)), LivePlayMonitorType.AD_LIVE_IMPL_LOAD_ERROR.getValue(), "AdLiveImpl load error: " + th.getMessage());
                iAdLiveOfflineView = null;
            }
            IAdLiveOfflineView iAdLiveOfflineView2 = iAdLiveOfflineView;
            if (iAdLiveOfflineView2 != null) {
                View view = iAdLiveOfflineView2.getView();
                gVar.dK = iAdLiveOfflineView2;
                viewGroup.addView(view);
                gVar.sc.a(2, new com.kwad.components.ad.reward.f.a(gVar.mAdTemplate, aVar.getAdLivePlayModule(iAdLiveOfflineView2, ServiceProvider.getAppId(), String.valueOf(com.kwad.sdk.core.response.b.a.cu(eM)), com.kwad.sdk.core.response.b.a.cv(eM), com.kwad.sdk.core.response.b.a.cw(eM), com.kwad.sdk.core.response.b.e.eG(gVar.mAdTemplate)), eM));
            }
        }
    }

    public static void a(g gVar, final h.c cVar, final h.a aVar) {
        if (!gVar.sc.ln()) {
            AdInfo eM = com.kwad.sdk.core.response.b.e.eM(gVar.mAdTemplate);
            r1 = (com.kwad.components.ad.reward.a.b.k(eM) || com.kwad.sdk.core.response.b.a.co(eM) == 2) ? c(gVar) : null;
            if (r1 == null) {
                r1 = d(gVar);
            }
        }
        com.kwad.components.ad.reward.k.a.b bVar = r1;
        if (bVar != null) {
            com.kwad.components.ad.reward.k.a.b.a(bVar, gVar.getActivity(), gVar.sc.getPlayDuration(), aVar, new e.a() { // from class: com.kwad.components.ad.reward.g.12
                @Override // com.kwad.components.core.webview.tachikoma.d.e.a
                public final boolean hj() {
                    g.b(g.this, cVar, aVar);
                    return true;
                }
            });
        } else {
            b(gVar, cVar, aVar);
        }
    }

    public static void a(Activity activity, g gVar) {
        com.kwad.sdk.core.d.c.d("RewardCallerContext", "showExtraDialog");
        com.kwad.components.ad.reward.k.a.b.a(gVar, activity, gVar.sc.getPlayDuration(), new DialogInterface.OnDismissListener() { // from class: com.kwad.components.ad.reward.g.3
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                g.this.d(dialogInterface);
                com.kwad.sdk.core.c.b.LQ();
                Activity currentActivity = com.kwad.sdk.core.c.b.getCurrentActivity();
                if (currentActivity == null || !currentActivity.equals(g.this.getActivity())) {
                    return;
                }
                g.this.sc.resume();
            }
        }, new h.b() { // from class: com.kwad.components.ad.reward.g.4
            @Override // com.kwad.components.ad.reward.h.b, com.kwad.components.core.webview.tachikoma.f.c
            public final void hh() {
                g.this.sc.pause();
            }
        });
    }
}
