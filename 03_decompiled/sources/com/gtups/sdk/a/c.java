package com.gtups.sdk.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class c {
    public static boolean a(Context context) {
        try {
            ResolveInfo resolveService = context.getPackageManager().resolveService(new Intent("com.getui.vendor.action.push"), 64);
            if (resolveService == null) {
                return false;
            }
            ServiceInfo serviceInfo = resolveService.serviceInfo;
            com.gtups.sdk.core.b.f4789a = serviceInfo.packageName;
            com.gtups.sdk.core.b.b = serviceInfo.name;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b(Context context) {
        try {
            return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        } catch (Throwable unused) {
            return "";
        }
    }
}
