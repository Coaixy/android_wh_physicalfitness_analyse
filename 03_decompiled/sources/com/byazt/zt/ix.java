package com.byazt.zt;

import android.text.TextUtils;
import com.alipay.sdk.util.f;
import com.byazt.gnl.eb;
import com.byazt.hd.ax;
import com.byazt.zt.st;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1003, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static String st(String str, JSONObject jSONObject) {
        st l;
        st.InterfaceC0352st st;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                return (!str.startsWith("${") || !str.endsWith(f.d) || (l = eb.st().l()) == null || (st = l.st(str.substring(2, str.length() + (-1)))) == null) ? str : (String) st.st(jSONObject);
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return str;
    }
}
