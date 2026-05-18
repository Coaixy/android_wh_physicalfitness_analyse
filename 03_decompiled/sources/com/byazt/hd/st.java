package com.byazt.hd;

import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 874, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class st {

    @com.byazt.od.st(st = {0, 1, 874, 230})
    /* renamed from: com.byazt.hd.st$st, reason: collision with other inner class name */
    public static class C0172st {
        public static final Random st = st.l();
    }

    public static String ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String st = st();
        String st2 = st(st, 32);
        String ix = ix();
        return 3 + st + ix + ((st2 == null || ix == null) ? null : com.byazt.vn.st.st(str, ix, st2));
    }

    public static String l(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String st = st(str.substring(1, 33), 32);
        String substring = str.substring(33, 49);
        return (substring == null || st == null) ? str : com.byazt.vn.st.ix(str.substring(49), substring, st);
    }

    public static JSONObject st(JSONObject jSONObject) {
        return jSONObject == null ? new JSONObject() : st(jSONObject.toString());
    }

    public static JSONObject st(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            try {
                String ix = ix(str);
                if (!TextUtils.isEmpty(ix)) {
                    jSONObject.put("message", ix);
                    jSONObject.put("cypher", 3);
                } else {
                    jSONObject.put("message", str);
                    jSONObject.put("cypher", 0);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        } catch (Throwable unused) {
            jSONObject.put("message", str);
            jSONObject.put("cypher", 0);
        }
        return jSONObject;
    }

    public static Random l() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public static String ix() {
        String st = st(8);
        if (st == null || st.length() != 16) {
            return null;
        }
        return st;
    }

    public static String st() {
        String st = st(16);
        if (st == null || st.length() != 32) {
            return null;
        }
        return st;
    }

    public static String st(String str, int i) {
        if (str == null || str.length() != i) {
            return null;
        }
        int i2 = i / 2;
        return str.substring(i2, i) + str.substring(0, i2);
    }

    public static String st(int i) {
        try {
            byte[] bArr = new byte[i];
            C0172st.st.nextBytes(bArr);
            return re.st(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
