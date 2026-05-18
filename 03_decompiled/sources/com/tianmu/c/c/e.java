package com.tianmu.c.c;

import android.text.TextUtils;
import com.tianmu.biz.utils.b0;
import com.tianmu.biz.utils.f0;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e {
    public static void a(com.tianmu.c.l.g.d dVar, boolean z) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("initApiFirstRequest", z ? Boolean.FALSE : Boolean.TRUE);
        String d = b0.d();
        boolean e = b0.e();
        if (!TextUtils.isEmpty(d) && e) {
            f0.d("request config init tag : " + d);
            hashMap.put("dataTag", d);
        }
        com.tianmu.c.l.f.e().b(d.p, hashMap, dVar);
    }
}
