package com.byazt.zqe;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.byazt.cy.ix;
import com.byazt.hv.wy;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.cdo.oaps.ad.OapsKey;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 260, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends ix {

    @com.byazt.od.st(st = {0, 1, 260, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public class st extends com.byazt.esl.l {
        public com.byazt.wew.ix ax;
        public com.byazt.ym.k dm = new com.byazt.ym.k(null) { // from class: com.byazt.zqe.re.st.1
            @Override // com.byazt.ym.k
            public void ix(com.byazt.uj.v vVar) {
                com.byazt.orw.ix.st("TMe", "pangle full cached 2");
                st.this.v = true;
                st.this.ax.st(st.this, (com.byazt.rc.st) null);
            }

            @Override // com.byazt.ym.k
            public void st(int i, String str) {
                st.this.v = false;
                st.this.ax.st(new com.byazt.rc.st(i, str));
            }

            @Override // com.byazt.ym.k
            public void st(com.byazt.uj.v vVar) {
                if (vVar != null) {
                    st.this.m = vVar;
                    st.this.mi(true);
                    st stVar = st.this;
                    stVar.sl(stVar.m.st());
                    Map<String, Object> ix = st.this.m.ix();
                    com.byazt.orw.ix.k("TTMediationSDK", "PangleFullVideoLoader WaterfallPangleFullVideoLoader extraInfo :".concat(String.valueOf(ix)));
                    if (st.this.t.st() && ix != null) {
                        double st = com.byazt.gs.ix.st(ix.get(OapsKey.KEY_PRICE));
                        com.byazt.orw.ix.st("TTMediationSDK_ECMP", com.byazt.orw.k.ix(st.this.t.ix(), st.this.t.sl()) + "pangle 全屏 返回的 cpm价格：" + st);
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
                            st.this.sl = ((Boolean) obj).booleanValue();
                            com.byazt.orw.ix.st("TTMediationSDK", "pangle 全屏 返回的adnPreload：" + st.this.sl);
                        }
                    }
                    Function function = null;
                    st.this.m.st(new com.byazt.pll.l(function) { // from class: com.byazt.zqe.re.st.1.1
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
                    st.this.m.st(new com.byazt.vj.st(function) { // from class: com.byazt.zqe.re.st.1.2
                        @Override // com.byazt.vj.st
                        public void ix() {
                            if (st.this.mi instanceof com.byazt.per.ix) {
                                st.this.yj().l();
                            }
                        }

                        @Override // com.byazt.vj.st
                        public void k() {
                            if (st.this.mi instanceof com.byazt.per.ix) {
                                st.this.yj().re();
                            }
                        }

                        @Override // com.byazt.vj.st
                        public void l() {
                            if (st.this.mi instanceof com.byazt.per.ix) {
                                st.this.yj().k();
                            }
                        }

                        @Override // com.byazt.vj.st
                        public void st(Bundle bundle) {
                            if (st.this.mi instanceof com.byazt.per.ix) {
                                st.this.yj().g_();
                            }
                        }

                        @Override // com.byazt.vj.st
                        public void st() {
                            if (st.this.mi instanceof com.byazt.per.ix) {
                                st.this.yj().h_();
                            }
                        }
                    });
                    st.this.v = true;
                    st.this.ax.st(st.this);
                    return;
                }
                st.this.ax.st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "请求成功，但无广告可用"));
            }

            @Override // com.byazt.ym.k
            public void st() {
                com.byazt.orw.ix.st("TMe", "pangle full cached");
            }
        };
        public com.byazt.wf.ix ek;
        public com.byazt.uj.v m;
        public boolean sl;
        public com.byazt.rq.ix t;
        public boolean v;

        public st() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.byazt.per.ix yj() {
            return (com.byazt.per.ix) this.mi;
        }

        @Override // com.byazt.esl.l
        public long er() {
            com.byazt.uj.v vVar = this.m;
            if (vVar != null) {
                return com.byazt.gs.ix.st(vVar.ix());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public String fq() {
            com.byazt.uj.v vVar = this.m;
            return vVar != null ? com.byazt.gs.ix.l(vVar.ix()) : "";
        }

        @Override // com.byazt.esl.l
        public boolean oc() {
            return true;
        }

        @Override // com.byazt.esl.l
        public long ow() {
            com.byazt.uj.v vVar = this.m;
            if (vVar != null) {
                return com.byazt.gs.ix.ix(vVar.ix());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public boolean uh() {
            return this.sl;
        }

        @Override // com.byazt.esl.l
        public Map<String, Object> z() {
            Map<String, Object> ix;
            com.byazt.uj.v vVar = this.m;
            if (vVar == null || (ix = vVar.ix()) == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("coupon", ix.get("coupon"));
            hashMap.put("live_room", ix.get("live_room"));
            hashMap.put("product", ix.get("product"));
            l(hashMap);
            return super.z();
        }

        @Override // com.byazt.esl.l
        public boolean eb() {
            return this.m == null;
        }

        @Override // com.byazt.esl.l
        public void f() {
            com.byazt.uj.v vVar = this.m;
            if (vVar != null) {
                vVar.st((com.byazt.vj.st) null);
                this.m.st((com.byazt.pll.l) null);
                this.m.st((com.byazt.pll.ix) null);
                this.m = null;
            }
        }

        @Override // com.byazt.esl.l
        public Integer re() {
            com.byazt.uj.v vVar = this.m;
            return (vVar == null || vVar.k() <= System.currentTimeMillis()) ? 3 : 2;
        }

        public void st(Context context, com.byazt.wf.ix ixVar, com.byazt.rq.ix ixVar2, com.byazt.wew.ix ixVar3) {
            this.t = ixVar2;
            this.ax = ixVar3;
            this.ek = ixVar;
            wy st = re.this.st(context);
            if (st == null) {
                return;
            }
            ix.st st2 = com.byazt.gs.ix.st(this.ek, this.t, false);
            st2.st(1080).ix(1920).k(this.ek.z());
            st.st(st2.st(), this.dm);
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, Object obj, String str) {
            com.byazt.orw.ix.k("TTMediationSDK", "PangleFullVideoLoader WaterfallPangleFullVideoLoader showAd ritScenes:" + obj + "  ritScenesContent: " + str + "  mTTFullScreenVideoAd:" + this.m + "  activity:" + activity);
            com.byazt.uj.v vVar = this.m;
            if (vVar != null) {
                if (obj != null) {
                    vVar.st(activity, obj, str);
                } else {
                    vVar.st(activity);
                }
            }
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.ix ixVar) {
            com.byazt.uj.v vVar = this.m;
            if (vVar != null) {
                vVar.st(ixVar);
            }
        }
    }

    public re(com.byazt.ag.ix ixVar) {
        super(ixVar);
    }

    @Override // com.byazt.wew.ix
    public void ix(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map) {
        if (ixVar2 == null) {
            st(new com.byazt.rc.st("load ad fail adSlot is null"));
        } else {
            new st().st(context.getApplicationContext(), ixVar2, ixVar, this);
        }
    }
}
