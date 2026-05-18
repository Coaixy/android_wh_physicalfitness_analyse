package com.byazt.om;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 1932, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public Map<String, Object> ix(Map<String, Object> map, com.byazt.yk.st stVar, boolean z) {
        if (stVar == null) {
            return map;
        }
        Map<String, Object> concurrentHashMap = z ? new ConcurrentHashMap<>() : map;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (z) {
                key = stVar.encrypt(key);
            }
            concurrentHashMap.put(key, stVar.encrypt(value.toString()));
        }
        return concurrentHashMap;
    }

    public Map<String, Object> st(Map<String, Object> map, com.byazt.yk.st stVar, boolean z) {
        if (stVar == null) {
            return map;
        }
        Map<String, Object> concurrentHashMap = z ? new ConcurrentHashMap<>() : map;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (z) {
                key = stVar.decrypt(key);
            }
            concurrentHashMap.put(key, stVar.decrypt(value.toString()));
        }
        return concurrentHashMap;
    }
}
