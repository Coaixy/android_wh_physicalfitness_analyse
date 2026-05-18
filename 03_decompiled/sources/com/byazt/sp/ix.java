package com.byazt.sp;

@com.byazt.od.st(st = {0, 1, 1330, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static boolean ix(long j) {
        return st(j, st.USE_PITAYA.st());
    }

    public static boolean st(long j, long j2) {
        return (j & j2) == j2;
    }

    public static boolean st(long j) {
        return st(j, st.USE_ALOG.st());
    }
}
