package com.byazt.ox;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 768, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st implements Comparable {
    public static long e = 0;
    public static int eb = 1;
    public static long ek = 0;
    public static int ix = 2;
    public static int iy = 0;
    public static int k = 0;
    public static int l = 3;
    public static int re = 2;
    public static int st = 1;
    public long ax;
    public long dm;
    public long lg;
    public long m;
    public long mi;
    public long sl;
    public int t;
    public long v;

    public static int eb() {
        int i = iy;
        if (i == 0) {
            return 1;
        }
        return i;
    }

    public static long k() {
        return e + mi();
    }

    public static long l() {
        return ek + re();
    }

    public static long mi() {
        long v = l.eb().v();
        if (l.eb().m() > v) {
            return 0L;
        }
        long currentTimeMillis = System.currentTimeMillis() - v;
        if (v == 0) {
            return 0L;
        }
        return currentTimeMillis;
    }

    public static long re() {
        long m = l.eb().m();
        long currentTimeMillis = System.currentTimeMillis() - m;
        if (l.eb().v() > m) {
            return 0L;
        }
        return m == 0 ? System.currentTimeMillis() - l.eb().l() : currentTimeMillis;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj == null) {
            return 1;
        }
        st stVar = (st) obj;
        return (this.mi <= stVar.mi && this.lg <= stVar.lg && this.m <= stVar.m) ? 0 : 1;
    }

    public long dm() {
        return this.ax;
    }

    public long ix() {
        return this.sl;
    }

    public long lg() {
        return this.mi;
    }

    public long m() {
        return this.dm;
    }

    public long sl() {
        return this.m;
    }

    public long st() {
        return this.v;
    }

    public int t() {
        return this.t;
    }

    public long v() {
        return this.lg;
    }

    public void eb(long j) {
        this.dm = j;
    }

    public void ix(long j) {
        this.sl = j;
    }

    public void st(long j) {
        this.v = j;
    }

    public static void st(int i) {
        ix ixVar = new ix();
        long lg = l.eb().lg();
        List<st> st2 = ixVar.st(lg);
        Collections.sort(st2);
        HashSet hashSet = new HashSet();
        if (st2 != null && !st2.isEmpty()) {
            ek = 0L;
            e = 0L;
            iy = 0;
            for (st stVar : st2) {
                if (stVar.t() == ix) {
                    e += st(stVar, lg);
                } else if (stVar.t() == l) {
                    ek += stVar.st();
                } else if (stVar.t() == st && stVar.mi == lg) {
                    hashSet.add(Long.valueOf(stVar.m()));
                }
            }
        }
        iy = hashSet.size();
        if (i == eb) {
            iy = 1;
        }
        ixVar.st();
    }

    public void ix(int i) {
        this.t = i;
    }

    public void k(long j) {
        this.mi = j;
    }

    public void l(long j) {
        this.ax = j;
    }

    public void mi(long j) {
        this.m = j;
    }

    public void re(long j) {
        this.lg = j;
    }

    private static long st(st stVar, long j) {
        long j2 = j - 518400000;
        long dm = stVar.dm();
        if (dm - stVar.ix() >= j2) {
            return stVar.ix();
        }
        long j3 = dm - j2;
        if (j3 < 0) {
            return 0L;
        }
        return j3;
    }

    public static void st(int i, long j, long j2) {
        st stVar = new st();
        long currentTimeMillis = System.currentTimeMillis();
        long l2 = l.eb().l();
        stVar.k(l.eb().lg());
        stVar.eb(l2);
        stVar.ix(i);
        stVar.l(currentTimeMillis);
        if (i == st) {
            stVar.st(0L);
            stVar.ix(0L);
            stVar.mi(0L);
            stVar.re(0L);
        } else if (i == ix) {
            stVar.st(0L);
            stVar.ix(j2);
            stVar.mi(0L);
            stVar.re(currentTimeMillis);
        } else if (i == l) {
            stVar.st(j);
            stVar.ix(0L);
            stVar.mi(currentTimeMillis);
            stVar.re(0L);
        }
        new ix().insert(stVar);
    }
}
