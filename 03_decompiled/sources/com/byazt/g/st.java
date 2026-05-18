package com.byazt.g;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.ku.dm;
import com.byazt.xe.m;
import com.byazt.yz.eb;
import com.hihonor.adsdk.base.g.j.e.a;
import com.tencent.connect.common.Constants;
import com.umeng.analytics.pro.bm;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 173, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static volatile JSONObject st;

    public static void st(ix ixVar) {
        Map<String, Object> st2 = dm.st().st();
        if (st2 == null && st2.get("aid") == null) {
            return;
        }
        try {
            com.byazt.yz.ix.st(new eb.st().st(com.byazt.yz.ix.ix(st2) + "?device_platform=android&version_code=138&iid=iid&aid=" + st2.get("aid")).st(true).st(st(st2).toString().getBytes("UTF-8")).st());
        } catch (Throwable unused) {
        }
    }

    private static String st() {
        String str = Build.VERSION.RELEASE;
        if (str.contains(FileUtil.FILE_EXTENSION_SEPARATOR)) {
            return str;
        }
        return str + ".0";
    }

    private static JSONObject st(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        if (st == null) {
            Context k = dm.k();
            try {
                JSONObject jSONObject2 = new JSONObject();
                st = jSONObject2;
                jSONObject2.put("os", "Android");
                st.put(Constants.PARAM_PLATFORM, "Android");
                st.put("sdk_lib", "Android");
                st.put("os_version", st());
                st.put("os_api", Build.VERSION.SDK_INT);
                st.put("use_apm_sdk", "1");
                st.put("sdk_version", 138);
                st.put(a.hnadsy, 138);
                st.put(a.hnadsz, "0.0.1-alpha.18-cloud");
                String str = Build.MODEL;
                String str2 = Build.BRAND;
                if (str == null) {
                    str = str2;
                } else if (str2 != null && !str.contains(str2)) {
                    str = str2 + ' ' + str;
                }
                st.put("device_model", str);
                st.put(bm.F, str2);
                st.put(bm.H, Build.MANUFACTURER);
                if (map != null) {
                    st.put("aid", String.valueOf(map.get("aid")));
                    st.put("app_version", map.get("app_version"));
                    st.put("version_code", map.get("version_code"));
                    st.put("update_version_code", map.get("update_version_code"));
                    st.put("manifest_version_code", map.get("version_code"));
                    st.put("channel", map.get("channel"));
                }
                st.put("bd_did", dm.l().st());
                st.put("package", k.getPackageName());
                st.put("display_name", k.getApplicationInfo().name);
                st(st);
            } catch (Exception unused) {
            }
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        jSONObject.put("header", st);
        jSONObject.put("local_time", currentTimeMillis);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        long currentTimeMillis2 = System.currentTimeMillis();
        jSONObject3.put("local_time_ms", currentTimeMillis2);
        jSONObject3.put("tea_event_index", 10001);
        jSONObject3.put("session_id", UUID.randomUUID().toString());
        jSONObject3.put("datetime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(currentTimeMillis2)));
        jSONArray.put(jSONObject3);
        jSONObject.put("launch", jSONArray);
        return jSONObject;
    }

    private static void st(JSONObject jSONObject) {
        Map<String, Object> ix;
        Object obj;
        com.byazt.j.st st2 = dm.st();
        if (st2 == null || jSONObject == null || (ix = st2.ix()) == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (String str : ix.keySet()) {
                if (!TextUtils.isEmpty(str) && (obj = ix.get(str)) != null) {
                    jSONObject2.put(str, obj);
                }
            }
            jSONObject.put("custom", jSONObject2);
        } catch (Exception e) {
            m.ix(e);
        }
    }
}
