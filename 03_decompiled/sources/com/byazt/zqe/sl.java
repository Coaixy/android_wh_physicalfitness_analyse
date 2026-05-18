package com.byazt.zqe;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import com.byazt.cy.ix;
import com.byazt.hd.ax;
import com.byazt.hv.wy;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.cdo.oaps.ad.OapsKey;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 260, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends ix {
    public int ix;

    @com.byazt.od.st(st = {0, 1, 260, 1132})
    public class st extends com.byazt.esl.l {
        public com.byazt.uj.ix lg;
        public Map<String, Object> m;
        public com.byazt.wew.ix sl;
        public com.byazt.wf.ix t;
        public com.byazt.rq.ix v;

        public st(Map<String, Object> map) {
            this.m = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.byazt.per.eb yj() {
            return (com.byazt.per.eb) this.mi;
        }

        @Override // com.byazt.esl.l
        public long er() {
            com.byazt.uj.ix ixVar = this.lg;
            if (ixVar != null) {
                return com.byazt.gs.ix.st(ixVar.re());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public String fq() {
            com.byazt.uj.ix ixVar = this.lg;
            return ixVar != null ? com.byazt.gs.ix.l(ixVar.re()) : "";
        }

        @Override // com.byazt.esl.l
        public void jx() {
            com.byazt.orw.ix.k("TTMediationSDK", "PangleSplashLoader hideSkipButton   WaterfallPangleSplashLoader  mCSJSplashAd:" + this.lg);
            com.byazt.uj.ix ixVar = this.lg;
            if (ixVar != null) {
                ixVar.mi();
            }
        }

        @Override // com.byazt.esl.l
        public long ow() {
            com.byazt.uj.ix ixVar = this.lg;
            if (ixVar != null) {
                return com.byazt.gs.ix.ix(ixVar.re());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public Map<String, Object> z() {
            Map<String, Object> re;
            com.byazt.uj.ix ixVar = this.lg;
            if (ixVar != null && (re = ixVar.re()) != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("coupon", re.get("coupon"));
                hashMap.put("live_room", re.get("live_room"));
                hashMap.put("product", re.get("product"));
                l(hashMap);
            }
            return super.z();
        }

        @Override // com.byazt.esl.l
        public boolean eb() {
            return this.lg == null;
        }

        @Override // com.byazt.esl.l
        public void f() {
            com.byazt.uj.ix ixVar = this.lg;
            if (ixVar != null) {
                ixVar.st((com.byazt.wc.st) null);
                this.lg.st((com.byazt.pll.l) null);
                this.lg.st((com.byazt.wc.ix) null);
                this.lg = null;
            }
        }

        public void st(Context context, com.byazt.wf.ix ixVar, com.byazt.rq.ix ixVar2, com.byazt.wew.ix ixVar3) {
            this.v = ixVar2;
            this.sl = ixVar3;
            this.t = ixVar;
            wy st = sl.this.st(context);
            if (st == null) {
                return;
            }
            Map<String, Object> map = this.m;
            if (map == null) {
                sl.this.ix = 3000;
            } else {
                sl.this.ix = map.get("ad_load_timeout") != null ? ((Integer) this.m.get("ad_load_timeout")).intValue() : 3000;
            }
            ix.st st2 = com.byazt.gs.ix.st(this.t, this.v, false);
            st2.st(this.t.jf()).ix(this.t.i()).st(this.t.sl()).ix(this.t.t());
            st(st, st2.st());
        }

        private void st(wy wyVar, com.byazt.cy.ix ixVar) {
            com.byazt.ym.st stVar = new com.byazt.ym.st(null) { // from class: com.byazt.zqe.sl.st.1
                @Override // com.byazt.ym.st
                @MainThread
                public void ix(com.byazt.uj.ix ixVar2) {
                    com.byazt.orw.ix.k("TTMediationSDK", "new api onSplashRenderSuccess");
                }

                @Override // com.byazt.ym.st
                public void st(com.byazt.uj.ix ixVar2) {
                    com.byazt.orw.ix.k("TTMediationSDK", "new api onSplashLoadSuccess 111");
                    if (ixVar2 == null) {
                        st.this.sl.st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "渲染成功但广告是空"));
                        return;
                    }
                    st.this.lg = ixVar2;
                    st.this.mi(true);
                    st stVar2 = st.this;
                    stVar2.sl(stVar2.lg.eb());
                    Map<String, Object> re = st.this.lg.re();
                    com.byazt.orw.ix.k("TTMediationSDK", "PangleSplashLoader WaterfallPangleSplashLoader extraInfo :".concat(String.valueOf(re)));
                    if (re != null) {
                        st.this.k(re);
                    }
                    if (st.this.v.st() && re != null) {
                        double st = com.byazt.gs.ix.st(re.get(OapsKey.KEY_PRICE));
                        com.byazt.orw.ix.st("TTMediationSDK_ECMP", com.byazt.orw.k.ix(st.this.v.ix(), st.this.v.sl()) + "pangle Splash 返回的 cpm价格：" + st);
                        st stVar3 = st.this;
                        if (st <= 0.0d) {
                            st = 0.0d;
                        }
                        stVar3.st(st);
                    }
                    Function function = null;
                    st.this.lg.st(new com.byazt.pll.l(function) { // from class: com.byazt.zqe.sl.st.1.1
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
                    st.this.lg.st(new com.byazt.wc.st(function) { // from class: com.byazt.zqe.sl.st.1.2
                        @Override // com.byazt.wc.st
                        public void ix(com.byazt.uj.ix ixVar3) {
                            com.byazt.orw.ix.k("TTMediationSDK", "new api onSplashAdClick");
                            if (st.this.mi instanceof com.byazt.per.eb) {
                                st.this.yj().k();
                            }
                        }

                        @Override // com.byazt.wc.st
                        public void st(com.byazt.uj.ix ixVar3) {
                            com.byazt.orw.ix.k("TTMediationSDK", "new api onSplashAdShow");
                            if (st.this.mi instanceof com.byazt.per.eb) {
                                st.this.yj().eb();
                            }
                        }

                        @Override // com.byazt.wc.st
                        public void st(com.byazt.uj.ix ixVar3, int i) {
                            com.byazt.orw.ix.k("TTMediationSDK", "new api onSplashAdClose closeType = ".concat(String.valueOf(i)));
                            if (i != 1 && i != 3) {
                                if (st.this.mi instanceof com.byazt.per.eb) {
                                    st.this.yj().ix(i);
                                }
                            } else if (st.this.mi instanceof com.byazt.per.eb) {
                                st.this.yj().st(i);
                            }
                        }
                    });
                    st.this.lg.st(new com.byazt.wc.ix(function) { // from class: com.byazt.zqe.sl.st.1.3
                        @Override // com.byazt.wc.ix
                        public void ix() {
                            com.byazt.orw.ix.k("TTMediationSDK", "new api onSplashCardClose");
                            if (st.this.mi instanceof com.byazt.per.eb) {
                                st.this.yj().l_();
                            }
                        }

                        @Override // com.byazt.wc.ix
                        public void st(com.byazt.uj.ix ixVar3) {
                            if (ixVar3 != null) {
                                com.byazt.orw.ix.k("TTMediationSDK", "new api onSplashCardReadyToShow csjSplashAd.getSplashCardView()" + ixVar3.k());
                            }
                            if (st.this.mi instanceof com.byazt.per.eb) {
                                st.this.yj();
                            }
                            if (st.this.mi instanceof com.byazt.per.eb) {
                                st.this.yj().k_();
                            }
                        }

                        @Override // com.byazt.wc.ix
                        public void st() {
                            com.byazt.orw.ix.k("TTMediationSDK", "new api onSplashCardClick");
                            try {
                                if (st.this.mi instanceof com.byazt.per.eb) {
                                    st.this.yj().l();
                                }
                            } catch (Throwable th) {
                                ax.st(th);
                            }
                        }
                    });
                    st.this.sl.st(st.this);
                }

                @Override // com.byazt.ym.st
                @MainThread
                public void st(com.byazt.uj.st stVar2) {
                    com.byazt.orw.ix.k("TTMediationSDK", "new api onSplashLoadFail");
                    if (stVar2 != null) {
                        st.this.sl.st(new com.byazt.rc.st(stVar2.st(), stVar2.ix()));
                    } else {
                        st.this.sl.st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "csjAdError is null"));
                    }
                }

                @Override // com.byazt.ym.st
                @MainThread
                public void st(com.byazt.uj.ix ixVar2, com.byazt.uj.st stVar2) {
                    com.byazt.orw.ix.k("TTMediationSDK", "new api onSplashRenderFail");
                    if (stVar2 != null) {
                        st.this.sl.st(new com.byazt.rc.st(stVar2.st(), stVar2.ix()));
                    } else {
                        st.this.sl.st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "csjAdError is null"));
                    }
                }
            };
            if (wyVar != null) {
                wyVar.st(ixVar, stVar, sl.this.ix);
            }
        }

        @Override // com.byazt.esl.l
        public void st(ViewGroup viewGroup) {
            com.byazt.uj.ix ixVar = this.lg;
            if (ixVar == null || viewGroup == null) {
                return;
            }
            ixVar.st(viewGroup);
        }

        @Override // com.byazt.esl.l
        public void st(ViewGroup viewGroup, Activity activity) {
            com.byazt.uj.ix ixVar = this.lg;
            if (ixVar != null) {
                ixVar.st(viewGroup, activity);
            }
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.ix ixVar) {
            com.byazt.uj.ix ixVar2 = this.lg;
            if (ixVar2 != null) {
                ixVar2.st(ixVar);
            }
        }
    }

    public sl(com.byazt.ag.ix ixVar) {
        super(ixVar);
        this.ix = 3000;
    }

    @Override // com.byazt.wew.ix
    public void ix(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map) {
        if (ixVar2 == null) {
            st(new com.byazt.rc.st("load ad fail adSlot is null"));
        } else {
            new st(map).st(context != null ? context.getApplicationContext() : com.byazt.cm.ix.getContext(), ixVar2, ixVar, this);
        }
    }
}
