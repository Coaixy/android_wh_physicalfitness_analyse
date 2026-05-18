package com.byazt.hk;

import android.app.Activity;
import android.app.Dialog;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.byazt.cft.lg;
import com.byazt.pk.sl;
import com.byazt.pk.t;
import com.byazt.pk.v;
import com.byazt.tuv.dm;
import com.byazt.uc.m;
import com.byazt.uj.ax;
import com.byazt.uj.mi;
import com.byazt.ys.iy;
import com.byazt.ys.q;
import com.tencent.smtt.sdk.QbSdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1056, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k extends ax {
    public com.byazt.ml.ix dm;
    public com.byazt.ob.l eb;
    public com.byazt.esl.l ix;
    public View k;
    public com.byazt.wf.ix l;
    public com.byazt.pll.ix lg;
    public com.byazt.pll.l mi;
    public com.byazt.ob.ix re;
    public lg st;

    public k(lg lgVar, com.byazt.esl.l lVar, com.byazt.wf.ix ixVar, com.byazt.ml.ix ixVar2) {
        this.st = lgVar;
        this.dm = ixVar2;
        this.ix = lVar;
        if (lVar != null && lVar.tp() == 3) {
            this.ix.mi(true);
        }
        this.l = ixVar;
        v();
    }

    private void ax() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null) {
            return;
        }
        if (lVar.o()) {
            this.ix.st((com.byazt.lfw.st) new com.byazt.lfw.k() { // from class: com.byazt.hk.k.5
                @Override // com.byazt.lfw.k
                public void st(View view, String str, int i) {
                    if (k.this.re != null) {
                        k.this.re.st(view, str, i);
                    }
                }

                @Override // com.byazt.lfw.k
                public void st(float f, float f2) {
                    if (k.this.re != null) {
                        k.this.re.st((View) null, f, f2);
                    }
                }

                @Override // com.byazt.lfw.st
                public void st(View view) {
                    if (k.this.re != null) {
                        k.this.re.st(view, 0);
                    }
                    k.this.e();
                }

                @Override // com.byazt.lfw.st
                public void st() {
                    k.this.st((View) null);
                }
            });
        } else {
            this.ix.st(new com.byazt.lfw.st() { // from class: com.byazt.hk.k.6
                @Override // com.byazt.lfw.st
                public void st(View view) {
                    if (k.this.re != null) {
                        k.this.re.st(view, 0);
                    }
                    k.this.e();
                }

                @Override // com.byazt.lfw.st
                public void st() {
                    k.this.st((View) null);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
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

    private void ek() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null) {
            return;
        }
        if (lVar.o()) {
            this.ix.st((com.byazt.tuv.ix) new com.byazt.tuv.re() { // from class: com.byazt.hk.k.7
                @Override // com.byazt.tuv.re
                public void st(View view, String str, int i) {
                    if (k.this.re != null) {
                        k.this.re.st(view, str, i);
                    }
                }

                @Override // com.byazt.tuv.re
                public void st(float f, float f2) {
                    if (k.this.re != null) {
                        k.this.re.st((View) null, f, f2);
                    }
                }

                @Override // com.byazt.tuv.ix
                public void st(View view) {
                    if (k.this.re != null) {
                        k.this.re.st(view, 0);
                    }
                    k.this.e();
                }

                @Override // com.byazt.tuv.ix
                public void st() {
                    k.this.st((View) null);
                }
            });
        } else {
            this.ix.st((com.byazt.tuv.ix) new com.byazt.tuv.l() { // from class: com.byazt.hk.k.8
                @Override // com.byazt.tuv.ix
                public void st(View view) {
                    if (k.this.re != null) {
                        k.this.re.st(view, 0);
                    }
                    k.this.e();
                }

                @Override // com.byazt.tuv.ix
                public void st() {
                    k.this.st((View) null);
                }
            });
        }
    }

    private void iy() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null) {
            return;
        }
        int tp = lVar.tp();
        if (tp != 4) {
            if (tp == 5) {
                ax();
                return;
            } else if (tp == 3) {
                sl();
                return;
            }
        }
        ek();
    }

    private void sl() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null) {
            return;
        }
        lVar.st(new com.byazt.per.st() { // from class: com.byazt.hk.k.4
            @Override // com.byazt.sx.st
            public void f_() {
                if (k.this.ix.q() != null) {
                    k.this.ix.q().st(0, "banner ad closed", false);
                }
            }

            @Override // com.byazt.sx.st
            public void ix(View view) {
                k.this.st(view);
            }

            @Override // com.byazt.sx.st
            public void st(@NonNull com.byazt.rc.st stVar) {
            }

            @Override // com.byazt.sx.st
            public void st(View view) {
                if (k.this.re != null) {
                    k.this.re.st(view, 0);
                }
                k.this.e();
            }
        });
    }

    private void v() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null) {
            return;
        }
        lVar.st(new dm() { // from class: com.byazt.hk.k.1
            @Override // com.byazt.tuv.dm
            public void eb() {
                if (k.this.eb != null) {
                    k.this.eb.eb();
                }
            }

            @Override // com.byazt.tuv.dm
            public void ix() {
                if (k.this.eb != null) {
                    k.this.eb.ix();
                }
            }

            @Override // com.byazt.tuv.dm
            public void k() {
                if (k.this.eb != null) {
                    k.this.eb.k();
                }
            }

            @Override // com.byazt.tuv.dm
            public void l() {
                if (k.this.eb != null) {
                    k.this.eb.l();
                }
            }

            @Override // com.byazt.tuv.dm
            public void st() {
                if (k.this.eb != null) {
                    k.this.eb.st();
                }
            }

            @Override // com.byazt.tuv.dm
            public void st(com.byazt.rc.st stVar) {
                String str;
                long j;
                long currentTimeMillis = System.currentTimeMillis();
                if (q.st(k.this.ix)) {
                    str = q.ix();
                    j = System.currentTimeMillis() - currentTimeMillis;
                } else {
                    str = null;
                    j = -1;
                }
                com.byazt.vmi.re.st(k.this.ix, k.this.l, (com.byazt.rc.st) null, 2, 0, str, j);
                if (stVar == null || k.this.eb == null) {
                    return;
                }
                k.this.eb.st(stVar.st, -1);
            }

            @Override // com.byazt.tuv.dm
            public void st(long j, long j2) {
                if (k.this.eb != null) {
                    k.this.eb.st(j, j2);
                }
            }
        });
        this.ix.st(new com.byazt.bru.ix() { // from class: com.byazt.hk.k.2
            @Override // com.byazt.bru.ix
            public void ix() {
            }

            @Override // com.byazt.bru.ix
            public void st() {
                if (k.this.mi != null) {
                    k.this.mi.st();
                }
            }

            @Override // com.byazt.bru.ix
            public void ix(long j, long j2, String str, String str2) {
                if (k.this.mi != null) {
                    k.this.mi.l(j, j2, str, str2);
                }
            }

            @Override // com.byazt.bru.ix
            public void st(long j, long j2, int i, int i2, String str, String str2) {
                if (k.this.mi != null) {
                    k.this.mi.st(j, j2, str, str2);
                }
            }

            @Override // com.byazt.bru.ix
            public void st(long j, long j2, String str, String str2) {
                if (k.this.mi != null) {
                    k.this.mi.ix(j, j2, str, str2);
                }
            }

            @Override // com.byazt.bru.ix
            public void st(long j, String str, String str2) {
                if (k.this.mi != null) {
                    k.this.mi.st(j, str, str2);
                }
            }

            @Override // com.byazt.bru.ix
            public void st(String str, String str2) {
                if (k.this.mi != null) {
                    k.this.mi.st(str, str2);
                }
            }
        });
    }

    @Override // com.byazt.uj.ax
    public Map<String, Object> dm() {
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
            String st = iy.st(com.byazt.ys.ax.st(this.l, this.ix, true));
            if (!TextUtils.isEmpty(st)) {
                z.put("get_show_ecpm_info", st);
            }
        }
        return com.byazt.dx.ix.st(z, this.ix.jz());
    }

    @Override // com.byazt.uj.dm
    public void ix(Double d) {
    }

    @Override // com.byazt.uj.ax
    public com.byazt.yq.eb lg() {
        return new m(new l(this.st, this.ix, this.l));
    }

    @Override // com.byazt.uj.ax
    public String m() {
        return null;
    }

    @Override // com.byazt.uj.ax
    public void mi() {
    }

    @Override // com.byazt.uj.dm
    public void st(Double d) {
    }

    @Override // com.byazt.uj.ax
    public void eb() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            try {
                lVar.f();
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
            }
        }
    }

    @Override // com.byazt.uj.ax
    public void k() {
        com.byazt.ob.ix ixVar;
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            if (lVar.o()) {
                iy();
                this.ix.v();
                st(this.ix);
                if (this.ix.tp() != 3 || (ixVar = this.re) == null) {
                    return;
                }
                ixVar.st((View) null, -1.0f, -2.0f);
                return;
            }
            com.byazt.ml.ix ixVar2 = this.dm;
            if (ixVar2 == null) {
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 自渲染信息流转模板，开发者未提供MediationNativeToBannerListener，将无法展示该广告");
                return;
            }
            try {
                View st = ixVar2.st(new com.byazt.uc.lg(this.ix) { // from class: com.byazt.hk.k.3
                    @Override // com.byazt.uc.lg, com.byazt.uh.st
                    public void st(final Activity activity, final ViewGroup viewGroup, final List<View> list, final List<View> list2, final List<View> list3, final com.byazt.ml.k kVar) {
                        k.this.st(true, new Handler.Callback() { // from class: com.byazt.hk.k.3.1
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(@NonNull Message message) {
                                if (k.this.ix == null) {
                                    return false;
                                }
                                k.this.ix.st(activity, viewGroup, list, list2, list3, com.byazt.tuv.m.st(kVar), null);
                                return false;
                            }
                        });
                    }
                });
                this.k = st;
                if (st != null) {
                    com.byazt.ob.ix ixVar3 = this.re;
                    if (ixVar3 != null) {
                        ixVar3.st(st, 0.0f, 0.0f);
                        return;
                    }
                    return;
                }
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 自渲染信息流转模板，getMediationBannerViewFromNativeAd()返回null，将无法展示该广告");
                com.byazt.ob.ix ixVar4 = this.re;
                if (ixVar4 != null) {
                    ixVar4.st((View) null, "渲染失败", QbSdk.EXTENSION_INIT_FAILURE);
                }
            } catch (Throwable th) {
                com.byazt.orw.ix.st("TTMediationSDK", "--==-- 自渲染信息流转模板，getMediationBannerViewFromNativeAd()发生异常，将无法展示该广告，信息如下：");
                com.byazt.hd.ax.st(th);
            }
        }
    }

    @Override // com.byazt.uj.ax
    public int l() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.aa();
        }
        return -1;
    }

    @Override // com.byazt.uj.ax
    public com.byazt.uj.k re() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.tk();
        }
        return null;
    }

    @Override // com.byazt.uj.dm
    public void st(Double d, String str, String str2) {
    }

    @Override // com.byazt.uj.ax
    public int ix() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.n();
        }
        return -1;
    }

    @Override // com.byazt.uj.ax
    public void st(JSONObject jSONObject) {
    }

    @Override // com.byazt.uj.ax
    public View st() {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            if (lVar.o()) {
                com.byazt.vmi.re.st(this.l);
                if (this.ix.vf() != null) {
                    this.ix.vf().st();
                }
                com.byazt.esl.l lVar2 = this.ix;
                com.byazt.vmi.re.st(lVar2, this.l, lVar2.ab(), 0);
                View lg = this.ix.lg();
                this.k = lg;
                return lg;
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(this.ix);
            com.byazt.vmi.re.st(arrayList, this.l, 0);
        }
        return null;
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.ob.ix ixVar) {
        this.re = ixVar;
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.ob.st stVar) {
        this.re = stVar;
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.pll.l lVar) {
        this.mi = lVar;
    }

    @Override // com.byazt.uj.ax
    public mi st(Activity activity) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            return lVar.st(activity);
        }
        return null;
    }

    @Override // com.byazt.uj.ax
    public void st(Activity activity, com.byazt.pz.st stVar) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar == null || activity == null) {
            return;
        }
        lVar.st(activity, stVar);
    }

    @Override // com.byazt.uj.ax
    public void st(Dialog dialog, Integer[] numArr) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            lVar.st(dialog, numArr);
        }
    }

    @Override // com.byazt.uj.ax
    public void st(String str) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            lVar.ut(str);
        }
    }

    @Override // com.byazt.uj.ax
    public void st(int i) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            lVar.p(i);
        }
    }

    @Override // com.byazt.uj.ax
    public void st(com.byazt.ob.l lVar) {
        this.eb = lVar;
    }

    @Override // com.byazt.uj.ax
    public void st(boolean z) {
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            lVar.m(z);
        }
    }

    @Override // com.byazt.uj.dm
    public void st(com.byazt.pll.ix ixVar) {
        this.lg = ixVar;
        com.byazt.esl.l lVar = this.ix;
        if (lVar != null) {
            lVar.st(ixVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(View view) {
        com.byazt.esl.l lVar;
        String str;
        long j;
        if (this.l == null || (lVar = this.ix) == null) {
            return;
        }
        lVar.re(true);
        com.byazt.ob.ix ixVar = this.re;
        if (ixVar != null) {
            ixVar.ix(view, 0);
        }
        com.byazt.orw.ix.st("TTMediationSDK", com.byazt.orw.k.st(this.l.q(), "show_listen") + "adSlotId：" + this.ix.oy() + "，广告类型：" + com.byazt.esl.st.st(this.ix.tf()));
        t st = t.st();
        StringBuilder sb = new StringBuilder();
        sb.append(this.l.q());
        st.mi(sb.toString());
        t.st().ix(this.l.q());
        v.st().ix(this.l.q(), this.ix.oy());
        sl.st().ix(this.l.q(), this.ix.oy());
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
        com.byazt.oo.l.st(this.l.q(), this.ix);
    }

    private void st(com.byazt.esl.l lVar) {
        if (com.byazt.cm.ix.ix().ut()) {
            com.byazt.vmi.re.st(lVar, this.l, q.st(), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(boolean z, Handler.Callback callback) {
        com.byazt.vmi.re.st(this.l);
        if (this.ix != null) {
            iy();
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
}
