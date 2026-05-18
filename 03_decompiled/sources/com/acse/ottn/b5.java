package com.acse.ottn;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import androidx.annotation.RequiresApi;
import com.acse.ottn.util.HelpShopAppUtil;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.igexin.assist.util.AssistUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class b5 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1879a = "isHuawei";
    public static final String b = "isXiaomi";
    public static final String c = "isOppo";
    public static final String d = "isVivo";
    public static final String e = "isMeizu";
    public static final String f = "isSamsung";
    public static final String g = "isLetv";
    public static final String h = "isSmartisan";
    public static volatile b5 i;

    public static b5 a() {
        if (i == null) {
            synchronized (b5.class) {
                try {
                    if (i == null) {
                        i = new b5();
                    }
                } finally {
                }
            }
        }
        return i;
    }

    public boolean b(String str) {
        if ("".equals(str)) {
            return true;
        }
        String b2 = n4.b();
        if ("xiaomi".equals(b2) || "redmi".equals(b2) || "blackshark".equals(b2)) {
            return Build.VERSION.SDK_INT >= 36 ? n3.a().a("open_battery_white") : a(str);
        }
        if ("samsung".equals(b2)) {
            PowerManager powerManager = (PowerManager) HelpShopAppUtil.getContext().getSystemService("power");
            if (powerManager != null) {
                return powerManager.isIgnoringBatteryOptimizations(str);
            }
        } else if (AssistUtils.BRAND_OPPO.equals(b2) || "realme".equals(b2) || "oneplus".equals(b2)) {
            boolean a2 = n3.a().a("open_battery_white");
            PowerManager powerManager2 = (PowerManager) HelpShopAppUtil.getContext().getSystemService("power");
            if (powerManager2 != null) {
                return powerManager2.isIgnoringBatteryOptimizations(str) || a2;
            }
        }
        return n3.a().a("open_battery_white");
    }

    @RequiresApi(api = 19)
    public boolean a(String str) {
        AppOpsManager appOpsManager = (AppOpsManager) HelpShopAppUtil.getContext().getSystemService("appops");
        try {
            Class<?> cls = appOpsManager.getClass();
            Class cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, 10021, Integer.valueOf(Process.myUid()), str)).intValue() == 0;
        } catch (Exception unused) {
            return true;
        }
    }

    public void a(Activity activity, String str) {
        String b2 = n4.b();
        if (n3.a() != null) {
            n3.a().b(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, str);
            n3 a2 = n3.a();
            Boolean bool = Boolean.TRUE;
            a2.a("battery_white", bool);
            n3.a().a("open_battery_white", bool);
        }
        if (o1.c().e()) {
            if (!n3.a().a("open_battery_white_size")) {
                n3.a().a("open_battery_white_size", Boolean.TRUE);
                n3.a().a("open_battery_white", Boolean.FALSE);
            } else {
                q2.b().a("no_find_auto_start");
                n3.a().a("open_battery_white", Boolean.TRUE);
            }
            if (AssistUtils.BRAND_HON.equals(b2) && Build.VERSION.SDK_INT >= 36) {
                s1.b(activity);
                return;
            } else {
                s1.a(activity);
                return;
            }
        }
        if (AssistUtils.BRAND_VIVO.equals(b2)) {
            z4.b(activity);
            return;
        }
        if (!AssistUtils.BRAND_OPPO.equals(b2) && !"realme".equals(b2)) {
            if ("samsung".equals(b2)) {
                try {
                    Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                    intent.setData(Uri.parse("package:" + str));
                    activity.startActivityForResult(intent, 10013);
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            }
            if (!"xiaomi".equals(b2) && !"redmi".equals(b2) && !"blackshark".equals(b2)) {
                if ("oneplus".equals(b2)) {
                    Intent intent2 = new Intent();
                    intent2.addFlags(268435456);
                    intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.fromParts("package", str, null));
                    activity.startActivityForResult(intent2, 10013);
                    return;
                }
                h2.b("WhiteListPermission", "current phone is no open battery white");
                n3.a().a("open_battery_white", Boolean.TRUE);
                return;
            }
            if (n3.a() != null) {
                n3.a().b("OpenPermissionName", "后台弹出界面");
            }
            p2.b(activity);
            return;
        }
        h3.a(activity);
    }

    public boolean b() {
        if (!AssistUtils.BRAND_VIVO.equals(n4.b())) {
            return false;
        }
        PowerManager powerManager = (PowerManager) HelpShopAppUtil.getContext().getSystemService("power");
        return n3.a().e("battery_hignt_size").equals("2") || (powerManager != null ? powerManager.isIgnoringBatteryOptimizations(HelpShopAppUtil.getContext().getPackageName()) : false);
    }
}
