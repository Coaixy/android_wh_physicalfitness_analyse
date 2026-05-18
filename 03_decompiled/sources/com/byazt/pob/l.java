package com.byazt.pob;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public enum l implements eb {
    QUESTION("?", 0),
    COLON(":", 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR("||", 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS("+", 3),
    MINUS("-", 3),
    MULTI("*", 4),
    DIVISION("/", 4),
    MOD("%", 4);

    public final String f;
    public final int q;
    public static final Map<String, l> e = new HashMap(128);
    public static final Set<l> iy = new HashSet();

    static {
        for (l lVar : values()) {
            e.put(lVar.st(), lVar);
            iy.add(lVar);
        }
    }

    l(String str, int i) {
        this.f = str;
        this.q = i;
    }

    public static l st(String str) {
        return e.get(str);
    }

    public int ix() {
        return this.q;
    }

    public static boolean st(eb ebVar) {
        return ebVar instanceof l;
    }

    public String st() {
        return this.f;
    }
}
