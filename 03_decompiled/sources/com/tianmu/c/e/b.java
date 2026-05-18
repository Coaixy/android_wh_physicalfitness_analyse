package com.tianmu.c.e;

import android.text.TextUtils;
import com.tianmu.biz.utils.TianmuNativeCommonUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class b {
    private static String a() {
        String i = TianmuNativeCommonUtil.J().i();
        return TextUtils.isEmpty(i) ? "" : i;
    }

    public static String b() {
        String j = TianmuNativeCommonUtil.J().j();
        return TextUtils.isEmpty(j) ? "" : j;
    }

    public static String c() {
        return new com.tianmu.c.f.a().a(a()) + TianmuNativeCommonUtil.J().F();
    }
}
