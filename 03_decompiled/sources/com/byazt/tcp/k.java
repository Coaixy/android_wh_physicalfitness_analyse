package com.byazt.tcp;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 500, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static Map<String, com.byazt.hh.l> st = new ConcurrentHashMap();

    public static com.byazt.hh.l st(String str) {
        if (!eb.eb(str)) {
            return null;
        }
        com.byazt.hh.l lVar = st.get(str);
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(str);
        st.put(str, lVar2);
        return lVar2;
    }

    public static Set<String> st() {
        return st.keySet();
    }
}
