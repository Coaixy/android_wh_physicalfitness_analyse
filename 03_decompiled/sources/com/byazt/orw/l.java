package com.byazt.orw;

import java.util.IllegalFormatException;

@com.byazt.od.st(st = {0, 1, 1150, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l {
    public static void st(Object obj) {
        st(obj, true, "Object can not be null.", "");
    }

    private static boolean st(Object obj, boolean z, String str, Object... objArr) {
        if (obj != null) {
            return true;
        }
        String st = st(str, objArr);
        if (z) {
            throw new NullPointerException(st);
        }
        ix.k("TTMediationSDK_ADAPTER", st);
        return false;
    }

    private static String st(String str, Object... objArr) {
        String valueOf = String.valueOf(str);
        try {
            return String.format(valueOf, objArr);
        } catch (IllegalFormatException e) {
            ix.k("TTMediationSDK_ADAPTER", "MoPub preconditions had a format exception: " + e.getMessage());
            return valueOf;
        }
    }
}
