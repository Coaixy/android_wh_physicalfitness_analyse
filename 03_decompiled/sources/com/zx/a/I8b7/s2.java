package com.zx.a.I8b7;

import android.text.TextUtils;
import com.zx.a.I8b7.z3;
import com.zx.module.annotation.Java2C;
import com.zx.module.base.Callback;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class s2 {
    public static final Set<String> b;

    /* renamed from: a, reason: collision with root package name */
    public b4 f12703a;

    static {
        HashSet hashSet = new HashSet();
        b = hashSet;
        x3.c = "core-n";
        x3.d = "3.3.7.58976";
        hashSet.add("fd39c63f1732f201");
        hashSet.add("182215c3273d3c96");
        hashSet.add("30c3b906fa3a6c10");
        hashSet.add("83e1f70a049353e0");
        hashSet.add("a14a9b473d09b4a4");
        hashSet.add("c5d0f5289411bfb1");
        hashSet.add("888db8aca12678cf");
        hashSet.add("4d34408b292920ff");
        Set<String> set = x3.J;
        set.add("fd39c63f1732f201");
        set.add("182215c3273d3c96");
        set.add("30c3b906fa3a6c10");
        set.add("83e1f70a049353e0");
        set.add("888db8aca12678cf");
    }

    public final String a(String str, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", str);
        jSONObject.put("code", i);
        return jSONObject.toString();
    }

    public String f182215c3273d3c96(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", false);
        jSONObject.put("code", 0);
        return jSONObject.toString();
    }

    public String f30c3b906fa3a6c10(String str) throws JSONException {
        try {
            boolean z = new JSONObject(str).getBoolean("isDebug");
            StringBuilder sb = new StringBuilder();
            sb.append("isDebug: ");
            sb.append(z);
            y.f12733a = z;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 0);
            return jSONObject.toString();
        } catch (Throwable th) {
            return a(th.getMessage(), 1);
        }
    }

    public void f4d34408b292920ff(String str, Callback callback) {
        c3.a("getAuthToken:" + str + "with cb");
        try {
            z3.b.f12746a.b(new JSONObject(str), callback, 1);
        } catch (Throwable th) {
            c3.b("getAuthToken error:" + th);
            if (callback != null) {
                try {
                    callback.callback(a(th.getMessage(), 1));
                } catch (Throwable th2) {
                    c3.a(th2);
                }
            }
        }
    }

    @Java2C.Method2C
    public native String f777db222212609ec(String str) throws Throwable;

    public String f83e1f70a049353e0(String str) throws JSONException {
        x3.b = new JSONObject(str).getString("version");
        return a("", 0);
    }

    public String f888db8aca12678cf(String str) throws JSONException {
        return a("lib not work", 1);
    }

    public void fa14a9b473d09b4a4(String str, Callback callback) {
        c3.a("getUAID:" + str + "with cb");
        try {
            z3.b.f12746a.b(new JSONObject(str), callback, 0);
        } catch (Throwable th) {
            c3.b("getUAID error:" + th);
            if (callback != null) {
                try {
                    callback.callback(a(th.getMessage(), 1));
                } catch (Throwable th2) {
                    c3.a(th2);
                }
            }
        }
    }

    public void fc5d0f5289411bfb1(String str, Callback callback) {
        c3.a("getTag:" + str + "with cb");
        try {
            callback.callback(a(l2.c(), 0));
        } catch (Throwable th) {
            c3.b("getTag error:" + th);
            if (callback != null) {
                try {
                    callback.callback(a(th.getMessage(), 1));
                } catch (Throwable th2) {
                    c3.a(th2);
                }
            }
        }
    }

    public String ffd39c63f1732f201(String str) throws JSONException {
        String a2;
        boolean z = new JSONObject(str).getBoolean("allowExpired");
        ((g4) this.f12703a).getClass();
        if (z) {
            a2 = x3.a();
        } else {
            String str2 = x3.i;
            if (!TextUtils.isEmpty(str2)) {
                try {
                    if (System.currentTimeMillis() < Long.parseLong(str2.split("-")[1]) * 1000) {
                        a2 = x3.a();
                    }
                } catch (Exception e) {
                    c3.b("zid判断过期异常:" + str2 + ", err :" + e.getMessage());
                }
            }
            a2 = null;
        }
        return a(a2, 0);
    }
}
