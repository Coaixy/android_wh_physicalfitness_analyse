package com.byazt.cft;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.hd.ax;
import com.byazt.ys.q;
import com.huawei.openalliance.ad.constant.br;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 37, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class re extends ix implements com.byazt.per.st {
    public boolean e;
    public com.byazt.sx.ix ix;
    public com.byazt.sx.k iy;
    public com.byazt.sx.st st;

    public re(Context context) {
        super(context);
        this.e = false;
    }

    public void eb() {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            lVar.iy();
        }
    }

    @Override // com.byazt.cft.ix
    public com.byazt.rc.l ek() {
        if (this.e) {
            return super.ek();
        }
        return null;
    }

    @Override // com.byazt.sx.st
    public void f_() {
        com.byazt.sx.st stVar = this.st;
        if (stVar != null) {
            stVar.f_();
        }
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void ix(@NonNull com.byazt.rc.st stVar) {
        com.byazt.sx.ix ixVar = this.ix;
        if (ixVar != null) {
            ixVar.st(stVar);
        }
    }

    public com.byazt.uj.k jf() {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            return lVar.tk();
        }
        return null;
    }

    public int k() {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            return lVar.n();
        }
        return 0;
    }

    public boolean l() {
        List<com.byazt.np.m> list;
        try {
            list = ix();
        } catch (Throwable th) {
            ax.st(th);
            list = null;
        }
        return com.byazt.ys.ax.st(this.l.mi(), this.l.m(), this.l.dm(), this.re, this.sl, this.eb, this.re.eb(), list);
    }

    @Override // com.byazt.cft.ix, com.byazt.xvd.st
    public void mi() {
        com.byazt.sx.ix ixVar = this.ix;
        if (ixVar != null) {
            ixVar.st();
        }
    }

    public void re() {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            lVar.e();
        }
    }

    public void st(com.byazt.wf.ix ixVar, com.byazt.sx.ix ixVar2) {
        st(ixVar);
        this.lg = this;
        this.ix = ixVar2;
        lg();
    }

    @Override // com.byazt.sx.st
    public void ix(View view) {
        String str;
        long j;
        this.e = true;
        if (this.st != null) {
            com.byazt.pk.t.st().mi(this.eb);
            com.byazt.pk.t.st().ix(this.eb);
            this.st.ix(view);
        }
        if (this.k != null) {
            com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(this.eb, "show_listen") + "adSlotId：" + this.k.oy() + "，广告类型：" + com.byazt.esl.st.st(this.k.tf()));
            com.byazt.pk.v.st().ix(this.eb, this.k.oy());
            com.byazt.pk.sl.st().ix(this.eb, this.k.oy());
        }
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            com.byazt.bsy.l.st(lVar.ds(), this.eb, this.k.oy());
        }
        st(true);
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        com.byazt.vmi.re.st(this.k, this.re, 0, str, j, false);
        com.byazt.wq.st.mi(this.re.q());
        com.byazt.wq.st.l(this.re.q());
        com.byazt.az.k.st(1, this.re.q(), this.k.h(), this.k.w());
        com.byazt.oo.l.st(this.eb, this.k);
    }

    public void k(String str) {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            lVar.ut(str);
        }
    }

    private void l(final com.byazt.rc.st stVar) {
        com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.cft.re.2
            @Override // java.lang.Runnable
            public void run() {
                if (re.this.st != null) {
                    re.this.st.st(stVar);
                }
            }
        });
    }

    public void st(com.byazt.sx.k kVar) {
        this.iy = kVar;
    }

    private com.byazt.sx.l l(final com.byazt.esl.l lVar) {
        return new com.byazt.sx.l() { // from class: com.byazt.cft.re.3
            @Override // com.byazt.sx.l
            public int dm() {
                return lVar.n();
            }

            @Override // com.byazt.sx.l
            public double eb() {
                return lVar.xb();
            }

            @Override // com.byazt.sx.l
            @Nullable
            public String ix() {
                return lVar.mj();
            }

            @Override // com.byazt.sx.l
            @Nullable
            public String k() {
                return lVar.u();
            }

            @Override // com.byazt.sx.l
            @Nullable
            public String l() {
                return lVar.lk();
            }

            @Override // com.byazt.sx.l
            public int lg() {
                return lVar.aa();
            }

            @Override // com.byazt.sx.l
            public com.byazt.tuv.st m() {
                if (!lVar.qm()) {
                    return null;
                }
                com.byazt.tuv.st stVar = new com.byazt.tuv.st();
                stVar.k(lVar.vz());
                stVar.eb(lVar.wg());
                stVar.st(lVar.vu());
                stVar.re(lVar.uj());
                stVar.mi(lVar.gh());
                stVar.dm(lVar.jn());
                stVar.st(lVar.ez());
                stVar.ix(lVar.id());
                stVar.l(lVar.oj());
                stVar.st(lVar.gu());
                stVar.ix(lVar.rt());
                return stVar;
            }

            @Override // com.byazt.sx.l
            @Nullable
            public String mi() {
                return lVar.gv();
            }

            @Override // com.byazt.sx.l
            @Nullable
            public List<String> re() {
                return lVar.ws();
            }

            @Override // com.byazt.sx.l
            public com.byazt.uj.k sl() {
                com.byazt.esl.l lVar2 = lVar;
                if (lVar2 != null) {
                    return lVar2.tk();
                }
                return null;
            }

            @Override // com.byazt.sx.l
            @Nullable
            public String st() {
                return lVar.fi();
            }

            @Override // com.byazt.sx.l
            public boolean v() {
                return lVar.g();
            }

            @Override // com.byazt.sx.l
            public com.byazt.uj.mi ix(Activity activity) {
                com.byazt.esl.l lVar2 = lVar;
                if (lVar2 != null) {
                    return lVar2.st(activity);
                }
                return null;
            }

            @Override // com.byazt.sx.l
            public void st(@NonNull Activity activity, @NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable List<View> list3, com.byazt.tuv.m mVar) {
                lVar.st(activity, viewGroup, list, list2, list3, mVar, null);
            }

            @Override // com.byazt.sx.l
            @Nullable
            public com.byazt.mjm.ix st(Activity activity) {
                return st(activity, (Map<String, Object>) null);
            }

            @Override // com.byazt.sx.l
            public com.byazt.uj.mi ix(Dialog dialog, Integer[] numArr) {
                com.byazt.esl.l lVar2 = lVar;
                if (lVar2 != null) {
                    return lVar2.ix(dialog, numArr);
                }
                return null;
            }

            @Override // com.byazt.sx.l
            @Nullable
            public com.byazt.mjm.ix st(Activity activity, Map<String, Object> map) {
                final com.byazt.uj.mi st = lVar.st(activity);
                return new com.byazt.mjm.ix() { // from class: com.byazt.cft.re.3.1
                    @Override // com.byazt.mjm.ix
                    public void st() {
                        com.byazt.uj.mi miVar = st;
                        if (miVar != null) {
                            miVar.st();
                        }
                    }

                    @Override // com.byazt.mjm.ix
                    public void st(final com.byazt.mjm.mi miVar) {
                        com.byazt.uj.mi miVar2 = st;
                        if (miVar2 != null) {
                            miVar2.st(new com.byazt.pz.st(null) { // from class: com.byazt.cft.re.3.1.1
                                @Override // com.byazt.pz.st
                                public void ix() {
                                    com.byazt.mjm.mi miVar3 = miVar;
                                    if (miVar3 != null) {
                                        miVar3.st();
                                    }
                                }

                                @Override // com.byazt.pz.st
                                public void st() {
                                    com.byazt.mjm.mi miVar3 = miVar;
                                    if (miVar3 != null) {
                                        miVar3.ix();
                                    }
                                }

                                @Override // com.byazt.pz.st
                                public void st(int i, String str, boolean z) {
                                    com.byazt.mjm.mi miVar3 = miVar;
                                    if (miVar3 != null) {
                                        miVar3.st(i, str);
                                    }
                                }
                            });
                        }
                    }
                };
            }

            @Override // com.byazt.sx.l
            public void st(Activity activity, com.byazt.pz.st stVar) {
                com.byazt.esl.l lVar2 = lVar;
                if (lVar2 != null) {
                    lVar2.st(activity, stVar);
                }
            }

            @Override // com.byazt.sx.l
            public void st(Dialog dialog, Integer[] numArr) {
                com.byazt.esl.l lVar2 = lVar;
                if (lVar2 != null) {
                    lVar2.st(dialog, numArr);
                }
            }
        };
    }

    public void st(com.byazt.sx.st stVar) {
        this.st = stVar;
    }

    private View st(Context context, com.byazt.esl.l lVar) {
        this.k = lVar;
        this.l.st(lVar);
        this.k.eb(true);
        this.k.st(this.lg);
        if (this.k.eu() && com.byazt.jkx.st.st().k(this.eb, this.k.oy(), this.re.eb())) {
            com.byazt.esl.l lVar2 = this.k;
            com.byazt.fcy.re.st(lVar2, this.eb, lVar2.oy());
        }
        st(false);
        com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(this.eb, br.b.V) + "展示的广告类型：" + com.byazt.esl.st.st(this.k.tf()) + ",slotId：" + this.k.oy() + ",slotType:" + this.k.od());
        final View lg = this.k.lg();
        if (!this.k.hp() && this.k.tp() == 4 && !this.k.o()) {
            com.byazt.sx.k kVar = this.iy;
            if (kVar == null) {
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- banner混出自渲染信息流，但未提供GMNativeToBannerListener，将无法展示该广告");
            } else {
                try {
                    lg = kVar.st(l(this.k));
                    if (lg == null) {
                        com.byazt.orw.ix.st("TTMediationSDK", "--==-- banner混出自渲染信息流，getGMBannerViewFromNativeAd()返回null，将无法展示该广告");
                    }
                } catch (Throwable th) {
                    com.byazt.orw.ix.st("TTMediationSDK", "--==-- banner混出自渲染信息流，getGMBannerViewFromNativeAd()发生异常，将无法展示该广告，信息如下：");
                    ax.st(th);
                }
            }
        }
        if (this.k.g() && context != null) {
            this.k.st((Activity) context, new com.byazt.pz.st(null) { // from class: com.byazt.cft.re.1
                @Override // com.byazt.pz.st
                public void st(int i, String str, boolean z) {
                    View view = lg;
                    if (view != null) {
                        View view2 = (View) view.getParent();
                        if (view2 instanceof ViewGroup) {
                            ((ViewGroup) view2).removeViewInLayout(lg);
                        }
                    }
                }
            });
        }
        return lg;
    }

    public void ix(com.byazt.pll.ix ixVar) {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            lVar.st(ixVar);
        }
    }

    public synchronized View st(Context context) {
        List<com.byazt.np.m> list;
        View view;
        com.byazt.esl.l lVar;
        com.byazt.esl.l next;
        com.byazt.esl.l lVar2;
        com.byazt.vmi.re.st(this.re);
        if (this.sl) {
            com.byazt.vmi.re.st((List<com.byazt.esl.l>) null, this.re, 0);
            l(new com.byazt.rc.st(40052, com.byazt.rc.st.st(40052)));
            return null;
        }
        int ix = ix.ix(this.eb);
        if (ix != 0) {
            com.byazt.vmi.re.st((List<com.byazt.esl.l>) null, this.re, ix);
            l(new com.byazt.rc.st(ix, com.byazt.rc.st.st(ix)));
            return null;
        }
        List<com.byazt.esl.l> g = this.l.g();
        try {
            list = ix();
        } catch (Throwable th) {
            ax.st(th);
            list = null;
        }
        if (list != null && list.size() > 0) {
            HashMap<String, com.byazt.esl.l> ix2 = ix(g);
            view = null;
            for (com.byazt.np.m mVar : list) {
                if (mVar != null) {
                    String f = mVar.f();
                    com.byazt.esl.l lVar3 = ix2.get(f);
                    if (lVar3 != null && lVar3.vr(this.eb) && !lVar3.ja() && (view = st(context, lVar3)) != null) {
                        break;
                    }
                    if (mVar.g() && com.byazt.jkx.st.st().k(this.eb, f, this.re.eb()) && com.byazt.jkx.st.st().st(f, this.re, false) == 3) {
                        com.byazt.jkx.st st = com.byazt.jkx.st.st();
                        com.byazt.wf.ix ixVar = this.re;
                        List<com.byazt.hxk.mi> st2 = st.st(f, ixVar, ixVar.eb());
                        if (st2 != null && st2.size() > 0 && (lVar2 = st2.get(0).st) != null && lVar2.vr(this.eb) && !lVar2.ja()) {
                            ix(lVar2);
                            view = st(context, lVar2);
                            if (view != null) {
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            view = null;
        }
        if (view == null && g != null && g.size() > 0) {
            Iterator<com.byazt.esl.l> it = g.iterator();
            while (it.hasNext() && ((next = it.next()) == null || !next.vr(this.eb) || next.ja() || (view = st(context, next)) == null)) {
            }
        }
        if (view != null) {
            this.sl = true;
            List<com.byazt.esl.l> g2 = this.l.g();
            com.byazt.jkx.st st3 = com.byazt.jkx.st.st();
            String str = this.eb;
            com.byazt.wf.ix ixVar2 = this.re;
            st3.st(g2, str, ixVar2, ixVar2.eb(), this.k);
            if (this.k != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.k);
                com.byazt.dj.st st4 = com.byazt.dj.st.st();
                com.byazt.wf.ix ixVar3 = this.re;
                st4.st(ixVar3, com.byazt.dj.st.st(ixVar3, arrayList, g2));
                st(arrayList);
            }
            com.byazt.vmi.re.st(this.k, this.re, false, 0);
            if (this.st != null && (lVar = this.k) != null && lVar.tf() == 2) {
                com.byazt.orw.ix.st("ADMOB_EVENT", com.byazt.orw.k.ix(this.eb, this.k.oy()) + "mTTAdBannerListener-->Admob--->onAdShow......");
                com.byazt.pk.t.st().mi(this.eb);
                com.byazt.pk.t.st().ix(this.eb);
                this.st.ix(null);
                if (this.k != null) {
                    com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(this.eb, "show_listen") + "adSlotId：" + this.k.oy() + "，广告类型：" + com.byazt.esl.st.st(this.k.tf()));
                    com.byazt.pk.v.st().ix(this.eb, this.k.oy());
                    com.byazt.pk.sl.st().ix(this.eb, this.k.oy());
                }
                com.byazt.esl.l lVar4 = this.k;
                if (lVar4 != null) {
                    com.byazt.bsy.l.st(lVar4.ds(), this.eb, this.k.oy());
                }
                st(true);
                com.byazt.vmi.re.st(this.k, this.re, 0, (String) null, 0L, false);
                com.byazt.oo.l.st(this.eb, this.k);
            }
            return view;
        }
        com.byazt.vmi.re.st(g, this.re, 0);
        l(new com.byazt.rc.st(40052, com.byazt.rc.st.st(40052)));
        return null;
    }

    private void st(boolean z) {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null && lVar.eu() && com.byazt.jkx.st.st().k(this.eb, this.k.oy(), this.re.eb())) {
            com.byazt.jkx.st.st().st(this.k.oy(), this.re, this.l.z(), z, this.l.ab(), this.l.vr(), this.dm.get());
        }
    }

    @Override // com.byazt.cft.ix
    public void st() {
        if (!this.sl) {
            com.byazt.jkx.st st = com.byazt.jkx.st.st();
            List<com.byazt.esl.l> g = this.l.g();
            String str = this.eb;
            com.byazt.wf.ix ixVar = this.re;
            st.st(g, str, ixVar, ixVar.eb(), this.k);
        }
        super.st();
        this.st = null;
        this.ix = null;
    }

    @Override // com.byazt.sx.st
    public void st(View view) {
        String str;
        long j;
        com.byazt.sx.st stVar = this.st;
        if (stVar != null) {
            stVar.st(view);
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        String str2 = str;
        long j2 = j;
        com.byazt.wq.st.eb(this.re.q());
        com.byazt.esl.l lVar = this.k;
        com.byazt.vmi.re.ix(lVar, this.re, 0, str2, j2, lVar.mp());
    }

    @Override // com.byazt.sx.st
    public void st(@NonNull com.byazt.rc.st stVar) {
        String str;
        long j;
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.k)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        com.byazt.vmi.re.st(this.k, this.re, stVar, 1, 0, str, j);
        l(stVar);
    }

    public void st(Activity activity, com.byazt.pz.st stVar) {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            lVar.st(activity, stVar);
        }
    }

    public void st(Dialog dialog, Integer[] numArr) {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            lVar.st(dialog, numArr);
        }
    }

    public com.byazt.uj.mi st(Activity activity) {
        com.byazt.esl.l lVar = this.k;
        if (lVar != null) {
            return lVar.st(activity);
        }
        return null;
    }

    public void st(com.byazt.pll.l lVar) {
        com.byazt.esl.l lVar2 = this.k;
        if (lVar2 != null) {
            lVar2.st(lVar);
        }
    }

    public void st(com.byazt.ob.l lVar) {
        com.byazt.esl.l lVar2 = this.k;
        if (lVar2 != null) {
            lVar2.st(lVar);
        }
    }
}
