package com.opos.cmn.g.b.b;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.cdo.oaps.ad.af;
import com.huawei.hms.support.api.entity.common.CommonConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f7494a = "com." + com.opos.cmn.an.b.a.c + ".market";

    private static boolean a(Activity activity, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "marketUrl is empty";
        } else {
            if (activity != null) {
                try {
                    Context applicationContext = activity.getApplicationContext();
                    Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL, Uri.parse(str));
                    String str3 = f7494a;
                    if (b(applicationContext, str3)) {
                        intent.setPackage(str3);
                    } else {
                        if (!b(applicationContext, af.e)) {
                            com.opos.cmn.an.f.a.d("MarketDLTool", "not find market app");
                            return false;
                        }
                        intent.setPackage(af.e);
                    }
                    activity.startActivityForResult(intent, 100);
                    return true;
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.c("MarketDLTool", "launchDownloadPageForActivity", e);
                    return true;
                }
            }
            str2 = "activity is null";
        }
        com.opos.cmn.an.f.a.d("MarketDLTool", str2);
        return false;
    }

    private static boolean b(Context context, String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                if (applicationInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static boolean a(Context context, String str) {
        String str2;
        if (context == null) {
            str2 = "context is null";
        } else {
            if (!TextUtils.isEmpty(str)) {
                com.opos.cmn.an.f.a.b("MarketDLTool", "market url:" + str);
                try {
                    Context applicationContext = context.getApplicationContext();
                    if (!b(applicationContext, f7494a) && !b(applicationContext, af.e)) {
                        com.opos.cmn.an.f.a.d("MarketDLTool", "not find market app");
                        return false;
                    }
                    if (context instanceof Activity) {
                        a((Activity) context, str);
                        return true;
                    }
                    com.opos.cmn.an.transactivity.api.a.a(context, new com.opos.cmn.g.b.a.a(str));
                    return true;
                } catch (Exception e) {
                    com.opos.cmn.an.f.a.c("MarketDLTool", "launchDownloadPage", e);
                    return true;
                }
            }
            str2 = "marketUrl is empty";
        }
        com.opos.cmn.an.f.a.d("MarketDLTool", str2);
        return false;
    }
}
