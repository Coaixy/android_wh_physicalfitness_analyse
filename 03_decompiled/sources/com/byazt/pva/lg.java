package com.byazt.pva;

import android.graphics.Path;
import android.graphics.PointF;

@com.byazt.od.st(st = {0, 1, 1302, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends com.byazt.zja.st<PointF> {
    public Path m;
    public final com.byazt.zja.st<PointF> v;

    public lg(com.byazt.ya.re reVar, com.byazt.zja.st<PointF> stVar) {
        super(reVar, stVar.st, stVar.ix, stVar.l, stVar.k, stVar.eb, stVar.re, stVar.mi);
        this.v = stVar;
        st();
    }

    public Path ix() {
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void st() {
        T t;
        T t2;
        T t3 = this.ix;
        boolean z = (t3 == 0 || (t2 = this.st) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.st;
        if (t4 == 0 || (t = this.ix) == 0 || z) {
            return;
        }
        com.byazt.zja.st<PointF> stVar = this.v;
        this.m = com.byazt.fn.lg.st((PointF) t4, (PointF) t, stVar.dm, stVar.lg);
    }
}
