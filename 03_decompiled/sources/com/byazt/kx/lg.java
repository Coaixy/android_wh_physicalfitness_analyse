package com.byazt.kx;

@com.byazt.od.st(st = {0, 1, 97, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg implements l {
    public final st ix;
    public final boolean l;
    public final String st;

    public enum st {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static st st(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public lg(String str, st stVar, boolean z) {
        this.st = str;
        this.ix = stVar;
        this.l = z;
    }

    public st ix() {
        return this.ix;
    }

    public boolean l() {
        return this.l;
    }

    public String st() {
        return this.st;
    }

    public String toString() {
        return "MergePaths{mode=" + this.ix + '}';
    }

    @Override // com.byazt.kx.l
    public com.byazt.tj.l st(com.byazt.ya.dm dmVar, com.byazt.ya.re reVar, com.byazt.gj.l lVar) {
        return new com.byazt.tj.sl(this);
    }
}
