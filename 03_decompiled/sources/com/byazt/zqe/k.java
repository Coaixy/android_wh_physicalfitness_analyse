package com.byazt.zqe;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.byazt.hv.wy;
import com.byazt.uj.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.cdo.oaps.ad.OapsKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 260, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {

    @com.byazt.od.st(st = {0, 1, 260, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st extends com.byazt.esl.l {
        public com.byazt.ob.ix dm;
        public com.byazt.ob.l lg;
        public ax m;

        public st(ax axVar, boolean z) {
            Map<String, Object> dm;
            Function function = null;
            this.dm = new com.byazt.ob.ix(function) { // from class: com.byazt.zqe.k.st.1
                @Override // com.byazt.ob.ix
                public void ix(View view, int i) {
                    if (st.this.re != null) {
                        st.this.re.st();
                    }
                }

                @Override // com.byazt.ob.ix
                public void st(View view, int i) {
                    if (st.this.re != null) {
                        st.this.re.st(view);
                    }
                }

                @Override // com.byazt.ob.ix
                public void st(View view, String str, int i) {
                    if (st.this.re instanceof com.byazt.lfw.k) {
                        ((com.byazt.lfw.k) st.this.re).st(view, str, i);
                    }
                }

                @Override // com.byazt.ob.ix
                public void st(View view, float f, float f2) {
                    if (st.this.re instanceof com.byazt.lfw.k) {
                        ((com.byazt.lfw.k) st.this.re).st(f, f2);
                    }
                }
            };
            this.lg = new com.byazt.ob.l(function) { // from class: com.byazt.zqe.k.st.2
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
            this.m = axVar;
            v(axVar.ix());
            sl(this.m.l());
            mi(true);
            if (z && (dm = axVar.dm()) != null) {
                double st = com.byazt.gs.ix.st(dm.get(OapsKey.KEY_PRICE));
                com.byazt.orw.ix.st("TTMediationSDK_ECMP", "pangle 模板draw 返回的 cpm价格：".concat(String.valueOf(st)));
                st(st <= 0.0d ? 0.0d : st);
            }
            this.m.st(this.dm);
            this.m.st(this.lg);
            st("ad_id", Long.valueOf(ow()));
            st(MediationConstant.EXTRA_CID, Long.valueOf(er()));
            Map<String, Object> dm2 = this.m.dm();
            if (dm2 != null) {
                k(dm2);
                st("log_extra", dm2.toString());
            }
        }

        @Override // com.byazt.esl.l
        public long er() {
            ax axVar = this.m;
            if (axVar != null) {
                return com.byazt.gs.ix.st(axVar.dm());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public String fq() {
            ax axVar = this.m;
            return axVar != null ? com.byazt.gs.ix.l(axVar.dm()) : "";
        }

        @Override // com.byazt.esl.l
        public boolean g() {
            return true;
        }

        @Override // com.byazt.esl.l
        public long ow() {
            ax axVar = this.m;
            if (axVar != null) {
                return com.byazt.gs.ix.ix(axVar.dm());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.k tk() {
            ax axVar = this.m;
            return axVar != null ? axVar.re() : super.tk();
        }

        @Override // com.byazt.esl.l
        public void ut(String str) {
            if (this.m != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw express: uploadDislikeEvent event = ".concat(String.valueOf(str)));
                this.m.st(str);
            }
        }

        @Override // com.byazt.esl.l
        public Map<String, Object> z() {
            Map<String, Object> dm;
            ax axVar = this.m;
            if (axVar == null || (dm = axVar.dm()) == null) {
                return null;
            }
            l(dm);
            return super.z();
        }

        @Override // com.byazt.esl.l
        public boolean eb() {
            return this.m == null;
        }

        @Override // com.byazt.esl.l
        public void f() {
            ax axVar = this.m;
            if (axVar != null) {
                axVar.eb();
                this.m = null;
            }
        }

        @Override // com.byazt.esl.l
        public View lg() {
            ax axVar = this.m;
            if (axVar != null) {
                return axVar.st();
            }
            return null;
        }

        @Override // com.byazt.esl.l
        public void m(boolean z) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw express : setCanInterruptVideoPlay b = ".concat(String.valueOf(z)));
            ax axVar = this.m;
            if (axVar != null) {
                axVar.st(z);
            }
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, com.byazt.pz.st stVar) {
            if (this.m != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw express:  activity = " + activity + " pluginDislikeInteractionCallback:" + stVar);
                this.m.st(activity, stVar);
            }
        }

        @Override // com.byazt.esl.l
        public void v() {
            ax axVar = this.m;
            if (axVar != null) {
                axVar.k();
            }
        }

        @Override // com.byazt.esl.l
        public void st(Dialog dialog, Integer[] numArr) {
            if (this.m != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw express:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.m.st(dialog, numArr);
            }
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.mi st(Activity activity) {
            ax axVar = this.m;
            if (axVar != null) {
                return axVar.st(activity);
            }
            return super.st(activity);
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.l lVar) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw express: setDownloadListener pluginTTAppDownloadListener = ".concat(String.valueOf(lVar)));
            ax axVar = this.m;
            if (axVar != null) {
                axVar.st(lVar);
            }
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.ix ixVar) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw express: setAdInteractionListener pluginTTAdInteractionListener = ".concat(String.valueOf(ixVar)));
            ax axVar = this.m;
            if (axVar != null) {
                axVar.st(ixVar);
            }
        }
    }

    public void st(final boolean z, wy wyVar, com.byazt.cy.ix ixVar, final com.byazt.wew.ix ixVar2) {
        if (wyVar == null || ixVar2 == null) {
            return;
        }
        wyVar.ix(ixVar, new com.byazt.ym.re(null) { // from class: com.byazt.zqe.k.1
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
                        arrayList.add(new st(axVar, z));
                    }
                }
                ixVar2.st(arrayList);
            }
        });
    }
}
