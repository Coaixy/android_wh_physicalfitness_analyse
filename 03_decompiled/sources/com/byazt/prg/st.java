package com.byazt.prg;

import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 2261, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static Map<String, Map<String, Object>> ix = new HashMap();
    public static volatile st st;

    private st() {
    }

    public static st st() {
        if (st != null) {
            return st;
        }
        synchronized (st.class) {
            try {
                if (st != null) {
                    return st;
                }
                st stVar = new st();
                st = stVar;
                return stVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Map<String, Object> st(String str) {
        Map<String, Object> map = ix.get(str);
        if (map != null) {
            return map;
        }
        HashMap hashMap = new HashMap();
        ix.put(str, hashMap);
        return hashMap;
    }
}
