package com.byazt.nf;

import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 788, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {

    @com.byazt.od.st(st = {0, 1, 788, 109})
    public static class st {
        public Map<String, String> ix;
        public String st;
    }

    public static String ix(String str) {
        st st2 = st(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = st2.ix;
        if (map != null) {
            if (map.containsKey("v")) {
                linkedHashMap.put("v", st2.ix.get("v"));
                st2.ix.remove("v");
            }
            for (Map.Entry<String, String> entry : st2.ix.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return st(st2.st, linkedHashMap);
    }

    public static st st(String str) {
        st stVar = new st();
        if (str == null) {
            return stVar;
        }
        String trim = str.trim();
        if (trim.equals("")) {
            return stVar;
        }
        String[] split = trim.split("\\?");
        stVar.st = split[0];
        if (split.length == 1) {
            return stVar;
        }
        String[] split2 = split[1].split("&");
        stVar.ix = new HashMap();
        for (String str2 : split2) {
            String[] split3 = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
            if (split3.length >= 2) {
                stVar.ix.put(split3[0], split3[1]);
            }
        }
        return stVar;
    }

    private static String st(String str, LinkedHashMap<String, String> linkedHashMap) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            return sb.toString();
        }
        sb.append(str);
        boolean z = str.contains("?") || str.contains("&");
        if (linkedHashMap != null && linkedHashMap.size() > 0) {
            for (String str2 : linkedHashMap.keySet()) {
                if (!z) {
                    sb.append("?");
                    z = true;
                } else {
                    sb.append("&");
                }
                sb.append(str2);
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
                sb.append(linkedHashMap.get(str2));
            }
        }
        return sb.toString();
    }
}
