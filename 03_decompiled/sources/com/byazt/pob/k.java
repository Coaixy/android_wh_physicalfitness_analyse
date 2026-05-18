package com.byazt.pob;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public enum k implements eb {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(",");

    public static final Map<String, k> re;
    public final String mi;

    static {
        HashMap hashMap = new HashMap(128);
        re = hashMap;
        for (k kVar : hashMap.values()) {
            re.put(kVar.st(), kVar);
        }
    }

    k(String str) {
        this.mi = str;
    }

    public static boolean st(eb ebVar) {
        return ebVar instanceof k;
    }

    public String st() {
        return this.mi;
    }
}
