package com.byazt.yl;

import com.byazt.hd.ax;
import com.byazt.wg.l;
import com.byazt.wg.re;

@com.byazt.od.st(st = {0, 1, 1577, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends l<com.byazt.sh.st, com.byazt.lq.st> {
    public final com.byazt.io.st ix = new com.byazt.io.st() { // from class: com.byazt.yl.st.1
        @Override // com.byazt.io.st
        public void ix(com.byazt.lq.st stVar, re reVar) {
        }

        @Override // com.byazt.io.st
        public void k(com.byazt.lq.st stVar, re reVar) {
            com.byazt.wg.ix ixVar;
            ax.st("Tmee_lifecycle", "mAdLoadCenterObserver onLoaded");
            if (stVar == null || stVar.st() == null || (ixVar = (com.byazt.wg.ix) st.this.st.remove(stVar.st())) == null) {
                return;
            }
            ixVar.ix(st.this.ix);
        }

        @Override // com.byazt.io.st
        public void l(com.byazt.lq.st stVar, re reVar) {
        }

        @Override // com.byazt.io.st
        public void st(com.byazt.lq.st stVar, re reVar) {
        }
    };

    @com.byazt.od.st(st = {0, 1, 1577, 199})
    /* renamed from: com.byazt.yl.st$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[com.byazt.sh.st.values().length];
            st = iArr;
            try {
                iArr[com.byazt.sh.st.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[com.byazt.sh.st.REQ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[com.byazt.sh.st.RECEIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                st[com.byazt.sh.st.LOADED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void l(String str) {
        if (str == null) {
            return;
        }
        com.byazt.lp.st stVar = new com.byazt.lp.st(str);
        stVar.st(this.ix);
        st(str, stVar);
    }

    public void st(String str, com.byazt.sh.st stVar) {
        com.byazt.wg.ix<com.byazt.sh.st, com.byazt.lq.st> st = st(str);
        if (st instanceof com.byazt.lp.st) {
            int i = AnonymousClass2.st[stVar.ordinal()];
            if (i == 1) {
                ((com.byazt.lp.st) st).st();
                return;
            }
            if (i == 2) {
                ((com.byazt.lp.st) st).ix();
            } else if (i == 3) {
                ((com.byazt.lp.st) st).l();
            } else {
                if (i != 4) {
                    return;
                }
                ((com.byazt.lp.st) st).k();
            }
        }
    }
}
