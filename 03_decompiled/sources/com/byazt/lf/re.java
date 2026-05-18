package com.byazt.lf;

import com.bytedance.sdk.openadsdk.TTAdLoadType;

@com.byazt.od.st(st = {0, 1, 1401, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static Boolean st;

    private static boolean st() {
        if (st == null) {
            try {
                Class.forName("com.bytedance.sdk.openadsdk.TTAdLoadType");
                st = Boolean.TRUE;
            } catch (Throwable unused) {
                st = Boolean.FALSE;
            }
        }
        return st.booleanValue();
    }

    public static int st(Object obj) {
        if (obj == null) {
            return -1;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (st()) {
            try {
                if (TTAdLoadType.LOAD == obj) {
                    return 3;
                }
                if (TTAdLoadType.PRELOAD == obj) {
                    return 1;
                }
                TTAdLoadType tTAdLoadType = TTAdLoadType.UNKNOWN;
            } catch (Throwable unused) {
            }
        }
        return -1;
    }
}
