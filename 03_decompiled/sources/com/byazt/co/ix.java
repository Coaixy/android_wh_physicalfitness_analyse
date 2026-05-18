package com.byazt.co;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.oeb.eb;
import com.byazt.oeb.m;
import com.byazt.oeb.t;
import com.byazt.wax.mi;
import com.byazt.yw.k;
import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.umeng.analytics.pro.bm;
import java.util.HashMap;
import kotlin.text.Typography;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1264, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public static final String[] st = {"ab_version", bm.F, "language", "os_api", "resolution", "google_aid", "build_serial", bm.P, "install_id", "package", "app_version", "device_model", "udid", "density_dpi", "aliyun_uuid", "mcc_mnc", "sim_region", "ab_client", "ab_group", "ab_feature", "device_id", "openudid", "clientudid", "aid"};
    public static final String[] ix = {"ab_version", bm.F, "language", "os_api", "resolution", "google_aid", "build_serial", bm.P, "iid", "app_name", NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, bm.ai, Constant.MAP_KEY_UUID, "dpi", "aliyun_uuid", "mcc_mnc", "sim_region", "ab_client", "ab_group", "ab_feature", "device_id", "openudid", "clientudid", "aid"};

    public static String st(Context context, JSONObject jSONObject, String str, boolean z, com.byazt.un.ix ixVar) {
        HashMap<String, String> st2;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap hashMap = new HashMap(st.length + 10);
        int i = 0;
        while (true) {
            String[] strArr = st;
            if (i >= strArr.length) {
                break;
            }
            String optString = jSONObject.optString(strArr[i], null);
            if (!TextUtils.isEmpty(optString)) {
                hashMap.put(ix[i], optString);
            }
            i++;
        }
        if (ixVar != null) {
            try {
                st2 = ixVar.st(context);
            } catch (Exception e) {
                m.ix(e);
            }
        } else {
            st2 = null;
        }
        if (t.l(context) && st2 != null) {
            hashMap.putAll(st2);
        }
        try {
            HashMap<String, String> st3 = com.byazt.un.st.l() == null ? null : com.byazt.un.st.l().st();
            if (st3 != null) {
                hashMap.putAll(st3);
            }
        } catch (Exception e2) {
            m.ix(e2);
        }
        if (com.byazt.un.st.l.size() > 0) {
            hashMap.putAll(com.byazt.un.st.l);
        }
        if (z) {
            hashMap.put("ssmix", "a");
        }
        String st4 = eb.st(context);
        if (!TextUtils.isEmpty(st4)) {
            hashMap.put(OapsKey.KEY_ACTIVE_CODE, st4);
        }
        String str2 = (String) com.byazt.un.st.st("tweaked_channel", "");
        if (TextUtils.isEmpty(str2)) {
            str2 = (String) com.byazt.un.st.st("channel", "");
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("channel", str2);
        }
        String optString2 = jSONObject.optString("os_version", null);
        if (optString2 != null && optString2.length() > 10) {
            optString2 = optString2.substring(0, 10);
        }
        hashMap.put("os_version", optString2);
        hashMap.put("_rticket", String.valueOf(System.currentTimeMillis()));
        hashMap.put("device_platform", "android");
        int intValue = ((Integer) com.byazt.un.st.st("version_code", -1)).intValue();
        if (intValue != -1) {
            hashMap.put("version_code", String.valueOf(intValue));
        }
        int intValue2 = ((Integer) com.byazt.un.st.st("manifest_version_code", -1)).intValue();
        if (intValue2 != -1) {
            hashMap.put("manifest_version_code", String.valueOf(intValue2));
        }
        int intValue3 = ((Integer) com.byazt.un.st.st("update_version_code", -1)).intValue();
        if (intValue3 != -1) {
            hashMap.put("update_version_code", String.valueOf(intValue3));
        }
        String st5 = mi.st(jSONObject.optJSONObject(a.hnadsw));
        if (!TextUtils.isEmpty(st5)) {
            hashMap.put(a.hnadsw, st5);
        }
        String optString3 = jSONObject.optString("cdid");
        if (!TextUtils.isEmpty(optString3)) {
            hashMap.put("cdid", optString3);
        }
        if (!str.endsWith("/")) {
            str = str + "/";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str.indexOf(63) >= 0 ? Typography.amp : '?');
        return t.st(sb.toString(), hashMap, "UTF-8");
    }

    public static String[] st(k kVar, Context context, JSONObject jSONObject) {
        String str;
        String[] ix2 = kVar.mi().ix();
        String[] strArr = new String[ix2.length];
        if (com.byazt.un.st.dm()) {
            str = "?tt_data=a";
        } else {
            str = "?";
        }
        for (int i = 0; i < ix2.length; i++) {
            String st2 = st(context, jSONObject, ix2[i] + str, true, com.byazt.un.st.k());
            strArr[i] = st2;
            strArr[i] = st.st(st2, st.ix);
        }
        return strArr;
    }
}
