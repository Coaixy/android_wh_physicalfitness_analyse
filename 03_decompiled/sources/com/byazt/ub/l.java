package com.byazt.ub;

import android.content.Context;
import com.byazt.ud.eb;
import com.byazt.xe.k;

@com.byazt.od.st(st = {0, 1, 1404, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements ix {
    public Context st;

    public l(Context context) {
        this.st = context;
    }

    @Override // com.byazt.ub.ix
    public boolean st(Throwable th) {
        return true;
    }

    @Override // com.byazt.ub.ix
    public void st(long j, Thread thread, Throwable th) {
        com.byazt.ja.st st = com.byazt.ja.st.st(j, this.st, thread, th);
        Context context = this.st;
        com.byazt.ku.l lVar = com.byazt.ku.l.JAVA;
        k.st(context, lVar.st(), Thread.currentThread().getName());
        com.byazt.yz.st.st().st(eb.st().st(lVar, st).st());
    }
}
