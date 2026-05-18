package com.tianmu.c.c;

import android.text.TextUtils;
import com.tianmu.biz.utils.f0;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {
    public static void a(com.tianmu.c.l.g.b bVar) {
        HashMap hashMap = new HashMap(1);
        String d = com.tianmu.biz.utils.b.d();
        boolean e = com.tianmu.biz.utils.b.e();
        if (!TextUtils.isEmpty(d) && e) {
            f0.d("request config map tag : " + d);
            hashMap.put("dataTag", d);
        }
        com.tianmu.c.l.f.e().b(d.u, hashMap, null, bVar);
    }
}
