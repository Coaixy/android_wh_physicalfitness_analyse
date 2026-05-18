package com.opos.mobad.cmn.func.b.b;

import android.content.Context;
import android.text.TextUtils;
import com.opos.mobad.cmn.func.b.b.b;
import com.opos.mobad.provider.record.SdKRecord;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static long f8138a = -1;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.opos.mobad.cmn.func.b.b.b.a a(com.opos.mobad.cmn.func.b.b.b.a r2, java.lang.String r3, boolean r4) {
        /*
            r0 = 1
            if (r2 != 0) goto L8
            com.opos.mobad.cmn.func.b.b.b$a r2 = new com.opos.mobad.cmn.func.b.b.b$a
            r2.<init>()
        L8:
            int r1 = r2.a()
            int r1 = r1 + r0
            r2.a(r1)
            if (r4 == 0) goto L1a
            int r4 = r2.e()
            int r4 = r4 + r0
            r2.e(r4)
        L1a:
            r3.hashCode()
            r4 = -1
            int r1 = r3.hashCode()
            switch(r1) {
                case -1692515803: goto L3c;
                case -509085451: goto L31;
                case 1851821596: goto L26;
                default: goto L25;
            }
        L25:
            goto L46
        L26:
            java.lang.String r1 = "MOCK_CALL_CLICK"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L2f
            goto L46
        L2f:
            r4 = 2
            goto L46
        L31:
            java.lang.String r1 = "MOCK_PERFORM_CLICK"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L3a
            goto L46
        L3a:
            r4 = r0
            goto L46
        L3c:
            java.lang.String r1 = "MOCK_TOUCH_EVENT"
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L45
            goto L46
        L45:
            r4 = 0
        L46:
            switch(r4) {
                case 0: goto L5c;
                case 1: goto L53;
                case 2: goto L4a;
                default: goto L49;
            }
        L49:
            goto L64
        L4a:
            int r3 = r2.c()
            int r3 = r3 + r0
            r2.c(r3)
            goto L64
        L53:
            int r3 = r2.d()
            int r3 = r3 + r0
            r2.d(r3)
            goto L64
        L5c:
            int r3 = r2.b()
            int r3 = r3 + r0
            r2.b(r3)
        L64:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.cmn.func.b.b.c.a(com.opos.mobad.cmn.func.b.b.b$a, java.lang.String, boolean):com.opos.mobad.cmn.func.b.b.b$a");
    }

    public static void b() {
        f8138a = System.currentTimeMillis();
    }

    private static b.a a(String str, String str2, boolean z, Map<String, b.a> map) {
        b.a aVar = map.containsKey(str) ? map.get(str) : null;
        if (aVar == null) {
            aVar = new b.a();
        }
        return a(aVar, str2, z);
    }

    public static String a(int i) {
        String str = i != 1 ? i != 2 ? i != 3 ? "INTERCEPT_UNKNOWN_EVENT" : "MOCK_TOUCH_EVENT" : "MOCK_PERFORM_CLICK" : "MOCK_CALL_CLICK";
        com.opos.cmn.an.f.a.b("ViewMockEventUtils", "getMockEventKey=" + str);
        return str;
    }

    public static Map<String, Map<String, b.a>> a(Context context) {
        String[] a2 = SdKRecord.a(context).a("INTERCEPT", true);
        Map<String, Map<String, b.a>> hashMap = new HashMap<>();
        for (String str : a2) {
            hashMap = a(str, hashMap);
        }
        com.opos.cmn.an.f.a.b("ViewMockEventUtils", "getViewMockEventDataMap countMapMap:", hashMap);
        return hashMap;
    }

    private static Map<String, Map<String, b.a>> a(String str, Map<String, Map<String, b.a>> map) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString("KEY_TEMPLATE_ID");
                String optString2 = jSONObject.optString("KEY_POS_ID");
                String optString3 = jSONObject.optString("KEY_MOCK_EVENT");
                boolean optBoolean = jSONObject.optBoolean("KEY_INTERCEPT_MOCK_FLAG");
                Map<String, b.a> hashMap = new HashMap<>();
                if (map.containsKey(optString)) {
                    hashMap = map.get(optString);
                }
                hashMap.put(optString2, a(optString2, optString3, optBoolean, hashMap));
                map.put(optString, hashMap);
            } catch (JSONException e) {
                com.opos.cmn.an.f.a.d("ViewMockEventUtils", "getViewMockEventDataMap", e);
            }
        }
        return map;
    }

    public static JSONObject a(b.a aVar) {
        if (aVar == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mockCount", aVar.a());
            jSONObject.put("mockCallClickCount", aVar.c());
            jSONObject.put("mockPerformClickCount", aVar.d());
            jSONObject.put("mockTouchEventCount", aVar.b());
            jSONObject.put("interceptTimes", aVar.e());
            com.opos.cmn.an.f.a.b("ViewMockEventUtils", "getViewMockEventCountData:" + jSONObject.toString());
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void a(Context context, String str, String str2, String str3, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("KEY_TEMPLATE_ID", str2);
            jSONObject.put("KEY_POS_ID", str);
            jSONObject.put("KEY_MOCK_EVENT", str3);
            jSONObject.put("KEY_INTERCEPT_MOCK_FLAG", z);
            SdKRecord.a(context).c("INTERCEPT" + System.currentTimeMillis(), jSONObject.toString());
        } catch (JSONException e) {
            com.opos.cmn.an.f.a.d("ViewMockEventUtils", "saveViewMockEventCount", e);
        }
    }

    public static void a(Context context, Map<String, Map<String, b.a>> map, a aVar) {
        try {
            for (String str : map.keySet()) {
                Map<String, b.a> map2 = map.get(str);
                if (map2 != null) {
                    for (String str2 : map2.keySet()) {
                        b.a aVar2 = map2.get(str2);
                        if (aVar2 != null) {
                            aVar.a(context, str2, str, aVar2.a(), a(aVar2));
                        }
                    }
                }
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.d("ViewMockEventUtils", "recordMockEventDataMap", e);
        }
    }

    public static boolean a() {
        return System.currentTimeMillis() - f8138a > com.igexin.push.config.c.l;
    }
}
