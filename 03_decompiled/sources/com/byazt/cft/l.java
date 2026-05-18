package com.byazt.cft;

import android.content.Context;
import android.os.SystemClock;
import com.byazt.hxk.k;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 37, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends ix implements com.byazt.hxk.ix {
    public l(Context context) {
        super(context);
    }

    @Override // com.byazt.hxk.ix
    public int e_() {
        com.byazt.qjd.ix ixVar = this.l;
        if (ixVar != null) {
            return ixVar.dw();
        }
        return 0;
    }

    @Override // com.byazt.hxk.ix
    public com.byazt.qjd.ix k() {
        return this.l;
    }

    @Override // com.byazt.hxk.ix
    public ConcurrentHashMap<String, com.byazt.rc.ix> l() {
        com.byazt.qjd.ix ixVar = this.l;
        if (ixVar != null) {
            return ixVar.x();
        }
        return null;
    }

    @Override // com.byazt.hxk.ix
    public void st(Context context, com.byazt.wf.ix ixVar, k.l lVar) {
        st(ixVar);
        this.l.ix(true);
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        this.l.st(currentThreadTimeMillis);
        this.l.st(lVar);
        com.byazt.hxk.k.st().st(this.eb, currentThreadTimeMillis);
        lg();
    }
}
