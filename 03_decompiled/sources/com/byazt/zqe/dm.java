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
import java.util.concurrent.atomic.AtomicInteger;

@com.byazt.od.st(st = {0, 1, 260, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {

    @com.byazt.od.st(st = {0, 1, 260, 109})
    public static class st extends com.byazt.esl.l {
        public com.byazt.xr.st dm = new com.byazt.xr.st(0 == true ? 1 : 0) { // from class: com.byazt.zqe.dm.st.2
            @Override // com.byazt.xr.st
            public void ix(View view, t tVar) {
                if (st.this.st != null) {
                    st.this.st.st(view);
                }
            }

            @Override // com.byazt.xr.st
            public void st(View view, t tVar) {
                if (st.this.st != null) {
                    st.this.st.st(view);
                }
            }

            @Override // com.byazt.xr.st
            public void st(t tVar) {
                if (st.this.st != null) {
                    st.this.st.st();
                }
            }
        };
        public com.byazt.ev.st lg = new com.byazt.ev.st(0 == true ? 1 : 0) { // from class: com.byazt.zqe.dm.st.3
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
        public com.byazt.pll.l m = new com.byazt.pll.l(0 == true ? 1 : 0) { // from class: com.byazt.zqe.dm.st.4
            @Override // com.byazt.pll.l
            public void ix(long j, long j2, String str, String str2) {
                st.this.sl = 3;
                if (st.this.l != null) {
                    st.this.l.st(j, j2, str, str2);
                }
            }

            @Override // com.byazt.pll.l
            public void l(long j, long j2, String str, String str2) {
                st.this.sl = 4;
                if (st.this.l != null) {
                    st.this.l.ix(j, j2, str, str2);
                }
            }

            @Override // com.byazt.pll.l
            public void st() {
                st.this.sl = 0;
                if (st.this.l != null) {
                    st.this.l.st();
                }
            }

            @Override // com.byazt.pll.l
            public void st(long j, long j2, String str, String str2) {
                st.this.sl = 2;
                if (st.this.l != null) {
                    st.this.l.st(j, j2, (int) (j != 0 ? j2 / j : 0L), -1, str, str2);
                }
            }

            @Override // com.byazt.pll.l
            public void st(long j, String str, String str2) {
                st.this.sl = 5;
                if (st.this.l != null) {
                    st.this.l.st(j, str, str2);
                }
            }

            @Override // com.byazt.pll.l
            public void st(String str, String str2) {
                st.this.sl = 6;
                if (st.this.l != null) {
                    st.this.l.st(str, str2);
                }
            }
        };
        public int sl;
        public com.byazt.uj.m v;

        /* JADX WARN: Multi-variable type inference failed */
        public st(com.byazt.uj.m mVar, boolean z, boolean z2) {
            Map<String, Object> i;
            List<com.byazt.uj.sl> ek;
            this.v = mVar;
            com.byazt.uj.l q = mVar.q();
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
            ix(z2 ? 1 : 0);
            wy(mVar.mi());
            mp(mVar.dm());
            z(mVar.lg());
            gi(mVar.ax() != null ? mVar.ax().l() : null);
            v(mVar.iy());
            sl(mVar.e());
            y(mVar.t());
            k(mVar.m());
            dm(mVar.e() == 4);
            mi(false);
            if (mVar.iy() == 16 || mVar.iy() == 3 || mVar.iy() == 2 || mVar.iy() == 131) {
                List<com.byazt.uj.sl> ek2 = mVar.ek();
                if (ek2 != null && !ek2.isEmpty() && ek2.get(0) != null) {
                    com.byazt.uj.sl slVar = ek2.get(0);
                    qj(slVar.l());
                    q(slVar.st());
                    f(slVar.ix());
                }
            } else if (mVar.iy() == 4) {
                List<com.byazt.uj.sl> ek3 = mVar.ek();
                if (ek3 != null && ek3.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<com.byazt.uj.sl> it = ek3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().l());
                    }
                    st(arrayList);
                }
            } else {
                com.byazt.uj.sl eb2 = mVar.eb();
                if ((eb2 == null || TextUtils.isEmpty(eb2.l())) && (ek = mVar.ek()) != null && !ek.isEmpty() && ek.get(0) != null) {
                    eb2 = ek.get(0);
                }
                if (eb2 != null) {
                    qj(eb2.l());
                    q(eb2.st());
                    f(eb2.ix());
                }
            }
            if (z && (i = mVar.i()) != null) {
                double st = com.byazt.gs.ix.st(i.get(OapsKey.KEY_PRICE));
                com.byazt.orw.ix.st("TTMediationSDK_ECMP", "pangle native 返回的 cpm价格：".concat(String.valueOf(st)));
                st(st <= 0.0d ? 0.0d : st);
            }
            this.v.st(this.lg);
            this.v.st(this.m);
            new HashMap();
            st("ad_id", Long.valueOf(ow()));
            st(MediationConstant.EXTRA_CID, Long.valueOf(er()));
            st("duration", Double.valueOf(this.v.st()));
            Map<String, Object> i2 = this.v.i();
            if (i2 != null) {
                k(i2);
                st("log_extra", i2.toString());
            }
        }

        @Override // com.byazt.esl.l
        public int af() {
            com.byazt.uj.m mVar = this.v;
            return mVar != null ? mVar.v() : super.af();
        }

        @Override // com.byazt.esl.l
        public long er() {
            com.byazt.uj.m mVar = this.v;
            if (mVar != null) {
                return com.byazt.gs.ix.st(mVar.i());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public String fq() {
            com.byazt.uj.m mVar = this.v;
            if (mVar != null) {
                return com.byazt.gs.ix.l(mVar.i());
            }
            return null;
        }

        @Override // com.byazt.esl.l
        public boolean g() {
            return true;
        }

        @Override // com.byazt.esl.l
        public int hb() {
            com.byazt.uj.m mVar = this.v;
            if (mVar != null) {
                return mVar.l();
            }
            return 0;
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.sl jm() {
            com.byazt.uj.m mVar = this.v;
            return mVar != null ? mVar.eb() : super.jm();
        }

        @Override // com.byazt.esl.l
        public int nx() {
            com.byazt.uj.m mVar = this.v;
            if (mVar != null) {
                return mVar.k();
            }
            return 0;
        }

        @Override // com.byazt.esl.l
        public long ow() {
            com.byazt.uj.m mVar = this.v;
            if (mVar != null) {
                return com.byazt.gs.ix.ix(mVar.i());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public double r() {
            com.byazt.uj.m mVar = this.v;
            return mVar != null ? mVar.st() : super.r();
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.k tk() {
            if (this.v == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle native : getDislikeInfo");
            return this.v.f();
        }

        @Override // com.byazt.esl.l
        public Bitmap us() {
            com.byazt.uj.m mVar = this.v;
            return mVar != null ? mVar.re() : super.us();
        }

        private void ix(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
            com.byazt.uj.m mVar = this.v;
            if (mVar != null) {
                mVar.st(this.m);
                try {
                    this.v.st(new com.byazt.ev.ix(null) { // from class: com.byazt.zqe.dm.st.1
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
                this.v.st(viewGroup, list, list2, list3, list4, view, this.dm);
            }
        }

        @Override // com.byazt.esl.l
        public com.byazt.tuv.eb dm() {
            if (vr()) {
                return new com.byazt.tuv.eb() { // from class: com.byazt.zqe.dm.st.5
                    @Override // com.byazt.tuv.eb
                    public void ix(long j) {
                        if (st.this.v == null || st.this.v.ix() == null) {
                            return;
                        }
                        st.this.v.ix().ix(j);
                    }

                    @Override // com.byazt.tuv.eb
                    public void l(long j) {
                        if (st.this.v == null || st.this.v.ix() == null) {
                            return;
                        }
                        st.this.v.ix().l(j);
                    }

                    @Override // com.byazt.tuv.eb
                    public void st(long j) {
                        if (st.this.v == null || st.this.v.ix() == null) {
                            return;
                        }
                        st.this.v.ix().st(j);
                    }

                    @Override // com.byazt.tuv.eb
                    public void ix() {
                        if (st.this.v == null || st.this.v.ix() == null) {
                            return;
                        }
                        st.this.v.ix().k();
                    }

                    @Override // com.byazt.tuv.eb
                    public void st() {
                        if (st.this.v == null || st.this.v.ix() == null) {
                            return;
                        }
                        st.this.v.ix().l();
                    }

                    @Override // com.byazt.tuv.eb
                    public void st(int i, int i2) {
                        if (st.this.v == null || st.this.v.ix() == null) {
                            return;
                        }
                        st.this.v.ix().st(i, i2);
                    }

                    @Override // com.byazt.tuv.eb
                    public void st(long j, int i, int i2) {
                        if (st.this.v == null || st.this.v.ix() == null) {
                            return;
                        }
                        st.this.v.ix().st(j, i, i2);
                    }
                };
            }
            return null;
        }

        @Override // com.byazt.esl.l
        public boolean eb() {
            return this.v == null;
        }

        @Override // com.byazt.esl.l
        public void f() {
            com.byazt.uj.m mVar = this.v;
            if (mVar != null) {
                mVar.st((com.byazt.ev.st) null);
                this.v.x();
                this.v = null;
            }
        }

        @Override // com.byazt.esl.l
        public int k() {
            return this.sl;
        }

        @Override // com.byazt.esl.l
        public void l() {
            com.byazt.uj.m mVar = this.v;
            if (mVar == null || mVar.g() == null) {
                return;
            }
            this.v.g().ix();
        }

        @Override // com.byazt.esl.l
        public View m() {
            com.byazt.uj.m mVar = this.v;
            if (mVar != null) {
                return mVar.jf();
            }
            return null;
        }

        @Override // com.byazt.esl.l
        public String mi() {
            com.byazt.uj.m mVar;
            if (!vr() || (mVar = this.v) == null || mVar.ix() == null) {
                return null;
            }
            return this.v.ix().st();
        }

        @Override // com.byazt.esl.l
        public void ut(String str) {
            if (this.v != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle native : uploadDislikeEvent event = ".concat(String.valueOf(str)));
                this.v.st(str);
            }
        }

        @Override // com.byazt.esl.l
        public Map<String, Object> z() {
            Map<String, Object> i;
            com.byazt.uj.m mVar = this.v;
            if (mVar == null || (i = mVar.i()) == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            hashMap.put("coupon", i.get("coupon"));
            hashMap.put("live_room", i.get("live_room"));
            hashMap.put("product", i.get("product"));
            l(hashMap);
            return super.z();
        }

        @Override // com.byazt.esl.l
        public void st(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view) {
            super.st(viewGroup, list, list2, list3, list4, view);
            ix(viewGroup, list, list2, list3, list4, view);
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.ix ixVar) {
            this.v.st(ixVar);
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.byazt.tuv.m mVar, List<View> list4) {
            FrameLayout frameLayout;
            com.byazt.uj.m mVar2;
            View jf;
            com.byazt.uj.m mVar3;
            View findViewById;
            super.st(activity, viewGroup, list, list2, list3, mVar, list4);
            ix(viewGroup, null, list, list2, list3, null);
            com.byazt.uj.m mVar4 = this.v;
            if (mVar4 != null && mVar4.re() != null && mVar != null && (findViewById = viewGroup.findViewById(mVar.sl)) != null) {
                findViewById.setVisibility(0);
                if (findViewById instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) findViewById;
                    viewGroup2.removeAllViews();
                    ImageView imageView = new ImageView(viewGroup.getContext());
                    imageView.setImageBitmap(this.v.re());
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                    layoutParams.width = com.byazt.orw.re.ix(viewGroup.getContext(), 38.0f);
                    layoutParams.height = com.byazt.orw.re.ix(viewGroup.getContext(), 38.0f);
                    findViewById.setLayoutParams(layoutParams);
                    viewGroup2.addView(imageView, -1, -1);
                } else if (findViewById instanceof ImageView) {
                    ((ImageView) findViewById).setImageBitmap(this.v.re());
                }
            }
            if ((vr() && (mVar3 = this.v) != null && mVar3.ix() != null && !TextUtils.isEmpty(this.v.ix().st())) || mVar == null || (frameLayout = (FrameLayout) viewGroup.findViewById(mVar.mi)) == null || (mVar2 = this.v) == null || (jf = mVar2.jf()) == null) {
                return;
            }
            ix(jf);
            frameLayout.removeAllViews();
            frameLayout.addView(jf, -1, -1);
        }

        @Override // com.byazt.esl.l
        public void ix(Activity activity) {
            com.byazt.uj.m mVar = this.v;
            if (mVar != null) {
                mVar.ix(activity);
            }
        }

        @Override // com.byazt.esl.l
        public void ix() {
            com.byazt.uj.m mVar = this.v;
            if (mVar == null || mVar.g() == null || this.sl != 3) {
                return;
            }
            this.v.g().st();
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.mi ix(Dialog dialog, Integer[] numArr) {
            if (this.v == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle native : getDislikeDialog = ".concat(String.valueOf(dialog)));
            return this.v.st(dialog, numArr);
        }

        @Override // com.byazt.esl.l
        public void st() {
            com.byazt.uj.m mVar = this.v;
            if (mVar == null || mVar.g() == null || this.sl != 2) {
                return;
            }
            this.v.g().st();
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, com.byazt.pz.st stVar) {
            if (this.v != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle native:  activity = " + activity + " pluginDislikeInteractionCallback:" + stVar);
                this.v.st(activity, stVar);
            }
        }

        @Override // com.byazt.esl.l
        public void st(Dialog dialog, Integer[] numArr) {
            if (this.v != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle native:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.v.ix(dialog, numArr);
            }
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.mi st(Activity activity) {
            if (this.v == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle native : getDislikeDialog = ".concat(String.valueOf(activity)));
            return this.v.st(activity);
        }
    }

    public void st(final boolean z, wy wyVar, final com.byazt.cy.ix ixVar, final com.byazt.wew.ix ixVar2) {
        if (wyVar == null || ixVar2 == null || ixVar == null) {
            return;
        }
        wyVar.st(ixVar, new com.byazt.ym.l(null) { // from class: com.byazt.zqe.dm.1
            @Override // com.byazt.ym.l
            public void st(int i, String str) {
                ixVar2.st(new com.byazt.rc.st(i, str));
            }

            @Override // com.byazt.ym.l
            public void st(List<com.byazt.uj.m> list) {
                com.byazt.orw.ix.ix("TTMediationSDK", "PangleNativeAd_onFeedAdLoad_SupportRenderControl:" + ixVar.v());
                if (list == null || list.isEmpty()) {
                    ixVar2.st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "load成功但返回广告是空"));
                    return;
                }
                if (ixVar.v()) {
                    dm.this.st(list, ixVar2, z);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<com.byazt.uj.m> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new st(it.next(), z, false));
                }
                ixVar2.st(arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(List<com.byazt.uj.m> list, final com.byazt.wew.ix ixVar, final boolean z) {
        int size = list.size();
        com.byazt.orw.ix.ix("TTMediationSDK", "PangleNativeAd_nativeSupportRenderControl_adNum:".concat(String.valueOf(size)));
        final AtomicInteger atomicInteger = new AtomicInteger();
        final ArrayList arrayList = new ArrayList();
        for (final com.byazt.uj.m mVar : list) {
            final long currentTimeMillis = System.currentTimeMillis();
            final int i = size;
            mVar.st(new com.byazt.xr.l(null) { // from class: com.byazt.zqe.dm.2
                @Override // com.byazt.xr.l
                public void st(View view, float f, float f2, boolean z2) {
                    com.byazt.orw.ix.ix("TTMediationSDK", "PangleNativeAd_nativeSupportRenderControl_onRenderSuccess:" + z2 + " duration:" + (System.currentTimeMillis() - currentTimeMillis));
                    arrayList.add(new st(mVar, z, z2));
                    if (atomicInteger.incrementAndGet() != i || ixVar == null) {
                        return;
                    }
                    com.byazt.orw.ix.ix("TTMediationSDK", "PangleNativeAd_nativeSupportRenderControl_notifyAdSuccess!!!!!");
                    ixVar.st(arrayList);
                }
            });
            mVar.p();
            size = size;
        }
    }
}
