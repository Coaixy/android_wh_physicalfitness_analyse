package com.byazt.zu;

import com.byazt.tmb.zw;
import com.byazt.wg.k;
import com.byazt.wg.l;
import com.byazt.yl.ix;

@com.byazt.od.st(st = {0, 1, 2222, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static void ix(String str) {
        ix st = st();
        if (st != null) {
            st.st(str, com.byazt.sh.ix.START);
        }
    }

    public static void l(String str) {
        ix st = st();
        if (st != null) {
            st.st(str, com.byazt.sh.ix.CLICK);
        }
    }

    public static void st(final zw zwVar, final com.byazt.cy.ix ixVar, final int i, String str) {
        if (zwVar == null || ixVar == null) {
            return;
        }
        ix st = st();
        st.l(str);
        st.st(str, new com.byazt.fe.ix());
        st.st(str, new l.st() { // from class: com.byazt.zu.st.1
            @Override // com.byazt.wg.l.st
            public void st(com.byazt.wg.st stVar) {
                if (stVar instanceof com.byazt.lq.ix) {
                    com.byazt.lq.ix ixVar2 = (com.byazt.lq.ix) stVar;
                    ixVar2.re = zw.this;
                    com.byazt.cy.ix ixVar3 = ixVar;
                    if (ixVar3 != null) {
                        ixVar2.ix = i;
                        ixVar2.l = ixVar3.k();
                    }
                }
            }
        });
        st(str);
    }

    public static void ix(String str, final int i) {
        ix st = st();
        if (st != null) {
            st.st(str, com.byazt.sh.ix.INVISIBLE, new l.st() { // from class: com.byazt.zu.st.5
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar) {
                    if (stVar instanceof com.byazt.lq.ix) {
                        ((com.byazt.lq.ix) stVar).eb = i;
                    }
                }
            });
        }
    }

    public static void l(String str, final int i) {
        ix st = st();
        if (st != null) {
            st.st(str, com.byazt.sh.ix.END, new l.st() { // from class: com.byazt.zu.st.6
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar) {
                    if (stVar instanceof com.byazt.lq.ix) {
                        ((com.byazt.lq.ix) stVar).k = i;
                    }
                }
            });
        }
    }

    public static void st(String str) {
        if (st() != null) {
            st().st(str, com.byazt.sh.ix.CREATE);
        }
    }

    public static void st(String str, final boolean z, final boolean z2) {
        ix st = st();
        if (st != null) {
            st.st(str, com.byazt.sh.ix.SHOW, new l.st() { // from class: com.byazt.zu.st.2
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar) {
                    if (stVar instanceof com.byazt.lq.ix) {
                        com.byazt.lq.ix ixVar = (com.byazt.lq.ix) stVar;
                        ixVar.mi = z;
                        ixVar.dm = z2 ? 1 : 0;
                    }
                }
            });
        }
    }

    public static void st(String str, final boolean z) {
        ix st = st();
        if (st != null) {
            st.st(str, com.byazt.sh.ix.SHOW, new l.st() { // from class: com.byazt.zu.st.3
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar) {
                    if (stVar instanceof com.byazt.lq.ix) {
                        ((com.byazt.lq.ix) stVar).mi = z;
                    }
                }
            });
        }
    }

    public static void st(String str, final int i) {
        ix st = st();
        if (st != null) {
            st.st(str, com.byazt.sh.ix.VISIBLE, new l.st() { // from class: com.byazt.zu.st.4
                @Override // com.byazt.wg.l.st
                public void st(com.byazt.wg.st stVar) {
                    if (stVar instanceof com.byazt.lq.ix) {
                        ((com.byazt.lq.ix) stVar).eb = i;
                    }
                }
            });
        }
    }

    public static ix st() {
        return (ix) k.st(1);
    }
}
