package com.byazt.bk;

import com.byazt.hd.ax;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

@com.byazt.od.st(st = {0, 1, 182, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v {
    public static final String st = "v";
    public AtomicReference<sl> eb;
    public final k ix;
    public final AtomicReference<sl> k;
    public volatile boolean l;
    public int mi;
    public final ArrayList<Object> re;

    @com.byazt.od.st(st = {0, 1, 182, 183})
    /* renamed from: com.byazt.bk.v$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[sl.values().length];
            st = iArr;
            try {
                iArr[sl.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[sl.MODERATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[sl.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                st[sl.EXCELLENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, 182, 810})
    public static class st {
        public static final v st = new v(null);
    }

    public /* synthetic */ v(AnonymousClass1 anonymousClass1) {
        this();
    }

    private void k() {
        try {
            int size = this.re.size();
            for (int i = 0; i < size; i++) {
                this.re.get(i);
                this.k.get();
            }
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    private boolean l() {
        double d;
        if (this.ix == null) {
            return false;
        }
        try {
            int i = AnonymousClass1.st[this.k.get().ordinal()];
            double d2 = 150.0d;
            if (i == 1) {
                d = 0.0d;
            } else if (i == 2) {
                d2 = 550.0d;
                d = 150.0d;
            } else if (i == 3) {
                d = 550.0d;
                d2 = 2000.0d;
            } else {
                if (i != 4) {
                    return true;
                }
                d2 = 3.4028234663852886E38d;
                d = 2000.0d;
            }
            double st2 = this.ix.st();
            if (st2 > d2) {
                if (st2 > d2 * 1.25d) {
                    return true;
                }
            } else if (st2 < d * 0.8d) {
                return true;
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return false;
    }

    public static v st() {
        return st.st;
    }

    public synchronized sl ix() {
        k kVar = this.ix;
        if (kVar == null) {
            return sl.UNKNOWN;
        }
        try {
            return st(kVar.st());
        } catch (Throwable th) {
            ax.st(th);
            return sl.UNKNOWN;
        }
    }

    private v() {
        this.ix = new k(0.05d);
        this.l = false;
        this.k = new AtomicReference<>(sl.UNKNOWN);
        this.re = new ArrayList<>();
    }

    public synchronized void st(long j, long j2) {
        double d = ((j * 1.0d) / j2) * 8.0d;
        if (j2 == 0 || d < 3.0d) {
            return;
        }
        try {
            this.ix.st(d);
            sl ix = ix();
            if (!this.l) {
                if (this.k.get() != ix) {
                    this.l = true;
                    this.eb = new AtomicReference<>(ix);
                }
                return;
            }
            this.mi++;
            if (ix != this.eb.get()) {
                this.l = false;
                this.mi = 1;
            }
            if (this.mi >= 5.0d && l()) {
                this.l = false;
                this.mi = 1;
                this.k.set(this.eb.get());
                k();
            }
        } catch (Throwable unused) {
        }
    }

    private sl st(double d) {
        if (d < 0.0d) {
            return sl.UNKNOWN;
        }
        if (d < 150.0d) {
            return sl.POOR;
        }
        if (d < 550.0d) {
            return sl.MODERATE;
        }
        if (d < 2000.0d) {
            return sl.GOOD;
        }
        return sl.EXCELLENT;
    }
}
