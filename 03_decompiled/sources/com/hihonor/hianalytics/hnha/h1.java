package com.hihonor.hianalytics.hnha;

import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mmkv.MMKV;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class h1 extends g1 {
    public static Map<String, Map<String, List<g1>>> a(Context context, String str, boolean z) {
        SharedPreferences c = com.hihonor.hianalytics.util.p.c("stat_v2_1");
        if (c == null || context == null) {
            j2.g("EventRecord", "readAllRecords illegal context=" + context + ",sp=" + c);
            return null;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            Map<String, String> b = com.hihonor.hianalytics.util.p.b(c);
            int size = b.size();
            if (size == 0) {
                j2.a("EventRecord", "readAllRecords No data");
                return hashMap;
            }
            if (size > 800) {
                j2.e("EventRecord", "readAllRecords number of data obtained is too muchWithSize=" + size);
                return hashMap;
            }
            j2.a("EventRecord", "readAllRecords eventSize=" + size);
            Iterator<Map.Entry<String, String>> it = b.entrySet().iterator();
            while (it.hasNext()) {
                a(it.next(), hashMap);
            }
        } else {
            a(str, com.hihonor.hianalytics.util.p.a("stat_v2_1", str, ""), hashMap);
        }
        return hashMap;
    }

    public static Map<String, Map<String, List<g1>>> b(Context context, String str, boolean z) {
        MMKV b = com.hihonor.hianalytics.util.m.b("stat_v2_1");
        if (b == null || context == null) {
            j2.g("EventRecord", "readAllRecordsNew illegal context=" + context + ",mmkv=" + b);
            return null;
        }
        HashMap hashMap = new HashMap();
        if (z) {
            Map<String, String> b2 = com.hihonor.hianalytics.util.m.b(b);
            int size = b2.size();
            if (size == 0) {
                j2.a("EventRecord", "readAllRecordsNew No data");
                return hashMap;
            }
            if (size > 800) {
                j2.e("EventRecord", "readAllRecordsNew number of data obtained is too muchWithSize=" + size);
                return hashMap;
            }
            j2.a("EventRecord", "readAllRecordsNew eventSize=" + size);
            Iterator<Map.Entry<String, String>> it = b2.entrySet().iterator();
            while (it.hasNext()) {
                a(it.next(), hashMap);
            }
        } else {
            a(str, com.hihonor.hianalytics.util.m.a("stat_v2_1", str, ""), hashMap);
        }
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void a(java.lang.String r10, java.lang.String r11, java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.util.List<com.hihonor.hianalytics.hnha.g1>>> r12) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.h1.a(java.lang.String, java.lang.String, java.util.Map):void");
    }

    private static void a(Map.Entry<String, String> entry, Map<String, Map<String, List<g1>>> map) {
        a(entry.getKey(), entry.getValue(), map);
    }
}
