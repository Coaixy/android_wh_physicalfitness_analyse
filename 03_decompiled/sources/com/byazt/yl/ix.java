package com.byazt.yl;

import com.byazt.hd.ax;
import com.byazt.wg.l;
import com.byazt.wg.re;

@com.byazt.od.st(st = {0, 1, 1577, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends l<com.byazt.sh.ix, com.byazt.lq.ix> {
    public final com.byazt.io.ix ix = new com.byazt.io.ix() { // from class: com.byazt.yl.ix.1
        @Override // com.byazt.io.ix
        public void eb(com.byazt.lq.ix ixVar, re reVar) {
        }

        @Override // com.byazt.io.ix
        public void ix(com.byazt.lq.ix ixVar, re reVar) {
        }

        @Override // com.byazt.io.ix
        public void k(com.byazt.lq.ix ixVar, re reVar) {
        }

        @Override // com.byazt.io.ix
        public void l(com.byazt.lq.ix ixVar, re reVar) {
        }

        @Override // com.byazt.io.ix
        public void mi(com.byazt.lq.ix ixVar, re reVar) {
            com.byazt.wg.ix ixVar2;
            ax.st("Tmee_lifecycle", "mAdShowCenterObserver onEnd");
            if (ixVar == null || ixVar.st() == null || (ixVar2 = (com.byazt.wg.ix) ix.this.st.remove(ixVar.st())) == null) {
                return;
            }
            ixVar2.ix(ix.this.ix);
        }

        @Override // com.byazt.io.ix
        public void re(com.byazt.lq.ix ixVar, re reVar) {
        }

        @Override // com.byazt.io.ix
        public void st(com.byazt.lq.ix ixVar, re reVar) {
        }
    };

    @com.byazt.od.st(st = {0, 1, 1577, 80})
    /* renamed from: com.byazt.yl.ix$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[com.byazt.sh.ix.values().length];
            st = iArr;
            try {
                iArr[com.byazt.sh.ix.CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[com.byazt.sh.ix.START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[com.byazt.sh.ix.SHOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                st[com.byazt.sh.ix.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                st[com.byazt.sh.ix.INVISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                st[com.byazt.sh.ix.CLICK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                st[com.byazt.sh.ix.END.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public void l(String str) {
        if (str == null) {
            return;
        }
        com.byazt.lp.ix ixVar = new com.byazt.lp.ix(str);
        ixVar.st(this.ix);
        st(str, ixVar);
    }

    public void st(String str, com.byazt.sh.ix ixVar, l.st stVar) {
        com.byazt.wg.ix<com.byazt.sh.ix, com.byazt.lq.ix> st;
        if (stVar != null && str != null && (st = st(str)) != null) {
            stVar.st(st.getContext());
        }
        st(str, ixVar);
    }

    public void st(String str, com.byazt.sh.ix ixVar) {
        com.byazt.wg.ix<com.byazt.sh.ix, com.byazt.lq.ix> st = st(str);
        if (st instanceof com.byazt.lp.ix) {
            switch (AnonymousClass2.st[ixVar.ordinal()]) {
                case 1:
                    ((com.byazt.lp.ix) st).st();
                    break;
                case 2:
                    ((com.byazt.lp.ix) st).ix();
                    break;
                case 3:
                    ((com.byazt.lp.ix) st).l();
                    break;
                case 4:
                    ((com.byazt.lp.ix) st).k();
                    break;
                case 5:
                    ((com.byazt.lp.ix) st).eb();
                    break;
                case 6:
                    ((com.byazt.lp.ix) st).re();
                    break;
                case 7:
                    ((com.byazt.lp.ix) st).mi();
                    break;
            }
        }
    }
}
