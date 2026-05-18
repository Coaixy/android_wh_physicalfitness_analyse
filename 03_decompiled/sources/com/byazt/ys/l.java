package com.byazt.ys;

import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.Random;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 999, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static Random st = new SecureRandom();

    public static String ix() {
        String st2 = st(8);
        if (st2 == null || st2.length() != 16) {
            return null;
        }
        return st2;
    }

    public static JSONObject st(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            return jSONObject2;
        }
        try {
            try {
                String st2 = st(jSONObject.toString());
                if (TextUtils.isEmpty(st2)) {
                    jSONObject2.put("message", jSONObject.toString());
                    jSONObject2.put("cypher", 0);
                } else {
                    jSONObject2.put("message", st2);
                    jSONObject2.put("cypher", 3);
                }
            } catch (Throwable th) {
                com.byazt.orw.ix.st(th.getMessage());
            }
        } catch (Throwable unused) {
            jSONObject2.put("message", jSONObject.toString());
            jSONObject2.put("cypher", 0);
        }
        return jSONObject2;
    }

    public static String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String st2 = st();
        String st3 = st(st2, 32);
        String ix = ix();
        return 3 + st2 + ix + ((st3 == null || ix == null) ? null : st.st(str, ix, st3));
    }

    public static String st() {
        String st2 = st(16);
        if (st2 == null || st2.length() != 32) {
            return null;
        }
        return st2;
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
            st.nextBytes(bArr);
            return t.st(bArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
