package com.tianmu.apilib.utils;

import android.text.TextUtils;
import com.tianmu.biz.utils.TianmuNativeCommonUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class b {
    public static String a() {
        String H = TianmuNativeCommonUtil.J().H();
        return TextUtils.isEmpty(H) ? "" : H;
    }

    public static String b() {
        return new com.tianmu.c.f.a().a(TianmuNativeCommonUtil.J().G()) + TianmuNativeCommonUtil.J().I();
    }
}
