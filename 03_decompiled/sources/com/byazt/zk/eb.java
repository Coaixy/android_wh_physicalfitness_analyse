package com.byazt.zk;

import android.text.TextUtils;
import com.byazt.tmb.rt;
import com.byazt.xo.mi;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 775, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public com.byazt.xo.re dm;
    public com.byazt.xo.eb eb;
    public volatile boolean ix;
    public volatile boolean k;
    public volatile boolean l;
    public com.byazt.yd.st lg;
    public com.byazt.fq.ix m;
    public mi mi;
    public ix<com.byazt.xo.re, mi> re;
    public volatile boolean st;

    public eb(com.byazt.xo.eb ebVar, ix<com.byazt.xo.re, mi> ixVar, com.byazt.yd.st stVar, com.byazt.fq.ix ixVar2) {
        if (ebVar == null || ixVar == null) {
            return;
        }
        this.eb = ebVar;
        this.re = ixVar;
        this.lg = stVar;
        this.m = ixVar2;
    }

    public void st(final int i) {
        if (this.eb == null || this.re == null) {
            return;
        }
        com.byazt.uk.st.st("Splash_FullLink", "loadAd Type ".concat(String.valueOf(i)));
        if (i == 0) {
            new com.byazt.qb.l().st(this.eb, this.re);
            return;
        }
        if (i == 1) {
            new com.byazt.qb.st(this.lg).st(this.eb, new ix<com.byazt.xo.re, mi>() { // from class: com.byazt.zk.eb.1
                @Override // com.byazt.zk.ix
                /* renamed from: st, reason: merged with bridge method [inline-methods] */
                public void ix(com.byazt.xo.re reVar) {
                    eb.this.re.ix(reVar);
                    if (!com.byazt.yd.st.st(i) || eb.this.lg == null || eb.this.eb == null) {
                        return;
                    }
                    eb.this.lg.ix(eb.this.eb.k(), eb.this.eb.eb());
                }

                @Override // com.byazt.zk.ix
                public void st(mi miVar) {
                    if (miVar != null && eb.this.eb != null) {
                        eb.this.eb.st(miVar.k());
                        eb.this.eb.st(miVar.l());
                    }
                    if (eb.this.m != null && eb.this.m.ix()) {
                        eb.this.re.st(miVar);
                    } else {
                        new com.byazt.qb.l().st(eb.this.eb, new ix<com.byazt.xo.re, mi>() { // from class: com.byazt.zk.eb.1.1
                            @Override // com.byazt.zk.ix
                            /* renamed from: st, reason: merged with bridge method [inline-methods] */
                            public void ix(com.byazt.xo.re reVar) {
                                if (!eb.this.k) {
                                    eb.this.re.ix(reVar);
                                } else {
                                    if (eb.this.lg == null || eb.this.eb == null) {
                                        return;
                                    }
                                    eb.this.lg.st(reVar, eb.this.eb.k(), true, 1);
                                }
                            }

                            @Override // com.byazt.zk.ix
                            public void st(mi miVar2) {
                                eb.this.re.st(miVar2);
                                if (!com.byazt.yd.st.st(i) || eb.this.lg == null || eb.this.eb == null) {
                                    return;
                                }
                                eb.this.lg.ix(eb.this.eb.k(), eb.this.eb.eb());
                            }
                        });
                    }
                }
            });
            return;
        }
        if (i == 2) {
            new com.byazt.qb.l().st(this.eb, new ix<com.byazt.xo.re, mi>() { // from class: com.byazt.zk.eb.2
                @Override // com.byazt.zk.ix
                /* renamed from: st, reason: merged with bridge method [inline-methods] */
                public void ix(com.byazt.xo.re reVar) {
                    eb.this.dm = reVar;
                    if (eb.this.mi != null && reVar != null) {
                        reVar.st(eb.this.mi.k());
                        reVar.st(eb.this.mi.l());
                    }
                    com.byazt.uk.st.st("Splash_FullLink", "实时物料加载成功 isCache " + reVar.eb());
                    eb.this.re.ix(reVar);
                }

                @Override // com.byazt.zk.ix
                public void st(mi miVar) {
                    com.byazt.uk.st.st("Splash_FullLink", "实时物料加载失败 ");
                    eb.this.re.st(miVar);
                }
            });
            new com.byazt.qb.st(this.lg).st(this.eb, new ix<com.byazt.xo.re, mi>() { // from class: com.byazt.zk.eb.3
                @Override // com.byazt.zk.ix
                /* renamed from: st, reason: merged with bridge method [inline-methods] */
                public void ix(com.byazt.xo.re reVar) {
                    com.byazt.uk.st.st("Splash_FullLink", "缓存物料加载成功 isCache " + reVar.eb());
                    eb.this.re.ix(reVar);
                }

                @Override // com.byazt.zk.ix
                public void st(mi miVar) {
                    eb.this.mi = miVar;
                    com.byazt.uk.st.st("Splash_FullLink", "缓存物料加载失败  ");
                    if (eb.this.dm != null && miVar != null) {
                        eb.this.dm.st(miVar.k());
                        eb.this.dm.st(miVar.l());
                    }
                    eb.this.re.st(miVar);
                }
            });
        } else if (i == 3) {
            new com.byazt.qb.l().st(this.eb, new ix<com.byazt.xo.re, mi>() { // from class: com.byazt.zk.eb.4
                @Override // com.byazt.zk.ix
                /* renamed from: st, reason: merged with bridge method [inline-methods] */
                public void ix(com.byazt.xo.re reVar) {
                    eb.this.dm = reVar;
                    if (eb.this.l || eb.this.k) {
                        if (eb.this.lg == null || eb.this.eb == null) {
                            return;
                        }
                        eb.this.lg.st(reVar, eb.this.eb.k(), true, 3);
                        return;
                    }
                    if (eb.this.mi != null && reVar != null) {
                        reVar.st(eb.this.mi.k());
                        reVar.st(eb.this.mi.l());
                    }
                    eb.this.l = true;
                    eb.this.re.ix(reVar);
                }

                @Override // com.byazt.zk.ix
                public void st(mi miVar) {
                    eb.this.st = true;
                    if (eb.this.ix) {
                        eb.this.re.st(miVar);
                    }
                    if (!com.byazt.yd.st.st(i) || eb.this.lg == null || eb.this.eb == null) {
                        return;
                    }
                    eb.this.lg.ix(eb.this.eb.k(), eb.this.eb.eb());
                }
            });
            new com.byazt.qb.st(this.lg).st(this.eb, new ix<com.byazt.xo.re, mi>() { // from class: com.byazt.zk.eb.5
                @Override // com.byazt.zk.ix
                /* renamed from: st, reason: merged with bridge method [inline-methods] */
                public void ix(com.byazt.xo.re reVar) {
                    if (eb.this.l) {
                        return;
                    }
                    eb.this.l = true;
                    eb.this.re.ix(reVar);
                }

                @Override // com.byazt.zk.ix
                public void st(mi miVar) {
                    eb.this.mi = miVar;
                    if (eb.this.dm != null && miVar != null) {
                        eb.this.dm.st(miVar.k());
                        eb.this.dm.st(miVar.l());
                    }
                    eb.this.ix = true;
                    if (eb.this.st) {
                        eb.this.re.st(miVar);
                    }
                }
            });
        } else {
            if (i != 4) {
                return;
            }
            new com.byazt.qb.st(this.lg).st(this.eb, new ix<com.byazt.xo.re, mi>() { // from class: com.byazt.zk.eb.6
                @Override // com.byazt.zk.ix
                /* renamed from: st, reason: merged with bridge method [inline-methods] */
                public void ix(com.byazt.xo.re reVar) {
                    eb.this.re.ix(reVar);
                }

                @Override // com.byazt.zk.ix
                public void st(mi miVar) {
                    eb.this.re.st(miVar);
                }
            });
        }
    }

    public void st() {
        this.k = true;
    }

    public static boolean st(com.byazt.cy.ix ixVar, rt rtVar) {
        return (ixVar == null || rtVar == null || TextUtils.isEmpty(ixVar.jf()) || rtVar.k > 0) ? false : true;
    }
}
