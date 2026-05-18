package com.byazt.lp;

import com.byazt.hd.lg;
import com.byazt.wg.eb;
import com.byazt.wg.re;

@com.byazt.od.st(st = {0, 1, 1706, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.wg.ix<com.byazt.sh.st, com.byazt.lq.st> {

    @com.byazt.od.st(st = {0, 1, 1706, 199})
    /* renamed from: com.byazt.lp.st$2, reason: invalid class name */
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

    public st(String str) {
        this.l = new com.byazt.lq.st(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.st] */
    public void ix() {
        ?? r0 = com.byazt.sh.st.REQ;
        this.ix = r0;
        st((com.byazt.sh.st) r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.st] */
    public void k() {
        ?? r0 = com.byazt.sh.st.LOADED;
        this.ix = r0;
        st((com.byazt.sh.st) r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.st] */
    public void l() {
        ?? r0 = com.byazt.sh.st.RECEIVE;
        this.ix = r0;
        st((com.byazt.sh.st) r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.st] */
    public void st() {
        ?? r0 = com.byazt.sh.st.START;
        this.ix = r0;
        st((com.byazt.sh.st) r0);
    }

    private void st(final com.byazt.sh.st stVar) {
        final re reVar = new re(System.currentTimeMillis());
        lg.l().post(new Runnable() { // from class: com.byazt.lp.st.1
            @Override // java.lang.Runnable
            public void run() {
                for (eb ebVar : st.this.st) {
                    if (ebVar instanceof com.byazt.io.st) {
                        int i = AnonymousClass2.st[stVar.ordinal()];
                        if (i == 1) {
                            ((com.byazt.io.st) ebVar).st(st.this.getContext(), reVar);
                        } else if (i == 2) {
                            ((com.byazt.io.st) ebVar).ix(st.this.getContext(), reVar);
                        } else if (i == 3) {
                            ((com.byazt.io.st) ebVar).l(st.this.getContext(), reVar);
                        } else if (i == 4) {
                            ((com.byazt.io.st) ebVar).k(st.this.getContext(), reVar);
                        }
                    }
                }
            }
        });
    }
}
