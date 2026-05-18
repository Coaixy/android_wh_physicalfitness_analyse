package com.byazt.ys;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 999, 173})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class g {
    public static Map<Integer, Integer> st = new ConcurrentHashMap();

    public static Integer st(int i) {
        Integer num = st.get(Integer.valueOf(i));
        if (num != null) {
            return num;
        }
        Integer valueOf = Integer.valueOf(i);
        st.put(Integer.valueOf(i), valueOf);
        return valueOf;
    }
}
