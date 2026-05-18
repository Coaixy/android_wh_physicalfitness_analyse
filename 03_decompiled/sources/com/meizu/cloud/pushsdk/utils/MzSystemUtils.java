package com.meizu.cloud.pushsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import com.igexin.assist.util.AssistUtils;
import com.meizu.cloud.pushsdk.i.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class MzSystemUtils {
    public static boolean isBrandMeizu() {
        String str = Build.BRAND;
        return AssistUtils.BRAND_MZ.equalsIgnoreCase(str) || "mblu".equalsIgnoreCase(str) || !TextUtils.isEmpty(a.a("ro.vendor.meizu.product.model")) || !TextUtils.isEmpty(a.a("ro.meizu.product.model"));
    }
}
