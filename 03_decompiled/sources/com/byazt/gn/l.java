package com.byazt.gn;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.hv.q;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 45, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends com.byazt.ym.st implements ix {
    public long st;

    public l(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.st = System.currentTimeMillis();
    }

    @Override // com.byazt.ym.st
    public void ix(final com.byazt.uj.ix ixVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.ix(ixVar);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.l.3
                @Override // java.lang.Runnable
                public void run() {
                    l.super.ix(ixVar);
                }
            });
        }
    }

    @Override // com.byazt.ym.st
    public void st(final com.byazt.uj.ix ixVar) {
        if (com.byazt.fq.re.l()) {
            super.st(ixVar);
        } else {
            com.byazt.nf.mi.st(new Runnable() { // from class: com.byazt.gn.l.1
                @Override // java.lang.Runnable
                public void run() {
                    l.super.st(ixVar);
                }
            });
        }
    }

    @Override // com.byazt.gn.ix
    public long ix() {
        return this.st;
    }

    @Override // com.byazt.ym.st
    public void st(final com.byazt.uj.st stVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.st(stVar);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.l.2
                @Override // java.lang.Runnable
                public void run() {
                    l.super.st(stVar);
                }
            });
        }
    }

    @Override // com.byazt.ym.st
    public void st(final com.byazt.uj.ix ixVar, final com.byazt.uj.st stVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.st(ixVar, stVar);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.l.4
                @Override // java.lang.Runnable
                public void run() {
                    l.super.st(ixVar, stVar);
                }
            });
        }
    }
}
