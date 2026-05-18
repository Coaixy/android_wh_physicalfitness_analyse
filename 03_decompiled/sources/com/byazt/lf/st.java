package com.byazt.lf;

import com.byazt.hd.ax;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

@com.byazt.od.st(st = {0, 1, 1401, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static Boolean st;

    private static boolean st() {
        if (st == null) {
            try {
                Class.forName("com.bytedance.sdk.openadsdk.mediation.MediationConstant$AdIsReadyStatus");
                st = Boolean.TRUE;
            } catch (Throwable unused) {
                st = Boolean.FALSE;
            }
        }
        return st.booleanValue();
    }

    public static Integer st(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        try {
            if (st()) {
                if (obj == MediationConstant.AdIsReadyStatus.ADN_NO_READY_API) {
                    return 1;
                }
                if (obj == MediationConstant.AdIsReadyStatus.AD_IS_READY) {
                    return 2;
                }
                if (obj == MediationConstant.AdIsReadyStatus.AD_IS_EXPIRED) {
                    return 3;
                }
                if (obj == MediationConstant.AdIsReadyStatus.AD_IS_NOT_READY) {
                    return 4;
                }
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return null;
    }
}
