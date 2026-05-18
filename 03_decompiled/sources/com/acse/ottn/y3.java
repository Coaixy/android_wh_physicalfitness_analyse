package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.RequiresApi;
import com.acse.ottn.n0;
import com.acse.ottn.service.ShopHelperService;
import com.acse.ottn.util.HelpShopAppUtil;
import com.igexin.assist.control.xiaomi.XmSystemUtils;
import com.igexin.sdk.PushConsts;
import java.util.TimerTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class y3 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2276a = "acse_SamsungUtils";
    public static boolean b = false;
    public static TimerTask c;

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityNodeInfo f2279a;

        public c(AccessibilityNodeInfo accessibilityNodeInfo) {
            this.f2279a = accessibilityNodeInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.acse.ottn.b.c().g(this.f2279a);
        }
    }

    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2280a;

        public d(AccessibilityService accessibilityService) {
            this.f2280a = accessibilityService;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.acse.ottn.b.c().e(this.f2280a);
        }
    }

    public static int a() {
        String a2 = r3.a(XmSystemUtils.KEY_VERSION_MIUI);
        if (a2 == null) {
            return -1;
        }
        try {
            return Integer.parseInt(a2.substring(1));
        } catch (Exception e) {
            h2.b(f2276a, "get miui version code error, version : " + a2);
            h2.b(f2276a, Log.getStackTraceString(e));
            return -1;
        }
    }

    public static void b(Activity activity, int i) {
        if ("".equals(l0.w)) {
            return;
        }
        String str = l0.w;
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", str, null));
        intent.setFlags(268435456);
        if (a(intent, activity)) {
            activity.startActivityForResult(intent, i);
        } else {
            h2.b(f2276a, "intent is not available!");
        }
    }

    public static void c(Activity activity, int i) {
        if ("".equals(l0.w)) {
            return;
        }
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        intent.putExtra("extra_pkgname", l0.w);
        intent.setFlags(268435456);
        if (a(intent, activity)) {
            activity.startActivityForResult(intent, i);
        } else {
            h2.b(f2276a, "Intent is not available!");
        }
    }

    public static void d(Activity activity, int i) {
        if ("".equals(l0.w)) {
            return;
        }
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
        intent.putExtra("extra_pkgname", l0.w);
        intent.setFlags(268435456);
        if (a(intent, activity)) {
            activity.startActivityForResult(intent, i);
        } else {
            h2.b(f2276a, "Intent is not available!");
        }
    }

    public static void e(Activity activity, int i) {
        if ("".equals(l0.w)) {
            return;
        }
        n3.a().a("battery_white", Boolean.TRUE);
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
        intent.putExtra("extra_pkgname", l0.w);
        intent.setFlags(268435456);
        if (a(intent, activity)) {
            try {
                activity.startActivityForResult(intent, i);
                return;
            } catch (Exception unused) {
                l0.b(true);
                return;
            }
        }
        Intent intent2 = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent2.setPackage("com.miui.securitycenter");
        intent2.putExtra("extra_pkgname", l0.w);
        intent2.setFlags(268435456);
        if (!a(intent2, activity)) {
            h2.b(f2276a, "Intent is not available!");
            return;
        }
        try {
            activity.startActivityForResult(intent2, i);
        } catch (Exception unused2) {
            l0.b(true);
        }
    }

    public static boolean a(Context context) {
        return a(context, 24);
    }

    @TargetApi(19)
    public static boolean a(Context context, int i) {
        if ("".equals(l0.w)) {
            return false;
        }
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            Class cls = Integer.TYPE;
            return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class).invoke(appOpsManager, Integer.valueOf(i), Integer.valueOf(Binder.getCallingUid()), l0.w)).intValue() == 0;
        } catch (Exception e) {
            h2.b(f2276a, Log.getStackTraceString(e));
            return false;
        }
    }

    @RequiresApi(api = 16)
    public static void c(AccessibilityService accessibilityService) {
        com.acse.ottn.b.c().a(200L);
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(accessibilityService, "允许显示在其他应用的上层");
        if (g == null) {
            AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "显示在其他应用的上层");
            AccessibilityNodeInfo g3 = com.acse.ottn.b.c().g(accessibilityService, "允许此应用显示在您当前使用的其他应用的上层。此应用将能得知您点按的位置或更改屏幕上显示的内容。");
            Rect rect = new Rect();
            g2.getBoundsInScreen(rect);
            Rect rect2 = new Rect();
            g3.getBoundsInScreen(rect2);
            int i = rect.right / 2;
            int i2 = rect2.top;
            int i3 = rect.bottom;
            com.acse.ottn.b.c().a(accessibilityService, i, ((i2 - i3) / 2) + i3);
            h2.a(f2276a, "点击了");
        } else {
            com.acse.ottn.b.c().g(g);
        }
        com.acse.ottn.b.c().a(300L);
        com.acse.ottn.b.c().e(accessibilityService);
        if (Build.VERSION.SDK_INT >= 30) {
            com.acse.ottn.b.c().e(accessibilityService);
        }
    }

    @RequiresApi(api = 16)
    public static void d(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(accessibilityService, "允许系统唤醒");
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "允许被其他应用唤醒");
        int i = 0;
        if (g != null && g.getParent() != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= g.getParent().getChildCount()) {
                    break;
                }
                if (g.getParent().getChild(i2) == null || !"android.widget.CheckBox".equals(g.getParent().getChild(i2).getClassName())) {
                    i2++;
                } else if (!g.getParent().getChild(i2).isChecked()) {
                    com.acse.ottn.b.c().g(g);
                }
            }
        }
        if (g2 != null && g2.getParent() != null) {
            while (true) {
                if (i >= g2.getParent().getChildCount()) {
                    break;
                }
                if (g2.getParent().getChild(i) == null || !"android.widget.CheckBox".equals(g2.getParent().getChild(i).getClassName())) {
                    i++;
                } else if (!g2.getParent().getChild(i).isChecked()) {
                    com.acse.ottn.b.c().g(g2);
                }
            }
        }
        com.acse.ottn.b.c().e(accessibilityService);
        com.acse.ottn.b.c().a(t0.b().b(200));
        com.acse.ottn.b.c().e(accessibilityService);
        l0.c(true);
    }

    public static void b(Activity activity) {
        if ("".equals(l0.w)) {
            return;
        }
        try {
            Intent intent = new Intent();
            ComponentName componentName = new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
            intent.putExtra("extra_pkgname", l0.w);
            intent.setComponent(componentName);
            intent.addFlags(268435456);
            n3.a().a("battery_white", Boolean.TRUE);
            activity.startActivityForResult(intent, 10013);
        } catch (Exception unused) {
            l0.b(true);
        }
    }

    public class a implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2277a;
        public final /* synthetic */ String b;

        public a(AccessibilityService accessibilityService, String str) {
            this.f2277a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            h2.a("samon-->", "openMiuiFlowWindowPermission倒计时");
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2277a, this.b);
                if (g != null) {
                    TimerTask timerTask = y3.c;
                    if (timerTask != null) {
                        timerTask.cancel();
                        y3.c = null;
                    }
                    h2.a(y3.f2276a, "找到了");
                    n3.a().a("battery_white", Boolean.TRUE);
                    if (Settings.canDrawOverlays(HelpShopAppUtil.getContext())) {
                        return;
                    }
                    com.acse.ottn.b.c().g(g);
                    com.acse.ottn.b.c().a(t0.b().b(200));
                    com.acse.ottn.b.c().e(this.f2277a);
                }
            } catch (Exception e) {
                h2.a(y3.f2276a, "e =" + e.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            if (y3.c != null) {
                y3.c = null;
            }
        }
    }

    public static void a(Activity activity, int i) {
        int a2 = a();
        if (a2 == 5) {
            b(activity, i);
            return;
        }
        if (a2 == 6) {
            c(activity, i);
            return;
        }
        if (a2 == 7) {
            d(activity, i);
            return;
        }
        if (a2 == 8) {
            e(activity, i);
            return;
        }
        h2.b(f2276a, "this is a special MIUI rom version, its version code " + a2);
    }

    public static boolean a(Intent intent, Activity activity) {
        return (intent == null || activity == null || activity.getPackageManager().queryIntentActivities(intent, 65536).size() <= 0) ? false : true;
    }

    @RequiresApi(api = 16)
    public static void e(AccessibilityService accessibilityService) {
        String b2 = o1.c().b();
        h2.a(f2276a, b2);
        com.acse.ottn.b.c().a(t0.b().b(200));
        c = n0.a().b(t0.b().b(30000), t0.b().b(600), new a(accessibilityService, b2));
    }

    @RequiresApi(api = 16)
    public static void a(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(accessibilityService, "自启动");
        if (g == null) {
            return;
        }
        com.acse.ottn.b.c().g(g);
        com.acse.ottn.b.c().a(t0.b().b(300));
        a("允许系统唤醒", accessibilityService);
        com.acse.ottn.b.c().e(accessibilityService);
        n3.a().a("battery_white", Boolean.FALSE);
        com.acse.ottn.b.c().e(accessibilityService);
    }

    @RequiresApi(api = 16)
    public static void b(AccessibilityService accessibilityService) {
        com.acse.ottn.b.c().a(500L);
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(accessibilityService, "其他权限");
        if (g != null) {
            h2.a("samonp-->", "appNodeInfo is not null=");
            com.acse.ottn.b.c().g(g);
            n3 a2 = n3.a();
            Boolean bool = Boolean.TRUE;
            a2.a("battery_white", bool);
            n3.a().a("is_pengpai", bool);
            return;
        }
        TimerTask timerTask = c;
        if (timerTask != null) {
            timerTask.cancel();
            c = null;
        }
        String e = n3.a().e("OpenPermissionName");
        h2.a("samonp-->", "找到了悬浮窗=" + e);
        if (e.equals("定位")) {
            return;
        }
        c = n0.a().b(t0.b().b(6000), t0.b().b(600), new b(e, accessibilityService));
    }

    @RequiresApi(api = 16)
    public static void a(String str, AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(accessibilityService, str);
        if (g == null || g.getParent() == null) {
            return;
        }
        for (int i = 0; i < g.getParent().getChildCount(); i++) {
            if (g.getParent().getChild(i) != null && "android.widget.CheckBox".equals(g.getParent().getChild(i).getClassName())) {
                if (!g.getParent().getChild(i).isChecked()) {
                    com.acse.ottn.b.c().g(g.getParent().getChild(i));
                }
                l0.b(true);
                return;
            }
        }
    }

    public static void c(Activity activity) {
        a(activity);
    }

    @RequiresApi(api = 16)
    public static void b(String str, AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(accessibilityService, str);
        if (g == null || g.getParent() == null) {
            return;
        }
        for (int i = 0; i < g.getParent().getChildCount(); i++) {
            if (g.getParent().getChild(i) != null && "android.widget.CheckBox".equals(g.getParent().getChild(i).getClassName())) {
                h2.a("samon-->", "android.widget.CheckBox=" + g.getParent().getChild(i).toString());
                if (g.getParent().getChild(i).isChecked()) {
                    return;
                }
                com.acse.ottn.b.c().g(g.getParent().getChild(i));
                com.acse.ottn.b.c().a(t0.b().b(100));
                AccessibilityNodeInfo j = com.acse.ottn.b.c().j(ShopHelperService.mService, "确定");
                AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(ShopHelperService.mService, "知道了");
                if (j != null) {
                    com.acse.ottn.b.c().a(t0.b().b(200));
                    com.acse.ottn.b.c().g(j);
                    com.acse.ottn.b.c().a(t0.b().b(500));
                    com.acse.ottn.b.c().e(accessibilityService);
                } else if (j2 != null) {
                    new Handler(Looper.getMainLooper()).postDelayed(new c(j2), 100L);
                    new Handler(Looper.getMainLooper()).postDelayed(new d(accessibilityService), 500L);
                }
                l0.c(true);
                return;
            }
        }
    }

    public static void a(Activity activity) {
        if ("".equals(l0.w)) {
            return;
        }
        n3 a2 = n3.a();
        Boolean bool = Boolean.TRUE;
        a2.a("battery_white", bool);
        n3.a().a("background_battery_hignt", bool);
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", l0.w, null));
        try {
            activity.startActivityForResult(intent, PushConsts.ACTION_POPUP_SHOW);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public class b implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2278a;
        public final /* synthetic */ AccessibilityService b;

        public b(String str, AccessibilityService accessibilityService) {
            this.f2278a = str;
            this.b = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            h2.a("samon-->", "clickHouTaiShowPage倒计时 =" + this.f2278a);
            try {
                if (this.f2278a == null) {
                    return;
                }
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.b, this.f2278a);
                if (g == null) {
                    h2.a("samonp-->", "appNodeInfo is null");
                    if (HelpShopAppUtil.getContext() == null) {
                        return;
                    }
                    com.acse.ottn.b.c().a(this.b, n4.c(HelpShopAppUtil.getContext()) / 3, ((n4.b(HelpShopAppUtil.getContext()) * 2) / 3) + 300, (n4.c(HelpShopAppUtil.getContext()) / 3) + 100, n4.b(HelpShopAppUtil.getContext()) / 3, 500);
                    return;
                }
                h2.a("samonp-->", "appNodeInfo is not null");
                TimerTask timerTask = y3.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    y3.c = null;
                }
                h2.a(y3.f2276a, "找到了");
                com.acse.ottn.b.c().g(g);
                n3.a().a("battery_white", Boolean.FALSE);
                com.acse.ottn.b.c().a(t0.b().b(500));
                AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(this.b, "始终允许");
                AccessibilityNodeInfo j3 = com.acse.ottn.b.c().j(this.b, "允许");
                if (j2 != null) {
                    h2.a("samonp-->", "appinfo is not null");
                    com.acse.ottn.b.c().g(j2);
                    com.acse.ottn.b.c().a(t0.b().b(200));
                    com.acse.ottn.b.c().e(this.b);
                } else if (j3 != null) {
                    com.acse.ottn.b.c().g(j3);
                    com.acse.ottn.b.c().a(t0.b().b(200));
                    com.acse.ottn.b.c().e(this.b);
                    h2.a("samonp-->", "appinfo1 is not null");
                }
                if (n3.a().a("is_pengpai")) {
                    com.acse.ottn.b.c().e(this.b);
                    com.acse.ottn.b.c().a(t0.b().b(100));
                    com.acse.ottn.b.c().e(this.b);
                }
            } catch (Exception e) {
                h2.a(y3.f2276a, "e =" + e.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            y3.c = null;
        }
    }
}
