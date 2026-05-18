package com.byazt.kx;

import android.graphics.Paint;
import com.byazt.tj.g;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 97, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class f implements l {
    public final ix dm;
    public final com.byazt.fu.k eb;
    public final com.byazt.fu.ix ix;
    public final com.byazt.fu.st k;
    public final List<com.byazt.fu.ix> l;
    public final float lg;
    public final boolean m;
    public final st mi;
    public final com.byazt.fu.ix re;
    public final String st;

    @com.byazt.od.st(st = {0, 1, 97, 1371})
    /* renamed from: com.byazt.kx.f$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] ix;
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[ix.values().length];
            ix = iArr;
            try {
                iArr[ix.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ix[ix.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ix[ix.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[st.values().length];
            st = iArr2;
            try {
                iArr2[st.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                st[st.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                st[st.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum ix {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join st() {
            int i = AnonymousClass1.ix[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public enum st {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap st() {
            int i = AnonymousClass1.st[ordinal()];
            return i != 1 ? i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public f(String str, com.byazt.fu.ix ixVar, List<com.byazt.fu.ix> list, com.byazt.fu.st stVar, com.byazt.fu.k kVar, com.byazt.fu.ix ixVar2, st stVar2, ix ixVar3, float f, boolean z) {
        this.st = str;
        this.ix = ixVar;
        this.l = list;
        this.k = stVar;
        this.eb = kVar;
        this.re = ixVar2;
        this.mi = stVar2;
        this.dm = ixVar3;
        this.lg = f;
        this.m = z;
    }

    public ix dm() {
        return this.dm;
    }

    public List<com.byazt.fu.ix> eb() {
        return this.l;
    }

    public com.byazt.fu.st ix() {
        return this.k;
    }

    public com.byazt.fu.ix k() {
        return this.re;
    }

    public com.byazt.fu.k l() {
        return this.eb;
    }

    public float lg() {
        return this.lg;
    }

    public boolean m() {
        return this.m;
    }

    public st mi() {
        return this.mi;
    }

    public com.byazt.fu.ix re() {
        return this.ix;
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new g(dmVar, lVar, this);
    }

    public String st() {
        return this.st;
    }
}
