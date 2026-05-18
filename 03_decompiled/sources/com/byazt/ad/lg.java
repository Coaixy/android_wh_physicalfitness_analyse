package com.byazt.ad;

import android.util.SparseArray;

@com.byazt.od.st(st = {0, 1, 730, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg {
    public com.byazt.kz.ix ix;
    public SparseArray<Object> l;
    public int st;

    public lg(SparseArray<Object> sparseArray, int i) {
        this.st = i;
        this.l = sparseArray != null ? sparseArray : new SparseArray<>();
        this.ix = new com.byazt.kz.ix(sparseArray);
    }

    public int getType() {
        return this.st;
    }

    public SparseArray<Object> k() {
        return this.l;
    }

    public com.byazt.kz.ix l() {
        return this.ix;
    }

    public void setResult(SparseArray<Object> sparseArray) {
        this.ix = new com.byazt.kz.ix(sparseArray);
    }
}
