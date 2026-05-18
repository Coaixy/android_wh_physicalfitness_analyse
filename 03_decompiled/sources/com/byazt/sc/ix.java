package com.byazt.sc;

import android.os.Handler;
import android.os.Looper;
import com.byazt.hd.lg;

@com.byazt.od.st(st = {0, 1, 1735, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final Handler st = new Handler(Looper.getMainLooper());

    public static void ix(Runnable runnable) {
        st.post(runnable);
    }

    public static void l(Runnable runnable) {
        lg.l().post(runnable);
    }

    public static void st(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            st.post(runnable);
        }
    }
}
