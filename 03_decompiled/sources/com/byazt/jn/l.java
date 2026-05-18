package com.byazt.jn;

import android.text.TextUtils;

@com.byazt.od.st(st = {0, 1, 1385, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements com.byazt.iu.st {
    @Override // com.byazt.iu.st
    public Object st(Class cls, String str) {
        if (TextUtils.isEmpty(str)) {
            return ' ';
        }
        return Character.valueOf(str.charAt(0));
    }
}
