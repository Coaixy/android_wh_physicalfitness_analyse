package com.byazt.uz;

import com.byazt.hv.jf;
import java.util.Random;

@com.byazt.od.st(st = {0, 1, 121, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static volatile boolean ix = false;
    public static volatile Random st;

    public static void ix() {
        st(jf.ix().nh(), true);
    }

    private static Random l() {
        if (st != null) {
            return st;
        }
        Random l = com.byazt.hd.st.l();
        st = l;
        return l;
    }

    public static boolean st() {
        return ix;
    }

    public static boolean st(float f, boolean z) {
        if (f <= 0.0f) {
            if (z) {
                ix = false;
            }
            return false;
        }
        int nextInt = l().nextInt(10000);
        int i = (int) (f * 10000.0f);
        if (z) {
            ix = nextInt < i;
        }
        return nextInt < i;
    }
}
