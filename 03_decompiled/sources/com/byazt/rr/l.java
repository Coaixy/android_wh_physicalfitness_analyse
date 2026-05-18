package com.byazt.rr;

import android.text.TextUtils;
import com.byazt.rf.k;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1057, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class l extends st {
    public static ix st;

    public static void ix(JSONObject jSONObject, int i) {
        try {
            ix st2 = com.byazt.lf.l.st("net");
            if (st2 != null && jSONObject != null) {
                String jSONObject2 = com.byazt.hd.st.st(jSONObject.toString()).toString();
                HashMap hashMap = new HashMap();
                hashMap.put(TtmlNode.TAG_BODY, jSONObject2);
                hashMap.put("type", Integer.valueOf(i));
                st2.call(3, hashMap);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.rr.st
    public String st() {
        return "net";
    }

    public static String st(k kVar, String str) {
        Map map;
        ix st2 = com.byazt.lf.l.st("net");
        if (st2 == null || (map = (Map) st2.call(1, str)) == null) {
            return str;
        }
        String str2 = (String) map.get("url");
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        Map map2 = (Map) map.get("header");
        if (map2 != null) {
            for (String str3 : map2.keySet()) {
                kVar.ix(str3, (String) map2.get(str3));
            }
        }
        return str;
    }

    public static void st(JSONObject jSONObject, int i) {
        try {
            ix st2 = com.byazt.lf.l.st("net");
            if (st2 == null) {
                return;
            }
            String jSONObject2 = com.byazt.hd.st.st(jSONObject.toString()).toString();
            HashMap hashMap = new HashMap();
            hashMap.put(TtmlNode.TAG_BODY, jSONObject2);
            hashMap.put("type", Integer.valueOf(i));
            st2.call(2, hashMap);
        } catch (Throwable unused) {
        }
    }
}
