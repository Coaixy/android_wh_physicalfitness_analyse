package com.byazt.wax;

import android.content.Context;
import android.os.Build;

@com.byazt.od.st(st = {0, 1, 201, 107})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class f {
    public static iy st(Context context) {
        if (com.byazt.xv.st.q()) {
            return new i(new dw());
        }
        if (com.byazt.xv.st.g() && dw.st()) {
            return new dw();
        }
        if (jf.st()) {
            return new jf(context);
        }
        if (com.byazt.xv.st.t() && com.byazt.xv.st.ax()) {
            return new lg();
        }
        if (com.byazt.xv.st.t() && !com.byazt.xv.st.ax()) {
            return new sl();
        }
        if (com.byazt.xv.st.st(context) || com.byazt.xv.st.t()) {
            return new lg();
        }
        if (com.byazt.xv.st.p()) {
            return new i();
        }
        if (com.byazt.xv.st.i()) {
            return new ax();
        }
        if (Build.VERSION.SDK_INT <= 28) {
            if (com.byazt.xv.st.ek() || !lg.st(context)) {
                return null;
            }
            return new lg();
        }
        if (com.byazt.xv.st.x()) {
            return new x();
        }
        if (com.byazt.xv.st.dw()) {
            return new ek();
        }
        if (com.byazt.xv.st.c()) {
            return new t();
        }
        if (com.byazt.xv.st.gi()) {
            return new st();
        }
        re reVar = new re(context);
        return reVar.ix(context) ? reVar : new eb();
    }
}
