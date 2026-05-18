package com.byazt.zqe;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.byazt.hv.wy;
import com.byazt.uj.ax;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.ai;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 260, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg {
    public boolean st;

    @com.byazt.od.st(st = {0, 1, 260, ai.s})
    public class st extends com.byazt.esl.l {
        public ax dm;
        public com.byazt.ob.ix lg;
        public com.byazt.ob.l m;
        public volatile boolean sl = false;

        public st(ax axVar) {
            Map<String, Object> dm;
            Function function = null;
            this.lg = new com.byazt.ob.ix(function) { // from class: com.byazt.zqe.lg.st.2
                @Override // com.byazt.ob.ix
                public void ix(View view, int i) {
                    if (st.this.st != null) {
                        st.this.st.st();
                    }
                }

                @Override // com.byazt.ob.ix
                public void st(View view, int i) {
                    if (st.this.st != null) {
                        st.this.st.st(view);
                    }
                }

                @Override // com.byazt.ob.ix
                public void st(View view, String str, int i) {
                    if (st.this.st instanceof com.byazt.tuv.re) {
                        ((com.byazt.tuv.re) st.this.st).st(view, str, i);
                    }
                }

                @Override // com.byazt.ob.ix
                public void st(View view, float f, float f2) {
                    if (st.this.st instanceof com.byazt.tuv.re) {
                        ((com.byazt.tuv.re) st.this.st).st(f, f2);
                    }
                }
            };
            this.m = new com.byazt.ob.l(function) { // from class: com.byazt.zqe.lg.st.3
                @Override // com.byazt.ob.l
                public void eb() {
                    if (st.this.ix != null) {
                        st.this.ix.eb();
                    }
                }

                @Override // com.byazt.ob.l
                public void ix() {
                    if (st.this.ix != null) {
                        st.this.ix.ix();
                    }
                }

                @Override // com.byazt.ob.l
                public void k() {
                    if (st.this.ix != null) {
                        st.this.ix.k();
                    }
                }

                @Override // com.byazt.ob.l
                public void l() {
                    if (st.this.ix != null) {
                        st.this.ix.l();
                    }
                }

                @Override // com.byazt.ob.l
                public void st() {
                    if (st.this.ix != null) {
                        st.this.ix.st();
                    }
                }

                @Override // com.byazt.ob.l
                public void st(int i, int i2) {
                    if (st.this.ix != null) {
                        st.this.ix.st(new com.byazt.rc.st(i, "MediaPlayer inter error code:".concat(String.valueOf(i2))));
                    }
                }

                @Override // com.byazt.ob.l
                public void st(long j, long j2) {
                    if (st.this.ix != null) {
                        st.this.ix.st(j, j2);
                    }
                }
            };
            this.dm = axVar;
            v(axVar.ix());
            sl(this.dm.l());
            mi(true);
            if (lg.this.st && (dm = axVar.dm()) != null) {
                double st = com.byazt.gs.ix.st(dm.get(OapsKey.KEY_PRICE));
                com.byazt.orw.ix.st("TTMediationSDK_ECMP", "pangle 模板native 返回的 cpm价格：".concat(String.valueOf(st)));
                st(st <= 0.0d ? 0.0d : st);
            }
            st("ad_id", Long.valueOf(ow()));
            st(MediationConstant.EXTRA_CID, Long.valueOf(er()));
            Map<String, Object> dm2 = this.dm.dm();
            if (dm2 != null) {
                k(dm2);
                st("log_extra", dm2.toString());
            }
            this.dm.st(this.lg);
            this.dm.st(this.m);
        }

        @Override // com.byazt.esl.l
        public long er() {
            ax axVar = this.dm;
            if (axVar != null) {
                return com.byazt.gs.ix.st(axVar.dm());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public String fq() {
            ax axVar = this.dm;
            if (axVar != null) {
                return com.byazt.gs.ix.l(axVar.dm());
            }
            return null;
        }

        @Override // com.byazt.esl.l
        public boolean g() {
            return true;
        }

        @Override // com.byazt.esl.l
        public long ow() {
            ax axVar = this.dm;
            if (axVar != null) {
                return com.byazt.gs.ix.ix(axVar.dm());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.k tk() {
            ax axVar = this.dm;
            return axVar != null ? axVar.re() : super.tk();
        }

        @Override // com.byazt.esl.l
        public void ut(String str) {
            if (this.dm != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle native express: uploadDislikeEvent event = ".concat(String.valueOf(str)));
                this.dm.st(str);
            }
        }

        @Override // com.byazt.esl.l
        public Map<String, Object> z() {
            Map<String, Object> dm;
            ax axVar = this.dm;
            if (axVar == null || (dm = axVar.dm()) == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("coupon", dm.get("coupon"));
            hashMap.put("live_room", dm.get("live_room"));
            hashMap.put("product", dm.get("product"));
            l(hashMap);
            return super.z();
        }

        @Override // com.byazt.esl.l
        public boolean eb() {
            return this.sl;
        }

        @Override // com.byazt.esl.l
        public void f() {
            this.sl = true;
            com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.zqe.lg.st.1
                @Override // java.lang.Runnable
                public void run() {
                    ax axVar = st.this.dm;
                    if (axVar != null) {
                        axVar.eb();
                    }
                }
            });
        }

        @Override // com.byazt.esl.l
        public View lg() {
            ax axVar = this.dm;
            if (axVar != null) {
                return axVar.st();
            }
            return null;
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, com.byazt.pz.st stVar) {
            if (this.dm != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle native express:  activity = " + activity + " pluginDislikeInteractionCallback:" + stVar);
                this.dm.st(activity, stVar);
            }
        }

        @Override // com.byazt.esl.l
        public void v() {
            ax axVar = this.dm;
            if (axVar != null) {
                axVar.k();
            }
        }

        @Override // com.byazt.esl.l
        public void st(Dialog dialog, Integer[] numArr) {
            if (this.dm != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle native express:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.dm.st(dialog, numArr);
            }
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.mi st(Activity activity) {
            ax axVar = this.dm;
            if (axVar != null) {
                return axVar.st(activity);
            }
            return super.st(activity);
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.ix ixVar) {
            ax axVar = this.dm;
            if (axVar != null) {
                axVar.st(ixVar);
            }
        }
    }

    public void st(boolean z, wy wyVar, com.byazt.cy.ix ixVar, final com.byazt.wew.ix ixVar2) {
        if (wyVar == null || ixVar2 == null) {
            return;
        }
        this.st = z;
        wyVar.st(ixVar, new com.byazt.ym.re(null) { // from class: com.byazt.zqe.lg.1
            @Override // com.byazt.ym.re
            public void st(int i, String str) {
                ixVar2.st(new com.byazt.rc.st(i, str));
            }

            @Override // com.byazt.ym.re
            public void st(List<ax> list) {
                if (list == null || list.size() == 0) {
                    ixVar2.st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "load成功但返回广告是空"));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (ax axVar : list) {
                    if (axVar != null) {
                        arrayList.add(lg.this.new st(axVar));
                    }
                }
                ixVar2.st(arrayList);
            }
        });
    }
}
