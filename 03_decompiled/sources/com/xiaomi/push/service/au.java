package com.xiaomi.push.service;

import com.xiaomi.push.gt;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class au {
    public static gt a(gt gtVar) {
        Map<String, String> map;
        if (gtVar != null && (map = gtVar.f608b) != null) {
            map.remove("score_info");
        }
        return gtVar;
    }
}
