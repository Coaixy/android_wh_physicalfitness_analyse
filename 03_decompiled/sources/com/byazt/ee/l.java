package com.byazt.ee;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.ip.re;
import com.igexin.push.core.b;

@com.byazt.od.st(st = {0, 1, 1173, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static boolean ix() {
        return l() && !st();
    }

    public static boolean l() {
        re.ix("isOA8A: false");
        return false;
    }

    public static boolean st() {
        String[] strArr = Build.SUPPORTED_ABIS;
        StringBuilder sb = new StringBuilder("abi-support: ");
        sb.append(strArr == null ? b.m : strArr.toString());
        re.st(sb.toString());
        if (strArr == null) {
            return false;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("arm64-v8a")) {
                return true;
            }
        }
        return false;
    }
}
