package com.xiaomi.onetrack.util;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.Configuration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class r {
    private static final String c = ijiami_1011.s.s.s.d(new byte[]{104, 3, 16, 0, 14, 55, Ascii.NAK, 12, 94}, "8bbacb");

    /* renamed from: a, reason: collision with root package name */
    public static final String f12023a = ijiami_1011.s.s.s.d(new byte[]{90, 15, 1, 68, 16, 83, 2, 14, 109}, "5ad0b2");
    public static final String b = ijiami_1011.s.s.s.d(new byte[]{91, SignedBytes.MAX_POWER_OF_TWO, 102}, "44955a");

    public interface a {
        boolean a(Object obj);
    }

    public static String a(Configuration configuration) {
        StringBuilder sb = new StringBuilder();
        String appId = configuration.getAppId();
        String pluginId = configuration.getPluginId();
        if (!TextUtils.isEmpty(appId)) {
            sb.append(appId);
        }
        if (!TextUtils.isEmpty(pluginId)) {
            sb.append(pluginId);
        }
        return com.xiaomi.onetrack.d.d.h(sb.toString());
    }

    public static boolean b(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof String);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(Object obj) {
        return obj instanceof Number;
    }

    public static JSONArray a(List list) {
        if (list == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (!b(obj)) {
                if (obj instanceof Map) {
                    JSONObject jSONObject = new JSONObject();
                    boolean z = false;
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if ((key instanceof String) && b(value)) {
                            jSONObject.put((String) key, value);
                            z = true;
                        }
                    }
                    if (z) {
                        obj = jSONObject;
                    }
                }
            }
            jSONArray.put(obj);
        }
        return jSONArray;
    }

    private static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches(ijiami_1011.s.s.s.d(new byte[]{26, 13, 108, 86, Ascii.US, 75, Base64.padSymbol, 75, 110, 84, Ascii.FS, 79, 8}, "72024c"));
    }

    private static boolean c(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            char c2 = charArray[i];
            if (i == 0 && Character.isDigit(c2)) {
                return false;
            }
            if (c2 != '_' && !Character.isDigit(c2) && ((c2 < 'a' || c2 > 'z') && (c2 < 'A' || c2 > 'Z'))) {
                return false;
            }
        }
        return true;
    }

    public static JSONObject a(Map<String, Object> map) {
        return a(map, new t());
    }

    private static JSONObject a(Map<String, Object> map, a aVar) {
        JSONObject jSONObject = new JSONObject();
        if (map == null) {
            return jSONObject;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (aVar.a(value)) {
                    if (b(value)) {
                        jSONObject.put(key, value);
                    } else if (value instanceof List) {
                        jSONObject.put(key, a((List) value));
                    }
                } else if (p.f12021a) {
                    a(c, entry.getKey());
                }
            }
        } catch (Exception e) {
            p.b(c, ijiami_1011.s.s.s.d(new byte[]{2, 13, 0, 5, 9, 52, 0, Ascii.ETB, 83, 93, Ascii.ETB, 3, 19, Ascii.ETB, 10, Ascii.DC4, 88}, "aeefbd") + e.toString());
        }
        return jSONObject;
    }

    public static JSONObject a(Map<String, Object> map, boolean z) {
        return a(map, new s(z));
    }

    public static JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return new JSONObject();
        }
        if (jSONObject == null && jSONObject2 != null) {
            return jSONObject2;
        }
        if (jSONObject != null && jSONObject2 == null) {
            return jSONObject;
        }
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject2.put(next, jSONObject.opt(next));
            }
            return jSONObject2;
        } catch (Exception e) {
            p.b(c, ijiami_1011.s.s.s.d(new byte[]{88, 87, 16, 1, 87, Ascii.NAK, 4, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 95, 69, -119, -119, -88}, "52bf25") + e.toString());
            return jSONObject;
        }
    }

    public static void a(String str, String str2) {
        p.b(str, ijiami_1011.s.s.s.d(new byte[]{9, 87, 74, Ascii.CAN, 95, 68, 65}, "b23867") + str2 + ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, Ascii.NAK, Ascii.SYN, 11, 87, 67, 17, 4, SignedBytes.MAX_POWER_OF_TWO, 81, 90, 70, 67, 84, 14, Ascii.SYN, 87, 67, 8, Ascii.SYN, Ascii.DC2, 89, 89, 16, 84, 89, 11, 7, -35, -33, -19, Ascii.NAK, 94, 85, 86, Ascii.NAK, 80, Ascii.NAK, 1, 11, 83, 13, 6, 0, Ascii.DC2, 68, 95, 3, Ascii.NAK, 69, 3, 17, 83, 14, 4, 17, 87, 66, Ascii.ETB, Ascii.DC2, 76, 69, 7, 67, 70, 12, 65, Ascii.SYN, 70, 66, 94, 8, 82, Ascii.NAK, 78, 13, 71, 14, 4, Ascii.ETB, 91, 83, Ascii.ESC, 70, 87, 90, 13, 15, 87, 2, 15, -118, -114, -79}, "55bc2c"));
    }

    public static boolean a(Object obj) {
        return b(obj) || (obj instanceof List);
    }

    public static boolean a(String str) {
        if (!c(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return (lowerCase.startsWith(f12023a) || lowerCase.startsWith(b)) ? false : true;
    }
}
