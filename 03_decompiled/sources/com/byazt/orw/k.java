package com.byazt.orw;

import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;

@com.byazt.od.st(st = {0, 1, 1150, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static String ix(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return st();
        }
        if (TextUtils.isEmpty(str2)) {
            return st(str);
        }
        return "TTMediationSDK_" + str + BundleUtil.UNDERLINE_TAG + str2 + BundleUtil.UNDERLINE_TAG;
    }

    public static String st() {
        return "TTMediationSDK_";
    }

    public static String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return st();
        }
        return "TTMediationSDK_" + str + BundleUtil.UNDERLINE_TAG;
    }

    public static String st(com.byazt.np.ix ixVar) {
        if (ixVar != null && !TextUtils.isEmpty(ixVar.ut())) {
            return "TTMediationSDK_" + ixVar.ut() + BundleUtil.UNDERLINE_TAG;
        }
        return st();
    }

    public static String st(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return st();
        }
        if (TextUtils.isEmpty(str2)) {
            return st(str);
        }
        return "TTMediationSDK_" + str + BundleUtil.UNDERLINE_TAG + str2 + BundleUtil.UNDERLINE_TAG;
    }
}
