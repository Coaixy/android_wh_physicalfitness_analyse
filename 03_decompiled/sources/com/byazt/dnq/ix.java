package com.byazt.dnq;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.z;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.byazt.uj.ek;
import com.byazt.uj.lg;
import com.byazt.uj.m;
import com.byazt.uj.v;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, 732, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public st st;
    public AtomicBoolean ix = new AtomicBoolean(false);
    public AtomicBoolean l = new AtomicBoolean(false);
    public AtomicBoolean k = new AtomicBoolean(false);

    public ix(st stVar) {
        this.st = stVar;
    }

    public void k(final int i, com.byazt.cy.ix ixVar, final zw zwVar) {
        try {
            com.byazt.qo.ix.st().st(ixVar, ix(zwVar, i), new com.byazt.qo.k(new com.byazt.ym.k(null) { // from class: com.byazt.dnq.ix.4
                @Override // com.byazt.ym.k
                public void ix(v vVar) {
                }

                @Override // com.byazt.ym.k
                public void st() {
                }

                @Override // com.byazt.ym.k
                public void st(final v vVar) {
                    mi.st(new Runnable() { // from class: com.byazt.dnq.ix.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (vVar instanceof com.byazt.vi.ix) {
                                Context context = ix.this.st.getContext();
                                if (context instanceof Activity) {
                                    com.byazt.vi.ix ixVar2 = (com.byazt.vi.ix) vVar;
                                    ixVar2.st(true);
                                    ixVar2.st((Activity) context);
                                    AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                    k.ix(zwVar, true, i, 0);
                                } else {
                                    ix.this.st();
                                    AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                    k.ix(zwVar, false, i, 3);
                                }
                            } else {
                                ix.this.st();
                                AnonymousClass4 anonymousClass43 = AnonymousClass4.this;
                                k.ix(zwVar, false, i, 1);
                            }
                            ix.this.k.set(false);
                        }
                    });
                }

                @Override // com.byazt.ym.k
                public void st(int i2, String str) {
                    ax.k("SecondPageImpl", "requestNewFullScreenAd onError code:" + i2 + " message:" + str);
                    ix.this.k.set(false);
                    ix.this.st();
                    k.ix(zwVar, false, i, 2);
                }
            }));
        } catch (Throwable th) {
            ax.l("SecondPageImpl", "requestNewAd error", th.toString());
            this.k.set(false);
            st();
            k.st(zwVar, false, i, 6);
        }
    }

    public void l(final int i, com.byazt.cy.ix ixVar, final zw zwVar) {
        try {
            com.byazt.qo.mi.st().st(ixVar, ix(zwVar, i), new com.byazt.qo.k(new com.byazt.ym.mi(null) { // from class: com.byazt.dnq.ix.3
                @Override // com.byazt.ym.mi
                public void ix(ek ekVar) {
                }

                @Override // com.byazt.ym.mi
                public void st() {
                }

                @Override // com.byazt.ym.mi
                public void st(final ek ekVar) {
                    mi.st(new Runnable() { // from class: com.byazt.dnq.ix.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (ekVar instanceof com.byazt.vi.l) {
                                Context context = ix.this.st.getContext();
                                if (context instanceof Activity) {
                                    com.byazt.vi.l lVar = (com.byazt.vi.l) ekVar;
                                    lVar.st(true);
                                    lVar.st((Activity) context);
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    k.ix(zwVar, true, i, 0);
                                } else {
                                    ix.this.st();
                                    AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                                    k.ix(zwVar, false, i, 3);
                                }
                            } else {
                                ix.this.st();
                                AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                                k.ix(zwVar, false, i, 1);
                            }
                            ix.this.k.set(false);
                        }
                    });
                }

                @Override // com.byazt.ym.mi
                public void st(int i2, String str) {
                    ax.k("SecondPageImpl", "requestNewRewardAd onError code:" + i2 + " message:" + str);
                    ix.this.k.set(false);
                    ix.this.st();
                    k.ix(zwVar, false, i, 2);
                }
            }));
        } catch (Throwable th) {
            this.k.set(false);
            ax.l("SecondPageImpl", "requestNewAd error", th.toString());
            st();
            k.st(zwVar, false, i, 6);
        }
    }

    public void ix(final int i, com.byazt.cy.ix ixVar, final zw zwVar) {
        try {
            final eb ix = ix(zwVar, i);
            ix();
            com.byazt.sf.st.k().st(ixVar, ix, (eb) new com.byazt.ym.ix(null) { // from class: com.byazt.dnq.ix.2
                @Override // com.byazt.ym.ix
                public void st(List<lg> list) {
                    list.size();
                    zw ix2 = ix.ix();
                    if (ix2 != null) {
                        ix.this.st(ix2, i);
                    } else {
                        ix.this.st();
                        k.ix(zwVar, false, i, 5);
                    }
                    ix.this.k.set(false);
                }

                @Override // com.byazt.ym.ix
                public void st(int i2, String str) {
                    ax.k("SecondPageImpl", "requestNewDrawAd onError code:" + i2 + " message:" + str);
                    ix.this.k.set(false);
                    ix.this.st();
                    k.ix(zwVar, false, i, 2);
                }
            });
        } catch (Throwable th) {
            this.k.set(false);
            ax.l("SecondPageImpl", "requestNewDrawAd error", th.toString());
            st();
            k.st(zwVar, false, i, 6);
        }
    }

    public void st(int i, com.byazt.cy.ix ixVar) {
        st stVar = this.st;
        if (stVar == null) {
            st();
            k.st(null, false, i, 1);
            return;
        }
        zw st = stVar.st();
        if (st == null) {
            st();
            k.st(null, false, i, 2);
            return;
        }
        if (this.st.getContext() == null) {
            st();
            k.st(st, false, i, 3);
            return;
        }
        if (ixVar == null) {
            st();
            k.st(st, false, i, 7);
            return;
        }
        if (this.k.get()) {
            k.st(st, false, i, 4);
            return;
        }
        this.k.set(true);
        int v = uh.v(st);
        if (v == 5) {
            st(i, ixVar, st);
            return;
        }
        if (v == 7) {
            l(i, ixVar, st);
            return;
        }
        if (v == 8) {
            k(i, ixVar, st);
        } else {
            if (v == 9) {
                ix(i, ixVar, st);
                return;
            }
            st();
            k.st(st, false, i, 5);
            this.k.set(false);
        }
    }

    public boolean k() {
        return this.ix.get();
    }

    public boolean l() {
        return this.l.get();
    }

    public void ix() {
        st stVar = this.st;
        if (stVar == null || stVar.getContext() == null) {
            return;
        }
        mi.st(new Runnable() { // from class: com.byazt.dnq.ix.6
            @Override // java.lang.Runnable
            public void run() {
                z.st(ix.this.st.getContext(), "正在努力加载中", 0);
            }
        });
    }

    public eb ix(zw zwVar, int i) {
        String t = uh.t(zwVar);
        eb ebVar = new eb();
        ebVar.st(i);
        ebVar.st(t);
        ebVar.st(zwVar);
        return ebVar;
    }

    public void ix(boolean z) {
        this.ix.set(z);
    }

    public void st(final int i, com.byazt.cy.ix ixVar, final zw zwVar) {
        try {
            final eb ix = ix(zwVar, i);
            ix();
            com.byazt.ce.st.k().st(ixVar, ix, (eb) new com.byazt.ym.l(null) { // from class: com.byazt.dnq.ix.1
                @Override // com.byazt.ym.l
                public void st(List<m> list) {
                    list.size();
                    zw ix2 = ix.ix();
                    if (ix2 != null) {
                        ix.this.st(ix2, i);
                    } else {
                        ix.this.st();
                        k.ix(zwVar, false, i, 5);
                    }
                    ix.this.k.set(false);
                }

                @Override // com.byazt.ym.l
                public void st(int i2, String str) {
                    ax.k("SecondPageImpl", "requestNewFeedAd onError code:" + i2 + " message:" + str);
                    ix.this.k.set(false);
                    ix.this.st();
                    k.ix(zwVar, false, i, 2);
                }
            });
        } catch (Throwable th) {
            this.k.set(false);
            ax.l("SecondPageImpl", "requestNewFeedAd error", th.toString());
            st();
            k.st(zwVar, false, i, 6);
        }
    }

    public void st() {
        st stVar = this.st;
        if (stVar == null || stVar.getContext() == null) {
            return;
        }
        mi.st(new Runnable() { // from class: com.byazt.dnq.ix.5
            @Override // java.lang.Runnable
            public void run() {
                z.st(ix.this.st.getContext(), "加载失败了，将跳转至推荐页面", 1);
            }
        });
        this.st.ix();
    }

    public void st(zw zwVar, int i) {
        String ix = uh.ix(uh.v(zwVar));
        String dm = q.dm(zwVar);
        if (TextUtils.isEmpty(dm)) {
            dm = zwVar.oc();
        }
        com.byazt.yfb.st stVar = new com.byazt.yfb.st(zwVar, this.st.getContext(), ix, uh.l(ix));
        stVar.l(true);
        stVar.st(dm);
        if (stVar.st((Map<String, Object>) new HashMap())) {
            com.byazt.zc.k.st(zwVar, ix, new HashMap(), (Double) null);
            k.ix(zwVar, true, i, 0);
        } else {
            st();
            k.ix(zwVar, false, i, 4);
        }
    }

    public void st(boolean z) {
        this.l.set(z);
    }
}
