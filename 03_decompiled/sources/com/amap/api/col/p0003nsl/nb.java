package com.amap.api.col.p0003nsl;

import android.text.TextUtils;
import com.umeng.analytics.pro.f;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class nb {

    /* renamed from: a, reason: collision with root package name */
    public static int f3001a = 1;
    public static int b = 2;
    private String c;
    private int d;
    private long e = System.currentTimeMillis();
    private String f;

    private nb(int i, String str, String str2) {
        this.c = str2;
        this.d = i;
        this.f = str;
    }

    public static nb a(String str, String str2) {
        return new nb(f3001a, str, str2);
    }

    public static nb b(String str, String str2) {
        return new nb(b, str, str2);
    }

    private String d() {
        return this.f;
    }

    public final String c() {
        return a(this.d);
    }

    public final int a() {
        return this.d;
    }

    public final String b() {
        new JSONObject();
        return this.c;
    }

    public static String a(int i) {
        if (i == b) {
            return "error";
        }
        return "info";
    }

    private static String b(nb nbVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("info", nbVar.b());
            jSONObject.put(f.aC, nbVar.d());
            jSONObject.put("timestamp", nbVar.e);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean a(nb nbVar) {
        return (nbVar == null || TextUtils.isEmpty(nbVar.b())) ? false : true;
    }

    public static String a(List<nb> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<nb> it = list.iterator();
                    while (it.hasNext()) {
                        String b2 = b(it.next());
                        if (!TextUtils.isEmpty(b2)) {
                            jSONArray.put(b2);
                        }
                    }
                    return jSONArray.toString();
                }
            } catch (Throwable unused) {
            }
        }
        return "";
    }
}
