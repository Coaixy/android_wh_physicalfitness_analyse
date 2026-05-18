package com.byazt.zqe;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.cn;
import com.byazt.uj.ek;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.cdo.oaps.ad.OapsKey;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 260, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v extends ix {
    public com.byazt.wf.ix ix;
    public com.byazt.rq.ix l;

    @com.byazt.od.st(st = {0, 1, 260, 810})
    public class st extends com.byazt.esl.l {
        public com.byazt.ym.mi dm = new AnonymousClass1(null);
        public ek m;
        public Map<String, Object> sl;
        public boolean v;

        public st(Map<String, Object> map) {
            this.sl = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean iv() {
            return !cn.d.equals(v.this.st(MediationConstant.ADN_PANGLE)) && "4.4.0.0".compareTo(v.this.st(MediationConstant.ADN_PANGLE)) > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.byazt.ihi.st yj() {
            return (com.byazt.ihi.st) this.mi;
        }

        @Override // com.byazt.esl.l
        public String ce() {
            ek ekVar = this.m;
            if (ekVar instanceof com.byazt.vi.l) {
                return ((com.byazt.vi.l) ekVar).v();
            }
            return null;
        }

        @Override // com.byazt.esl.l
        public long er() {
            ek ekVar = this.m;
            if (ekVar != null) {
                return com.byazt.gs.ix.st(ekVar.ix());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public String fq() {
            ek ekVar = this.m;
            return ekVar != null ? com.byazt.gs.ix.l(ekVar.ix()) : "";
        }

        @Override // com.byazt.esl.l
        public boolean oc() {
            return true;
        }

        @Override // com.byazt.esl.l
        public long ow() {
            ek ekVar = this.m;
            if (ekVar != null) {
                return com.byazt.gs.ix.ix(ekVar.ix());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public boolean uh() {
            return this.v;
        }

        @Override // com.byazt.esl.l
        public Map<String, Object> z() {
            ek ekVar = this.m;
            if (ekVar != null) {
                l(ekVar.ix());
            }
            return super.z();
        }

        @com.byazt.od.st(st = {0, 1, 260, 2402})
        /* renamed from: com.byazt.zqe.v$st$1, reason: invalid class name */
        public class AnonymousClass1 extends com.byazt.ym.mi {
            public AnonymousClass1(Function function) {
                super(function);
            }

            @Override // com.byazt.ym.mi
            public void ix(ek ekVar) {
                com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward_onRewardVideoCached 2");
                st stVar = st.this;
                v.this.st(stVar, (com.byazt.rc.st) null);
            }

            @Override // com.byazt.ym.mi
            public void st(int i, String str) {
                com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward_onError code:" + i + "  message:" + str);
                v.this.st(new com.byazt.rc.st(i, str));
            }

            @Override // com.byazt.ym.mi
            public void st(ek ekVar) {
                com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward_onRewardVideoAdLoad");
                if (ekVar != null) {
                    st.this.m = ekVar;
                    st.this.mi(true);
                    st stVar = st.this;
                    stVar.sl(stVar.m.st());
                    Map<String, Object> ix = st.this.m.ix();
                    com.byazt.orw.ix.k("TTMediationSDK", "PangleRewardLoader WaterfallPangleRewardLoader extraInfo :".concat(String.valueOf(ix)));
                    if (v.this.l.st() && ix != null) {
                        double st = com.byazt.gs.ix.st(ix.get(OapsKey.KEY_PRICE));
                        com.byazt.orw.ix.st("TTMediationSDK_ECMP", com.byazt.orw.k.ix(v.this.l.ix(), v.this.l.sl()) + "pangle reward 返回的 cpm价格：" + st);
                        st stVar2 = st.this;
                        if (st <= 0.0d) {
                            st = 0.0d;
                        }
                        stVar2.st(st);
                    }
                    if (ix != null) {
                        st.this.k(ix);
                        Object obj = ix.get("materialMetaIsFromPreload");
                        if (obj instanceof Boolean) {
                            st.this.v = ((Boolean) obj).booleanValue();
                            com.byazt.orw.ix.st("TTMediationSDK", "pangle 激励 返回的adnPreload：" + st.this.v);
                        }
                    }
                    Function function = null;
                    st.this.m.st(new com.byazt.pll.l(function) { // from class: com.byazt.zqe.v.st.1.1
                        @Override // com.byazt.pll.l
                        public void ix(long j, long j2, String str, String str2) {
                            if (st.this.l != null) {
                                st.this.l.st(j, j2, str, str2);
                            }
                        }

                        @Override // com.byazt.pll.l
                        public void l(long j, long j2, String str, String str2) {
                            if (st.this.l != null) {
                                st.this.l.ix(j, j2, str, str2);
                            }
                        }

                        @Override // com.byazt.pll.l
                        public void st() {
                            if (st.this.l != null) {
                                st.this.l.st();
                            }
                        }

                        @Override // com.byazt.pll.l
                        public void st(long j, long j2, String str, String str2) {
                            if (st.this.l != null) {
                                st.this.l.st(j, j2, (int) (j != 0 ? j2 / j : 0L), -1, str, str2);
                            }
                        }

                        @Override // com.byazt.pll.l
                        public void st(long j, String str, String str2) {
                            if (st.this.l != null) {
                                st.this.l.st(j, str, str2);
                            }
                        }

                        @Override // com.byazt.pll.l
                        public void st(String str, String str2) {
                            if (st.this.l != null) {
                                st.this.l.st(str, str2);
                            }
                        }
                    });
                    st.this.m.st(new com.byazt.ro.st(function) { // from class: com.byazt.zqe.v.st.1.2
                        @Override // com.byazt.ro.st
                        public void eb() {
                            com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward:onSkippedVideo");
                            if (st.this.mi instanceof com.byazt.ihi.st) {
                                st.this.yj().re();
                            }
                        }

                        @Override // com.byazt.ro.st
                        public void ix() {
                            com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward:onAdClose");
                            if (st.this.mi instanceof com.byazt.ihi.st) {
                                st.this.yj().l();
                            }
                        }

                        @Override // com.byazt.ro.st
                        public void k() {
                            com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward:onVideoError");
                            if (st.this.mi instanceof com.byazt.ihi.st) {
                                st.this.yj().eb();
                            }
                        }

                        @Override // com.byazt.ro.st
                        public void l() {
                            com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward:onVideoComplete");
                            if (st.this.mi instanceof com.byazt.ihi.st) {
                                st.this.yj().k();
                            }
                        }

                        @Override // com.byazt.ro.st
                        public void st(Bundle bundle) {
                            com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward:onAdShow");
                            if (st.this.mi instanceof com.byazt.ihi.st) {
                                st.this.yj().i_();
                            }
                        }

                        @Override // com.byazt.ro.st
                        public void st() {
                            com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward:onAdVideoBarClick");
                            if (st.this.mi instanceof com.byazt.ihi.st) {
                                st.this.yj().j_();
                            }
                        }

                        @Override // com.byazt.ro.st
                        @Deprecated
                        public void st(final boolean z, final int i, final String str, final int i2, final String str2) {
                            if (st.this.iv()) {
                                com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward:onRewardVerify-------------2");
                                if (st.this.mi instanceof com.byazt.ihi.st) {
                                    st.this.yj().st(new com.byazt.ucq.st() { // from class: com.byazt.zqe.v.st.1.2.1
                                        @Override // com.byazt.ucq.st
                                        public float ix() {
                                            int i3 = i;
                                            if (i3 >= 0) {
                                                return i3;
                                            }
                                            if (v.this.ix != null) {
                                                return v.this.ix.dw();
                                            }
                                            return 0.0f;
                                        }

                                        @Override // com.byazt.ucq.st
                                        public Map<String, Object> k() {
                                            HashMap hashMap = new HashMap();
                                            hashMap.put("errorCode", Integer.valueOf(i2));
                                            hashMap.put(MediationConstant.KEY_ERROR_MSG, str2);
                                            return hashMap;
                                        }

                                        @Override // com.byazt.ucq.st
                                        public String l() {
                                            return !TextUtils.isEmpty(str) ? str : v.this.ix != null ? v.this.ix.c() : "";
                                        }

                                        @Override // com.byazt.ucq.st
                                        public boolean st() {
                                            return z;
                                        }
                                    });
                                }
                            }
                        }

                        @Override // com.byazt.ro.st
                        public void st(final boolean z, final int i, final Bundle bundle) {
                            if (st.this.iv()) {
                                return;
                            }
                            com.byazt.orw.ix.k("GROMORE_SS_REWARD_VERIFY", "csj-onRewardArrived =".concat(String.valueOf(z)));
                            if (st.this.mi instanceof com.byazt.ihi.st) {
                                st.this.yj().st(new com.byazt.ucq.st() { // from class: com.byazt.zqe.v.st.1.2.2
                                    @Override // com.byazt.ucq.st
                                    public float ix() {
                                        float f = bundle != null ? r0.getInt(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_AMOUNT) : 0.0f;
                                        if (f >= 0.0f) {
                                            return f;
                                        }
                                        if (v.this.ix != null) {
                                            return v.this.ix.dw();
                                        }
                                        return 0.0f;
                                    }

                                    @Override // com.byazt.ucq.st
                                    public Map<String, Object> k() {
                                        HashMap hashMap = new HashMap();
                                        hashMap.put(MediationConstant.KEY_EXTRA_INFO, bundle);
                                        hashMap.put(MediationConstant.KEY_REWARD_TYPE, Integer.valueOf(i));
                                        return hashMap;
                                    }

                                    @Override // com.byazt.ucq.st
                                    public String l() {
                                        Bundle bundle2 = bundle;
                                        String string = bundle2 != null ? bundle2.getString(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_NAME) : "";
                                        return !TextUtils.isEmpty(string) ? string : v.this.ix != null ? v.this.ix.c() : "";
                                    }

                                    @Override // com.byazt.ucq.st
                                    public boolean st() {
                                        return z;
                                    }
                                });
                            }
                        }
                    });
                    st stVar3 = st.this;
                    v.this.st(stVar3);
                    return;
                }
                v.this.st(new com.byazt.rc.st("请求成功，但无广告可用"));
            }

            @Override // com.byazt.ym.mi
            public void st() {
                com.byazt.orw.ix.k("TTMediationSDK", "pangle_reward_onRewardVideoCached");
            }
        }

        @Override // com.byazt.esl.l
        public boolean eb() {
            return this.m == null;
        }

        @Override // com.byazt.esl.l
        public void f() {
            ek ekVar = this.m;
            if (ekVar != null) {
                ekVar.st((com.byazt.pll.l) null);
                this.m.st((com.byazt.ro.st) null);
                this.m.st((com.byazt.pll.ix) null);
                this.m = null;
            }
        }

        @Override // com.byazt.esl.l
        public Integer re() {
            ek ekVar = this.m;
            return (ekVar == null || ekVar.k() <= System.currentTimeMillis()) ? 3 : 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
        
            if (android.text.TextUtils.isEmpty(r0) == false) goto L13;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void st(android.content.Context r9) {
            /*
                r8 = this;
                com.byazt.zqe.v r0 = com.byazt.zqe.v.this
                com.byazt.hv.wy r9 = r0.st(r9)
                if (r9 != 0) goto L9
                return
            L9:
                com.byazt.zqe.v r0 = com.byazt.zqe.v.this
                com.byazt.wf.ix r0 = com.byazt.zqe.v.st(r0)
                java.util.Map r0 = r0.y()
                if (r0 == 0) goto L28
                java.lang.String r1 = "pangle"
                java.lang.Object r0 = r0.get(r1)
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto L28
                java.lang.String r0 = (java.lang.String) r0
                boolean r1 = android.text.TextUtils.isEmpty(r0)
                if (r1 != 0) goto L28
                goto L2a
            L28:
                java.lang.String r0 = ""
            L2a:
                com.byazt.zqe.v r1 = com.byazt.zqe.v.this
                com.byazt.wf.ix r2 = com.byazt.zqe.v.st(r1)
                com.byazt.zqe.v r1 = com.byazt.zqe.v.this
                com.byazt.rq.ix r1 = com.byazt.zqe.v.ix(r1)
                java.lang.String r3 = r1.sl()
                com.byazt.zqe.v r1 = com.byazt.zqe.v.this
                com.byazt.rq.ix r1 = com.byazt.zqe.v.ix(r1)
                java.lang.String r4 = r1.e()
                com.byazt.zqe.v r1 = com.byazt.zqe.v.this
                com.byazt.rq.ix r1 = com.byazt.zqe.v.ix(r1)
                java.lang.String r5 = r1.iy()
                com.byazt.zqe.v r1 = com.byazt.zqe.v.this
                com.byazt.rq.ix r1 = com.byazt.zqe.v.ix(r1)
                java.lang.String r6 = r1.c()
                r7 = 0
                com.byazt.cy.ix$st r1 = com.byazt.gs.ix.st(r2, r3, r4, r5, r6, r7)
                com.byazt.zqe.v r2 = com.byazt.zqe.v.this
                com.byazt.wf.ix r2 = com.byazt.zqe.v.st(r2)
                java.lang.String r2 = r2.qj()
                com.byazt.cy.ix$st r2 = r1.re(r2)
                com.byazt.cy.ix$st r0 = r2.eb(r0)
                com.byazt.zqe.v r2 = com.byazt.zqe.v.this
                com.byazt.wf.ix r2 = com.byazt.zqe.v.st(r2)
                java.lang.String r2 = r2.c()
                com.byazt.cy.ix$st r0 = r0.m(r2)
                com.byazt.zqe.v r2 = com.byazt.zqe.v.this
                com.byazt.wf.ix r2 = com.byazt.zqe.v.st(r2)
                int r2 = r2.dw()
                com.byazt.cy.ix$st r0 = r0.dm(r2)
                r2 = 1080(0x438, float:1.513E-42)
                com.byazt.cy.ix$st r0 = r0.st(r2)
                r2 = 1920(0x780, float:2.69E-42)
                com.byazt.cy.ix$st r0 = r0.ix(r2)
                com.byazt.zqe.v r2 = com.byazt.zqe.v.this
                com.byazt.wf.ix r2 = com.byazt.zqe.v.st(r2)
                int r2 = r2.z()
                r0.k(r2)
                com.byazt.cy.ix r0 = r1.st()
                com.byazt.ym.mi r1 = r8.dm
                r9.st(r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.zqe.v.st.st(android.content.Context):void");
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, Object obj, String str) {
            ek ekVar = this.m;
            if (ekVar != null) {
                if (obj != null) {
                    ekVar.st(activity, obj, str);
                } else {
                    ekVar.st(activity);
                }
            }
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.ix ixVar) {
            com.byazt.orw.ix.k("TTMediationSDK", "PangleRewardLoader WaterfallPangleRewardLoader setAdInteractionListener pluginTTAdInteractionListener:" + ixVar + "  mTTRewardVideoAd: " + this.m);
            ek ekVar = this.m;
            if (ekVar != null) {
                ekVar.st(ixVar);
            }
        }
    }

    public v(com.byazt.ag.ix ixVar) {
        super(ixVar);
    }

    public void l() {
        st(new com.byazt.rc.st("load ad fail adSlot is null"));
    }

    @Override // com.byazt.wew.ix
    public void ix(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map) {
        this.ix = ixVar2;
        this.l = ixVar;
        if (ixVar2 == null) {
            l();
        } else {
            new st(map).st(context != null ? context.getApplicationContext() : com.byazt.cm.ix.getContext());
        }
    }
}
