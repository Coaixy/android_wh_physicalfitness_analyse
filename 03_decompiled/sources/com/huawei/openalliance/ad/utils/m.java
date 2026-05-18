package com.huawei.openalliance.ad.utils;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class m {
    private static final int Code = 0;

    public static Map<Integer, String> Code(Context context, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (!al.Code(map)) {
            Code(context, "title", map, hashMap);
            Code(context, "content", map, hashMap);
            Code(context, com.huawei.openalliance.ad.constant.x.cy, map, hashMap);
            Code(context, com.huawei.openalliance.ad.constant.x.cz, map, hashMap);
        }
        return hashMap;
    }

    private static void Code(Context context, String str, Map<String, String> map, Map<Integer, String> map2) {
        List list = (List) ad.V(map.get(str), List.class, new Class[0]);
        if (ag.Code(list)) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int identifier = context.getResources().getIdentifier((String) it.next(), "id", context.getPackageName());
            if (identifier != 0) {
                map2.put(Integer.valueOf(identifier), str);
            }
        }
    }
}
