package com.byazt.kz;

import android.util.SparseArray;

@com.byazt.od.st(st = {0, 1, 1094, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public final SparseArray<Object> st;

    private k() {
        this.st = new SparseArray<>();
    }

    public static k st() {
        return new k();
    }

    public SparseArray<Object> ix() {
        return this.st;
    }

    public static k st(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
        }
        return new k(sparseArray);
    }

    public k(SparseArray<Object> sparseArray) {
        this.st = com.byazt.m.st.st().ix() < 6803 ? new st(sparseArray) : sparseArray;
    }

    public k st(int i) {
        this.st.put(-99999987, Integer.valueOf(i));
        return this;
    }

    public k st(Class<?> cls) {
        this.st.put(-99999985, cls);
        return this;
    }

    public k st(int i, Object obj) {
        this.st.put(i, obj);
        return this;
    }
}
