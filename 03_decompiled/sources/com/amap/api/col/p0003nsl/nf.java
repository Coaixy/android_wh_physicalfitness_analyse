package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class nf {

    /* renamed from: a, reason: collision with root package name */
    private mr f3010a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static Map<String, nf> f3011a = new HashMap();
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f3012a;
        private String b;
        private String c;

        public b(String str, String str2, String str3) {
            this.f3012a = str;
            this.b = str2;
            this.c = str3;
        }

        public final boolean a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                str = this.f3012a;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = this.b;
            }
            return this.f3012a.equals(str) && this.b.equals(str2);
        }

        private JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sdkVersion", this.f3012a);
                jSONObject.put("cpuType", this.b);
                jSONObject.put("content", this.c);
                return jSONObject;
            } catch (Throwable unused) {
                return new JSONObject();
            }
        }

        public static JSONArray a(List<b> list) {
            if (list == null) {
                return new JSONArray();
            }
            JSONArray jSONArray = new JSONArray();
            for (b bVar : list) {
                if (bVar != null && !TextUtils.isEmpty(bVar.c)) {
                    jSONArray.put(bVar.a());
                }
            }
            return jSONArray;
        }

        private static b a(JSONObject jSONObject) {
            try {
                return new b(jSONObject.optString("sdkVersion"), jSONObject.optString("cpuType"), jSONObject.optString("content"));
            } catch (Throwable unused) {
                return null;
            }
        }

        public static List<b> a(String str) {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(a(jSONArray.getJSONObject(i)));
                }
                return arrayList;
            } catch (Throwable unused) {
                return new ArrayList();
            }
        }
    }

    private nf(mr mrVar) {
        this.f3010a = mrVar;
    }

    public static nf a(mr mrVar) {
        if (mrVar == null || TextUtils.isEmpty(mrVar.a())) {
            return null;
        }
        if (a.f3011a.get(mrVar.a()) == null) {
            a.f3011a.put(mrVar.a(), new nf(mrVar));
        }
        return a.f3011a.get(mrVar.a());
    }

    private static void b(Context context, String str, String str2, String str3) {
        if (str3 == null || TextUtils.isEmpty(str)) {
            return;
        }
        c(context, "C7ADB20F22F238708BA5EE26D0401DB9" + mn.b(str), "ik".concat(String.valueOf(str2)), str3);
    }

    private static void c(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return;
        }
        String g = ms.g(md.a(ms.a(str3)));
        SharedPreferences.Editor edit = context.getSharedPreferences(str, 0).edit();
        edit.putString(str2, g);
        edit.commit();
    }

    private static String b(Context context, String str, String str2) {
        if (context == null || TextUtils.isEmpty(str2)) {
            return "";
        }
        return ms.a(md.b(ms.d(context.getSharedPreferences(str, 0).getString(str2, ""))));
    }

    public final String a(Context context, String str, String str2, String str3) {
        mr mrVar;
        if (context != null && (mrVar = this.f3010a) != null && !TextUtils.isEmpty(mrVar.a())) {
            List<b> a2 = b.a(a(context, this.f3010a.a(), str3));
            if (a2.size() == 0) {
                return "";
            }
            for (int i = 0; i < a2.size(); i++) {
                b bVar = a2.get(i);
                if (bVar.a(str, str2)) {
                    return bVar.c;
                }
            }
        }
        return null;
    }

    public final void a(Context context, String str, String str2, String str3, String str4) {
        mr mrVar;
        if (context == null || (mrVar = this.f3010a) == null || TextUtils.isEmpty(mrVar.a())) {
            return;
        }
        List<b> a2 = b.a(a(context, this.f3010a.a(), str3));
        for (int i = 0; i < a2.size(); i++) {
            b bVar = a2.get(i);
            if (bVar.a(str, str2)) {
                bVar.c = str4;
                b(context, this.f3010a.a(), str3, b.a(a2).toString());
                return;
            }
        }
        a2.add(new b(str, str2, str4));
        b(context, this.f3010a.a(), str3, b.a(a2).toString());
    }

    private static String a(Context context, String str, String str2) {
        return b(context, "C7ADB20F22F238708BA5EE26D0401DB9" + mn.b(str), "ik".concat(String.valueOf(str2)));
    }
}
