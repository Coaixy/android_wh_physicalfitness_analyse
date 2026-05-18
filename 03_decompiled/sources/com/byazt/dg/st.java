package com.byazt.dg;

import android.text.TextUtils;
import android.util.SparseArray;
import com.alipay.sdk.util.f;
import com.byazt.hv.dm;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1827, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static volatile st st;
    public Function<SparseArray<Object>, Object> eb;
    public boolean ix = false;
    public boolean k = false;
    public ix l;

    private st() {
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public void eb() {
        this.k = true;
    }

    public void ix() {
        this.ix = true;
    }

    public void k() {
        ix ixVar = this.l;
        if (ixVar != null) {
            ixVar.st();
        }
    }

    public boolean l() {
        return this.ix;
    }

    public Function<SparseArray<Object>, Object> re() {
        return this.eb;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String ix(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "app_ab_version"
            com.byazt.hv.dm r1 = com.byazt.hv.dm.iy()
            java.lang.String r1 = r1.au()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L56
            java.lang.String r2 = r1.trim()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L56
            java.lang.String r5 = st(r5, r0, r1)     // Catch: java.lang.Throwable -> L1f
            return r5
        L1f:
            r1 = move-exception
            com.byazt.hd.ax.st(r1)
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3c
            r2.<init>()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r3 = "type"
            r2.put(r3, r0)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = "json"
            r2.put(r0, r5)     // Catch: java.lang.Throwable -> L3c
            com.byazt.vl.ax r0 = com.byazt.vl.ax.st()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r3 = "gm_add_csj_libra_vids"
            r0.st(r3, r2, r1)     // Catch: java.lang.Throwable -> L3c
            goto L40
        L3c:
            r0 = move-exception
            com.byazt.hd.ax.st(r0)
        L40:
            r0 = 0
            if (r5 == 0) goto L49
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L49
            r1.<init>(r5)     // Catch: org.json.JSONException -> L49
            goto L4a
        L49:
            r1 = r0
        L4a:
            org.json.JSONObject r5 = r4.st(r1)
            if (r5 == 0) goto L55
            java.lang.String r5 = r5.toString()
            return r5
        L55:
            return r0
        L56:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.dg.st.ix(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String l(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "waterfall_ab_version"
            com.byazt.hv.dm r1 = com.byazt.hv.dm.iy()
            java.lang.String r1 = r1.au()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L56
            java.lang.String r2 = r1.trim()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L56
            java.lang.String r5 = st(r5, r0, r1)     // Catch: java.lang.Throwable -> L1f
            return r5
        L1f:
            r1 = move-exception
            com.byazt.hd.ax.st(r1)
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3c
            r2.<init>()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r3 = "type"
            r2.put(r3, r0)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = "json"
            r2.put(r0, r5)     // Catch: java.lang.Throwable -> L3c
            com.byazt.vl.ax r0 = com.byazt.vl.ax.st()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r3 = "gm_add_csj_libra_vids"
            r0.st(r3, r2, r1)     // Catch: java.lang.Throwable -> L3c
            goto L40
        L3c:
            r0 = move-exception
            com.byazt.hd.ax.st(r0)
        L40:
            r0 = 0
            if (r5 == 0) goto L49
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L49
            r1.<init>(r5)     // Catch: org.json.JSONException -> L49
            goto L4a
        L49:
            r1 = r0
        L4a:
            org.json.JSONObject r5 = r4.ix(r1)
            if (r5 == 0) goto L55
            java.lang.String r5 = r5.toString()
            return r5
        L55:
            return r0
        L56:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.dg.st.l(java.lang.String):java.lang.String");
    }

    public boolean st(String str, int i, boolean z) {
        return z || st(str) || com.byazt.cm.ix.ix().st(str, i, 101) != null;
    }

    public boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if ("200000000".equals(str)) {
            return true;
        }
        return str.matches("^1[0-9]{8}$");
    }

    public void st(ix ixVar) {
        this.l = ixVar;
    }

    public void st(int i, String str) {
        ix ixVar = this.l;
        if (ixVar != null) {
            ixVar.st(i, str);
        }
    }

    public JSONObject ix(JSONObject jSONObject) {
        String au = dm.iy().au();
        if (TextUtils.isEmpty(au)) {
            return jSONObject;
        }
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("waterfall_ab_version", au);
                return jSONObject2;
            } catch (JSONException unused) {
                return null;
            }
        }
        try {
            if (jSONObject.has("waterfall_ab_version")) {
                String optString = jSONObject.optString("waterfall_ab_version");
                if (TextUtils.isEmpty(optString)) {
                    jSONObject.put("waterfall_ab_version", au);
                } else {
                    jSONObject.put("waterfall_ab_version", optString + "," + au);
                }
            } else {
                jSONObject.put("waterfall_ab_version", au);
            }
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    public void st(Function<SparseArray<Object>, Object> function) {
        this.eb = function;
    }

    public JSONObject st(JSONObject jSONObject) {
        String au = dm.iy().au();
        if (TextUtils.isEmpty(au)) {
            return jSONObject;
        }
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("app_ab_version", au);
                return jSONObject2;
            } catch (JSONException unused) {
                return null;
            }
        }
        try {
            if (jSONObject.has("app_ab_version")) {
                String optString = jSONObject.optString("app_ab_version");
                if (TextUtils.isEmpty(optString)) {
                    jSONObject.put("app_ab_version", au);
                } else {
                    jSONObject.put("app_ab_version", optString + "," + au);
                }
            } else {
                jSONObject.put("app_ab_version", au);
            }
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    private static String st(String str, String str2, String str3) {
        if (str != null && !str.trim().isEmpty()) {
            String trim = str.trim();
            if (!trim.startsWith("{") || !trim.endsWith(f.d)) {
                return str;
            }
            int indexOf = trim.indexOf("\"" + str2 + "\"");
            if (indexOf != -1) {
                int indexOf2 = trim.indexOf(58, indexOf) + 1;
                while (indexOf2 < trim.length() && Character.isWhitespace(trim.charAt(indexOf2))) {
                    indexOf2++;
                }
                String substring = trim.substring(0, indexOf2);
                String substring2 = trim.substring(indexOf2);
                if (substring2.startsWith("\"")) {
                    return substring + "\"" + str3 + "," + substring2.substring(1);
                }
                if (!substring2.startsWith("'")) {
                    return str;
                }
                return substring + "'" + str3 + "," + substring2.substring(1);
            }
            String trim2 = trim.substring(0, trim.length() - 1).trim();
            if (!trim2.endsWith(",")) {
                trim2 = trim2 + ",";
            }
            return trim2 + "\"" + str2 + "\":\"" + str3 + "\"}";
        }
        return "{\"" + str2 + "\":\"" + str3 + "\"}";
    }
}
