package com.byazt.lp;

import com.byazt.hd.lg;
import com.byazt.wg.eb;
import com.byazt.wg.re;

@com.byazt.od.st(st = {0, 1, 1706, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.wg.ix<com.byazt.sh.ix, com.byazt.lq.ix> {

    @com.byazt.od.st(st = {0, 1, 1706, 80})
    /* renamed from: com.byazt.lp.ix$2, reason: invalid class name */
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

    public ix(String str) {
        this.l = new com.byazt.lq.ix(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.ix] */
    public void eb() {
        ?? r0 = com.byazt.sh.ix.INVISIBLE;
        this.ix = r0;
        st((com.byazt.sh.ix) r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.ix] */
    public void ix() {
        ?? r0 = com.byazt.sh.ix.START;
        this.ix = r0;
        st((com.byazt.sh.ix) r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.ix] */
    public void k() {
        ?? r0 = com.byazt.sh.ix.VISIBLE;
        this.ix = r0;
        st((com.byazt.sh.ix) r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.ix] */
    public void l() {
        ?? r0 = com.byazt.sh.ix.SHOW;
        this.ix = r0;
        st((com.byazt.sh.ix) r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.ix] */
    public void mi() {
        ?? r0 = com.byazt.sh.ix.END;
        this.ix = r0;
        st((com.byazt.sh.ix) r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.ix] */
    public void re() {
        ?? r0 = com.byazt.sh.ix.CLICK;
        this.ix = r0;
        st((com.byazt.sh.ix) r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.byazt.sh.ix] */
    public void st() {
        ?? r0 = com.byazt.sh.ix.CREATE;
        this.ix = r0;
        st((com.byazt.sh.ix) r0);
    }

    private void st(final com.byazt.sh.ix ixVar) {
        final re reVar = new re(System.currentTimeMillis());
        lg.l().post(new Runnable() { // from class: com.byazt.lp.ix.1
            @Override // java.lang.Runnable
            public void run() {
                for (eb ebVar : ix.this.st) {
                    if (ebVar instanceof com.byazt.io.ix) {
                        switch (AnonymousClass2.st[ixVar.ordinal()]) {
                            case 1:
                                ((com.byazt.io.ix) ebVar).st(ix.this.getContext(), reVar);
                                break;
                            case 2:
                                ((com.byazt.io.ix) ebVar).ix(ix.this.getContext(), reVar);
                                break;
                            case 3:
                                ((com.byazt.io.ix) ebVar).l(ix.this.getContext(), reVar);
                                break;
                            case 4:
                                ((com.byazt.io.ix) ebVar).k(ix.this.getContext(), reVar);
                                break;
                            case 5:
                                ((com.byazt.io.ix) ebVar).eb(ix.this.getContext(), reVar);
                                break;
                            case 6:
                                ((com.byazt.io.ix) ebVar).re(ix.this.getContext(), reVar);
                                break;
                            case 7:
                                ((com.byazt.io.ix) ebVar).mi(ix.this.getContext(), reVar);
                                break;
                        }
                    }
                }
            }
        });
    }
}
