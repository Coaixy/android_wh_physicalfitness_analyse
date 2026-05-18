package com.byazt.mt;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.cft.t;
import com.byazt.mjm.v;

@com.byazt.od.st(st = {0, 1, 872, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements com.byazt.vm.l {
    public com.byazt.nk.st ix;
    public boolean k;
    public com.byazt.ym.st l;
    public t st;

    public l(Context context, com.byazt.nk.st stVar, com.byazt.ym.st stVar2, boolean z) {
        this.ix = stVar;
        this.k = z;
        com.byazt.orw.ix.ix("TTMediationSDK", "CSJMSplashLoader 构造函数创建 mAdSlotValueSet = " + this.ix + " mAdSlotValueSet.getCodeId() = " + this.ix.k());
        if (this.ix != null) {
            this.st = new t(context);
            this.l = stVar2;
        }
    }

    @Override // com.byazt.bg.eb
    public void st() {
        st(-1);
    }

    @Override // com.byazt.vm.l
    public void st(int i) {
        final com.byazt.ml.l t;
        com.byazt.orw.ix.ix("TTMediationSDK", "CSJMSplashLoader load timeout = ".concat(String.valueOf(i)));
        com.byazt.dg.st.st().ix();
        com.byazt.wf.ix ixVar = new com.byazt.wf.ix(3, this.ix.wy());
        ixVar.st(this.k);
        if (i != -1) {
            ixVar.re(i);
        }
        com.byazt.nk.ix qj = this.ix.qj();
        this.st.st(ixVar, (qj == null || (t = qj.t()) == null || TextUtils.isEmpty(t.st()) || TextUtils.isEmpty(t.l()) || TextUtils.isEmpty(t.ix())) ? null : new v() { // from class: com.byazt.mt.l.1
            @Override // com.byazt.mjm.v
            public String ix() {
                return t.ix();
            }

            @Override // com.byazt.mjm.v
            public String k() {
                return t.k();
            }

            @Override // com.byazt.mjm.v
            public String l() {
                return t.l();
            }

            @Override // com.byazt.mjm.v
            public int st() {
                String st = t.st();
                st.hashCode();
                switch (st) {
                    case "klevin":
                        return 9;
                    case "pangle":
                        return 1;
                    case "sigmob":
                        return 8;
                    case "xiaomi":
                        return 10;
                    case "ks":
                        return 7;
                    case "gdt":
                        return 3;
                    case "baidu":
                        return 6;
                    case "mintegral":
                        return 4;
                    default:
                        return super.st();
                }
            }
        }, new com.byazt.eqa.l() { // from class: com.byazt.mt.l.2
            @Override // com.byazt.eqa.l
            public void st(com.byazt.rc.st stVar) {
                com.byazt.orw.ix.ix("TTMediationSDK", "CSJMSplashLoader onSplashAdLoadFail");
                if (stVar == null || l.this.l == null) {
                    return;
                }
                com.byazt.bg.st stVar2 = new com.byazt.bg.st(stVar.st, stVar.ix);
                l.this.l.st(stVar2);
                l.this.l.st(null, stVar2);
            }

            @Override // com.byazt.eqa.l
            public void st() {
                com.byazt.orw.ix.ix("TTMediationSDK", "CSJMSplashLoader onSplashAdLoadSuccess");
                if (l.this.l != null) {
                    st stVar = new st(l.this.st, l.this.l);
                    l.this.l.st(stVar);
                    l.this.l.ix(stVar);
                }
            }
        });
    }
}
