package com.tencent.open.b;

import com.tencent.open.utils.k;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f {
    public static int a(String str) {
        int a2;
        if (com.tencent.open.utils.h.a() == null || (a2 = k.a(com.tencent.open.utils.h.a(), str).a("Common_BusinessReportFrequency")) == 0) {
            return 100;
        }
        return a2;
    }

    public static int a() {
        int a2 = k.a(com.tencent.open.utils.h.a(), (String) null).a("Common_HttpRetryCount");
        if (a2 == 0) {
            return 2;
        }
        return a2;
    }
}
