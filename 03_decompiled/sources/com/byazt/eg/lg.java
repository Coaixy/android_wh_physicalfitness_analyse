package com.byazt.eg;

import android.text.TextUtils;
import android.util.Base64;
import com.byakv.z.SoftDecTool;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 154, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg {
    public static volatile boolean ix = false;
    public static AtomicInteger l = new AtomicInteger(0);
    public static volatile lg st;

    private lg() {
    }

    public static boolean ix() {
        return ix;
    }

    public static int l() {
        return l.get();
    }

    public static lg st() {
        if (st == null) {
            synchronized (lg.class) {
                try {
                    if (st == null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        try {
                            com.byazt.nf.re.st("panglearmor");
                            ix = true;
                            l.set(1);
                        } catch (Throwable unused) {
                            ix = false;
                            l.set(2);
                        }
                        st = new lg();
                        long currentTimeMillis2 = System.currentTimeMillis();
                        dm re = re.re();
                        if (re != null) {
                            re.st(currentTimeMillis2 - currentTimeMillis, ix);
                        }
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public byte[] ix(byte[] bArr) {
        if (bArr != null && bArr.length != 0 && ix) {
            try {
                return SoftDecTool.bc(1011, bArr);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public byte[] st(byte[] bArr) {
        if (bArr != null && bArr.length != 0 && ix) {
            try {
                return SoftDecTool.bc(1010, bArr);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public JSONObject st(JSONObject jSONObject) {
        if (jSONObject == null || !ix) {
            return null;
        }
        try {
            byte[] st2 = st(jSONObject.toString().getBytes());
            if (st2 == null) {
                return null;
            }
            String encodeToString = Base64.encodeToString(st2, 0);
            if (TextUtils.isEmpty(encodeToString)) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("message", encodeToString);
            jSONObject2.put("cypher", 4);
            return jSONObject2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String st(String str) {
        if (str == null || str.length() == 0 || !ix) {
            return null;
        }
        try {
            byte[] ix2 = ix(Base64.decode(str, 0));
            if (ix2 != null) {
                return new String(ix2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
