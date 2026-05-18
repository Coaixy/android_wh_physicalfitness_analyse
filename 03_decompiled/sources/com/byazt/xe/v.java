package com.byazt.xe;

import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 292, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class v {
    public static int ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            m.ix(e);
            return 0;
        }
    }

    public static void st(com.byazt.ja.st stVar, com.byazt.ja.ix ixVar, com.byazt.ku.l lVar) {
        if (stVar == null || stVar.st() == null || lVar == null) {
            return;
        }
        JSONObject st = stVar.st();
        long optLong = st.optLong("crash_time");
        int ix = ix(st("aid"));
        String st2 = com.byazt.ku.dm.l().st();
        if (optLong <= 0 || ix <= 0 || TextUtils.isEmpty(st2) || "0".equals(st2) || TextUtils.isEmpty(lVar.st())) {
            return;
        }
        try {
            String str = "android_" + ix + BundleUtil.UNDERLINE_TAG + st2 + BundleUtil.UNDERLINE_TAG + optLong + BundleUtil.UNDERLINE_TAG + lVar;
            if (ixVar == null) {
                st.put("unique_key", str);
                return;
            }
            JSONObject st3 = ixVar.st();
            if (st3 != null) {
                st3.put("unique_key", str);
            }
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static String st(String str) {
        Map<String, Object> st;
        if (com.byazt.ku.dm.st() == null || (st = com.byazt.ku.dm.st().st()) == null) {
            return null;
        }
        Object obj = st.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
