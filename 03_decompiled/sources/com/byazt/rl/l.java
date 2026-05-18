package com.byazt.rl;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 289, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public int dm;
    public int e;
    public int eb;
    public int ek;
    public boolean f;
    public boolean iy;
    public int lg;
    public float m;
    public int mi;
    public int re;
    public int sl;
    public int t;
    public float v;
    public int st = Integer.MAX_VALUE;
    public int ix = Integer.MAX_VALUE;
    public int l = Integer.MIN_VALUE;
    public int k = Integer.MIN_VALUE;
    public List<Integer> ax = new ArrayList();

    public int ix() {
        return this.dm - this.lg;
    }

    public int st() {
        return this.mi;
    }

    public void st(View view, int i, int i2, int i3, int i4) {
        ix ixVar = (ix) view.getLayoutParams();
        this.st = Math.min(this.st, (view.getLeft() - ixVar.t()) - i);
        this.ix = Math.min(this.ix, (view.getTop() - ixVar.ax()) - i2);
        this.l = Math.max(this.l, view.getRight() + ixVar.ek() + i3);
        this.k = Math.max(this.k, view.getBottom() + ixVar.e() + i4);
    }
}
