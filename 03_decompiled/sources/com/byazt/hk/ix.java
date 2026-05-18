package com.byazt.hk;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.cft.lg;
import com.byazt.pk.v;
import com.byazt.tuv.dm;
import com.byazt.uc.t;
import com.byazt.uj.m;
import com.byazt.uj.mi;
import com.byazt.uj.sl;
import com.byazt.ys.ax;
import com.byazt.ys.iy;
import com.byazt.ys.q;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 1056, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class ix extends m {
    public com.byazt.xr.l dm;
    public com.byazt.ev.ix eb;
    public com.byazt.esl.l ix;
    public com.byazt.ev.st k;
    public com.byazt.wf.ix l;
    public com.byazt.pll.l lg;
    public com.byazt.pll.ix m;
    public com.byazt.xr.st mi;
    public View re;
    public lg st;

    public ix(lg lgVar, com.byazt.esl.l lVar, com.byazt.wf.ix ixVar) {
        this.st = lgVar;
        this.ix = lVar;
        if (lVar != null && lVar.tp() == 3) {
            this.ix.mi(true);
        }
        this.l = ixVar;
        gi();
    }

    private void ab() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null || lVar.o()) {
            return;
        }
        com.byazt.orw.ix.ix("TTMediationSDK", "当前广告为自渲染广告，不能使用模版接口进行渲染，请使用registerViewForInteraction进行渲染");
    }

    private void gi() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            lVar.st(new dm() { // from class: com.byazt.hk.ix.1
                @Override // com.byazt.tuv.dm
                public void eb() {
                    if (ix.this.k != null) {
                        ix.this.k.eb(ix.this);
                    }
                }

                @Override // com.byazt.tuv.dm
                public void ix() {
                    if (ix.this.k != null) {
                        ix.this.k.ix(ix.this);
                    }
                }

                @Override // com.byazt.tuv.dm
                public void k() {
                    if (ix.this.k != null) {
                        ix.this.k.k(ix.this);
                    }
                }

                @Override // com.byazt.tuv.dm
                public void l() {
                    if (ix.this.k != null) {
                        ix.this.k.l(ix.this);
                    }
                }

                @Override // com.byazt.tuv.dm
                public void st() {
                    if (ix.this.k != null) {
                        ix.this.k.st(ix.this);
                    }
                }

                @Override // com.byazt.tuv.dm
                public void st(com.byazt.rc.st stVar) {
                    String str;
                    long j;
                    long currentTimeMillis = System.currentTimeMillis();
                    if (q.st(ix.this.ix)) {
                        str = q.ix();
                        j = System.currentTimeMillis() - currentTimeMillis;
                    } else {
                        str = null;
                        j = -1;
                    }
                    com.byazt.vmi.re.st(ix.this.ix, ix.this.l, (com.byazt.rc.st) null, 2, 0, str, j);
                    if (stVar == null || ix.this.k == null) {
                        return;
                    }
                    ix.this.k.st(stVar.st, -1);
                }

                @Override // com.byazt.tuv.dm
                public void st(long j, long j2) {
                    if (ix.this.k != null) {
                        ix.this.k.st(j, j2);
                    }
                }
            });
            this.ix.st(new com.byazt.bru.ix() { // from class: com.byazt.hk.ix.3
                @Override // com.byazt.bru.ix
                public void ix() {
                }

                @Override // com.byazt.bru.ix
                public void st() {
                    if (ix.this.lg != null) {
                        ix.this.lg.st();
                    }
                }

                @Override // com.byazt.bru.ix
                public void ix(long j, long j2, String str, String str2) {
                    if (ix.this.lg != null) {
                        ix.this.lg.l(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(long j, long j2, int i, int i2, String str, String str2) {
                    if (ix.this.lg != null) {
                        ix.this.lg.st(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(long j, long j2, String str, String str2) {
                    if (ix.this.lg != null) {
                        ix.this.lg.ix(j, j2, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(long j, String str, String str2) {
                    if (ix.this.lg != null) {
                        ix.this.lg.st(j, str, str2);
                    }
                }

                @Override // com.byazt.bru.ix
                public void st(String str, String str2) {
                    if (ix.this.lg != null) {
                        ix.this.lg.st(str, str2);
                    }
                }
            });
            this.ix.st(new com.byazt.tuv.lg() { // from class: com.byazt.hk.ix.4
                @Override // com.byazt.tuv.lg
                public void st(int i) {
                    if (ix.this.eb != null) {
                        ix.this.eb.st(i);
                    }
                }
            });
        }
    }

    private void mp() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null) {
            return;
        }
        lVar.st(new com.byazt.per.st() { // from class: com.byazt.hk.ix.7
            @Override // com.byazt.sx.st
            public void f_() {
                if (ix.this.ix.q() != null) {
                    ix.this.ix.q().st(0, "banner ad closed", false);
                }
            }

            @Override // com.byazt.sx.st
            public void ix(View view) {
                ix.this.ix(view);
            }

            @Override // com.byazt.sx.st
            public void st(@NonNull com.byazt.rc.st stVar) {
            }

            @Override // com.byazt.sx.st
            public void st(View view) {
                ix.this.st(view);
            }
        });
    }

    private void ut() {
        String str;
        long j;
        if (this.ix == null || this.l == null) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.ix)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        String str2 = str;
        long j2 = j;
        com.byazt.wq.st.eb(this.l.q());
        com.byazt.esl.l lVar = this.ix;
        com.byazt.vmi.re.ix(lVar, this.l, 0, str2, j2, lVar.mp());
    }

    private void vr() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null) {
            return;
        }
        if (lVar.o()) {
            this.ix.st((com.byazt.tuv.ix) new com.byazt.tuv.re() { // from class: com.byazt.hk.ix.10
                @Override // com.byazt.tuv.re
                public void st(View view, String str, int i) {
                    if (ix.this.dm instanceof com.byazt.ml.eb) {
                        ((com.byazt.ml.eb) ix.this.dm).st(view, str, i);
                    }
                }

                @Override // com.byazt.tuv.re
                public void st(float f, float f2) {
                    if (ix.this.dm != null) {
                        ix.this.dm.st(ix.this.re, f, f2, true);
                    }
                }

                @Override // com.byazt.tuv.ix
                public void st(View view) {
                    ix.this.st(view);
                }

                @Override // com.byazt.tuv.ix
                public void st() {
                    ix.this.ix((View) null);
                }
            });
        } else {
            this.ix.st((com.byazt.tuv.ix) new com.byazt.tuv.l() { // from class: com.byazt.hk.ix.2
                @Override // com.byazt.tuv.ix
                public void st(View view) {
                    ix.this.st(view);
                }

                @Override // com.byazt.tuv.ix
                public void st() {
                    ix.this.ix((View) null);
                }
            });
        }
    }

    private void wy() {
        int tp = this.ix.tp();
        if (tp != 4) {
            if (tp == 5) {
                y();
                return;
            } else if (tp == 3) {
                mp();
                return;
            }
        }
        vr();
    }

    private void y() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null) {
            return;
        }
        if (lVar.o()) {
            this.ix.st((com.byazt.lfw.st) new com.byazt.lfw.k() { // from class: com.byazt.hk.ix.8
                @Override // com.byazt.lfw.k
                public void st(View view, String str, int i) {
                    if (ix.this.dm instanceof com.byazt.ml.eb) {
                        ((com.byazt.ml.eb) ix.this.dm).st(view, str, i);
                    }
                }

                @Override // com.byazt.lfw.k
                public void st(float f, float f2) {
                    if (ix.this.dm != null) {
                        ix.this.dm.st(ix.this.re, f, f2, true);
                    }
                }

                @Override // com.byazt.lfw.st
                public void st(View view) {
                    ix.this.st(view);
                }

                @Override // com.byazt.lfw.st
                public void st() {
                    ix.this.ix((View) null);
                }
            });
        } else {
            this.ix.st(new com.byazt.lfw.st() { // from class: com.byazt.hk.ix.9
                @Override // com.byazt.lfw.st
                public void st(View view) {
                    ix.this.st(view);
                }

                @Override // com.byazt.lfw.st
                public void st() {
                    ix.this.ix((View) null);
                }
            });
        }
    }

    private void z() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null || !lVar.o()) {
            return;
        }
        com.byazt.orw.ix.ix("TTMediationSDK", "当前广告为模版广告，不能使用自渲染接口进行渲染，请使用render进行渲染");
    }

    @Override // com.byazt.uj.t
    public sl ax() {
        com.byazt.esl.l lVar = this.ix;
        return new t(lVar != null ? lVar.mj() : null);
    }

    @Override // com.byazt.uj.t
    public String c() {
        return null;
    }

    @Override // com.byazt.uj.t
    public String dm() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.pr();
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public com.byazt.yq.eb dw() {
        return new com.byazt.uc.m(new l(this.st, this.ix, this.l));
    }

    @Override // com.byazt.uj.t
    public int e() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.aa();
        }
        return -1;
    }

    @Override // com.byazt.uj.t
    public List<sl> ek() {
        ArrayList arrayList = new ArrayList();
        com.byazt.esl.l lVar = this.ix;
        List<String> ws = lVar != null ? lVar.ws() : null;
        com.byazt.esl.l lVar2 = this.ix;
        String lk = lVar2 != null ? lVar2.lk() : null;
        if (ws != null) {
            if (ws.size() != 0) {
                Iterator<String> it = ws.iterator();
                while (it.hasNext()) {
                    arrayList.add(new t(it.next()));
                }
            } else if (!TextUtils.isEmpty(lk)) {
                com.byazt.esl.l lVar3 = this.ix;
                int or = lVar3 != null ? lVar3.or() : 0;
                com.byazt.esl.l lVar4 = this.ix;
                arrayList.add(new t(lk, or, lVar4 != null ? lVar4.zr() : 0));
            }
        }
        return arrayList;
    }

    @Override // com.byazt.uj.t
    public com.byazt.uj.k f() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.tk();
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public com.byazt.uj.eb g() {
        return new com.byazt.uc.k(this.ix);
    }

    @Override // com.byazt.uj.t
    public Map<String, Object> i() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null) {
            return null;
        }
        Map<String, Object> z = lVar.z();
        if (z == null) {
            com.byazt.wf.ix ixVar = this.l;
            z = com.byazt.cft.ix.l(ixVar != null ? ixVar.q() : "");
        }
        if (this.ix.an() && iy.st()) {
            String st = iy.st(ax.st(this.l, this.ix, true));
            if (!TextUtils.isEmpty(st)) {
                z.put("get_show_ecpm_info", st);
            }
        }
        return com.byazt.dx.ix.st(z, this.ix.jz());
    }

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
    }

    @Override // com.byazt.uj.t
    public int iy() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.n();
        }
        return -1;
    }

    @Override // com.byazt.uj.t
    public View jf() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null) {
            return null;
        }
        if (!lVar.o()) {
            return this.ix.m();
        }
        com.byazt.vmi.re.st(this.l);
        if (this.ix.vf() != null) {
            this.ix.vf().st();
        }
        com.byazt.esl.l lVar2 = this.ix;
        com.byazt.vmi.re.st(lVar2, this.l, lVar2.ab(), 0);
        View lg = this.ix.lg();
        this.re = lg;
        return lg;
    }

    @Override // com.byazt.uj.t
    public String lg() {
        com.byazt.esl.l lVar = this.ix;
        return lVar != null ? lVar.u() : "";
    }

    @Override // com.byazt.uj.t
    public int m() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return (int) lVar.xb();
        }
        return 0;
    }

    @Override // com.byazt.uj.t
    public void p() {
        com.byazt.xr.l lVar;
        ab();
        if (this.ix != null) {
            wy();
            this.ix.v();
            st(this.ix);
            if (this.ix.tp() != 3 || (lVar = this.dm) == null) {
                return;
            }
            lVar.st(this.re, -1.0f, -2.0f, true);
        }
    }

    @Override // com.byazt.uj.t
    public com.byazt.uj.l q() {
        return new com.byazt.uc.ix(this.ix);
    }

    @Override // com.byazt.uj.t
    public int sl() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.yx();
        }
        return 0;
    }

    @Override // com.byazt.uj.t
    public void st(com.byazt.xr.ix ixVar) {
    }

    @Override // com.byazt.uj.t
    public String t() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.gv();
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public int v() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.af();
        }
        return 0;
    }

    @Override // com.byazt.uj.t
    public void x() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            try {
                lVar.f();
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
    }

    @Override // com.byazt.uj.t
    public sl eb() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.jm();
        }
        return null;
    }

    @Override // com.byazt.uj.m
    public int k() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            if (lVar.o()) {
                View view = this.re;
                if (view != null) {
                    return view.getHeight();
                }
                return 0;
            }
            com.byazt.esl.l lVar2 = this.ix;
            if (lVar2 != null) {
                return lVar2.nx();
            }
        }
        return 0;
    }

    @Override // com.byazt.uj.m
    public int l() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            if (lVar.o()) {
                View view = this.re;
                if (view != null) {
                    return view.getWidth();
                }
                return 0;
            }
            com.byazt.esl.l lVar2 = this.ix;
            if (lVar2 != null) {
                return lVar2.hb();
            }
        }
        return 0;
    }

    @Override // com.byazt.uj.t
    public String mi() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.fi();
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public Bitmap re() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.us();
        }
        return null;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
    }

    @Override // com.byazt.uj.m
    public com.byazt.lg.st ix() {
        return new com.byazt.uc.l(this.ix);
    }

    @Override // com.byazt.uj.t
    public void ix(Activity activity) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            lVar.ix(activity);
        }
    }

    @Override // com.byazt.uj.m
    public void st(com.byazt.ev.st stVar) {
        this.k = stVar;
    }

    @Override // com.byazt.uj.t
    public void ix(Dialog dialog, Integer[] numArr) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            lVar.st(dialog, numArr);
        }
    }

    @Override // com.byazt.uj.m
    public void st(com.byazt.ev.ix ixVar) {
        this.eb = ixVar;
    }

    @Override // com.byazt.uj.m
    public double st() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.r();
        }
        return 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(View view) {
        com.byazt.esl.l lVar;
        String str;
        long j;
        if (this.l == null || (lVar = this.ix) == null) {
            return;
        }
        lVar.re(true);
        com.byazt.xr.l lVar2 = this.dm;
        if (lVar2 instanceof com.byazt.ml.eb) {
            ((com.byazt.ml.eb) lVar2).ix();
        }
        com.byazt.xr.st stVar = this.mi;
        if (stVar != null) {
            stVar.st(this);
        }
        com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(this.l.q(), "show_listen") + "adSlotId：" + this.ix.oy() + "，广告类型：" + com.byazt.esl.st.st(this.ix.tf()));
        com.byazt.pk.t st = com.byazt.pk.t.st();
        StringBuilder sb = new StringBuilder();
        sb.append(this.l.q());
        st.mi(sb.toString());
        com.byazt.pk.t.st().ix(this.l.q());
        v.st().ix(this.l.q(), this.ix.oy());
        com.byazt.pk.sl.st().ix(this.l.q(), this.ix.oy());
        com.byazt.bsy.l.st(this.ix.ds(), this.l.q(), this.ix.oy());
        if (this.ix.vf() != null) {
            this.ix.vf().st(this.ix);
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (q.st(this.ix)) {
            str = q.ix();
            j = System.currentTimeMillis() - currentTimeMillis;
        } else {
            str = null;
            j = -1;
        }
        String str2 = str;
        long j2 = j;
        boolean wy = this.ix.wy();
        if (!wy) {
            com.byazt.wq.st.mi(this.l.q());
            com.byazt.wq.st.l(this.l.q());
            com.byazt.az.k.st(1, this.l.q(), this.ix.h(), this.ix.w());
        }
        com.byazt.vmi.re.st(this.ix, this.l, 0, str2, j2, wy);
        com.byazt.wf.ix ixVar = this.l;
        com.byazt.oo.l.st(ixVar != null ? ixVar.q() : "", this.ix);
    }

    @Override // com.byazt.uj.t
    public mi st(Activity activity) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.st(activity);
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public mi st(Dialog dialog, Integer[] numArr) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.ix(dialog, numArr);
        }
        return null;
    }

    @Override // com.byazt.uj.t
    public void st(ViewGroup viewGroup, View view, com.byazt.xr.st stVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(view);
        st(viewGroup, (List<View>) null, arrayList, (List<View>) null, (List<View>) null, (View) null, stVar);
    }

    @Override // com.byazt.uj.t
    public void st(ViewGroup viewGroup, List<View> list, List<View> list2, com.byazt.xr.st stVar) {
        st(viewGroup, (List<View>) null, list, list2, (List<View>) null, (View) null, stVar);
    }

    @Override // com.byazt.uj.t
    public void st(ViewGroup viewGroup, List<View> list, List<View> list2, View view, com.byazt.xr.st stVar) {
        st(viewGroup, (List<View>) null, list, list2, (List<View>) null, view, stVar);
    }

    @Override // com.byazt.uj.t
    public void st(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, com.byazt.xr.st stVar) {
        st(viewGroup, list, list2, list3, (List<View>) null, view, stVar);
    }

    @Override // com.byazt.uj.t
    public void st(final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, final List<View> list4, final View view, com.byazt.xr.st stVar) {
        z();
        if (this.ix != null) {
            st(stVar);
            st(false, new Handler.Callback() { // from class: com.byazt.hk.ix.5
                @Override // android.os.Handler.Callback
                public boolean handleMessage(@NonNull Message message) {
                    if (TextUtils.equals(ix.this.ix.px(), MediationConstant.ADN_PANGLE)) {
                        ix.this.ix.st(viewGroup, list, list2, list3, list4, view);
                        return false;
                    }
                    ix.this.ix.st(null, viewGroup, list2, list3, list4, null, list);
                    return false;
                }
            });
        }
    }

    @Override // com.byazt.uj.t
    public void st(final Activity activity, final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, com.byazt.xr.st stVar, final com.byazt.ml.k kVar) {
        z();
        if (this.ix != null) {
            st(stVar);
            st(true, new Handler.Callback() { // from class: com.byazt.hk.ix.6
                @Override // android.os.Handler.Callback
                public boolean handleMessage(@NonNull Message message) {
                    ix.this.ix.st(activity, viewGroup, list, list2, list3, com.byazt.tuv.m.st(kVar), null);
                    return false;
                }
            });
        }
    }

    private void st(com.byazt.xr.st stVar) {
        this.mi = stVar;
    }

    @Override // com.byazt.uj.t
    public void st(com.byazt.pll.l lVar) {
        this.lg = lVar;
    }

    @Override // com.byazt.uj.t
    public void st(com.byazt.xr.l lVar) {
        this.dm = lVar;
    }

    @Override // com.byazt.uj.t
    public void st(Activity activity, com.byazt.pz.st stVar) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null || activity == null) {
            return;
        }
        lVar.st(activity, stVar);
    }

    @Override // com.byazt.uj.t
    public void st(String str) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            lVar.ut(str);
        }
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        this.m = ixVar;
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            lVar.st(ixVar);
        }
    }

    private void st(boolean z, Handler.Callback callback) {
        com.byazt.vmi.re.st(this.l);
        if (this.ix != null) {
            wy();
            if (callback != null) {
                callback.handleMessage(null);
            }
            if (this.ix.vf() != null) {
                this.ix.vf().st();
            }
            st(this.ix);
            HashMap hashMap = new HashMap();
            hashMap.put("has_view_binder", Boolean.valueOf(z));
            com.byazt.esl.l lVar = this.ix;
            com.byazt.vmi.re.st(lVar, this.l, lVar.ab(), 0, hashMap);
            return;
        }
        com.byazt.vmi.re.st((List<com.byazt.esl.l>) null, this.l, 0);
    }

    private void st(com.byazt.esl.l lVar) {
        if (com.byazt.cm.ix.ix().ut()) {
            com.byazt.vmi.re.st(lVar, this.l, q.st(), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(View view) {
        com.byazt.xr.l lVar = this.dm;
        if (lVar instanceof com.byazt.ml.eb) {
            ((com.byazt.ml.eb) lVar).st();
        }
        com.byazt.xr.st stVar = this.mi;
        if (stVar != null) {
            stVar.st(view, this);
        }
        ut();
    }
}
