package com.hihonor.hianalytics.util;

import android.text.TextUtils;
import com.hihonor.hianalytics.hnha.j2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class l {
    public static JSONArray a(String str) {
        if (str == null || str.isEmpty()) {
            j2.g("JsonConverter", "getJsonArrayFromText json is empty");
            return new JSONArray();
        }
        try {
            return new JSONArray(str);
        } catch (JSONException e) {
            j2.g("JsonConverter", "getJsonArrayFromText failE=" + SystemUtils.getDesensitizedException(e));
            return new JSONArray();
        }
    }

    public static List<String> b(String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null || str.isEmpty()) {
            j2.g("JsonConverter", "getListFromJsonArray json is empty");
            return arrayList;
        }
        JSONArray a2 = a(str);
        if (a2.length() == 0) {
            return arrayList;
        }
        int length = a2.length();
        for (int i = 0; i < length; i++) {
            arrayList.add(a2.optString(i));
        }
        return arrayList;
    }

    public static Map<String, String> c(String str) {
        HashMap hashMap = new HashMap();
        if (str == null || str.isEmpty()) {
            j2.g("JsonConverter", "getListFromJsonArray json is empty");
            return hashMap;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.optString(next, ""));
            }
        } catch (Exception e) {
            j2.b("JsonConverter", "getMapFromJsonObject Exception=" + SystemUtils.getDesensitizedException(e));
        }
        return hashMap;
    }

    public static JSONObject a(Map<String, String> map) {
        return a(map, false);
    }

    public static JSONObject a(Map<String, String> map, boolean z) {
        JSONObject jSONObject = new JSONObject();
        if (map == null || map.isEmpty()) {
            if (z) {
                return null;
            }
            return jSONObject;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (JSONException e) {
                    j2.g("JsonConverter", "getJsonFromMap failE=" + SystemUtils.getDesensitizedException(e));
                }
            }
        }
        return jSONObject;
    }

    public static boolean a(String str, String str2, boolean z) {
        if (Objects.equals(str, str2)) {
            return true;
        }
        int length = str == null ? 0 : str.length();
        int length2 = str2 == null ? 0 : str2.length();
        if (length == 0 && length2 == 0 && z) {
            return true;
        }
        if (str != null && str2 != null) {
            try {
                return a(new JSONObject(str), new JSONObject(str2), z);
            } catch (Throwable th) {
                j2.g("JsonConverter", "isJsonObjSame failE=" + SystemUtils.getDesensitizedException(th));
            }
        }
        return false;
    }

    public static boolean a(JSONArray jSONArray, JSONArray jSONArray2, boolean z) {
        if (jSONArray == jSONArray2) {
            return true;
        }
        int length = jSONArray == null ? 0 : jSONArray.length();
        int length2 = jSONArray2 == null ? 0 : jSONArray2.length();
        if (length == 0 && length2 == 0 && z) {
            return true;
        }
        if (jSONArray == null || jSONArray2 == null || length != length2) {
            return false;
        }
        int length3 = jSONArray.length();
        for (int i = 0; i < length3; i++) {
            Object opt = jSONArray.opt(i);
            Object opt2 = jSONArray2.opt(i);
            if ((opt instanceof JSONObject) && (opt2 instanceof JSONObject)) {
                return a((JSONObject) opt, (JSONObject) opt2, z);
            }
            if ((opt instanceof JSONArray) && (opt2 instanceof JSONArray)) {
                return a((JSONArray) opt, (JSONArray) opt2, z);
            }
            if (!Objects.equals(opt, opt2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        if (jSONObject == jSONObject2) {
            return true;
        }
        int length = jSONObject == null ? 0 : jSONObject.length();
        int length2 = jSONObject2 == null ? 0 : jSONObject2.length();
        if (length == 0 && length2 == 0 && z) {
            return true;
        }
        if (jSONObject == null || jSONObject2 == null || length != length2) {
            return false;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!jSONObject2.has(next)) {
                return false;
            }
            Object opt = jSONObject.opt(next);
            Object opt2 = jSONObject2.opt(next);
            if ((opt instanceof JSONObject) && (opt2 instanceof JSONObject)) {
                return a((JSONObject) opt, (JSONObject) opt2, z);
            }
            if ((opt instanceof JSONArray) && (opt2 instanceof JSONArray)) {
                return a((JSONArray) opt, (JSONArray) opt2, z);
            }
            if (!Objects.equals(opt, opt2)) {
                return false;
            }
        }
        return true;
    }
}
