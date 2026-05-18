package com.byazt.cft;

import android.app.Activity;
import android.content.Context;
import com.byazt.hd.ax;
import com.huawei.openalliance.ad.constant.br;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 37, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class m extends ix {
    public boolean f;
    public boolean iy;

    public interface st {
        void st();
    }

    public m(Context context) {
        super(context);
        this.iy = false;
        this.f = false;
    }

    private boolean ix(com.byazt.esl.l lVar, Activity activity, Object obj, String str) {
        if (!lVar.vr(this.eb) || lVar.ja()) {
            return false;
        }
        if (!jf()) {
            com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.ix(this.eb, lVar.oy()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + com.byazt.esl.st.st(lVar.tf()) + ",isReady()：" + lVar.vr(this.eb));
            st(lVar, activity, obj, str);
            return true;
        }
        if (!k(lVar) || com.byazt.ylr.st.st(lVar.px(), lVar.h(), lVar.tp())) {
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- 插全屏轮播中，不能轮播的自定义adn跳过");
            return false;
        }
        com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.ix(this.eb, lVar.oy()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + com.byazt.esl.st.st(lVar.tf()) + ",isReady()：" + lVar.vr(this.eb));
        st(lVar, activity, obj, str);
        return true;
    }

    private boolean k(com.byazt.esl.l lVar) {
        return !lVar.hp() || lVar.x() == 1;
    }

    public boolean c() {
        return this.iy;
    }

    public void dw() {
        com.byazt.esl.l lVar;
        if (this.re.ja() || (lVar = this.k) == null || lVar.tf() == 4) {
            return;
        }
        com.byazt.hxk.k.st().st(this.dm.get(), this.eb, this.re.eb());
    }

    public boolean gi() {
        List<com.byazt.np.m> list;
        try {
            list = ix();
        } catch (Throwable th) {
            ax.st(th);
            list = null;
        }
        return com.byazt.ys.ax.st(this.l.mi(), this.l.m(), this.l.dm(), this.re, this.sl, this.eb, this.re.eb(), list);
    }

    public boolean jf() {
        return false;
    }

    public void l(final com.byazt.esl.l lVar) {
        if (this.re.ja()) {
            return;
        }
        com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.cft.m.1
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.esl.l lVar2 = lVar;
                if (lVar2 == null || !lVar2.oc() || !lVar.sj() || (m.this.k instanceof com.byazt.iz.ix)) {
                    return;
                }
                com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.ix(m.this.eb, lVar.oy()) + "在show时触发了预加载【" + lVar.px() + "】, loadSort: " + lVar.eg() + ", showSort: " + lVar.qk());
                m.this.f = true;
                com.byazt.hxk.k st2 = com.byazt.hxk.k.st();
                Context context = m.this.dm.get();
                m mVar = m.this;
                st2.ix(context, mVar.eb, mVar.re.eb());
            }
        });
    }

    public void st(boolean z) {
        this.iy = z;
    }

    public void st(com.byazt.qjd.ix ixVar) {
        boolean z;
        com.byazt.np.ix ixVar2;
        if (this.k.h() == 10 || this.k.h() == 8 || this.k.h() == 7) {
            boolean z2 = (this.k.oc() && this.k.sj() && com.byazt.hxk.k.st().l(this.eb, this.re.eb())) ? false : true;
            com.byazt.wf.ix ixVar3 = this.re;
            r2 = (ixVar3 == null || !(ixVar3.f() == 10 || this.re.f() == 8) || (ixVar2 = this.mi) == null || ixVar2.ek() == 0) ? z2 : true;
            if (this.k.tf() == 4) {
                z = false;
                if (this.k.eu() || !com.byazt.jkx.st.st().k(this.eb, this.k.oy(), this.re.eb())) {
                }
                com.byazt.jkx.st.st().st(this.k.oy(), this.re, ixVar != null ? ixVar.z() : null, z, ixVar != null ? ixVar.ab() : null, (com.byazt.np.lg) null, this.dm.get());
                return;
            }
        }
        z = r2;
        if (this.k.eu()) {
        }
    }

    private boolean l(com.byazt.esl.l lVar, Activity activity, Object obj, String str) {
        if (!lVar.vr(this.eb) || lVar.ja()) {
            return false;
        }
        if (jf()) {
            if (k(lVar) && !com.byazt.ylr.st.st(lVar.px(), lVar.h(), lVar.tp())) {
                com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.ix(this.eb, lVar.oy()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + com.byazt.esl.st.st(lVar.tf()) + ",isReady()：" + lVar.vr(this.eb));
                ix(lVar);
                st(lVar, activity, obj, str);
                return true;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "--==--- cache 插全屏轮播中，不能轮播的自定义adn跳过");
            return false;
        }
        com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.ix(this.eb, lVar.oy()) + "弱网情况下没有缓存好的广告,那么直接根据优先级展示，广告类型：" + com.byazt.esl.st.st(lVar.tf()) + ",isReady()：" + lVar.vr(this.eb));
        ix(lVar);
        st(lVar, activity, obj, str);
        return true;
    }

    @Override // com.byazt.cft.ix
    public void st() {
        super.st();
    }

    public void st(Activity activity, Object obj, String str, st stVar) {
        List<com.byazt.np.m> list = null;
        if (!jf()) {
            com.byazt.vmi.re.st(this.re);
            if (this.sl) {
                com.byazt.vmi.re.st((List<com.byazt.esl.l>) null, this.re, 0);
                if (stVar != null) {
                    stVar.st();
                    return;
                }
                return;
            }
        }
        int ix = ix.ix(this.eb);
        if (ix != 0) {
            com.byazt.vmi.re.st((List<com.byazt.esl.l>) null, this.re, ix);
            if (stVar != null) {
                stVar.st();
                return;
            }
            return;
        }
        boolean t = t();
        List<com.byazt.esl.l> g = this.l.g();
        try {
            list = ix();
        } catch (Throwable th) {
            ax.st(th);
        }
        List<com.byazt.np.m> list2 = list;
        if (list2 == null || list2.size() <= 0 || !st(list2, g, t, activity, obj, str)) {
            if (g != null && g.size() > 0) {
                for (com.byazt.esl.l lVar : g) {
                    if (lVar != null && (!t || lVar.sj())) {
                        if (ix(lVar, activity, obj, str)) {
                            return;
                        }
                    }
                }
                if (t && this.k == null) {
                    for (com.byazt.esl.l lVar2 : g) {
                        if (lVar2 != null && ix(lVar2, activity, obj, str)) {
                            return;
                        }
                    }
                }
            }
            com.byazt.vmi.re.st(g, this.re, 0);
            if (stVar != null) {
                stVar.st();
            }
        }
    }

    public void st(com.byazt.esl.l lVar, final Activity activity, final Object obj, final String str) {
        this.k = lVar;
        com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.cft.m.2
            @Override // java.lang.Runnable
            public void run() {
                m mVar = m.this;
                com.byazt.esl.l lVar2 = mVar.k;
                if (lVar2 != null) {
                    com.byazt.bru.ix ixVar = mVar.t;
                    if (ixVar != null) {
                        lVar2.st(ixVar);
                    }
                    m mVar2 = m.this;
                    com.byazt.pll.ix ixVar2 = mVar2.ax;
                    if (ixVar2 != null) {
                        mVar2.k.st(ixVar2);
                    }
                    m mVar3 = m.this;
                    mVar3.l.st(mVar3.k);
                    m.this.k.eb(true);
                    m mVar4 = m.this;
                    mVar4.k.st(mVar4.lg);
                    if (m.this.k.eu()) {
                        com.byazt.jkx.st st2 = com.byazt.jkx.st.st();
                        m mVar5 = m.this;
                        if (st2.k(mVar5.eb, mVar5.k.oy(), m.this.q())) {
                            m mVar6 = m.this;
                            com.byazt.esl.l lVar3 = mVar6.k;
                            com.byazt.fcy.re.st(lVar3, mVar6.eb, lVar3.oy());
                        }
                    }
                    List<com.byazt.esl.l> g = m.this.l.g();
                    com.byazt.jkx.st st3 = com.byazt.jkx.st.st();
                    m mVar7 = m.this;
                    String str2 = mVar7.eb;
                    com.byazt.wf.ix ixVar3 = mVar7.re;
                    st3.st(g, str2, ixVar3, ixVar3.eb(), m.this.k);
                    StringBuilder sb = new StringBuilder();
                    sb.append(com.byazt.orw.k.st(m.this.eb, br.b.V));
                    sb.append("展示的广告类型：");
                    sb.append(com.byazt.esl.st.st(m.this.k.tf()));
                    sb.append(",slotId：");
                    sb.append(m.this.k.oy());
                    sb.append(",slotType:");
                    sb.append(m.this.k.od());
                    sb.append(",isReady()：");
                    m mVar8 = m.this;
                    sb.append(mVar8.k.vr(mVar8.eb));
                    sb.append("，是否为缓存广告:");
                    sb.append(m.this.k.sj());
                    com.byazt.orw.ix.st("TTMediationSDK", sb.toString());
                    m.this.k.st(activity, obj, str);
                    com.byazt.pk.t.st().ix(m.this.eb);
                    com.byazt.pk.sl st4 = com.byazt.pk.sl.st();
                    m mVar9 = m.this;
                    st4.ix(mVar9.eb, mVar9.k.oy());
                    m.this.sl = true;
                    if (m.this.k != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(m.this.k);
                        if (m.this.re.f() == 7 || m.this.re.f() == 10) {
                            com.byazt.dj.st st5 = com.byazt.dj.st.st();
                            com.byazt.wf.ix ixVar4 = m.this.re;
                            st5.st(ixVar4, com.byazt.dj.st.st(ixVar4, arrayList, g));
                        }
                        m.this.st(arrayList);
                    }
                    m mVar10 = m.this;
                    com.byazt.vmi.re.st(mVar10.k, mVar10.re, false, mVar10.jf() ? 1 : 0);
                }
            }
        });
    }

    private boolean st(List<com.byazt.np.m> list, List<com.byazt.esl.l> list2, boolean z, Activity activity, Object obj, String str) {
        com.byazt.esl.l lVar;
        com.byazt.esl.l lVar2;
        HashMap<String, com.byazt.esl.l> ix = ix(list2);
        for (com.byazt.np.m mVar : list) {
            if (mVar != null) {
                String f = mVar.f();
                com.byazt.esl.l lVar3 = ix.get(f);
                if (lVar3 != null) {
                    if (z) {
                        if (lVar3.sj() && ix(lVar3, activity, obj, str)) {
                            return true;
                        }
                    } else if (ix(lVar3, activity, obj, str)) {
                        return true;
                    }
                }
                if (mVar.g() && com.byazt.jkx.st.st().k(this.eb, f, this.re.eb()) && com.byazt.jkx.st.st().st(f, this.re, false) == 3) {
                    com.byazt.jkx.st st2 = com.byazt.jkx.st.st();
                    com.byazt.wf.ix ixVar = this.re;
                    List<com.byazt.hxk.mi> st3 = st2.st(f, ixVar, ixVar.eb());
                    if (st3 != null && st3.size() > 0 && (lVar2 = st3.get(0).st) != null) {
                        if (z) {
                            if (lVar2.sj() && l(lVar2, activity, obj, str)) {
                                return true;
                            }
                        } else if (l(lVar2, activity, obj, str)) {
                            return true;
                        }
                    }
                }
            }
        }
        if (z && this.k == null) {
            for (com.byazt.np.m mVar2 : list) {
                if (mVar2 != null) {
                    String f2 = mVar2.f();
                    com.byazt.esl.l lVar4 = ix.get(f2);
                    if (lVar4 != null && ix(lVar4, activity, obj, str)) {
                        return true;
                    }
                    if (mVar2.g() && com.byazt.jkx.st.st().k(this.eb, f2, this.re.eb()) && com.byazt.jkx.st.st().st(f2, this.re, false) == 3) {
                        com.byazt.jkx.st st4 = com.byazt.jkx.st.st();
                        com.byazt.wf.ix ixVar2 = this.re;
                        List<com.byazt.hxk.mi> st5 = st4.st(f2, ixVar2, ixVar2.eb());
                        if (st5 != null && st5.size() > 0 && (lVar = st5.get(0).st) != null && l(lVar, activity, obj, str)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
