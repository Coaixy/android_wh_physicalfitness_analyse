package com.xiaomi.onetrack.b;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.onetrack.util.DeviceUtil;
import com.xiaomi.onetrack.util.aa;
import com.xiaomi.onetrack.util.p;
import com.xiaomi.onetrack.util.q;
import com.xiaomi.onetrack.util.x;
import com.xiaomi.onetrack.util.z;
import ijiami_1011.s.s.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    private static final long j = 172800000;
    private static final int s = 0;
    private static final int t = 1;
    private static final int u = 2;
    private static final int v = 100;
    private static final long x = 1800000;
    private static final int z = 0;
    private static final String i = s.d(new byte[]{115, 71, Ascii.DC2, 39, 11, 15, 7, 12, 85, 101, 71, 2, 83, 67, 7, Ascii.SYN}, "27bdda");

    /* renamed from: a, reason: collision with root package name */
    public static final String f11917a = s.d(new byte[]{92, 81, Ascii.DC2, 80, 7, 9, 4, 58, 94, 95, 80}, "88a1ee");
    public static final String b = s.d(new byte[]{80, 68, 86, 94, 67}, "52307d");
    public static final String c = s.d(new byte[]{86, Ascii.ETB, 7, 90, Ascii.ETB, 65}, "3ab4c2");
    public static final String d = s.d(new byte[]{93, 80, 65, 86, 89}, "157352");
    public static final String e = s.d(new byte[]{Ascii.NAK, 87, 14, Ascii.NAK, 91, 4}, "f6ce7a");
    public static final String f = s.d(new byte[]{89, 85, 7, 0, 43, 84, Ascii.DC2}, "70bdb0");
    public static final String g = s.d(new byte[]{1, 86, 13, 11, 7, 0, 49, 4, SignedBytes.MAX_POWER_OF_TWO, 81, 90, Ascii.NAK}, "c7cebd");
    private static final String k = s.d(new byte[]{13, 4, 70, 89}, "ee51e3");
    private static final String l = s.d(new byte[]{81, 17, 73, 122, 6}, "0a93b1");
    private static final String m = s.d(new byte[]{80, Ascii.DC2, 65, 70}, "1b1574");
    public static final String h = s.d(new byte[]{16, 7, 75, 75, 11, 93, 15}, "fb98b2");
    private static final String n = s.d(new byte[]{68, 73, 67, 6}, "003c5a");
    private static final String o = s.d(new byte[]{67, 16, 82, Ascii.NAK, 17, 66}, "0d3ad1");
    private static final String p = s.d(new byte[]{83, 80, 91, 0, 65, 85, 5}, "757e50");
    private static final String q = s.d(new byte[]{113, 88, 83, 70, 9, 94, 5}, "0674f7");
    private static AtomicBoolean r = new AtomicBoolean(false);
    private static ConcurrentHashMap<String, Long> w = new ConcurrentHashMap<>();
    private static b y = new b(Looper.getMainLooper(), null);
    private static ConcurrentHashMap<String, Boolean> A = new ConcurrentHashMap<>();
    private static ConcurrentHashMap<String, Boolean> B = new ConcurrentHashMap<>();
    private static String C = "";

    /* renamed from: com.xiaomi.onetrack.b.a$a, reason: collision with other inner class name */
    public static class C1167a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f11918a = new a(null);

        private C1167a() {
        }
    }

    public static class b extends Handler {
        private b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            p.a(s.d(new byte[]{32, 72, Ascii.DC4, 39, 94, 11, 7, 12, 85, 101, 71, 2, 0, 76, 1, Ascii.SYN}, "a8dd1e"), s.d(new byte[]{107, 6, 94, 86, 85, 65, 13, 0, 113, 92, 88, 19, 92, 45, 87, 93, 85, 88, 4, Ascii.ETB, Ascii.FS, 88, 86, 8, 92, 9, 83, 126, 84, 71, Ascii.DC2, 4, 85, 85, Ascii.ESC, 70, 85, Ascii.SYN, 81, Ascii.GS, 70, 92, 0, 17, 15}, "8e6314") + message.what);
            if (message.what == 0) {
                Object obj = message.obj;
                if (obj == null) {
                    p.a(s.d(new byte[]{117, Ascii.DC2, 66, 116, 10, 88, 7, 12, 85, 101, 71, 2, 85, Ascii.SYN, 87, 69}, "4b27e6"), s.d(new byte[]{106, 80, 11, 80, 80, 76, 13, 0, 113, 92, 88, 19, 93, 123, 2, 91, 80, 85, 4, Ascii.ETB, Ascii.FS, 88, 86, 8, 93, 95, 6, 120, 81, 74, Ascii.DC2, 4, 85, 85, Ascii.ESC, 70, 84, SignedBytes.MAX_POWER_OF_TWO, 4, Ascii.ESC, 91, 91, 11, 69, 91, 67, Ascii.ETB, 8, 76, 95, 15}, "93c549"));
                    return;
                }
                try {
                    String str = (String) obj;
                    p.a(s.d(new byte[]{35, 65, 72, 38, 11, 87, 7, 12, 85, 101, 71, 2, 3, 69, 93, Ascii.ETB}, "b18ed9"), s.d(new byte[]{97, 80, 9, 87, 7, 70, 13, 0, 113, 92, 88, 19, 86, 123, 0, 92, 7, 95, 4, Ascii.ETB, Ascii.FS, 88, 86, 8, 86, 95, 4, Byte.MAX_VALUE, 6, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC2, 4, 85, 85, Ascii.ESC, 70, 83, 67, 17, 123, 7, 9, 65}, "23a2c3") + str);
                    com.xiaomi.onetrack.util.i.a(new d(this, str));
                } catch (Exception e) {
                    p.b(s.d(new byte[]{114, 68, 70, 114, 88, 92, 7, 12, 85, 101, 71, 2, 82, SignedBytes.MAX_POWER_OF_TWO, 83, 67}, "346172"), s.d(new byte[]{9, 85, 89, 93, 15, 92, 44, 0, 65, 67, 86, 1, 4, Ascii.DC4, 82, 75, 17, 86, 19, 95, Ascii.DC2}, "a479c9") + e.getMessage());
                }
            }
        }

        public /* synthetic */ b(Looper looper, com.xiaomi.onetrack.b.b bVar) {
            this(looper);
        }
    }

    private a() {
        String C2 = aa.C();
        if (!TextUtils.isEmpty(C2)) {
            C = C2;
            return;
        }
        String i2 = q.i();
        if (TextUtils.isEmpty(i2)) {
            return;
        }
        C = i2;
        aa.l(i2);
    }

    public static a a() {
        return C1167a.f11918a;
    }

    private static int b(JSONObject jSONObject) {
        try {
            int optInt = jSONObject.optInt(e, 100);
            if (optInt < 0 || optInt > 100) {
                return 100;
            }
            return optInt;
        } catch (Exception e2) {
            p.a(i, s.d(new byte[]{81, 92, Ascii.SYN, 119, 88, 88, 12, 10, 92, 99, 86, 11, 70, 85, 7, Ascii.DC4, 114, 77, 2, 0, 66, 68, 94, 9, 88, 3}, "69b475") + e2.getMessage());
            return 100;
        }
    }

    private static boolean f(String str) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = B;
        return concurrentHashMap != null && concurrentHashMap.containsKey(str) && B.get(str).booleanValue();
    }

    private boolean g(String str) {
        if (!com.xiaomi.onetrack.g.c.a()) {
            p.a(i, s.d(new byte[]{88, 92, 69, Ascii.DC4, 92, Ascii.DC2, 65, 11, 93, 68, Ascii.ETB, 5, 89, 87, 95, 81, 86, Ascii.NAK, 4, 1, 19}, "69145a"));
            return false;
        }
        l f2 = h.a().f(str);
        if (f2 == null) {
            return true;
        }
        long j2 = f2.c;
        return j2 < System.currentTimeMillis() || j2 - System.currentTimeMillis() > 172800000 || f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean h(String str) {
        Long l2 = w.get(str);
        return l2 == null || l2.longValue() - System.currentTimeMillis() < 0 || l2.longValue() - System.currentTimeMillis() > 1800000;
    }

    public void d(String str) {
        if (TextUtils.isEmpty(C) || TextUtils.isEmpty(str) || TextUtils.equals(C, str)) {
            return;
        }
        Iterator<Map.Entry<String, Boolean>> it = B.entrySet().iterator();
        while (it.hasNext()) {
            it.next().setValue(Boolean.TRUE);
        }
    }

    public /* synthetic */ a(com.xiaomi.onetrack.b.b bVar) {
        this();
    }

    private static JSONArray a(JSONArray jSONArray, JSONArray jSONArray2) {
        int i2 = 0;
        while (jSONArray2 != null) {
            try {
                if (i2 >= jSONArray2.length()) {
                    break;
                }
                JSONObject optJSONObject = jSONArray2.optJSONObject(i2);
                String optString = optJSONObject.optString(b);
                int i3 = 0;
                while (true) {
                    if (jSONArray == null || i3 >= jSONArray.length()) {
                        break;
                    }
                    if (TextUtils.equals(optString, jSONArray.optJSONObject(i3).optString(b))) {
                        jSONArray.remove(i3);
                        break;
                    }
                    i3++;
                }
                String str = o;
                if (!optJSONObject.has(str) || (optJSONObject.has(str) && !TextUtils.equals(optJSONObject.optString(str), p))) {
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                    jSONArray.put(optJSONObject);
                }
                i2++;
            } catch (Exception e2) {
                p.b(i, s.d(new byte[]{93, 4, 66, 5, 6, 119, Ascii.ETB, 0, 92, 68, 68, 35, 92, 4, 93, 7, 13, 70, 65, 0, SignedBytes.MAX_POWER_OF_TWO, 66, 88, Ascii.DC4, 10}, "0a0bc2") + e2.toString());
            }
        }
        return jSONArray;
    }

    private static String c(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str = list.get(i2);
                jSONObject.put(l, str);
                if (f(str)) {
                    jSONObject.put(k, "");
                } else {
                    jSONObject.put(k, h.a().d(str));
                }
                jSONArray.put(jSONObject);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONArray.toString();
    }

    private static void d(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            w.put(list.get(i2), Long.valueOf(System.currentTimeMillis() + 1800000));
        }
    }

    private static JSONObject a(String str, JSONObject jSONObject) {
        try {
            l f2 = h.a().f(str);
            JSONArray optJSONArray = f2 != null ? f2.e.optJSONArray(c) : null;
            String str2 = c;
            jSONObject.put(str2, a(optJSONArray, jSONObject.optJSONArray(str2)));
            return jSONObject;
        } catch (Exception e2) {
            p.b(i, s.d(new byte[]{85, 7, SignedBytes.MAX_POWER_OF_TWO, 94, 85, 39, 14, 11, 84, 89, 80, 92, Ascii.CAN}, "8b290d") + e2.toString());
            return null;
        }
    }

    public void b(String str) {
        com.xiaomi.onetrack.util.i.a(new com.xiaomi.onetrack.b.b(this, str));
    }

    public void c(String str) {
        if (!g(str)) {
            p.a(i, s.d(new byte[]{32, 72, 73, 113, 11, 95, 7, 12, 85, 101, 71, 2, 0, 76, 92, SignedBytes.MAX_POWER_OF_TWO, 68, 117, 14, 0, 65, 16, 89, 9, Ascii.NAK, Ascii.CAN, 84, 87, 1, 69, 65, Ascii.NAK, SignedBytes.MAX_POWER_OF_TWO, 85, 69, 3, 16, 77, 80, 65, 13, 69, 4, Ascii.SYN, Ascii.DC2, 86, 88, Ascii.DC4, 65, 74, 92, 67, 17, 84, Ascii.DC2, 17}, "a892d1"));
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        b(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(List<String> list) {
        String str = s.d(new byte[]{19, 70, 84, 91, 114, 95, 14, 16, 86, 116, 86, Ascii.DC2, 2, 19, 75, 67, 80, 65, Ascii.NAK, 73, Ascii.DC2, 81, 71, Ascii.SYN, 42, 87, 75, 13, 17}, "c38713") + list.toString();
        String str2 = i;
        p.a(str2, str);
        if (!q.a(str2) && r.compareAndSet(false, true)) {
            HashMap hashMap = new HashMap();
            try {
                try {
                    String i2 = q.i();
                    if (!TextUtils.isEmpty(i2)) {
                        C = i2;
                        aa.l(i2);
                    }
                    String a2 = com.xiaomi.onetrack.util.oaid.a.a().a(com.xiaomi.onetrack.f.a.b());
                    if (z.b(a2)) {
                        a2 = com.xiaomi.onetrack.d.d.c(a2);
                    }
                    hashMap.put(s.d(new byte[]{9, 3}, "fbab49"), a2);
                    hashMap.put(s.d(new byte[]{87, 66}, "846e51"), q.d());
                    hashMap.put(s.d(new byte[]{88, 86}, "741db0"), q.c());
                    hashMap.put(s.d(new byte[]{8, 81}, "a82f3f"), q.h() ? s.d(new byte[]{8}, "9bf72c") : s.d(new byte[]{1}, "136cf5"));
                    hashMap.put(s.d(new byte[]{67, Ascii.DC4}, "0b2e89"), s.d(new byte[]{87, 74, 83, 26, 87}, "edb4eb"));
                    hashMap.put(s.d(new byte[]{88, Ascii.DC2, Ascii.NAK, 100, 7, 67}, "9be2b1"), com.xiaomi.onetrack.f.a.c());
                    hashMap.put(s.d(new byte[]{81, 19}, "0eba43"), q.e());
                    hashMap.put(s.d(new byte[]{91, 93}, "616f09"), DeviceUtil.b());
                    hashMap.put(s.d(new byte[]{17, 80}, "c50825"), i2);
                    hashMap.put(s.d(new byte[]{86, 89, 92}, "700673"), c(list));
                    hashMap.put(s.d(new byte[]{67, 84, 15, 81, 87, 67}, "01a521"), com.xiaomi.onetrack.f.a.e());
                    hashMap.put(s.d(new byte[]{69, 15, 0, 68, 2, 90, 19, 8}, "5ca0d5"), q);
                    hashMap.put(s.d(new byte[]{68, 77, 70, 98, 81, 68}, "786684"), s.d(new byte[]{6}, "7226eb"));
                    String c2 = x.a().c();
                    p.a(str2, s.d(new byte[]{72, 68, 91, 85, 125, 7, Ascii.NAK, 4, 8}, "81799f") + c2);
                    String b2 = com.xiaomi.onetrack.g.b.b(c2, hashMap, true);
                    p.a(str2, s.d(new byte[]{17, 81, 16, 72, 89, 94, Ascii.DC2, 0, 8}, "c4c860") + b2);
                    a(b2, list);
                } catch (Exception e2) {
                    p.b(i, s.d(new byte[]{Ascii.DC4, 66, 93, 90, 122, 14, 14, 16, 86, 116, 86, Ascii.DC2, 5, Ascii.ETB, 84, 68, 75, 13, 19, 95, Ascii.DC2}, "d7169b") + e2.getMessage());
                }
                r.set(false);
            } catch (Throwable th) {
                r.set(false);
                throw th;
            }
        }
    }

    public void a(String str) {
        B.put(str, Boolean.FALSE);
    }

    public static void a(String str, List<String> list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(s.d(new byte[]{82, 86, 93, 4}, "199a63")) == 0) {
                d(list);
                a(jSONObject.optJSONObject(s.d(new byte[]{80, 80, 17, 0}, "41ea12")).optJSONArray(m), list);
            }
        } catch (Exception e2) {
            p.a(i, s.d(new byte[]{67, 89, SignedBytes.MAX_POWER_OF_TWO, 0, 121, 65, 17, 38, 94, 95, 66, 2, 116, 89, 66, 4, 2, 17}, "086e81") + e2.toString());
        }
    }

    private static void b(JSONObject jSONObject, long j2) {
        ArrayList<l> arrayList = new ArrayList<>();
        if (jSONObject == null || !jSONObject.has(c)) {
            p.a(i, s.d(new byte[]{92, 87, 86, 82, 10, 84, 40, 11, 81, 66, 82, 11, 81, 88, 76, 87, 10, 100, 17, 1, 83, 68, 82, 70, 87, 89, 86, 80, 15, 86, 65, 12, 65, 16, 89, 9, SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, 91, 94, 7, 95, 6, 0, 19}, "4686f1"));
        } else {
            l lVar = new l();
            lVar.d = jSONObject.optString(k);
            String optString = jSONObject.optString(l);
            lVar.f11929a = optString;
            lVar.b = b(jSONObject);
            lVar.c = j2;
            lVar.e = a(optString, jSONObject);
            arrayList.add(lVar);
        }
        if (arrayList.isEmpty()) {
            p.a(i, s.d(new byte[]{13, 5, 12, 7, 95, 82, 40, 11, 81, 66, 82, 11, 0, 10, Ascii.SYN, 2, 95, 98, 17, 1, 83, 68, 82, 70, 11, 11, 66, 0, 92, 89, 7, 12, 85, 69, 69, 7, 17, 13, 13, 13, 19, 84, 0, 11, Ascii.DC2, 82, 82, 70, 16, Ascii.DC4, 6, 2, 71, 82, 5, 68}, "edbc37"));
        } else {
            h.a().a(arrayList);
        }
    }

    private static void a(String str, JSONObject jSONObject, long j2) {
        int optInt = jSONObject != null ? jSONObject.optInt(h) : 0;
        int e2 = h.a().e(str);
        String str2 = s.d(new byte[]{13, 12, 6, 4, 85, Ascii.DC4, Ascii.ETB, 0, SignedBytes.MAX_POWER_OF_TWO, 67, 94, 9, 15, 89, 69}, "acee94") + e2 + s.d(new byte[]{72, Ascii.EM, 74, 4, 16, SignedBytes.MAX_POWER_OF_TWO, 4, Ascii.ETB, Ascii.DC2, 70, 82, Ascii.DC4, Ascii.ETB, 80, 86, 15, 88, Ascii.SYN}, "d99ab6") + optInt;
        String str3 = i;
        p.a(str3, str2);
        if (e2 > 0 && optInt < e2 && !f(str)) {
            a(jSONObject, j2);
            return;
        }
        int optInt2 = jSONObject != null ? jSONObject.optInt(n) : -1;
        p.a(str3, s.d(new byte[]{70, 79, Ascii.NAK, 87, 88, Ascii.DC2}, "26e2b2") + optInt2);
        if (optInt2 == 0 || optInt2 == 1 || f(str)) {
            a(jSONObject, j2, optInt);
        } else if (optInt2 == 2) {
            b(jSONObject, j2);
        } else {
            p.a(str3, s.d(new byte[]{94, 84, 91, 0, 13, 84, 37, 4, 70, 81, Ascii.ETB, 2, 89, Ascii.NAK, 91, 11, Ascii.NAK, 89, 8, 11, 85, 17}, "655da1"));
        }
    }

    private static void a(List<String> list, long j2) {
        try {
            ArrayList<l> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < list.size(); i2++) {
                l lVar = new l();
                lVar.f11929a = list.get(i2);
                lVar.b = 100L;
                lVar.c = j2;
                arrayList.add(lVar);
            }
            h.a().a(arrayList);
        } catch (Exception e2) {
            p.b(i, s.d(new byte[]{92, 0, 95, 2, 10, 80, 36, Ascii.ETB, SignedBytes.MAX_POWER_OF_TWO, 95, 69}, "4a1ff5") + e2.toString());
        }
    }

    private static void a(List<String> list, long j2, List<String> list2) {
        try {
            if (list.size() != list2.size()) {
                list.removeAll(list2);
                a(list, j2);
            }
        } catch (Exception e2) {
            p.b(i, s.d(new byte[]{11, 7, 90, 6, 92, 3, 40, 11, 68, 81, 91, 15, 7, 39, 68, Ascii.DC2, 121, 2, Ascii.DC2, 69, 87, 66, 69, 9, 17, 92}, "cf4b0f") + e2.toString());
        }
    }

    private static void a(JSONArray jSONArray, List<String> list) {
        p.a(i, s.d(new byte[]{71, Ascii.DC4, 7, 82, SignedBytes.MAX_POWER_OF_TWO, 84, 37, 4, 70, 81, 99, 9, 118, 6, 67, SignedBytes.MAX_POWER_OF_TWO, SignedBytes.MAX_POWER_OF_TWO, 80, 19, 17}, "2dc341"));
        long currentTimeMillis = System.currentTimeMillis() + 86400000 + new Random().nextInt(86400000);
        if (jSONArray == null || jSONArray.length() <= 0) {
            a(list, currentTimeMillis);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
            String optString = optJSONObject == null ? "" : optJSONObject.optString(l);
            p.a(i, s.d(new byte[]{89, 65, 17, 121, 87, 91, 65}, "81a03a") + optString);
            if (!TextUtils.isEmpty(optString)) {
                arrayList.add(optString);
                a(optString, optJSONObject, currentTimeMillis);
            }
        }
        a(list, currentTimeMillis, arrayList);
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            B.put(it.next(), Boolean.FALSE);
        }
    }

    public void a(JSONObject jSONObject) {
        com.xiaomi.onetrack.util.i.a(new c(this, jSONObject));
    }

    private static void a(JSONObject jSONObject, long j2) {
        ArrayList<l> arrayList = new ArrayList<>();
        if (jSONObject != null) {
            l lVar = new l();
            lVar.f11929a = jSONObject.optString(l);
            lVar.c = j2;
            arrayList.add(lVar);
        }
        if (arrayList.isEmpty()) {
            p.a(i, s.d(new byte[]{69, Ascii.DC2, 81, 85, 65, 7, 44, 12, 92, 102, 82, Ascii.DC4, 67, 11, 90, 90, 113, 3, Ascii.NAK, 4, Ascii.DC2, 94, 88, 70, 68, 11, 88, 81, 70, Ascii.SYN, 0, 8, 66, 16, 84, 7, 94, 66, 87, 81, Ascii.NAK, Ascii.ETB, 17, 1, 83, 68, 82, 2, 17}, "0b545b"));
        } else {
            h.a().a(arrayList);
        }
    }

    private static void a(JSONObject jSONObject, long j2, int i2) {
        l f2;
        JSONObject jSONObject2;
        ArrayList<l> arrayList = new ArrayList<>();
        if (jSONObject != null) {
            l lVar = new l();
            lVar.d = jSONObject.optString(k);
            lVar.f11929a = jSONObject.optString(l);
            lVar.b = b(jSONObject);
            lVar.c = j2;
            String str = c;
            if (!jSONObject.has(str) && (f2 = h.a().f(lVar.f11929a)) != null && (jSONObject2 = f2.e) != null && jSONObject2.optJSONArray(str) != null) {
                jSONObject.put(str, f2.e.optJSONArray(str));
            }
            lVar.e = jSONObject;
            arrayList.add(lVar);
        }
        if (arrayList.isEmpty()) {
            p.a(i, s.d(new byte[]{13, 5, 88, 81, 14, 84, 39, 16, 94, 92, 120, Ascii.DC4, 43, 11, 120, 80, Ascii.NAK, 117, 0, 17, 83, 16, 89, 9, 69, 7, 89, 91, 4, 88, 6, 16, SignedBytes.MAX_POWER_OF_TWO, 81, 67, 15, 10, 10, Ascii.SYN, 86, 3, 95, 65, 7, 87, 16, 66, Ascii.SYN, 1, 5, 66, 80, 6, 16}, "ed65b1"));
        } else {
            h.a().a(arrayList);
        }
    }
}
