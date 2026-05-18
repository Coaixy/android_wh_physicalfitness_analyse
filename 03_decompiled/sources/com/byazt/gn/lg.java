package com.byazt.gn;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.hv.q;
import com.byazt.uj.ek;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 45, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg extends com.byazt.ym.mi implements ix {
    public long st;

    public lg(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.st = System.currentTimeMillis();
    }

    @Override // com.byazt.ym.mi
    public void ix(final ek ekVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.ix(ekVar);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.lg.4
                @Override // java.lang.Runnable
                public void run() {
                    lg.super.ix(ekVar);
                }
            });
        }
    }

    @Override // com.byazt.ym.mi
    public void st(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.st(i, str);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.lg.1
                @Override // java.lang.Runnable
                public void run() {
                    lg.super.st(i, str);
                }
            });
        }
    }

    @Override // com.byazt.gn.ix
    public long ix() {
        return this.st;
    }

    @Override // com.byazt.ym.mi
    public void st(final ek ekVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.st(ekVar);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.lg.2
                @Override // java.lang.Runnable
                public void run() {
                    lg.super.st(ekVar);
                }
            });
        }
    }

    @Override // com.byazt.ym.mi
    public void st() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.st();
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.lg.3
                @Override // java.lang.Runnable
                public void run() {
                    lg.super.st();
                }
            });
        }
    }
}
