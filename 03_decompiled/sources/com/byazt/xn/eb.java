package com.byazt.xn;

import android.annotation.SuppressLint;
import android.content.Context;
import com.byazt.hv.jf;
import com.byazt.kf.st;
import com.byazt.tmb.vr;
import com.byazt.xn.st;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 937, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile eb st;
    public Context ix;
    public final com.byazt.kf.st k;
    public com.byazt.eu.st l;

    private eb(Context context) {
        this.ix = context == null ? jf.getContext() : context.getApplicationContext();
        st.C0201st c0201st = new st.C0201st();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        com.byazt.kf.st st2 = c0201st.st(10000L, timeUnit).ix(10000L, timeUnit).l(10000L, timeUnit).st(new st.C0312st()).st(vr.st()).st(vr.ix()).st(true).st();
        this.k = st2;
        com.byazt.lx.k st3 = st2.re().st();
        if (st3 != null) {
            st3.st(32);
            st3.ix(com.byazt.eb.l.st().eb());
        }
    }

    private void k() {
        if (this.l == null) {
            this.l = new com.byazt.eu.st();
        }
    }

    public static eb st() {
        if (st == null) {
            synchronized (eb.class) {
                try {
                    if (st == null) {
                        com.byazt.jb.st.st().st(com.byazt.eb.l.st().re() != 2);
                        st = new eb(jf.getContext());
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public com.byazt.kf.st ix() {
        return this.k;
    }

    public com.byazt.eu.st l() {
        k();
        return this.l;
    }
}
