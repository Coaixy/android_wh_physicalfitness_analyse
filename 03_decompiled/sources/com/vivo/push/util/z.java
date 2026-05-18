package com.vivo.push.util;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class z extends c {
    private Context b;

    public z(Context context) {
        if (context != null) {
            this.b = context;
            a(context);
        }
    }

    private synchronized void a(Context context) {
        a(context, "com.vivo.push_preferences.appconfig_v1");
    }

    public final String c() {
        String obj;
        Context context = this.b;
        String packageName = context.getPackageName();
        Object a2 = ah.a(context, packageName, "com.vivo.push.app_id");
        if (a2 != null) {
            obj = a2.toString();
        } else {
            Object a3 = ah.a(context, packageName, "app_id");
            obj = a3 != null ? a3.toString() : "";
        }
        return TextUtils.isEmpty(obj) ? b("APP_APPID", "") : obj;
    }

    public final String d() {
        String obj;
        Context context = this.b;
        String packageName = context.getPackageName();
        Object a2 = ah.a(context, packageName, "com.vivo.push.api_key");
        if (a2 != null) {
            obj = a2.toString();
        } else {
            Object a3 = ah.a(context, packageName, "api_key");
            obj = a3 != null ? a3.toString() : "";
        }
        return TextUtils.isEmpty(obj) ? b("APP_APIKEY", "") : obj;
    }
}
