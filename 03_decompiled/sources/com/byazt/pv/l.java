package com.byazt.pv;

import android.text.TextUtils;
import com.byazt.hv.jf;

@com.byazt.od.st(st = {0, 1, 1583, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static String st(String str) {
        String c = jf.ix().c();
        if (TextUtils.isEmpty(c)) {
            return "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/".concat(String.valueOf(str));
        }
        return c + str;
    }
}
