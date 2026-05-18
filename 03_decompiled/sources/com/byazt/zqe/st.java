package com.byazt.zqe;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.cy.ix;
import com.byazt.hv.wy;
import com.byazt.uj.ax;
import com.byazt.uj.t;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.cdo.oaps.ad.OapsKey;
import com.google.android.exoplayer2.ExoPlayer;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 260, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.zqe.ix {
    public com.byazt.wf.ix ix;
    public com.byazt.rq.ix l;

    @com.byazt.od.st(st = {0, 1, 260, 100})
    public class ix extends com.byazt.esl.l {
        public ax dm;
        public boolean m;
        public final com.byazt.ob.ix sl;
        public volatile boolean v = false;

        public ix(Context context, ax axVar) {
            Map<String, Object> dm;
            Function function = null;
            com.byazt.ob.ix ixVar = new com.byazt.ob.ix(function) { // from class: com.byazt.zqe.st.ix.3
                @Override // com.byazt.ob.ix
                public void ix(View view, int i) {
                    if (ix.this.mi instanceof com.byazt.per.st) {
                        ix.this.yj().ix(view);
                    }
                }

                @Override // com.byazt.ob.ix
                public void st(View view, int i) {
                    if (ix.this.mi instanceof com.byazt.per.st) {
                        ix.this.yj().st(view);
                    }
                }

                @Override // com.byazt.ob.ix
                public void st(View view, String str, int i) {
                    st.this.st(new com.byazt.rc.st(i, str));
                }

                @Override // com.byazt.ob.ix
                public void st(View view, float f, float f2) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(ix.this);
                    st.this.st(arrayList);
                }
            };
            this.sl = ixVar;
            this.dm = axVar;
            v(axVar.ix());
            sl(this.dm.l());
            mi(true);
            this.dm.st(ixVar);
            if (context instanceof Activity) {
                this.dm.st((Activity) context, new com.byazt.pz.st(function) { // from class: com.byazt.zqe.st.ix.1
                    @Override // com.byazt.pz.st
                    public void ix() {
                    }

                    @Override // com.byazt.pz.st
                    public void st() {
                    }

                    @Override // com.byazt.pz.st
                    public void st(int i, String str, boolean z) {
                        if (ix.this.m) {
                            return;
                        }
                        ix.this.m = true;
                        if (ix.this.mi instanceof com.byazt.per.st) {
                            com.byazt.wq.st.st(st.this.l.ix());
                            ix.this.yj().f_();
                        }
                    }
                });
            }
            if (!st.this.l.st() || (dm = this.dm.dm()) == null) {
                return;
            }
            double st = com.byazt.gs.ix.st(dm.get(OapsKey.KEY_PRICE));
            com.byazt.orw.ix.st("TTMediationSDK_ECMP", "banner混存 pangle 模板native 返回的 cpm价格：".concat(String.valueOf(st)));
            st(st <= 0.0d ? 0.0d : st);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.byazt.per.st yj() {
            return (com.byazt.per.st) this.mi;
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
        public void f() {
            this.v = true;
            com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.zqe.st.ix.2
                @Override // java.lang.Runnable
                public void run() {
                    ax axVar = ix.this.dm;
                    if (axVar != null) {
                        axVar.eb();
                    }
                }
            });
        }

        @Override // com.byazt.esl.l
        public String fq() {
            ax axVar = this.dm;
            return axVar != null ? com.byazt.gs.ix.l(axVar.dm()) : "";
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
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner express: uploadDislikeEvent event = ".concat(String.valueOf(str)));
            ax axVar = this.dm;
            if (axVar != null) {
                axVar.st(str);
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
        public Map<String, Object> z() {
            Map<String, Object> dm;
            ax axVar = this.dm;
            if (axVar == null || (dm = axVar.dm()) == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "getMediaExtraInfo ".concat(String.valueOf(dm)));
            l(dm);
            return super.z();
        }

        @Override // com.byazt.esl.l
        public boolean eb() {
            return this.v;
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, final com.byazt.pz.st stVar) {
            if (this.dm != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner-native express:  activity = " + activity + " pluginDislikeInteractionCallback:" + stVar);
                this.dm.st(activity, new com.byazt.pz.st(null) { // from class: com.byazt.zqe.st.ix.4
                    @Override // com.byazt.pz.st
                    public void ix() {
                        com.byazt.pz.st stVar2 = stVar;
                        if (stVar2 != null) {
                            stVar2.ix();
                        }
                    }

                    @Override // com.byazt.pz.st
                    public void st() {
                        com.byazt.pz.st stVar2 = stVar;
                        if (stVar2 != null) {
                            stVar2.st();
                        }
                    }

                    @Override // com.byazt.pz.st
                    public void st(int i, String str, boolean z) {
                        if (ix.this.m) {
                            return;
                        }
                        ix.this.m = true;
                        com.byazt.wq.st.st(st.this.l.ix());
                        com.byazt.pz.st stVar2 = stVar;
                        if (stVar2 != null) {
                            stVar2.st(i, str, z);
                        }
                    }
                });
            }
        }

        @Override // com.byazt.esl.l
        public void st(Dialog dialog, Integer[] numArr) {
            if (this.dm != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner-native express:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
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
        public void st(com.byazt.pll.l lVar) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner express: setDownloadListener pluginTTAppDownloadListener = ".concat(String.valueOf(lVar)));
            ax axVar = this.dm;
            if (axVar != null) {
                axVar.st(lVar);
            }
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.ob.l lVar) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner express: setVideoAdListener pluginExpressVideoAdListener = ".concat(String.valueOf(lVar)));
            ax axVar = this.dm;
            if (axVar != null) {
                axVar.st(lVar);
            }
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.ix ixVar) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner express: setAdInteractionListener pluginTTAdInteractionListener = ".concat(String.valueOf(ixVar)));
            ax axVar = this.dm;
            if (axVar != null) {
                axVar.st(ixVar);
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 260, 69})
    public class l extends com.byazt.esl.l {
        public ax dm;
        public SoftReference<FrameLayout> lg;
        public boolean sl;
        public boolean t;
        public final Object m = new Object();
        public volatile boolean ax = false;
        public final com.byazt.ob.ix ek = new com.byazt.ob.ix(null) { // from class: com.byazt.zqe.st.l.4
            @Override // com.byazt.ob.ix
            public void ix(View view, int i) {
                if (l.this.mi instanceof com.byazt.per.st) {
                    l.this.yj().ix(view);
                }
            }

            @Override // com.byazt.ob.ix
            public void st(View view, int i) {
                if (l.this.mi instanceof com.byazt.per.st) {
                    l.this.yj().st(view);
                }
            }

            @Override // com.byazt.ob.ix
            public void st(View view, String str, int i) {
                l.this.t = false;
                com.byazt.orw.ix.k("TTMediationSDK_banner", com.byazt.orw.k.ix(st.this.l.ix(), st.this.l.sl()) + "TTBannerView onRenderFail -> code=" + i + ",msg=" + str);
            }

            @Override // com.byazt.ob.ix
            public void st(View view, float f, float f2) {
                com.byazt.orw.ix.k("TTMediationSDK_banner", com.byazt.orw.k.ix(st.this.l.ix(), st.this.l.sl()) + "TTBannerView onRenderSuccess 渲染成功！！mBannerViewRef = " + l.this.lg);
                SoftReference<FrameLayout> softReference = l.this.lg;
                if (softReference != null) {
                    FrameLayout frameLayout = softReference.get();
                    if (frameLayout != null) {
                        com.byazt.rc.eb.st(view);
                        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
                    }
                    l.this.t = true;
                }
            }
        };

        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.byazt.per.st yj() {
            return (com.byazt.per.st) this.mi;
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
        public void f() {
            this.ax = true;
            com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.zqe.st.l.2
                @Override // java.lang.Runnable
                public void run() {
                    ax axVar = l.this.dm;
                    if (axVar != null) {
                        axVar.st((com.byazt.ob.st) null);
                        l.this.dm.eb();
                    }
                }
            });
        }

        @Override // com.byazt.esl.l
        public String fq() {
            ax axVar = this.dm;
            return axVar != null ? com.byazt.gs.ix.l(axVar.dm()) : "";
        }

        @Override // com.byazt.esl.l
        public synchronized View lg() {
            SoftReference<FrameLayout> softReference = this.lg;
            if (softReference == null) {
                return null;
            }
            FrameLayout frameLayout = softReference.get();
            synchronized (this.m) {
                if (frameLayout == null) {
                    try {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        long j = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS + uptimeMillis;
                        while (!this.t && uptimeMillis < j) {
                            this.m.wait(j - uptimeMillis);
                            uptimeMillis = SystemClock.uptimeMillis();
                        }
                    } catch (InterruptedException e) {
                        com.byazt.hd.ax.st(e);
                    }
                }
            }
            return frameLayout;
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
        public void p(int i) {
            if (this.dm != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner : setSlideIntervalTime  intervalTime = ".concat(String.valueOf(i)));
                this.dm.st(i);
            }
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.k tk() {
            if (this.dm == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner : getDislikeInfo");
            return this.dm.re();
        }

        @Override // com.byazt.esl.l
        public void ut(String str) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner : uploadDislikeEvent event = ".concat(String.valueOf(str)));
            ax axVar = this.dm;
            if (axVar != null) {
                axVar.st(str);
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
            return this.ax;
        }

        public void st(final Context context) {
            wy st = st.this.st(context);
            if (st == null) {
                return;
            }
            ix.st st2 = com.byazt.gs.ix.st(st.this.ix, st.this.l.sl(), st.this.l.e(), st.this.l.iy(), st.this.l.c(), false);
            float sl = st.this.ix.sl();
            st2.st(sl).ix(st.this.ix.t());
            st.l(st2.st(), new com.byazt.ym.re(null) { // from class: com.byazt.zqe.st.l.1
                @Override // com.byazt.ym.re
                public void st(int i, String str) {
                    st.this.st(new com.byazt.rc.st(i, str));
                }

                @Override // com.byazt.ym.re
                public void st(List<ax> list) {
                    Map<String, Object> dm;
                    if (list == null || list.size() == 0 || context == null) {
                        st.this.st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "load list is null or empty"));
                        return;
                    }
                    l.this.dm = list.get(0);
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        l.this.dm.st((Activity) context2, new com.byazt.pz.st(null) { // from class: com.byazt.zqe.st.l.1.1
                            @Override // com.byazt.pz.st
                            public void ix() {
                            }

                            @Override // com.byazt.pz.st
                            public void st() {
                            }

                            @Override // com.byazt.pz.st
                            public void st(int i, String str, boolean z) {
                                if (l.this.sl) {
                                    return;
                                }
                                l.this.sl = true;
                                if (l.this.mi instanceof com.byazt.per.st) {
                                    com.byazt.wq.st.st(st.this.l.ix());
                                    l.this.yj().f_();
                                }
                            }
                        });
                    }
                    l.this.mi(true);
                    l lVar = l.this;
                    lVar.sl(lVar.dm.l());
                    l lVar2 = l.this;
                    lVar2.v(lVar2.dm.ix());
                    if (st.this.l.st() && (dm = l.this.dm.dm()) != null) {
                        double st3 = com.byazt.gs.ix.st(dm.get(OapsKey.KEY_PRICE));
                        com.byazt.orw.ix.st("TTMediationSDK_ECMP", com.byazt.orw.k.ix(st.this.l.ix(), st.this.l.sl()) + "pangle banner 返回的 cpm价格：" + st3);
                        l lVar3 = l.this;
                        if (st3 <= 0.0d) {
                            st3 = 0.0d;
                        }
                        lVar3.st(st3);
                    }
                    l lVar4 = l.this;
                    lVar4.dm.st(lVar4.ek);
                    l.this.lg = new SoftReference<>(new FrameLayout(context));
                    l.this.dm.k();
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(l.this);
                    st.this.st(arrayList);
                }
            });
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, final com.byazt.pz.st stVar) {
            if (this.dm != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner : activity = " + activity + " pluginDislikeInteractionCallback:" + stVar);
                this.dm.st(activity, new com.byazt.pz.st(null) { // from class: com.byazt.zqe.st.l.3
                    @Override // com.byazt.pz.st
                    public void ix() {
                        com.byazt.pz.st stVar2 = stVar;
                        if (stVar2 != null) {
                            stVar2.ix();
                        }
                    }

                    @Override // com.byazt.pz.st
                    public void st() {
                        com.byazt.pz.st stVar2 = stVar;
                        if (stVar2 != null) {
                            stVar2.st();
                        }
                    }

                    @Override // com.byazt.pz.st
                    public void st(int i, String str, boolean z) {
                        if (l.this.sl) {
                            return;
                        }
                        l.this.sl = true;
                        com.byazt.wq.st.st(st.this.l.ix());
                        com.byazt.pz.st stVar2 = stVar;
                        if (stVar2 != null) {
                            stVar2.st(i, str, z);
                        }
                    }
                });
            }
        }

        @Override // com.byazt.esl.l
        public void st(Dialog dialog, Integer[] numArr) {
            if (this.dm != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner :  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.dm.st(dialog, numArr);
            }
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.mi st(Activity activity) {
            if (this.dm == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner : getDislikeDialog = ".concat(String.valueOf(activity)));
            return this.dm.st(activity);
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.ix ixVar) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner : setAdInteractionListener pluginTTAdInteractionListener = ".concat(String.valueOf(ixVar)));
            ax axVar = this.dm;
            if (axVar != null) {
                axVar.st(ixVar);
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 260, 230})
    /* renamed from: com.byazt.zqe.st$st, reason: collision with other inner class name */
    public class C0346st extends com.byazt.esl.l {
        public com.byazt.uj.m m;
        public boolean sl;
        public Context v;
        public volatile boolean t = false;
        public com.byazt.xr.st dm = new com.byazt.xr.st(0 == true ? 1 : 0) { // from class: com.byazt.zqe.st.st.3
            @Override // com.byazt.xr.st
            public void ix(View view, t tVar) {
                if (C0346st.this.mi instanceof com.byazt.per.st) {
                    C0346st.this.yj().st(view);
                }
            }

            @Override // com.byazt.xr.st
            public void st(View view, t tVar) {
                if (C0346st.this.mi instanceof com.byazt.per.st) {
                    C0346st.this.yj().st(view);
                }
            }

            @Override // com.byazt.xr.st
            public void st(t tVar) {
                if (C0346st.this.mi instanceof com.byazt.per.st) {
                    C0346st.this.yj().ix(null);
                }
            }
        };

        /* JADX WARN: Multi-variable type inference failed */
        public C0346st(Context context, com.byazt.uj.m mVar) {
            Map<String, Object> i;
            this.m = mVar;
            this.v = context;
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
                if (com.byazt.gs.ix.st("5.4.0.3")) {
                    sl(q.mi());
                }
                if (com.byazt.gs.ix.st("6.8.1.6")) {
                    m(q.dm());
                }
                v(q.lg());
            }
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
                if (mVar.ek() != null && !mVar.ek().isEmpty() && mVar.ek().get(0) != null) {
                    com.byazt.uj.sl slVar = mVar.ek().get(0);
                    qj(slVar.l());
                    q(slVar.st());
                    f(slVar.ix());
                }
            } else if (mVar.iy() == 4 && mVar.ek() != null && mVar.ek().size() > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator<com.byazt.uj.sl> it = mVar.ek().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().l());
                }
                st(arrayList);
            }
            v(mVar.iy());
            if (!st.this.l.st() || (i = mVar.i()) == null) {
                return;
            }
            double st = com.byazt.gs.ix.st(i.get(OapsKey.KEY_PRICE));
            com.byazt.orw.ix.st("TTMediationSDK_ECMP", "pangle native 返回的 cpm价格：".concat(String.valueOf(st)));
            st(st <= 0.0d ? 0.0d : st);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.byazt.per.st yj() {
            return (com.byazt.per.st) this.mi;
        }

        @Override // com.byazt.esl.l
        public long er() {
            com.byazt.uj.m mVar = this.m;
            if (mVar != null) {
                return com.byazt.gs.ix.st(mVar.i());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public void f() {
            this.t = true;
            com.byazt.orw.eb.l(new Runnable() { // from class: com.byazt.zqe.st.st.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C0346st.this.m != null) {
                        C0346st.this.m.st((com.byazt.ev.st) null);
                        C0346st.this.m.st((com.byazt.pll.ix) null);
                        C0346st.this.m.x();
                    }
                }
            });
        }

        @Override // com.byazt.esl.l
        public String fq() {
            com.byazt.uj.m mVar = this.m;
            return mVar != null ? com.byazt.gs.ix.l(mVar.i()) : "";
        }

        @Override // com.byazt.esl.l
        public boolean g() {
            return true;
        }

        @Override // com.byazt.esl.l
        public int hb() {
            com.byazt.uj.m mVar = this.m;
            if (mVar != null) {
                return mVar.l();
            }
            return 0;
        }

        @Override // com.byazt.esl.l
        public int nx() {
            com.byazt.uj.m mVar = this.m;
            if (mVar != null) {
                return mVar.k();
            }
            return 0;
        }

        @Override // com.byazt.esl.l
        public long ow() {
            com.byazt.uj.m mVar = this.m;
            if (mVar != null) {
                return com.byazt.gs.ix.ix(mVar.i());
            }
            return 0L;
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.k tk() {
            if (this.m == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner native : getDislikeInfo");
            return this.m.f();
        }

        @Override // com.byazt.esl.l
        public void ut(String str) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner native: uploadDislikeEvent event = ".concat(String.valueOf(str)));
            com.byazt.uj.m mVar = this.m;
            if (mVar != null) {
                mVar.st(str);
            }
        }

        @Override // com.byazt.esl.l
        public Map<String, Object> z() {
            Map<String, Object> i;
            com.byazt.uj.m mVar = this.m;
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
        public boolean eb() {
            return this.t;
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.mi ix(Dialog dialog, Integer[] numArr) {
            if (this.m == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner native : getDislikeDialog = ".concat(String.valueOf(dialog)));
            return this.m.st(dialog, numArr);
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.byazt.tuv.m mVar, List<View> list4) {
            FrameLayout frameLayout;
            com.byazt.uj.m mVar2;
            View jf;
            View findViewById;
            super.st(activity, viewGroup, list, list2, list3, mVar, list4);
            com.byazt.uj.m mVar3 = this.m;
            if (mVar3 != null) {
                mVar3.st(viewGroup, (List<View>) null, list, list2, list3, (View) null, this.dm);
                this.m.st(activity, new com.byazt.pz.st(null) { // from class: com.byazt.zqe.st.st.1
                    @Override // com.byazt.pz.st
                    public void ix() {
                    }

                    @Override // com.byazt.pz.st
                    public void st() {
                    }

                    @Override // com.byazt.pz.st
                    public void st(int i, String str, boolean z) {
                        if (C0346st.this.sl) {
                            return;
                        }
                        C0346st.this.sl = true;
                        if (C0346st.this.mi instanceof com.byazt.per.st) {
                            com.byazt.wq.st.st(st.this.l.ix());
                            C0346st.this.yj().f_();
                        }
                    }
                });
            }
            com.byazt.uj.m mVar4 = this.m;
            if (mVar4 != null && mVar4.re() != null && mVar != null && (findViewById = viewGroup.findViewById(mVar.sl)) != null) {
                findViewById.setVisibility(0);
                if (findViewById instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) findViewById;
                    viewGroup2.removeAllViews();
                    ImageView imageView = new ImageView(this.v);
                    imageView.setImageBitmap(this.m.re());
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
                    layoutParams.width = com.byazt.rc.eb.l(this.v, 38.0f);
                    layoutParams.height = com.byazt.rc.eb.l(this.v, 38.0f);
                    findViewById.setLayoutParams(layoutParams);
                    viewGroup2.addView(imageView, -1, -1);
                } else if (findViewById instanceof ImageView) {
                    ((ImageView) findViewById).setImageBitmap(this.m.re());
                }
            }
            if (mVar == null || (frameLayout = (FrameLayout) viewGroup.findViewById(mVar.mi)) == null || (mVar2 = this.m) == null || (jf = mVar2.jf()) == null) {
                return;
            }
            ix(jf);
            frameLayout.removeAllViews();
            frameLayout.addView(jf, -1, -1);
        }

        @Override // com.byazt.esl.l
        public void st(Activity activity, final com.byazt.pz.st stVar) {
            if (this.m != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner native:  activity = " + activity + " pluginDislikeInteractionCallback:" + stVar);
                this.m.st(activity, new com.byazt.pz.st(null) { // from class: com.byazt.zqe.st.st.4
                    @Override // com.byazt.pz.st
                    public void ix() {
                        com.byazt.pz.st stVar2 = stVar;
                        if (stVar2 != null) {
                            stVar2.ix();
                        }
                    }

                    @Override // com.byazt.pz.st
                    public void st() {
                        com.byazt.pz.st stVar2 = stVar;
                        if (stVar2 != null) {
                            stVar2.st();
                        }
                    }

                    @Override // com.byazt.pz.st
                    public void st(int i, String str, boolean z) {
                        if (C0346st.this.sl) {
                            return;
                        }
                        C0346st.this.sl = true;
                        com.byazt.wq.st.st(st.this.l.ix());
                        com.byazt.pz.st stVar2 = stVar;
                        if (stVar2 != null) {
                            stVar2.st(i, str, z);
                        }
                    }
                });
            }
        }

        @Override // com.byazt.esl.l
        public void st(Dialog dialog, Integer[] numArr) {
            if (this.m != null) {
                com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner native:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.m.ix(dialog, numArr);
            }
        }

        @Override // com.byazt.esl.l
        public com.byazt.uj.mi st(Activity activity) {
            if (this.m == null) {
                return null;
            }
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner native: getDislikeDialog = ".concat(String.valueOf(activity)));
            return this.m.st(activity);
        }

        @Override // com.byazt.esl.l
        public void st(com.byazt.pll.ix ixVar) {
            com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner native: setAdInteractionListener pluginTTAdInteractionListener = ".concat(String.valueOf(ixVar)));
            com.byazt.uj.m mVar = this.m;
            if (mVar != null) {
                mVar.st(ixVar);
            }
        }
    }

    public st(com.byazt.ag.ix ixVar) {
        super(ixVar);
    }

    private void l(final Context context) {
        wy st = st(context);
        if (st == null) {
            return;
        }
        ix.st st2 = com.byazt.gs.ix.st(this.ix, this.l.sl(), this.l.e(), this.l.iy(), this.l.c(), false);
        st2.st(this.ix.jf()).ix(this.ix.i());
        st.st(st2.st(), new com.byazt.ym.l(null) { // from class: com.byazt.zqe.st.2
            @Override // com.byazt.ym.l
            public void st(int i, String str) {
                st.this.st(new com.byazt.rc.st(i, str));
            }

            @Override // com.byazt.ym.l
            public void st(List<com.byazt.uj.m> list) {
                if (list == null || list.isEmpty()) {
                    st.this.st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "load list is null or empty"));
                    return;
                }
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(st.this.new C0346st(context, list.get(0)));
                st.this.st(arrayList);
            }
        });
    }

    @Override // com.byazt.wew.ix
    public void ix(Context context, com.byazt.rq.ix ixVar, com.byazt.wf.ix ixVar2, Map<String, Object> map) {
        this.ix = ixVar2;
        this.l = ixVar;
        if (ixVar2 == null) {
            st(new com.byazt.rc.st("load ad fail adSlot is null"));
            return;
        }
        if (map != null) {
            Object obj = map.get("tt_ad_sub_type");
            if (obj == null || ((Integer) obj).intValue() != 4) {
                new l().st(context.getApplicationContext());
                return;
            }
            Object obj2 = map.get("tt_ad_origin_type");
            if (obj2 != null) {
                int intValue = ((Integer) obj2).intValue();
                if (intValue == 1) {
                    ix(context.getApplicationContext());
                } else if (intValue == 2) {
                    l(context.getApplicationContext());
                } else {
                    st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "originType is mismatch"));
                }
            }
        }
    }

    private void ix(final Context context) {
        wy st = st(context);
        if (st == null) {
            return;
        }
        ix.st ix2 = com.byazt.gs.ix.st(this.ix, this.l.sl(), this.l.e(), this.l.iy(), this.l.c(), false).st(this.ix.jf()).ix(this.ix.i());
        float sl = this.ix.sl();
        float t = this.ix.t();
        boolean st2 = com.byazt.gs.ix.st(this.ix);
        com.byazt.orw.ix.ix("TTMediationSDK", "pangle banner native express autoHeight:" + st2 + " width:" + sl + "  height:" + t);
        if (t > 0.0f && !st2) {
            ix2.st(sl).ix(t);
        } else {
            ix2.st(sl).ix(0.0f);
        }
        st.st(ix2.st(), new com.byazt.ym.re(null) { // from class: com.byazt.zqe.st.1
            @Override // com.byazt.ym.re
            public void st(int i, String str) {
                st.this.st(new com.byazt.rc.st(i, str));
            }

            @Override // com.byazt.ym.re
            public void st(List<ax> list) {
                if (list == null || list.size() == 0) {
                    st.this.st(new com.byazt.rc.st(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "load list is null or empty"));
                    return;
                }
                for (ax axVar : list) {
                    if (axVar != null) {
                        st.this.new ix(context, axVar).v();
                        return;
                    }
                }
            }
        });
    }
}
