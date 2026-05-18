package com.tianmu.biz.utils;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o0 {
    public static int a(Map<String, com.tianmu.c.j.c> map, List<String> list, int i) {
        if (map != null && list != null) {
            if (list.size() > 1 && map.size() > 1) {
                try {
                    return Math.min(new BigDecimal(map.get(list.get(0)).n()).add(new BigDecimal(map.get(list.get(1)).n())).divide(new BigDecimal(2), 0, 1).intValue(), i);
                } catch (Exception unused) {
                    return i;
                }
            }
            if (list.size() == 1 && map.size() == 1) {
                return map.get(list.get(0)).n();
            }
        }
        return 0;
    }
}
