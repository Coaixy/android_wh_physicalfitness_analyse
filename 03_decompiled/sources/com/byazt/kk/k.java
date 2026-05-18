package com.byazt.kk;

import com.byazt.ul.eb;

@com.byazt.od.st(st = {0, 1, 99, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static String st = "com.bytedance.openadsdk";
    public static String ix = "content://" + st + ".TTMultiProvider";

    public static String st(eb ebVar) {
        if (ebVar.getContext() != null) {
            st = ebVar.getContext().getPackageName();
            ix = "content://" + st + ".TTMultiProvider";
        }
        return ix;
    }
}
