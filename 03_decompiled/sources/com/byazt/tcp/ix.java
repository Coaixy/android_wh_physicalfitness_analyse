package com.byazt.tcp;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@com.byazt.od.st(st = {0, 1, 500, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final Set<String> ix = new CopyOnWriteArraySet();
    public static volatile Map<String, Map<String, Object>> l = new ConcurrentHashMap(1);
    public static String st = "AdapterPl";

    public static boolean st(String str) {
        Set<String> set = ix;
        if (set.contains(str)) {
            return true;
        }
        set.add(str);
        return false;
    }

    public static Map<String, Map<String, Object>> st() {
        return l;
    }
}
