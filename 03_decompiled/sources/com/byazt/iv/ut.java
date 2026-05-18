package com.byazt.iv;

import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 111, 209})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ut<K, V> extends HashMap<K, V> {
    /* JADX WARN: Multi-variable type inference failed */
    public ut<String, Object> st(K k, V v) {
        put(k, v);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ut<String, Object> st(Map<? extends K, ? extends V> map) {
        putAll(map);
        return this;
    }
}
