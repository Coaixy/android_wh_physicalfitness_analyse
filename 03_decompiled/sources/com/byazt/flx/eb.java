package com.byazt.flx;

import com.byazt.cjq.re;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1231, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static re st;

    public static void ix(Runnable runnable) {
        st.ix(runnable);
    }

    public static void l(Runnable runnable) {
        st.l(runnable);
    }

    public static void st(re reVar) {
        st = reVar;
    }

    public static void st(Runnable runnable, boolean z) {
        if (z) {
            st(runnable);
        } else {
            ix(runnable);
        }
    }

    public static void st(Runnable runnable) {
        st.st(runnable);
    }
}
