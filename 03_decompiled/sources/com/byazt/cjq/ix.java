package com.byazt.cjq;

import android.os.Build;
import com.byakv.n.FlippedV2Impl;
import com.bytedance.pangle.GlobalParam;

@com.byazt.od.st(st = {0, 1, 694, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    private static com.byazt.nm.l ix() {
        return l() ? new FlippedV2Impl() : k() ? new com.byazt.nm.ix() : new com.byazt.nm.st();
    }

    private static boolean k() {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            return i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    private static boolean l() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            return i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0;
        }
        return true;
    }

    public static void st() {
        GlobalParam.getInstance().getReporter().st("zeus_stage_flipped", "start");
        ix().invokeHiddenApiRestrictions();
        GlobalParam.getInstance().getReporter().st("zeus_stage_flipped", "finish");
    }
}
