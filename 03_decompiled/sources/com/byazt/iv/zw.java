package com.byazt.iv;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 111, 1615})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class zw {
    public static String ix(String str) {
        return str.contains("?") ? str.substring(0, str.indexOf("?")) : str;
    }

    private static URL l(String str) {
        if (str != null && str.length() != 0 && str.contains("://")) {
            try {
                return new URL("http" + str.substring(str.indexOf("://")));
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }
        return null;
    }

    public static Map<String, String> st(String str) {
        String query;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        URL l = l(str);
        if (l == null) {
            return linkedHashMap;
        }
        try {
            query = l.getQuery();
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        if (query == null) {
            return linkedHashMap;
        }
        if (query.contains("url=")) {
            int indexOf = query.indexOf("url=");
            linkedHashMap.put("url", URLDecoder.decode(query.substring(indexOf + 4), "UTF-8"));
            query = query.substring(0, indexOf);
        }
        if (query.length() > 0) {
            for (String str2 : query.split("&")) {
                int indexOf2 = str2.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
                if (indexOf2 > 0 && indexOf2 < str2.length() - 1) {
                    String substring = str2.substring(0, indexOf2);
                    int i = indexOf2 + 1;
                    String substring2 = str2.substring(i);
                    if (!"live_short_touch_params".equals(substring) && !"extra_pangle_scheme_params".equals(substring)) {
                        linkedHashMap.put(substring, substring2);
                    }
                    linkedHashMap.put(URLDecoder.decode(str2.substring(0, indexOf2), "UTF-8"), URLDecoder.decode(str2.substring(i), "UTF-8"));
                }
            }
        }
        return linkedHashMap;
    }

    public static String st(String str, Map<String, String> map) {
        if (!TextUtils.isEmpty(str) && map != null && map.size() > 0) {
            StringBuilder sb = new StringBuilder(ix(str));
            sb.append("?");
            try {
                Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    String key = next.getKey();
                    String value = next.getValue();
                    if (it.hasNext()) {
                        if (!"live_short_touch_params".equals(key) && !"extra_pangle_scheme_params".equals(key)) {
                            sb.append(key + ContainerUtils.KEY_VALUE_DELIMITER + value + "&");
                        }
                        sb.append(URLEncoder.encode(next.getKey(), "UTF-8") + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(next.getValue(), "UTF-8") + "&");
                    } else {
                        if (!"live_short_touch_params".equals(key) && !"extra_pangle_scheme_params".equals(key)) {
                            sb.append(key + ContainerUtils.KEY_VALUE_DELIMITER + value);
                        }
                        sb.append(URLEncoder.encode(next.getKey(), "UTF-8") + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(next.getValue(), "UTF-8"));
                    }
                }
            } catch (Exception unused) {
            }
            return sb.toString();
        }
        return "";
    }
}
