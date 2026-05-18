package com.byazt.gj;

import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import java.util.Locale;

@com.byazt.od.st(st = {0, 1, 28, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {
    public final float ax;
    public final List<com.byazt.kx.dm> dm;
    public final float e;
    public final st eb;
    public final float ek;
    public final com.byazt.fu.v f;
    public final List<com.byazt.zja.st<Float>> g;
    public final boolean i;
    public final com.byazt.ya.re ix;
    public final com.byazt.fu.m iy;
    public final ix jf;
    public final long k;
    public final String l;
    public final com.byazt.fu.sl lg;
    public final int m;
    public final String mi;
    public final com.byazt.kx.st p;
    public final com.byazt.fu.ix q;
    public final long re;
    public final int sl;
    public final List<com.byazt.kx.l> st;
    public final float t;
    public final int v;
    public final com.byazt.bgb.m x;

    public enum ix {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public enum st {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public dm(List<com.byazt.kx.l> list, com.byazt.ya.re reVar, String str, long j, st stVar, long j2, String str2, List<com.byazt.kx.dm> list2, com.byazt.fu.sl slVar, int i, int i2, int i3, float f, float f2, float f3, float f4, com.byazt.fu.m mVar, com.byazt.fu.v vVar, List<com.byazt.zja.st<Float>> list3, ix ixVar, com.byazt.fu.ix ixVar2, boolean z, com.byazt.kx.st stVar2, com.byazt.bgb.m mVar2) {
        this.st = list;
        this.ix = reVar;
        this.l = str;
        this.k = j;
        this.eb = stVar;
        this.re = j2;
        this.mi = str2;
        this.dm = list2;
        this.lg = slVar;
        this.m = i;
        this.v = i2;
        this.sl = i3;
        this.t = f;
        this.ax = f2;
        this.ek = f3;
        this.e = f4;
        this.iy = mVar;
        this.f = vVar;
        this.g = list3;
        this.jf = ixVar;
        this.q = ixVar2;
        this.i = z;
        this.p = stVar2;
        this.x = mVar2;
    }

    public List<com.byazt.kx.l> ax() {
        return this.st;
    }

    public float dm() {
        return this.ek;
    }

    public int e() {
        return this.sl;
    }

    public long eb() {
        return this.k;
    }

    public com.byazt.fu.sl ek() {
        return this.lg;
    }

    public int f() {
        return this.m;
    }

    public com.byazt.fu.v g() {
        return this.f;
    }

    public boolean i() {
        return this.i;
    }

    public float ix() {
        return this.t;
    }

    public int iy() {
        return this.v;
    }

    public com.byazt.fu.ix jf() {
        return this.q;
    }

    public List<com.byazt.zja.st<Float>> k() {
        return this.g;
    }

    public float l() {
        return this.ax / this.ix.f();
    }

    public float lg() {
        return this.e;
    }

    public List<com.byazt.kx.dm> m() {
        return this.dm;
    }

    public String mi() {
        return this.mi;
    }

    public com.byazt.kx.st p() {
        return this.p;
    }

    public com.byazt.fu.m q() {
        return this.iy;
    }

    public String re() {
        return this.l;
    }

    public ix sl() {
        return this.jf;
    }

    public com.byazt.ya.re st() {
        return this.ix;
    }

    public long t() {
        return this.re;
    }

    public String toString() {
        return st("");
    }

    public st v() {
        return this.eb;
    }

    public com.byazt.bgb.m x() {
        return this.x;
    }

    public String st(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(re());
        sb.append("\n");
        dm st2 = this.ix.st(t());
        if (st2 != null) {
            sb.append("\t\tParents: ");
            sb.append(st2.re());
            dm st3 = this.ix.st(st2.t());
            while (st3 != null) {
                sb.append("->");
                sb.append(st3.re());
                st3 = this.ix.st(st3.t());
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!m().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(m().size());
            sb.append("\n");
        }
        if (f() != 0 && iy() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(f()), Integer.valueOf(iy()), Integer.valueOf(e())));
        }
        if (!this.st.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (com.byazt.kx.l lVar : this.st) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(lVar);
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
