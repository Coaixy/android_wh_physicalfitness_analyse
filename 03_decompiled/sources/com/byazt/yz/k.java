package com.byazt.yz;

import android.content.Context;
import com.byazt.j.mi;
import com.byazt.ku.dm;
import com.byazt.xe.lg;

@com.byazt.od.st(st = {0, 1, 1783, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k implements Runnable {
    public Context st;

    private k(Context context) {
        this.st = context;
    }

    public static void st(Context context, int i) {
        try {
            if (!dm.st().k().equals(context.getPackageName())) {
                return;
            }
        } catch (Exception unused) {
        }
        mi.ix().postDelayed(new k(context), i);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            new com.byazt.j.l(this.st).st(lg.ix(this.st));
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void st(Context context) {
        st(context, 0);
    }
}
