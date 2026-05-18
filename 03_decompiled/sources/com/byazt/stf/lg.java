package com.byazt.stf;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 314, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg implements com.byazt.juy.v {
    @Override // com.byazt.juy.v
    public int st(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        String eb = com.byazt.eox.re.eb(String.format("%s_%s", str, str2));
        if (TextUtils.isEmpty(eb)) {
            return 0;
        }
        return eb.hashCode();
    }
}
