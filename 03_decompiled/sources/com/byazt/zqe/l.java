package com.byazt.zqe;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.byazt.hv.wy;
import com.byazt.uj.t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.cdo.oaps.ad.OapsKey;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 260, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {

    @com.byazt.od.st(st = {0, 1, 260, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st extends com.byazt.esl.l {
        public com.byazt.xr.st dm = new com.byazt.xr.st(0 == true ? 1 : 0) { // from class: com.byazt.zqe.l.st.3
            @Override // com.byazt.xr.st
            public void ix(View view, t tVar) {
                if (st.this.re != null) {
                    st.this.re.st(view);
                }
            }

            @Override // com.byazt.xr.st
            public void st(View view, t tVar) {
                if (st.this.re != null) {
                    st.this.re.st(view);
                }
            }

            @Override // com.byazt.xr.st
            public void st(t tVar) {
                if (st.this.re != null) {
                    st.this.re.st();
                }
            }
        };
        public com.byazt.ev.st lg = new com.byazt.ev.st(0 == true ? 1 : 0) { // from class: com.byazt.zqe.l.st.4
            @Override // com.byazt.ev.st
            public void eb(com.byazt.uj.m mVar) {
                if (st.this.ix != null) {
                    st.this.ix.eb();
                }
            }

            @Override // com.byazt.ev.st
            public void ix(com.byazt.uj.m mVar) {
                if (st.this.ix != null) {
                    st.this.ix.ix();
                }
            }

            @Override // com.byazt.ev.st
            public void k(com.byazt.uj.m mVar) {
                if (st.this.ix != null) {
                    st.this.ix.k();
                }
            }

            @Override // com.byazt.ev.st
            public void l(com.byazt.uj.m mVar) {
                if (st.this.ix != null) {
                    st.this.ix.l();
                }
            }

            @Override // com.byazt.ev.st
            public void st(com.byazt.uj.m mVar) {
                if (st.this.ix != null) {
                    st.this.ix.st();
                }
            }

            @Override // com.byazt.ev.st
            public void st(int i, int i2) {
                if (st.this.ix != null) {
                    st.this.ix.st(new com.byazt.rc.st(i, "Android MediaPlay Error Code :".concat(String.valueOf(i2))));
                }
            }

            @Override // com.byazt.ev.st
            public void st(long j, long j2) {
                if (st.this.ix != null) {
                    st.this.ix.st(j, j2);
                }
            }
        };
        public com.byazt.uj.lg m;
        public int v;

        /* JADX WARN: Multi-variable type inference failed */
        public st(com.byazt.uj.lg lgVar, boolean z) {
            Map<String, Object> i;
            this.m = lgVar;
            com.byazt.uj.l q = lgVar.q();
            if (q != null) {
                i(q.st());
                p(q.l());
                c(q.k());
                dw(q.ix());
                HashMap hashMap = new HashMap();
                Map<String, String> eb = q.eb();
                if (eb != null && eb.size() > 0) {
                    hashMap.putAll(eb);
                }
                eb(hashMap);
                if (com.byazt.gs.ix.st("5.1.0.0")) {
                    x(q.re());
                }
                if (com.byazt.gs.ix.st("5.4.0.3")) {
                    sl(q.mi());
                }
                if (com.byazt.gs.ix.st("6.8.1.6")) {
                    m(q.dm());
                }
                v(q.lg());
            }
            wy(lgVar.mi());
            mp(lgVar.dm());
            z(lgVar.lg());
            gi(lgVar.ax() != null ? lgVar.ax().l() : null);
            v(lgVar.iy());
            sl(lgVar.e());
            y(lgVar.t());
            k(lgVar.m());
            dm(lgVar.e() == 4);
            mi(false);
            if (lgVar.iy() == 16 || lgVar.iy() == 3 || lgVar.iy() == 2 || lgVar.iy() == 131) {
                if (lgVar.ek() != null && !lgVar.ek().isEmpty() && lgVar.ek().get(0) != null) {
                    com.byazt.uj.sl slVar = lgVar.ek().get(0);
                    qj(slVar.l());
                    q(slVar.st());
                    f(slVar.ix());
                }
            } else if (lgVar.iy() != 4) {
                com.byazt.uj.sl eb2 = lgVar.eb();
                if (eb2 == null && lgVar.ek() != null && !lgVar.ek().isEmpty() && lgVar.ek().get(0) != null) {
                    eb2 = lgVar.ek().get(0);
                }
                if (eb2 != null) {
                    qj(eb2.l());
                    q(eb2.st());
                    f(eb2.ix());
                }
            } else if (lgVar.ek() != null && lgVar.ek().size() > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator<com.byazt.uj.sl> it = lgVar.ek().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().l());
                }
                st(arrayList);
            }
            if (z && (i = lgVar.i()) != null) {
                double st = com.byazt.gs.ix.st(i.get(OapsKey.KEY_PRICE));
                com.byazt.orw.ix.st("TTMediationSDK_ECMP", "pangle draw 返回的 cpm价格：".concat(String.valueOf(st)));
                st(st <= 0.0d ? 0.0d : st);
            }
            this.m.st(this.lg);
            st("ad_id", Long.valueOf(ow()));
            st(MediationConstant.EXTRA_CID, Long.valueOf(er()));
            st("duration", Double.valueOf(this.m.st()));
            Map<String, Object> i2 = this.m.i();
            if (i2 != null) {
                k(i2);
                st("log_extra", i2.toString());
            }
        }

        @Override // com.byazt.esl.l
        public int af() {
            if (this.m == null) {
                return super.af();
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : getAppCommentNum = " + this.m.v());
            return this.m.v();
        }

        @Override // com.byazt.esl.l
        public long er() {
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                return com.byazt.gs.ix.st(lgVar.i());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.eb fh() {
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar == null) {
                return super.fh();
            }
            com.byazt.uj.eb g = lgVar.g();
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : getDownloadStatusController = ".concat(String.valueOf(g)));
            return g;
        }

        @Override // com.byazt.esl.l
        public String fq() {
            com.byazt.uj.lg lgVar = this.m;
            return lgVar != null ? com.byazt.gs.ix.l(lgVar.i()) : "";
        }

        @Override // com.byazt.esl.l
        public boolean g() {
            return true;
        }

        @Override // com.byazt.esl.l
        public int hb() {
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                return lgVar.l();
            }
            return 0;
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.sl jm() {
            if (this.m == null) {
                return super.jm();
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : getVideoCoverImage = " + this.m.eb());
            return this.m.eb();
        }

        @Override // com.byazt.esl.l
        public int nx() {
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                return lgVar.k();
            }
            return 0;
        }

        @Override // com.byazt.esl.l
        public long ow() {
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                return com.byazt.gs.ix.ix(lgVar.i());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public double r() {
            if (this.m == null) {
                return super.r();
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : getVideoDuration = " + this.m.st());
            return this.m.st();
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.k tk() {
            if (this.m == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : getDislikeInfo");
            return this.m.f();
        }

        @Override // com.byazt.esl.l
        public Bitmap us() {
            if (this.m == null) {
                return super.us();
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : getAdLogo = " + this.m.re());
            return this.m.re();
        }

        @Override // com.byazt.esl.l
        public void ut(String str) {
            if (this.m != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : uploadDislikeEvent event = ".concat(String.valueOf(str)));
                this.m.st(str);
            }
        }

        @Override // com.byazt.esl.l
        public Map<String, Object> z() {
            Map<String, Object> i;
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar == null || (i = lgVar.i()) == null) {
                return null;
            }
            l(i);
            return super.z();
        }

        private void ix(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                try {
                    lgVar.st(new com.byazt.ev.ix(null) { // from class: com.byazt.zqe.l.st.1
                        @Override // com.byazt.ev.ix
                        public void st(int i) {
                            if (st.this.eb != null) {
                                st.this.eb.st(i);
                            }
                        }
                    });
                } catch (Throwable th) {
                    ax.st(th);
                }
                this.m.st(viewGroup, list, list2, list3, list4, view, this.dm);
            }
        }

        @Override // com.byazt.esl.l
        public com.byazt.tuv.eb dm() {
            if (vr()) {
                return new com.byazt.tuv.eb() { // from class: com.byazt.zqe.l.st.2
                    @Override // com.byazt.tuv.eb
                    public void ix(long j) {
                        if (st.this.m == null || st.this.m.ix() == null) {
                            return;
                        }
                        st.this.m.ix().ix(j);
                    }

                    @Override // com.byazt.tuv.eb
                    public void l(long j) {
                        if (st.this.m == null || st.this.m.ix() == null) {
                            return;
                        }
                        st.this.m.ix().l(j);
                    }

                    @Override // com.byazt.tuv.eb
                    public void st(long j) {
                        if (st.this.m == null || st.this.m.ix() == null) {
                            return;
                        }
                        st.this.m.ix().st(j);
                    }

                    @Override // com.byazt.tuv.eb
                    public void ix() {
                        if (st.this.m == null || st.this.m.ix() == null) {
                            return;
                        }
                        st.this.m.ix().k();
                    }

                    @Override // com.byazt.tuv.eb
                    public void st() {
                        if (st.this.m == null || st.this.m.ix() == null) {
                            return;
                        }
                        st.this.m.ix().l();
                    }

                    @Override // com.byazt.tuv.eb
                    public void st(int i, int i2) {
                        if (st.this.m == null || st.this.m.ix() == null) {
                            return;
                        }
                        st.this.m.ix().st(i, i2);
                    }

                    @Override // com.byazt.tuv.eb
                    public void st(long j, int i, int i2) {
                        if (st.this.m == null || st.this.m.ix() == null) {
                            return;
                        }
                        st.this.m.ix().st(j, i, i2);
                    }
                };
            }
            return null;
        }

        @Override // com.byazt.esl.l
        public boolean eb() {
            return this.m == null;
        }

        @Override // com.byazt.esl.l
        public void f() {
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                lgVar.st((com.byazt.ev.st) null);
                this.m = null;
            }
        }

        @Override // com.byazt.esl.l
        public int k() {
            return this.v;
        }

        @Override // com.byazt.esl.l
        public void l() {
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar == null || lgVar.g() == null) {
                return;
            }
            this.m.g().ix();
        }

        @Override // com.byazt.esl.l
        public View m() {
            if (this.m == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : getVideoView = " + this.m.jf());
            return this.m.jf();
        }

        @Override // com.byazt.esl.l
        public String mi() {
            com.byazt.uj.lg lgVar;
            if (!vr() || (lgVar = this.m) == null || lgVar.ix() == null) {
                return null;
            }
            return this.m.ix().st();
        }

        @Override // com.byazt.esl.l
        public void st(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
            super.st(viewGroup, list, list2, list3, list4, view);
            ix(viewGroup, list, list2, list3, list4, view);
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.byazt.tuv.m mVar, List<View> list4) {
            FrameLayout frameLayout;
            com.byazt.uj.lg lgVar;
            View jf;
            com.byazt.uj.lg lgVar2;
            View findViewById;
            super.st(activity, viewGroup, list, list2, list3, mVar, list4);
            ix(viewGroup, null, list, list2, list3, null);
            com.byazt.uj.lg lgVar3 = this.m;
            if (lgVar3 != null && lgVar3.re() != null && mVar != null && (findViewById = viewGroup.findViewById(mVar.sl)) != null) {
                findViewById.setVisibility(0);
                if (findViewById instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) findViewById;
                    viewGroup2.removeAllViews();
                    ImageView imageView = new ImageView(viewGroup.getContext());
                    imageView.setImageBitmap(this.m.re());
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                    layoutParams.width = com.byazt.orw.re.ix(viewGroup.getContext(), 38.0f);
                    layoutParams.height = com.byazt.orw.re.ix(viewGroup.getContext(), 38.0f);
                    findViewById.setLayoutParams(layoutParams);
                    viewGroup2.addView(imageView, -1, -1);
                } else if (findViewById instanceof ImageView) {
                    ((ImageView) findViewById).setImageBitmap(this.m.re());
                }
            }
            if ((vr() && (lgVar2 = this.m) != null && lgVar2.ix() != null && !TextUtils.isEmpty(this.m.ix().st())) || mVar == null || (frameLayout = (FrameLayout) viewGroup.findViewById(mVar.mi)) == null || (lgVar = this.m) == null || (jf = lgVar.jf()) == null) {
                return;
            }
            ix(jf);
            frameLayout.removeAllViews();
            frameLayout.addView(jf, -1, -1);
        }

        @Override // com.byazt.esl.l
        public void m(boolean z) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : setCanInterruptVideoPlay b = ".concat(String.valueOf(z)));
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                lgVar.st(z);
            }
        }

        @Override // com.byazt.esl.l
        public void ix() {
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar == null || lgVar.g() == null || this.v != 3) {
                return;
            }
            this.m.g().st();
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.mi ix(Dialog dialog, Integer[] numArr) {
            if (this.m == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : getDislikeDialog = ".concat(String.valueOf(dialog)));
            return this.m.st(dialog, numArr);
        }

        @Override // com.byazt.esl.l
        public void ix(Activity activity) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : setActivityForDownloadApp  activity = ".concat(String.valueOf(activity)));
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                lgVar.ix(activity);
            }
        }

        @Override // com.byazt.esl.l
        public void st() {
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar == null || lgVar.g() == null || this.v != 2) {
                return;
            }
            this.m.g().st();
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, com.byazt.pz.st stVar) {
            if (this.m != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw :  activity = " + activity + " pluginDislikeInteractionCallback:" + stVar);
                this.m.st(activity, stVar);
            }
        }

        @Override // com.byazt.esl.l
        public void st(Dialog dialog, Integer[] numArr) {
            if (this.m != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw :  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.m.ix(dialog, numArr);
            }
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.mi st(Activity activity) {
            if (this.m != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : getDislikeDialog = ".concat(String.valueOf(activity)));
                return this.m.st(activity);
            }
            return super.st(activity);
        }

        @Override // com.byazt.esl.l
        public void st(Bitmap bitmap, int i) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : setPauseIcon bitmap = " + bitmap + " i = " + i);
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                lgVar.st(bitmap, i);
            }
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.ai.st stVar) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : setDrawVideoListener pluginDrawVideoListener = ".concat(String.valueOf(stVar)));
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                lgVar.st(stVar);
            }
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.l lVar) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle draw : setDownloadListener pluginTTAppDownloadListener = ".concat(String.valueOf(lVar)));
            com.byazt.uj.lg lgVar = this.m;
            if (lgVar != null) {
                lgVar.st(lVar);
            }
        }
    }

    public void st(final boolean z, wy wyVar, com.byazt.cy.ix ixVar, final com.byazt.wew.ix ixVar2) {
        if (wyVar == null || ixVar2 == null) {
            return;
        }
        wyVar.st(ixVar, new com.byazt.ym.ix(null) { // from class: com.byazt.zqe.l.1
            @Override // com.byazt.ym.ix
            public void st(int i, String str) {
                ixVar2.st(new com.byazt.rc.st(i, str));
            }

            @Override // com.byazt.ym.ix
            public void st(List<com.byazt.uj.lg> list) {
                if (list == null || list.isEmpty()) {
                    ixVar2.st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "load成功但返回广告是空"));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<com.byazt.uj.lg> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new st(it.next(), z));
                }
                ixVar2.st(arrayList);
            }
        });
    }
}
