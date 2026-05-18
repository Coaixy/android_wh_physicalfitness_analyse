package com.byazt.ee;

import android.text.TextUtils;
import java.security.SecureRandom;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1173, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static String ix(String str) {
        if (TextUtils.isEmpty(str) || str.length() < 49) {
            return str;
        }
        String st = st(str.substring(1, 33), 32);
        String substring = str.substring(33, 49);
        return (substring == null || st == null) ? str : st.ix(str.substring(49), substring, st);
    }

    private static SecureRandom l() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    public static String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String st = st();
        String st2 = st(st, 32);
        String ix = ix();
        return 3 + st + ix + ((st2 == null || ix == null) ? null : st.st(str, ix, st2));
    }

    public static String ix() {
        String st = st(8);
        if (st == null || st.length() != 16) {
            return null;
        }
        return st;
    }

    public static JSONObject st(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String st = st(jSONObject.toString());
                if (!TextUtils.isEmpty(st)) {
                    jSONObject2.put("message", st);
                    jSONObject2.put("cypher", 3);
                } else {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            jSONObject2.put("message", jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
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
            l().nextBytes(bArr);
            return k.st(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
