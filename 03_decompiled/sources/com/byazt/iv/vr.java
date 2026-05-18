package com.byazt.iv;

import android.annotation.SuppressLint;
import com.byazt.xs.k;

@com.byazt.od.st(st = {0, 1, 111, 188})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class vr {
    public static volatile boolean st = false;

    @com.byazt.od.st(st = {0, 1, 111, 1921})
    public static class st {

        @SuppressLint({"StaticFieldLeak"})
        public static final k.st st = vr.k();
    }

    public static int ix() {
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static k.st k() {
        com.byazt.kl.v ix = com.byazt.hv.jf.ix();
        ix.cr();
        return new k.st().st(com.byazt.hv.jf.getContext()).st(1).ix(ix.dl()).st(st);
    }

    public static com.byazt.yk.l st(String str) {
        return st.st.st(ix(str)).st();
    }

    private static String ix(String str) {
        if (st || com.byazt.hd.q.st(com.byazt.hv.jf.getContext())) {
            return str;
        }
        return str + com.byazt.hd.q.ix(com.byazt.hv.jf.getContext());
    }

    public static void st() {
        st = true;
    }
}
