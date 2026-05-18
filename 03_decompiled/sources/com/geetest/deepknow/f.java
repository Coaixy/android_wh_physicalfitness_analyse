package com.geetest.deepknow;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.cdo.oaps.ad.OapsKey;
import com.geetest.mobinfo.GtMobConfig;
import com.geetest.mobinfo.GtMobHelper;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.tencent.connect.common.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class f {
    public static byte[] a(Context context, b bVar) {
        boolean z;
        JSONObject b = bVar.b();
        if (b != null && b.has("special_reinforce") && b.optBoolean("special_reinforce")) {
            o.b("special reinforce.");
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wfsc_ea", "false");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        GtMobConfig.Builder addDeviceOutParam = GtMobConfig.builder().addParam(Constant.MAP_KEY_UUID, l.a(context, i.f4415a, "")).addParam("libVer", "1.3.0").addParam("rsl", l.a(context, i.b, "$unknown")).addDeviceOutParam("events", new JSONArray()).addDeviceOutParam("user_config", jSONObject);
        if (z) {
            addDeviceOutParam.addConfigParam("reinforce", Boolean.valueOf(z));
        }
        if (m.a(bVar.a())) {
            return null;
        }
        addDeviceOutParam.addDataOutParam(Constants.PARAM_PLATFORM, "android").addDataOutParam(OapsKey.KEY_PAGE_TYPE, "3").addDataOutParam("ts", "" + System.currentTimeMillis()).addDataOutParam("session_id", bVar.f()).addDataOutParam("launch_id", bVar.d()).addDataOutParam("sdk_version", bVar.h()).addDataOutParam("app_id", bVar.a());
        if (!a(context, bVar.f())) {
            addDeviceOutParam.setGlobalHelper(false);
        } else if (!TextUtils.isEmpty(bVar.f())) {
            addDeviceOutParam.setGlobalHelper(false);
        }
        return GtMobHelper.getPostParamForDeepknow(addDeviceOutParam.build(), context);
    }

    public static byte[] a(Context context, JSONObject jSONObject, b bVar) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONObject);
            jSONObject2.put("ts", System.currentTimeMillis() + "");
            jSONObject2.put(OapsKey.KEY_PAGE_TYPE, "3");
            jSONObject2.put("session_id", bVar.c());
            jSONObject2.put("app_id", bVar.a());
            jSONObject2.put("launch_id", bVar.d());
            return GtMobHelper.getExtraData(context, jSONObject2.toString());
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static boolean a(Context context, String str) {
        SharedPreferences sharedPreferences;
        String string;
        try {
            sharedPreferences = context.getSharedPreferences("geetest", 0);
            string = sharedPreferences.getString("cache_id", null);
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(string) && TextUtils.equals(string, str)) {
            return false;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("cache_id", str);
        edit.apply();
        return true;
    }
}
