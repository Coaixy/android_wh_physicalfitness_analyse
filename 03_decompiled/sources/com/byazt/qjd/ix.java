package com.byazt.qjd;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.esl.l;
import com.byazt.hxk.k;
import com.byazt.mjm.v;
import com.byazt.np.lg;
import com.byazt.np.m;
import com.byazt.orw.eb;
import com.byazt.vmi.re;
import com.byazt.ys.ax;
import com.byazt.ys.z;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 1230, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public st ax;
    public com.byazt.xvd.st e;
    public String ek;
    public k.l gi;
    public Handler jf;
    public l re;
    public v sl;
    public SoftReference<Context> st;
    public com.byazt.np.ix t;
    public com.byazt.wf.ix v;
    public long z;
    public CopyOnWriteArrayList<l> ix = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<l> l = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<l> k = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<l> eb = new CopyOnWriteArrayList<>();
    public final AtomicBoolean iy = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final AtomicBoolean q = new AtomicBoolean(false);
    public volatile boolean g = false;
    public Map<String, com.byazt.ag.st> mi = new ConcurrentHashMap();
    public long dm = 0;
    public long i = 0;
    public AtomicBoolean p = new AtomicBoolean(false);
    public boolean x = false;
    public boolean c = false;
    public boolean dw = false;
    public final AtomicInteger qj = new AtomicInteger(0);
    public Map<String, Object> lg = new ConcurrentHashMap();
    public lg m = new lg();
    public int ab = 0;
    public ConcurrentHashMap<String, com.byazt.rc.ix> wy = new ConcurrentHashMap<>();

    private ix() {
    }

    private boolean j() {
        return !this.t.wy() || this.ax.eb(0) || this.ax.mi();
    }

    private boolean tp() {
        if (mi() != null) {
            Iterator<l> it = mi().iterator();
            while (it.hasNext()) {
                if (it.next().sj()) {
                    return true;
                }
            }
        }
        if (m() != null) {
            Iterator<l> it2 = m().iterator();
            while (it2.hasNext()) {
                if (it2.next().sj()) {
                    return true;
                }
            }
        }
        if (dm() == null) {
            return false;
        }
        Iterator<l> it3 = dm().iterator();
        while (it3.hasNext()) {
            if (it3.next().sj()) {
                return true;
            }
        }
        return false;
    }

    private void uh() {
        if (p() || ix() || l() || !st()) {
            return;
        }
        if (tp()) {
            eb();
        } else {
            final long st = com.byazt.cm.ix.ix().st(this.v.f(), this.v.q());
            eb.st(new Runnable() { // from class: com.byazt.qjd.ix.7
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.orw.ix.l("TTMediationSDK", com.byazt.orw.k.st(ix.this.t) + "m-sdk----设置 cacheTimeout 已到时间【" + st + "】，给外部invokeAdVideoCache ...");
                    ix.this.eb();
                }
            }, st);
        }
    }

    private int yq() {
        List<m> list;
        com.byazt.np.ix ixVar = this.t;
        int i = 0;
        if (ixVar == null) {
            return 0;
        }
        Map<Integer, List<m>> gi = ixVar.gi();
        if (gi != null && gi.size() != 0) {
            ArrayList<Integer> arrayList = new ArrayList();
            arrayList.addAll(gi.keySet());
            for (Integer num : arrayList) {
                if (this.ax.l(num.intValue()) && (list = gi.get(num)) != null) {
                    i += list.size();
                }
            }
        }
        return i;
    }

    public v ab() {
        return this.sl;
    }

    public boolean ax() {
        int size = this.eb.size();
        com.byazt.wf.ix ixVar = this.v;
        return size >= (ixVar != null ? ixVar.p() : 1);
    }

    public void by() {
        eb.st(new Runnable() { // from class: com.byazt.qjd.ix.6
            @Override // java.lang.Runnable
            public void run() {
                ix.this.g = true;
                CopyOnWriteArrayList<l> copyOnWriteArrayList = ix.this.ix;
                if (copyOnWriteArrayList != null) {
                    copyOnWriteArrayList.clear();
                }
                CopyOnWriteArrayList<l> copyOnWriteArrayList2 = ix.this.l;
                if (copyOnWriteArrayList2 != null) {
                    copyOnWriteArrayList2.clear();
                }
                CopyOnWriteArrayList<l> copyOnWriteArrayList3 = ix.this.k;
                if (copyOnWriteArrayList3 != null) {
                    copyOnWriteArrayList3.clear();
                }
                CopyOnWriteArrayList<l> copyOnWriteArrayList4 = ix.this.eb;
                if (copyOnWriteArrayList4 != null) {
                    copyOnWriteArrayList4.clear();
                }
                if (ix.this.jf != null) {
                    ix.this.jf.removeCallbacksAndMessages(null);
                }
                ix.this.ax.sl();
                ix.this.sl = null;
                if (ix.this.f.get() || ix.this.iy.get()) {
                    return;
                }
                ix.this.st(new com.byazt.irm.st(41044, com.byazt.rc.st.st(41044)));
            }
        });
    }

    public List<com.byazt.rc.ix> c() {
        com.byazt.rc.ix value;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, com.byazt.rc.ix> entry : x().entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !TextUtils.equals("广告加载成功", value.re()) && !TextUtils.equals("广告请求中", value.re())) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }

    public int dw() {
        return this.qj.get();
    }

    public boolean e() {
        int size = this.eb.size() + this.ix.size() + this.k.size();
        com.byazt.wf.ix ixVar = this.v;
        return size >= (ixVar != null ? ixVar.p() : 1);
    }

    public boolean ek() {
        int size = this.eb.size() + this.ix.size();
        com.byazt.wf.ix ixVar = this.v;
        return size >= (ixVar != null ? ixVar.p() : 1);
    }

    public boolean f() {
        return iy() && j();
    }

    public List<l> g() {
        ArrayList arrayList = new ArrayList();
        if (!z.st(this.ix)) {
            arrayList.addAll(this.ix);
        }
        if (!z.st(this.k)) {
            arrayList.addAll(this.k);
        }
        com.byazt.oo.l.st(arrayList, com.byazt.oo.l.st());
        if (!z.st(this.eb)) {
            com.byazt.oo.l.st(this.eb, (Comparator<l>) null);
            arrayList.addAll(0, this.eb);
        }
        return arrayList;
    }

    public Context getContext() {
        return this.st.get();
    }

    public void gi() {
        this.qj.incrementAndGet();
    }

    public boolean i() {
        return this.dw;
    }

    public boolean iy() {
        return !this.t.mp() || this.ax.eb(-100) || this.ax.re();
    }

    public Map<String, com.byazt.ag.st> jf() {
        return this.mi;
    }

    public CopyOnWriteArrayList<l> lg() {
        return this.l;
    }

    public CopyOnWriteArrayList<l> m() {
        return this.k;
    }

    public long mp() {
        return this.i;
    }

    public boolean p() {
        return this.x;
    }

    public com.byazt.wf.ix q() {
        return this.v;
    }

    public long qj() {
        return this.z;
    }

    public com.byazt.np.ix sl() {
        return this.t;
    }

    public st t() {
        return this.ax;
    }

    public String ut() {
        return this.ek;
    }

    public l v() {
        return this.re;
    }

    public lg vr() {
        return this.m;
    }

    public long wy() {
        return this.dm;
    }

    public ConcurrentHashMap<String, com.byazt.rc.ix> x() {
        return this.wy;
    }

    public boolean y() {
        return this.p.get();
    }

    public Map<String, Object> z() {
        return this.lg;
    }

    public CopyOnWriteArrayList<l> dm() {
        return this.ix;
    }

    public void eb() {
        if (p() || ix() || l() || !st()) {
            return;
        }
        com.byazt.wf.ix ixVar = this.v;
        if (ixVar != null && (ixVar.f() == 7 || this.v.f() == 8 || this.v.f() == 10)) {
            com.byazt.orw.ix.l("TTMediationSDK", com.byazt.orw.k.st(this.t) + "广告缓存成功！给外部回调：invokeAdVideoCacheOnMainUI........");
            re.st(this.v, v(), SystemClock.elapsedRealtime() - mp());
        }
        this.q.set(true);
        eb.l(new Runnable() { // from class: com.byazt.qjd.ix.4
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.e != null) {
                    ix.this.e.dm();
                }
            }
        });
    }

    public boolean ix() {
        return this.f.get();
    }

    public void k() {
        ArrayList arrayList;
        ArrayList arrayList2;
        Map<String, Object> map;
        com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(this.t) + " v2 load done..........s:" + st() + "  f:" + ix() + "     p.size" + mi().size() + "   bidding.size:" + m().size() + "   normal.size:" + dm().size() + "   underNormal.size:" + lg().size());
        if (st() || ix()) {
            return;
        }
        this.iy.set(true);
        Handler handler = this.jf;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        List<l> g = g();
        if ((p() || (!p() && !this.c)) && this.t != null && !this.v.ja() && (this.t.wy() || this.t.mp())) {
            l lVar = g.size() > 0 ? g.get(0) : null;
            int p = this.v.p();
            if (p > 1) {
                arrayList = new ArrayList();
                for (int i = 1; i < p; i++) {
                    if (i < g.size()) {
                        arrayList.add(g.get(i));
                    }
                }
                if (g.size() > p) {
                    arrayList2 = new ArrayList();
                    while (p < g.size()) {
                        l lVar2 = g.get(p);
                        if (lVar2 != null && lVar2.co()) {
                            arrayList2.add(lVar2);
                        }
                        p++;
                    }
                } else {
                    arrayList2 = null;
                }
            } else {
                arrayList = null;
                arrayList2 = null;
            }
            re.st(lVar, this.v, arrayList, arrayList2);
        }
        if (!this.v.ja() && !this.c) {
            com.byazt.az.k.st(this.t, !z.ix(g) ? g.get(0).w() : 0.0d, this.v.q(), this.v.f());
        }
        if (p()) {
            eb(true);
            return;
        }
        int p2 = g.size() > this.v.p() ? this.v.p() : g.size();
        com.byazt.np.ix ixVar = this.t;
        if (ixVar != null) {
            Map<String, Object> mi = ixVar.mi();
            mi.put("has_serverBidding", Boolean.valueOf(this.t.wy()));
            map = mi;
        } else {
            map = null;
        }
        if (!i()) {
            com.byazt.wf.ix ixVar2 = this.v;
            l lVar3 = this.re;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.dm;
            int yq = yq();
            int ix = ix(this.ax.v());
            com.byazt.np.ix ixVar3 = this.t;
            re.st(map, ixVar2, lVar3, elapsedRealtime, yq, ix, 0, ixVar3 != null ? ixVar3.jz() : null, p2, this.ab, this.t);
        }
        com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(this.t) + "广告加载成功！给外部回调：invokeAdLoadSuccessOnMainUI........P.size:" + mi().size() + "   bidding.size:" + m().size() + "   normal.size:" + dm().size());
        eb.l(new Runnable() { // from class: com.byazt.qjd.ix.2
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.e != null) {
                    ix.this.e.mi();
                }
            }
        });
        uh();
    }

    public boolean l() {
        return this.q.get();
    }

    public CopyOnWriteArrayList<l> mi() {
        return this.eb;
    }

    public boolean re() {
        return this.g;
    }

    public void ix(boolean z) {
        this.x = z;
    }

    public void l(boolean z) {
        this.c = z;
    }

    public static ix st(SoftReference<Context> softReference, com.byazt.wf.ix ixVar, com.byazt.xvd.st stVar) {
        ix ixVar2 = new ix();
        com.byazt.np.ix st = com.byazt.cm.ix.ix().st(ixVar.q(), ixVar.f(), 100);
        ixVar.st(st);
        ixVar2.v = ixVar;
        ixVar2.t = st;
        if (st != null) {
            ixVar2.lg.put("render_control", Integer.valueOf(st.l()));
        }
        ixVar2.v.k(com.byazt.cm.ix.ix().jz());
        ixVar2.v.ix(com.byazt.cm.ix.ix().m());
        ixVar2.v.st(com.byazt.oo.l.k());
        ixVar2.v.st(com.byazt.oo.l.l());
        ixVar2.v.l(k.st().ix(ixVar2.v.q(), com.byazt.cm.ix.ix().jz()));
        ixVar2.m.l = com.byazt.cm.ix.ix().m();
        ixVar2.st = softReference;
        ixVar2.e = stVar;
        ixVar2.ax = new st();
        return ixVar2;
    }

    public void ix(long j) {
        this.dm = j;
    }

    public void l(long j) {
        this.i = j;
    }

    public void ix(String str) {
        this.ek = str;
    }

    public int ix(int i) {
        if (this.ax.st() == null) {
            return -1;
        }
        return this.ax.st().indexOf(Integer.valueOf(i)) + 1;
    }

    private void eb(final boolean z) {
        eb.st(new Runnable() { // from class: com.byazt.qjd.ix.8
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.gi != null) {
                    ix.this.gi.st(ix.this.v.q(), z, 0, null);
                }
            }
        });
    }

    public void st(int i) {
        this.ab = i;
    }

    public boolean st() {
        return this.iy.get();
    }

    public void st(final String str) {
        eb.k(new Runnable() { // from class: com.byazt.qjd.ix.1
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.e != null) {
                    ix.this.e.st(str);
                }
            }
        });
    }

    public void st(com.byazt.rc.st stVar) {
        Handler handler;
        if (stVar == null) {
            stVar = new com.byazt.rc.st(20005, com.byazt.rc.st.st(20005));
        }
        if ((!com.byazt.eh.st.st(this.t) || stVar.st != 10003) && (handler = this.jf) != null) {
            handler.removeCallbacksAndMessages(null);
        }
        if (st() || ix()) {
            return;
        }
        this.f.set(true);
        vr().eb = true;
        if (!i()) {
            re.st(this.v, stVar, this.m.st);
        }
        if (p()) {
            eb(false);
            return;
        }
        com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(this.t) + "广告加载失败！给外部回调：invokeAdLoadFailCallbackOnMainUI...... error Code = " + stVar.st + " error Message = " + stVar.ix);
        final com.byazt.rc.st st = ax.st(this.v, stVar, c());
        eb.l(new Runnable() { // from class: com.byazt.qjd.ix.3
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.e != null) {
                    ix.this.e.ix(st);
                }
            }
        });
    }

    public void st(final List<l> list, final com.byazt.rc.st stVar) {
        com.byazt.np.ix ixVar = this.t;
        if (ixVar == null || !ixVar.ax()) {
            return;
        }
        if (re()) {
            stVar = new com.byazt.rc.st(41044, com.byazt.rc.st.st(41044));
            list = null;
        }
        if (p()) {
            return;
        }
        if (!z.st(list)) {
            com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(this.t) + "单个广告加载完成！给外部回调：invokeSingleAdLoadCallbackUI......");
            for (l lVar : list) {
                com.byazt.orw.ix.ix("TTMediationSDK", com.byazt.orw.k.st(this.v.q(), "fill") + "AdNetWorkName[" + lVar.px() + "] AdUnitId[" + lVar.oy() + "]  请求成功 (loadSort=" + lVar.eg() + ",showSort=" + lVar.qk() + ")");
            }
        }
        if (stVar != null) {
            com.byazt.orw.ix.k("TTMediationSDK", com.byazt.orw.k.st(this.t) + "单个广告加载失败！给外部回调：invokeSingleAdLoadCallbackUI...... errorCode:" + stVar.st + "  errorMsg:" + stVar.ix);
        }
        eb.l(new Runnable() { // from class: com.byazt.qjd.ix.5
            @Override // java.lang.Runnable
            public void run() {
                if (ix.this.e != null) {
                    ix.this.e.st(list, stVar);
                }
            }
        });
    }

    public void k(boolean z) {
        this.p.set(z);
    }

    public void st(l lVar) {
        this.re = lVar;
    }

    public void st(com.byazt.np.ix ixVar) {
        this.t = ixVar;
    }

    public void st(List<l> list) {
        l lVar;
        if (z.st(list) || (lVar = list.get(0)) == null) {
            return;
        }
        if (lVar.dv()) {
            this.eb.addAll(list);
            return;
        }
        if (lVar.nb()) {
            this.ix.addAll(list);
        } else if (lVar.co() || lVar.wd() || lVar.hu()) {
            this.k.addAll(list);
        }
    }

    public void st(boolean z) {
        this.dw = z;
    }

    public void st(ConcurrentHashMap<String, com.byazt.rc.ix> concurrentHashMap) {
        this.wy = concurrentHashMap;
    }

    public void st(k.l lVar) {
        this.gi = lVar;
    }

    public void st(long j) {
        this.z = j;
    }

    public void st(v vVar) {
        this.sl = vVar;
    }

    public void st(Handler handler) {
        this.jf = handler;
    }

    public void st(lg lgVar) {
        this.m = lgVar;
    }
}
