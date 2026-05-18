package com.byazt.ra;

import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 101, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static com.byazt.mjm.re st(com.byazt.ek.l lVar) {
        if (lVar == null) {
            return null;
        }
        com.byazt.mjm.re reVar = new com.byazt.mjm.re();
        reVar.st(lVar.ix());
        reVar.k(lVar.re());
        reVar.ix(lVar.l());
        reVar.l(lVar.k());
        reVar.st(lVar.eb());
        reVar.eb(lVar.mi());
        reVar.st(lVar.st());
        return reVar;
    }

    public static Map<String, String> st(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue().toString());
            }
        }
        return hashMap;
    }
}
