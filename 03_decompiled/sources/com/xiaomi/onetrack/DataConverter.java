package com.xiaomi.onetrack;

import android.os.Bundle;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.r;
import ijiami_1011.s.s.s;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class DataConverter {

    /* renamed from: a, reason: collision with root package name */
    private static final String f11849a = s.d(new byte[]{124, 81, 17, 87, 112, 88, 15, 19, 87, 66, 67, 3, 74}, "80e637");

    private static List a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (r.b(obj)) {
                arrayList.add(obj);
            } else if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                Iterator<String> keys = jSONObject.keys();
                HashMap hashMap = new HashMap();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object obj2 = jSONObject.get(next);
                    if (r.b(obj2)) {
                        hashMap.put(next, obj2);
                    }
                }
                if (hashMap.size() > 0) {
                    arrayList.add(hashMap);
                }
            }
        }
        return arrayList;
    }

    public static Map fromBundle(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        try {
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (!r.b(obj)) {
                    if (obj.getClass().isArray()) {
                        int length = Array.getLength(obj);
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < length; i++) {
                            Object obj2 = Array.get(obj, i);
                            if (r.b(obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        if (arrayList.size() > 0) {
                            hashMap.put(str, arrayList);
                        }
                    } else if (obj instanceof List) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : (List) obj) {
                            if (r.b(obj3)) {
                                arrayList2.add(obj3);
                            }
                        }
                        if (arrayList2.size() > 0) {
                            obj = arrayList2;
                        }
                    } else if (p.f12021a) {
                        r.a(f11849a, str);
                    }
                }
                hashMap.put(str, obj);
            }
        } catch (Exception e) {
            p.b(f11849a, s.d(new byte[]{80, 10, 12, 71, 83, 68, Ascii.NAK, 69, 80, 69, 89, 2, 95, 0, 66, 84, 68, 68, 14, Ascii.ETB, 8}, "3eb166") + e.toString());
        }
        return hashMap;
    }

    public static Map fromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if (!r.b(obj)) {
                    if (obj instanceof JSONArray) {
                        obj = a((JSONArray) obj);
                    } else if (p.f12021a) {
                        r.a(f11849a, next);
                    }
                }
                hashMap.put(next, obj);
            }
        } catch (Exception e) {
            p.b(f11849a, s.d(new byte[]{81, 92, 95, Ascii.DC4, 85, Ascii.SYN, Ascii.NAK, 69, 88, 67, 88, 8, Ascii.DC2, 71, 94, 66, 93, 5, 17, 69, 87, 66, 69, 9, SignedBytes.MAX_POWER_OF_TWO, 9}, "231b0d") + e.toString());
        }
        return hashMap;
    }
}
