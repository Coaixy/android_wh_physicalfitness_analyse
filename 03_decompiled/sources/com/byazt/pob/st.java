package com.byazt.pob;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public enum st implements eb {
    TRUE,
    FALSE,
    NULL;

    public static final Map<String, st> k = new HashMap(128);

    static {
        for (st stVar : values()) {
            k.put(stVar.name().toLowerCase(), stVar);
        }
    }

    public static st st(String str) {
        return k.get(str.toLowerCase());
    }
}
