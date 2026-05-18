package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.mj;
import com.igexin.push.g.s;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class nl {

    /* renamed from: a, reason: collision with root package name */
    private static final String f3020a = ms.c("SRFZHZUVZT3BOa0ZiemZRQQ");
    private static final String b = ms.c("FbGJzX3Nkaw");
    private static final String c = ms.c("SWjJuYVh2eEMwSzVmNklFSmh0UXpVb2xtOVM4eU9Ua3E");
    private static final String d = ms.c("FQU5EU0RLMTA");
    private static final String e = ms.c("FMTAw");
    private static boolean f = false;
    private String g = "";

    public static mj.a a() {
        return new mj.a() { // from class: com.amap.api.col.3nsl.nl.1

            /* renamed from: a, reason: collision with root package name */
            private nl f3021a = new nl();

            @Override // com.amap.api.col.3nsl.mj.a
            public final pa a(byte[] bArr, Map<String, String> map) {
                return new os(bArr, map);
            }

            @Override // com.amap.api.col.3nsl.mj.a
            public final Map<String, String> b() {
                return this.f3021a.b();
            }

            @Override // com.amap.api.col.3nsl.mj.a
            public final String a() {
                return nl.c();
            }

            @Override // com.amap.api.col.3nsl.mj.a
            public final String a(Context context, String str) {
                return nl.a(context, str);
            }

            @Override // com.amap.api.col.3nsl.mj.a
            public final String a(String str, String str2, String str3, String str4) {
                return this.f3021a.a(str, str2, str3, str4);
            }
        };
    }

    public static String c() {
        return nm.a();
    }

    private String d() {
        if (!TextUtils.isEmpty(this.g)) {
            return this.g;
        }
        String a2 = mk.a("TUpJaVFGNk5LXHtSX1ZwQlRiV1VVZmtYWU1haV1hYWHCiXJtZcKLdmp8wpFewo1/wphwwoFzZmR8aWp6X2k6XsKDwoF+WGbChGdAScKLwoVXfmNxYEvCjcKLSG7CjGNvwoZtVFZ7WMKXYMKfwo5dZcKHfzZXUG85X0hNOVJrb2U8ZlJGW8KCe8KOV8KQWllrcGrCjcKIT25lUHPCicKGVsKKeG5fwp56XsKbc8KJbUVYR0pqU09gfE5/WT5YeHNAwoDCh1Z4V8KQT3JQYmxQbcKYwpFxdG/Ci3rCmMKQwop+YVbCmWFxwpxBdW07Zjp/ODlAbcKEY1pQwoJowohbV1VmV1laWmtcYGbClXfCk2NvesKdwohdWFnCol/CjWTCmMKicG1ENnAvPFtpcXtfclhfXsKAwolgRWNbS29OwpFafV3CkMKLTcKCwolrU3DCmGnCmX9wdsKPcXDCg3LCnFpGcDVTeTxNWW07bXJePVRfQn3ChGNraFhbwpNcwpXChMKNaFVjeVF8wojChm9YbmvChGDCmHvChGVQWjo0Z3o9djleOztWcVxSfWE9woLChkZdcGTCgVzCjMKUVE12wpV5bcKVwprCnntZworCgsKfwpHCksKnwpHClURURW9YaDtwXU1bck5YX3hSVFZUYlxKWFlua1xeYm9jU8KDa3ZrwpZ5am9Za3jCknR3fA");
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < a2.length(); i++) {
            stringBuffer.append((char) (a2.charAt(i) - (i % 48)));
        }
        String stringBuffer2 = stringBuffer.toString();
        StringBuffer stringBuffer3 = new StringBuffer();
        for (int i2 = 0; i2 < stringBuffer2.length() / 2; i2++) {
            stringBuffer3.append((char) ((stringBuffer2.charAt(i2) + stringBuffer2.charAt((stringBuffer2.length() - 1) - i2)) / 2));
        }
        String stringBuffer4 = stringBuffer3.toString();
        this.g = stringBuffer4;
        return stringBuffer4;
    }

    public final synchronized Map<String, String> b() {
        if (f) {
            return null;
        }
        f = true;
        HashMap hashMap = new HashMap();
        hashMap.put(ms.c("FZW50"), ms.c("FMg"));
        StringBuilder sb = new StringBuilder();
        sb.append(ms.c("SY2hhbm5lbD0"));
        String str = b;
        sb.append(str);
        sb.append(ms.c("SJmRpdj0"));
        String str2 = d;
        sb.append(str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(ms.c("FQA"));
        stringBuffer.append(c);
        String a2 = no.a(stringBuffer.toString());
        sb.append(ms.c("FJnNpZ249"));
        sb.append(a2.toUpperCase(Locale.US));
        sb.append(ms.c("SJm91dHB1dD1qc29u") + "\u0000");
        hashMap.put(ms.c("FaW4"), nj.a(op.a(sb.toString().getBytes(), f3020a.getBytes())));
        hashMap.put(ms.c("Sa2V5dA"), e);
        return hashMap;
    }

    public static String a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(ms.c("UY29kZQ")) != 1) {
                return "";
            }
            String optString = new JSONObject(jSONObject.optString(ms.c("FZGF0YQ"))).optString(ms.c("FYWRpdQ"));
            if (TextUtils.isEmpty(optString)) {
                return "";
            }
            nm.a(optString);
            nh.a(context).a(optString);
            return optString;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public final String a(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ms.c("LdGlk"), str);
            jSONObject.put(ms.c("FZGl1"), str2);
            jSONObject.put(ms.c("AZGl1Mg"), str3);
            jSONObject.put(ms.c("EZGl1Mw"), str4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        String jSONObject2 = jSONObject.toString();
        if (TextUtils.isEmpty(jSONObject2)) {
            return null;
        }
        String a2 = no.a();
        if (!TextUtils.isEmpty(a2)) {
            String a3 = nj.a(op.a((jSONObject2 + "\u0000").getBytes(), a2.getBytes()));
            if (!TextUtils.isEmpty(a3)) {
                try {
                    return ms.c("Fa2V5PQ") + URLEncoder.encode(nj.a(nn.a(a2.getBytes(s.b), nn.a(d())))) + ms.c("SJmRhdGE9") + URLEncoder.encode(a3);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        return null;
    }
}
