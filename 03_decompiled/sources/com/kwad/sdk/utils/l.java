package com.kwad.sdk.utils;

import com.huawei.hms.framework.common.BundleUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l {
    public static void as(String str, String str2) {
        com.kwad.sdk.core.d.c.d("callbackLog", str + str2);
    }

    public static void b(String str, String str2, String str3, String str4) {
        as(str, str2 + BundleUtil.UNDERLINE_TAG + str3 + BundleUtil.UNDERLINE_TAG + str4);
    }

    public static void s(String str, int i) {
        com.kwad.sdk.core.d.c.d("audioVideoLog", str + "_type_" + i + "_time_" + System.currentTimeMillis());
    }
}
