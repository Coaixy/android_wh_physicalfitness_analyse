package com.hihonor.dlinstall.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.hihonor.dlinstall.ability.syncapp.AdAppReport;
import com.hihonor.dlinstall.data.PackageInfoResult;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static String f5052a;

    public static PackageInfoResult a(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0);
            String charSequence = packageInfo.applicationInfo.loadLabel(context.getPackageManager()).toString();
            PackageInfoResult packageInfoResult = new PackageInfoResult();
            packageInfoResult.setCallerAppName(charSequence);
            packageInfoResult.setCallerAppVer(packageInfo.versionCode);
            return packageInfoResult;
        } catch (Exception e) {
            com.hihonor.dlinstall.page.a.b("AppUtil", "getAppName: e is " + e.getMessage());
            return null;
        }
    }

    public static boolean b(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo("com.hihonor.appmarket", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean a(AdAppReport adAppReport) {
        if (adAppReport == null) {
            return false;
        }
        com.hihonor.dlinstall.page.a.c("VersionUtil", "isAdApp: adAppReport data: " + adAppReport.toString());
        String adId = adAppReport.getAdId();
        return adId != null && adId.length() > 0;
    }

    public static String a(Context context, String str, int i) {
        String str2 = f5052a;
        if (TextUtils.isEmpty(str2)) {
            if (com.hihonor.dlinstall.page.a.f5051a == null) {
                com.hihonor.dlinstall.page.a.f5051a = context.getSharedPreferences("download_install_cache", 0);
            }
            SharedPreferences sharedPreferences = com.hihonor.dlinstall.page.a.f5051a;
            str2 = sharedPreferences == null ? "" : sharedPreferences.getString("KYE_UUID", "");
            if (!TextUtils.isEmpty(str2)) {
                str2 = UUID.randomUUID().toString();
                if (com.hihonor.dlinstall.page.a.f5051a == null) {
                    com.hihonor.dlinstall.page.a.f5051a = context.getSharedPreferences("download_install_cache", 0);
                }
                SharedPreferences sharedPreferences2 = com.hihonor.dlinstall.page.a.f5051a;
                if (sharedPreferences2 != null) {
                    SharedPreferences.Editor edit = sharedPreferences2.edit();
                    edit.putString("KYE_UUID", str2);
                    edit.apply();
                }
                f5052a = str2;
            }
        }
        return str2 + BundleUtil.UNDERLINE_TAG + str + BundleUtil.UNDERLINE_TAG + i + BundleUtil.UNDERLINE_TAG + System.currentTimeMillis();
    }
}
