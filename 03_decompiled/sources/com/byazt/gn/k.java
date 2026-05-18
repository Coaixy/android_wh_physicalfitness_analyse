package com.byazt.gn;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.hv.q;
import java.util.List;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 45, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends com.byazt.ym.ix implements ix {
    public long st;

    public k(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.st = System.currentTimeMillis();
    }

    @Override // com.byazt.gn.ix
    public long ix() {
        return this.st;
    }

    @Override // com.byazt.ym.ix
    public void st(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.st(i, str);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.k.1
                @Override // java.lang.Runnable
                public void run() {
                    k.super.st(i, str);
                }
            });
        }
    }

    @Override // com.byazt.ym.ix
    public void st(final List<com.byazt.uj.lg> list) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.st(list);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.k.2
                @Override // java.lang.Runnable
                public void run() {
                    k.super.st(list);
                }
            });
        }
    }
}
