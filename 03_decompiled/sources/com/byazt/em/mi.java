package com.byazt.em;

@com.byazt.od.st(st = {0, 1, 1321, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class mi {
    public static long ix;
    public static re st;

    private mi() {
    }

    public static re st() {
        synchronized (mi.class) {
            try {
                re reVar = st;
                if (reVar == null) {
                    return new re();
                }
                st = reVar.re;
                reVar.re = null;
                ix -= 8192;
                return reVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void st(re reVar) {
        if (reVar.re == null && reVar.mi == null) {
            if (reVar.k) {
                return;
            }
            synchronized (mi.class) {
                try {
                    long j = ix;
                    if (j + 8192 > 65536) {
                        return;
                    }
                    ix = j + 8192;
                    reVar.re = st;
                    reVar.l = 0;
                    reVar.ix = 0;
                    st = reVar;
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalArgumentException();
    }
}
