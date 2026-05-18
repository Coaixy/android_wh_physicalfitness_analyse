package com.byazt.sc;

import android.text.TextUtils;
import com.alipay.sdk.util.f;
import com.byazt.dq.e;
import com.byazt.hd.ax;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1735, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static String st(String str, JSONObject jSONObject) {
        com.byazt.fb.st st;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (!str.startsWith("${") || !str.endsWith(f.d) || (st = com.byazt.fb.st.st(str.substring(2, str.length() - 1))) == null) {
                    return str;
                }
                Object st2 = st.st(jSONObject);
                return st2 instanceof String ? (String) st2 : st2 instanceof com.byazt.wi.st ? String.valueOf(e.st((com.byazt.wi.st) st2)) : String.valueOf(st2);
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return str;
    }
}
