package com.byazt.zq;

import com.byazt.iv.vr;

@com.byazt.od.st(st = {0, 1, 859, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static boolean ix;
    public static boolean st;

    @com.byazt.od.st(st = {0, 1, 859, 29})
    public static class st {
        public static final com.byazt.yk.l st = vr.st("sp_multi_info");
    }

    public static void ix() {
        if (ix) {
            st.st.put("is_support_multi_process", false);
        }
        st = false;
    }

    public static boolean l() {
        if (!ix) {
            st = st.st.get("is_support_multi_process", false);
            ix = true;
        }
        return st;
    }

    public static void st() {
        if (!ix) {
            st.st.put("is_support_multi_process", true);
        }
        st = true;
        ix = true;
    }
}
