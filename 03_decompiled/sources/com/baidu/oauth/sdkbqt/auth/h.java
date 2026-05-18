package com.baidu.oauth.sdkbqt.auth;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.baidu.passbqt.common.SecurityUtil;
import com.huawei.openalliance.ad.constant.ba;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class h {
    public Intent a(Context context, HashMap<String, String> hashMap, boolean z) {
        String b = com.baidu.oauth.sdkbqt.a.h.b(z ? com.baidu.oauth.sdkbqt.a.b.c : com.baidu.oauth.sdkbqt.a.b.b);
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent(b), 32);
        if (queryIntentActivities != null && queryIntentActivities.size() != 0) {
            ArrayList<Intent> arrayList = new ArrayList();
            try {
                Iterator<ResolveInfo> it = queryIntentActivities.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = it.next().activityInfo;
                    String str = activityInfo.permission;
                    Intent intent = new Intent(b);
                    intent.setClassName(((ComponentInfo) activityInfo).packageName, ((ComponentInfo) activityInfo).name);
                    intent.addFlags(32);
                    if (!TextUtils.isEmpty(str) && context.checkCallingOrSelfPermission(str) != 0) {
                    }
                    if (a(context, intent.getComponent().getPackageName()) && !context.getPackageName().equals(intent.getComponent().getPackageName())) {
                        arrayList.add(intent);
                    }
                }
                for (String str2 : hashMap.keySet()) {
                    for (Intent intent2 : arrayList) {
                        String packageName = intent2.getComponent().getPackageName();
                        if (!TextUtils.isEmpty(packageName) && packageName.matches(str2)) {
                            return intent2;
                        }
                    }
                }
            } catch (Throwable th) {
                com.baidu.oauth.sdkbqt.a.d.a(th);
            }
        }
        return null;
    }

    private boolean a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            LinkedHashMap<String, String> linkedHashMap = com.baidu.oauth.sdkbqt.a.b.d;
            String a2 = com.baidu.oauth.sdkbqt.a.h.a(context, str);
            if (TextUtils.isEmpty(a2)) {
                return false;
            }
            for (String str2 : linkedHashMap.keySet()) {
                if (str.matches(str2) && a2.equals(linkedHashMap.get(str2))) {
                    return true;
                }
            }
        }
        return false;
    }

    @TargetApi(8)
    public String a(Long l) {
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "native");
            jSONObject.put("timestamp", l);
            jSONObject.put("host_api_key", authInfo.getAppKey());
            jSONObject.put("host_pkgname", authInfo.getPackageName());
            jSONObject.put("host_key_hash", authInfo.getPackSign());
            jSONObject.put("bduss_sign", SecurityUtil.a(new a().a(authInfo.getContext()).getBytes(), false));
            jSONObject.put(ba.z, authInfo.getPackageName());
            jSONObject.put("key_hash", authInfo.getPackSign());
            jSONObject.put("app_id", authInfo.getAppKey());
        } catch (JSONException e) {
            com.baidu.oauth.sdkbqt.a.d.a(e);
        }
        String a2 = SecurityUtil.a(("as#JU*342ns" + authInfo.getAppKey() + "#$FW34sfs").getBytes(), false);
        try {
            return com.baidu.oauth.sdkbqt.a.h.a(new com.baidu.oauth.sdkbqt.a.a().a(jSONObject.toString(), a2.substring(0, 16), new StringBuffer(a2.substring(a2.length() - 16, a2.length())).reverse().toString()));
        } catch (Exception e2) {
            com.baidu.oauth.sdkbqt.a.d.a(e2);
            return "";
        }
    }
}
