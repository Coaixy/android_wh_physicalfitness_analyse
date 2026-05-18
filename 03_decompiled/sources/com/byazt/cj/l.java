package com.byazt.cj;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.cj.st;
import com.byazt.np.lg;
import com.byazt.np.m;
import com.byazt.pk.ax;
import com.byazt.ys.ab;
import com.byazt.ys.q;
import com.byazt.ys.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 884, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements st, com.byazt.ag.ix {
    public com.byazt.qjd.ix ix;
    public com.byazt.wf.ix l;
    public long mi;
    public long re;
    public com.byazt.rq.ix st;
    public com.byazt.ag.st k = null;
    public volatile long eb = -1;

    private List<com.byazt.esl.l> ix(List<com.byazt.esl.l> list) {
        String str;
        long j;
        ArrayList arrayList = new ArrayList();
        if (!z.st(list)) {
            arrayList.addAll(list);
        }
        if (this.st != null && !z.ix(list) && (this.st.st() || this.st.x())) {
            for (com.byazt.esl.l lVar : list) {
                ab.st(lVar, this.st.dm(), this.l, true);
                double zw = this.l.zw();
                if (zw > 0.0d && zw > lVar.w()) {
                    arrayList.remove(lVar);
                    String valueOf = String.valueOf(lVar.w());
                    String a2 = lVar.a();
                    long currentTimeMillis = System.currentTimeMillis();
                    if (q.st(this.st.dm())) {
                        str = q.ix();
                        j = System.currentTimeMillis() - currentTimeMillis;
                    } else {
                        str = null;
                        j = -1;
                    }
                    com.byazt.rc.st stVar = new com.byazt.rc.st(50100, com.byazt.rc.st.st(50100));
                    stVar.st("is_dex_adapter", Integer.valueOf(this.st.j() ? 1 : 0));
                    com.byazt.vmi.re.st(stVar, this.l, this.st.dm(), this.st.l(), this.st.mi(), this.st.re(), st(this.st.t()), this.re, valueOf, a2, str, j);
                }
            }
        }
        return arrayList;
    }

    private void l(List<com.byazt.esl.l> list) {
        com.byazt.rq.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(list, ixVar.dm());
        }
        st(new Runnable() { // from class: com.byazt.cj.l.2
            @Override // java.lang.Runnable
            public void run() {
                if (l.this.st != null) {
                    com.byazt.bsy.l.l(l.this.st.t(), l.this.st.ix(), l.this.st.sl());
                }
            }
        });
    }

    @Override // com.byazt.ag.ix
    public void st(List<com.byazt.esl.l> list) {
        long j;
        String str;
        if (list == null) {
            return;
        }
        if (this.eb == -1) {
            this.eb = SystemClock.elapsedRealtime();
        }
        this.re = System.currentTimeMillis() - this.mi;
        Iterator<com.byazt.esl.l> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.byazt.esl.l next = it.next();
            com.byazt.wf.ix ixVar = this.l;
            com.byazt.rq.ix ixVar2 = this.st;
            com.byazt.qjd.ix ixVar3 = this.ix;
            lg vr = ixVar3 != null ? ixVar3.vr() : null;
            com.byazt.rq.ix ixVar4 = this.st;
            com.byazt.fcy.l.st(next, ixVar, ixVar2, vr, ixVar4 != null ? st(ixVar4.t()) : "");
        }
        List<com.byazt.esl.l> ix = ix(list);
        if (ix.size() == 0) {
            st(new com.byazt.rc.st(50100, com.byazt.rc.st.st(50100)), false);
            return;
        }
        if (this.st != null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (q.st(this.st.dm())) {
                str = q.ix();
                j = System.currentTimeMillis() - currentTimeMillis;
            } else {
                j = -1;
                str = null;
            }
            int i = list.size() > 0 ? 20000 : 820001;
            if (this.st.st() || this.st.x()) {
                for (com.byazt.esl.l lVar : list) {
                    if (lVar != null) {
                        st(i, lVar, 1, str, j);
                    }
                }
            } else {
                st(i, ix.get(0), ix.size(), str, j);
            }
            if (this.st.p() && !z.ix(list)) {
                com.byazt.vmi.re.st(list.get(0), this.l, this.st.dm(), this.re);
            }
        }
        l(ix);
        if (this.st.dm() != null) {
            if ((this.st.dm().t() == 10 && this.st.dm().re() == 1) || (this.st.dm().t() == 7 && this.st.dm().re() == 8)) {
                st(ix, (com.byazt.rc.st) null);
            }
        }
    }

    private void ix(com.byazt.rc.st stVar) {
        com.byazt.rq.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.st(stVar, ixVar.dm());
        }
    }

    private void ix() {
        com.byazt.rq.ix ixVar;
        com.byazt.rq.ix ixVar2 = this.st;
        ixVar2.st(com.byazt.fcy.l.st(this.l, ixVar2));
        this.st.ix(this.ix.sl().ut());
        if (!this.st.m()) {
            if (this.st.v()) {
                this.k = com.byazt.wew.k.st(this.st, this);
            } else if (com.byazt.oo.l.st(this.st.dm())) {
                this.k = new com.byazt.wew.l(this);
            }
        } else {
            Context context = com.byazt.cm.ix.getContext();
            com.byazt.rq.ix ixVar3 = this.st;
            com.byazt.eex.ix.st(context, ixVar3 != null ? ixVar3.t() : "");
            if (com.byazt.de.st.st(this.st.t()) == null) {
                com.byazt.vmi.re.st("", this.ix.v(), this.l, this.st.dm(), new com.byazt.rc.st(49014, "创建自定义广告对象 configuration is null"));
            } else {
                com.byazt.np.st st = com.byazt.jyd.l.st().st(this.st.t());
                if (st == null) {
                    com.byazt.vmi.re.st("", (com.byazt.esl.l) null, (com.byazt.wf.ix) null, (m) null, new com.byazt.rc.st(49013, "创建自定义广告对象 adNetworkConfValue is null"));
                } else if (st.k() == null) {
                    com.byazt.vmi.re.st("", (com.byazt.esl.l) null, (com.byazt.wf.ix) null, (m) null, new com.byazt.rc.st(49013, "创建自定义广告对象 getGMCustomConfig is null"));
                } else {
                    com.byazt.exi.st st2 = st.k().st(this.st.dw(), this.st.ek());
                    if (st2 == null) {
                        com.byazt.vmi.re.st("", (com.byazt.esl.l) null, (com.byazt.wf.ix) null, (m) null, new com.byazt.rc.st(49013, "创建自定义广告对象 adConfig is null"));
                    } else if (com.byazt.fcy.l.st(st2)) {
                        this.k = com.byazt.wew.k.st(st2.st(), this.st, this);
                    } else {
                        com.byazt.vmi.re.st("", (com.byazt.esl.l) null, (com.byazt.wf.ix) null, (m) null, new com.byazt.rc.st(49013, "创建自定义广告对象 check className false className is " + st2.st()));
                    }
                }
            }
        }
        com.byazt.ag.st stVar = this.k;
        if (stVar != null) {
            String st3 = stVar.st(this.st.t());
            if (!TextUtils.isEmpty(st3) && (ixVar = this.st) != null && !TextUtils.isEmpty(ixVar.sl()) && !this.st.m()) {
                com.byazt.jkx.st.st().k(this.st.sl(), st3);
            }
            st(this.st, this.ix, null, st3);
            com.byazt.ag.st stVar2 = this.k;
            Context context2 = this.ix.getContext();
            com.byazt.rq.ix ixVar4 = this.st;
            com.byazt.wf.ix ixVar5 = this.l;
            stVar2.st(context2, ixVar4, ixVar5, com.byazt.fcy.l.st(ixVar4, ixVar5, this.ix.z()));
            if (this.st.m()) {
                return;
            }
            com.byazt.jkx.st.st().st(this.st.ix(), this.st.sl(), this.st.dm(), this.st.l());
            return;
        }
        com.byazt.orw.ix.k("TTMediationSDK", "**********【重要】" + this.st.t() + "创建失败，请检查adapter是否接入 **********");
        com.byazt.vmi.re.st(this.st.dm(), this.l, this.st.mi(), this.st.re());
        st(this.st, this.ix, new com.byazt.rc.st("create adn loader fail"), "");
        st(new com.byazt.rc.st("create adn loader fail"));
    }

    @Override // com.byazt.ag.ix
    public void st(com.byazt.rc.st stVar) {
        st(stVar, true);
    }

    private void st(com.byazt.rc.st stVar, boolean z) {
        long j;
        String str;
        this.re = System.currentTimeMillis() - this.mi;
        com.byazt.rq.ix ixVar = this.st;
        if (ixVar != null && ixVar.dm() != null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (q.st(this.st.dm())) {
                str = q.ix();
                j = System.currentTimeMillis() - currentTimeMillis;
            } else {
                j = -1;
                str = null;
            }
            if (!this.st.p() && z) {
                stVar.st("is_dex_adapter", Integer.valueOf(this.st.j() ? 1 : 0));
                com.byazt.vmi.re.st(stVar, this.l, this.st.dm(), this.st.l(), this.st.mi(), this.st.re(), st(this.st.t()), this.re, (String) null, (String) null, str, j);
            } else {
                com.byazt.vmi.re.st(stVar, this.l, this.st.dm(), this.st.l(), this.st.mi(), this.st.re(), st(this.st.t()), this.re);
            }
            m dm = this.st.dm();
            if (stVar != null) {
                if (this.l != null) {
                    if (com.byazt.esl.ix.ix) {
                        StringBuilder sb = new StringBuilder();
                        com.byazt.wf.ix ixVar2 = this.l;
                        sb.append(com.byazt.orw.k.st(ixVar2 != null ? ixVar2.q() : "", "fill_fail"));
                        sb.append("AdNetWorkName[");
                        sb.append(dm.ek());
                        sb.append("] AdUnitId[");
                        sb.append(dm.f());
                        sb.append("] AdType[");
                        sb.append(com.byazt.esl.st.st(this.l.f(), dm.re(), dm));
                        sb.append("] 请求失败 (loadSort=");
                        sb.append(dm.x());
                        sb.append(",showSort=");
                        sb.append(dm.c());
                        sb.append("),error=");
                        sb.append(stVar.l);
                        sb.append(",msg=");
                        sb.append(stVar.k);
                        com.byazt.orw.ix.k("TTMediationSDK", sb.toString());
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        com.byazt.wf.ix ixVar3 = this.l;
                        sb2.append(com.byazt.orw.k.st(ixVar3 != null ? ixVar3.q() : "", "fill_fail"));
                        sb2.append("AdNetWorkName[");
                        sb2.append(dm.ek());
                        sb2.append("] AdType[");
                        sb2.append(com.byazt.esl.st.st(this.l.f(), dm.re(), dm));
                        sb2.append("] 请求失败 error=");
                        sb2.append(stVar.l);
                        sb2.append(",msg=");
                        sb2.append(stVar.k);
                        com.byazt.orw.ix.k("TTMediationSDK", sb2.toString());
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(stVar.l);
                String sb4 = sb3.toString();
                String st = com.byazt.wu.st.st(this.st.dm().ek(), stVar.k);
                ax st2 = ax.st();
                com.byazt.wf.ix ixVar4 = this.l;
                if (st2.st(ixVar4 == null ? null : ixVar4.q(), this.st.dm().iy())) {
                    ax st3 = ax.st();
                    com.byazt.wf.ix ixVar5 = this.l;
                    st3.st(ixVar5 != null ? ixVar5.q() : null, this.st.dm().ek(), this.st.dm().f(), com.byazt.wu.st.st(this.st.dm().ek(), sb4, st));
                } else {
                    com.byazt.pk.l.st().st(this.st.dm().ek(), this.st.dm().f(), com.byazt.wu.st.st(this.st.dm().ek(), sb4, st));
                }
            }
        }
        ix(stVar);
    }

    @Override // com.byazt.ag.ix
    public void st(final List<com.byazt.esl.l> list, com.byazt.rc.st stVar) {
        if (list != null) {
            for (com.byazt.esl.l lVar : list) {
                if (lVar != null) {
                    lVar.lg(true);
                    com.byazt.wf.ix ixVar = this.l;
                    com.byazt.rq.ix ixVar2 = this.st;
                    com.byazt.qjd.ix ixVar3 = this.ix;
                    lg vr = ixVar3 == null ? null : ixVar3.vr();
                    com.byazt.rq.ix ixVar4 = this.st;
                    com.byazt.fcy.l.st(lVar, ixVar, ixVar2, vr, ixVar4 != null ? st(ixVar4.t()) : "");
                    st(lVar);
                }
            }
        }
        if (stVar != null && stVar.st == 30010 && com.byazt.wu.st.st()) {
            com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.cj.l.1
                @Override // java.lang.Runnable
                public void run() {
                    if (l.this.st != null && l.this.st.p()) {
                        com.byazt.vmi.re.st(!z.ix(list) ? (com.byazt.esl.l) list.get(0) : null, l.this.l, l.this.st.dm());
                    }
                    l.this.st();
                }
            }, 1000L);
            return;
        }
        com.byazt.rq.ix ixVar5 = this.st;
        if (ixVar5 != null && ixVar5.p()) {
            com.byazt.vmi.re.st(z.ix(list) ? null : list.get(0), this.l, this.st.dm());
        }
        st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st() {
        com.byazt.rq.ix ixVar = this.st;
        if (ixVar != null) {
            ixVar.lg();
        }
    }

    private void st(Runnable runnable) {
        com.byazt.orw.eb.st(runnable);
    }

    @Override // com.byazt.ag.ix
    public void st(com.byazt.esl.l lVar, String str) {
        if (lVar == null || lVar.h() != 5) {
            return;
        }
        com.byazt.vmi.re.st(lVar, this.l, str);
    }

    @Override // com.byazt.cj.st
    public void st(st.InterfaceC0136st interfaceC0136st) {
        if (interfaceC0136st == null) {
            return;
        }
        this.mi = System.currentTimeMillis();
        this.st = interfaceC0136st.st();
        com.byazt.qjd.ix ix = interfaceC0136st.ix();
        this.ix = ix;
        this.l = ix.q();
        if (this.ix.getContext() == null) {
            com.byazt.rc.st stVar = new com.byazt.rc.st("request adn context is null");
            st(this.st, this.ix, stVar, "");
            st(stVar);
        } else {
            if (this.st != null) {
                ix();
                return;
            }
            com.byazt.rc.st stVar2 = new com.byazt.rc.st("request adn waterfall request is null");
            st(this.st, this.ix, stVar2, "");
            st(stVar2);
        }
    }

    private void st(com.byazt.rq.ix ixVar, com.byazt.qjd.ix ixVar2, com.byazt.rc.st stVar, String str) {
        if (ixVar == null || ixVar2 == null || ixVar.dm() == null) {
            return;
        }
        m dm = ixVar.dm();
        String st = TextUtils.isEmpty(str) ? com.byazt.jkx.st.st().st(dm.f()) : str;
        if (!dm.ab()) {
            com.byazt.vmi.re.st(dm, this.l, st, ixVar.eb(), ixVar.mi() == 4 ? 3 : 0, ixVar.l(), ixVar.mi(), ixVar.re(), stVar, ixVar.k(), ixVar2.vr().eb, false);
        } else if (dm.qj() != null) {
            com.byazt.vmi.re.st(dm, this.l, st);
        }
    }

    private void st(com.byazt.esl.l lVar) {
        com.byazt.rq.ix ixVar;
        if (this.ix == null || this.l == null || (ixVar = this.st) == null || ixVar.dm() == null) {
            return;
        }
        m dm = this.st.dm();
        if (!this.st.p() && lVar != null) {
            com.byazt.vmi.re.st(this.l, lVar, this.st.dm());
        }
        if (com.byazt.esl.ix.ix) {
            com.byazt.orw.ix.ix("TTMediationSDK", com.byazt.orw.k.st(this.l.q(), "fill") + "AdNetWorkName[" + dm.ek() + "] AdUnitId[" + dm.f() + "] AdType[" + com.byazt.esl.st.st(this.l.f(), dm.re(), dm) + "] 视频缓存成功 (loadSort=" + dm.x() + ",showSort=" + dm.c() + ")");
            return;
        }
        com.byazt.orw.ix.ix("TTMediationSDK", com.byazt.orw.k.st(this.l.q(), "fill") + "AdNetWorkName[" + dm.ek() + "] AdType[" + com.byazt.esl.st.st(this.l.f(), dm.re(), dm) + "] 视频缓存成功 ");
    }

    private void st(int i, com.byazt.esl.l lVar, int i2, String str, long j) {
        com.byazt.rq.ix ixVar;
        if (this.ix == null || this.l == null || (ixVar = this.st) == null || ixVar.dm() == null) {
            return;
        }
        m dm = this.st.dm();
        String str2 = i == 20000 ? "load success" : "请求成功，但无广告可用";
        boolean z = this.ix.vr().re;
        if (!this.st.p() && lVar != null) {
            com.byazt.vmi.re.st(lVar, i, str2, this.re, this.l, this.st.l(), i2, z ? 1 : 0, str, j, this.eb != -1 ? SystemClock.elapsedRealtime() - this.eb : -1L);
        }
        if (com.byazt.esl.ix.ix) {
            com.byazt.orw.ix.ix("TTMediationSDK", com.byazt.orw.k.st(this.l.q(), "fill") + "AdNetWorkName[" + dm.ek() + "] AdUnitId[" + dm.f() + "] AdType[" + com.byazt.esl.st.st(this.l.f(), dm.re(), dm) + "] 请求成功 (loadSort=" + dm.x() + ",showSort=" + dm.c() + ")");
            return;
        }
        com.byazt.orw.ix.ix("TTMediationSDK", com.byazt.orw.k.st(this.l.q(), "fill") + "AdNetWorkName[" + dm.ek() + "] AdType[" + com.byazt.esl.st.st(this.l.f(), dm.re(), dm) + "] 请求成功");
    }

    private String st(String str) {
        com.byazt.sa.k st = com.byazt.de.ix.st().st(str);
        if (st != null) {
            return st.ix();
        }
        return null;
    }
}
