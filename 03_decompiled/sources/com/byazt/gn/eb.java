package com.byazt.gn;

import android.os.Looper;
import android.util.SparseArray;
import com.byazt.hv.q;
import com.byazt.uj.m;
import com.tencent.smtt.sdk.TbsListener;
import java.util.List;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 45, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb extends com.byazt.ym.l implements ix {
    public long st;

    public eb(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.st = System.currentTimeMillis();
    }

    @Override // com.byazt.gn.ix
    public long ix() {
        return this.st;
    }

    @Override // com.byazt.ym.l
    public void st(final int i, final String str) {
        if (str == null) {
            str = "未知异常";
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.st(i, str);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.eb.1
                @Override // java.lang.Runnable
                public void run() {
                    eb.super.st(i, str);
                }
            });
        }
    }

    @Override // com.byazt.ym.l
    public void st(final List<m> list) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.st(list);
        } else {
            q.re().post(new Runnable() { // from class: com.byazt.gn.eb.2
                @Override // java.lang.Runnable
                public void run() {
                    eb.super.st(list);
                }
            });
        }
    }
}
