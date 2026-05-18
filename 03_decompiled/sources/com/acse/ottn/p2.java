package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.annotation.SuppressLint;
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
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.RequiresApi;
import com.acse.ottn.n0;
import com.acse.ottn.util.HelpShopAppUtil;
import com.igexin.assist.control.xiaomi.XmSystemUtils;
import com.igexin.sdk.PushConsts;
import java.util.TimerTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class p2 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2095a = "acse_MiuiUtils";
    public static boolean b = false;
    public static TimerTask c;
    public static AccessibilityNodeInfo d;

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2098a;

        public c(AccessibilityService accessibilityService) {
            this.f2098a = accessibilityService;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.acse.ottn.b.c().e(this.f2098a);
        }
    }

    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityNodeInfo f2099a;

        public d(AccessibilityNodeInfo accessibilityNodeInfo) {
            this.f2099a = accessibilityNodeInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            n3.a().a("auto_start_button", Boolean.TRUE);
            com.acse.ottn.b.c().g(this.f2099a);
        }
    }

    public class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2100a;

        public e(AccessibilityService accessibilityService) {
            this.f2100a = accessibilityService;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.acse.ottn.b.c().e(this.f2100a);
        }
    }

    public static int b() {
        String a2 = r3.a(XmSystemUtils.KEY_VERSION_MIUI);
        if (a2 == null) {
            return -1;
        }
        try {
            return Integer.parseInt(a2.substring(1));
        } catch (Exception e2) {
            h2.b(f2095a, "get miui version code error, version : " + a2);
            h2.b(f2095a, Log.getStackTraceString(e2));
            return -1;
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
            h2.b(f2095a, "Intent is not available!");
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
            h2.b(f2095a, "Intent is not available!");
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
            h2.b(f2095a, "Intent is not available!");
            return;
        }
        try {
            activity.startActivityForResult(intent2, i);
        } catch (Exception unused2) {
            l0.b(true);
        }
    }

    @SuppressLint({"NewApi"})
    public static void f(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        }
        a(rootInActiveWindow, "str");
    }

    public static void g(AccessibilityService accessibilityService) {
        d = null;
        com.acse.ottn.b.c().a(500L);
        AccessibilityNodeInfo j = com.acse.ottn.b.c().j(accessibilityService, "安全");
        if (j != null) {
            com.acse.ottn.b.c().g(j);
        }
        c = n0.a().b(t0.b().b(3000), t0.b().b(500), new g(accessibilityService));
    }

    @SuppressLint({"NewApi"})
    public static void h(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        }
        a(rootInActiveWindow);
    }

    @RequiresApi(api = 16)
    public static void i(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "允许系统唤醒");
        AccessibilityNodeInfo g3 = com.acse.ottn.b.c().g(accessibilityService, "允许被其他应用唤醒");
        int i = 0;
        if (g2 != null && g2.getParent() != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= g2.getParent().getChildCount()) {
                    break;
                }
                if (g2.getParent().getChild(i2) == null || !"android.widget.CheckBox".equals(g2.getParent().getChild(i2).getClassName())) {
                    i2++;
                } else if (!g2.getParent().getChild(i2).isChecked()) {
                    com.acse.ottn.b.c().g(g2);
                }
            }
        }
        if (g3 != null && g3.getParent() != null) {
            while (true) {
                if (i >= g3.getParent().getChildCount()) {
                    break;
                }
                if (g3.getParent().getChild(i) == null || !"android.widget.CheckBox".equals(g3.getParent().getChild(i).getClassName())) {
                    i++;
                } else if (!g3.getParent().getChild(i).isChecked()) {
                    com.acse.ottn.b.c().g(g3);
                }
            }
        }
        com.acse.ottn.b.c().e(accessibilityService);
        com.acse.ottn.b.c().a(t0.b().b(200));
        com.acse.ottn.b.c().e(accessibilityService);
        l0.c(true);
    }

    @RequiresApi(api = 16)
    public static void j(AccessibilityService accessibilityService) {
        String b2 = o1.c().b();
        h2.a(f2095a, b2);
        d = null;
        com.acse.ottn.b.c().a(t0.b().b(200));
        c = n0.a().b(t0.b().b(20000), t0.b().b(1000), new a(accessibilityService, b2));
    }

    public static void k(AccessibilityService accessibilityService) {
        h(accessibilityService);
    }

    public static void l(AccessibilityService accessibilityService) {
        com.acse.ottn.b.c().a(500L);
        AccessibilityNodeInfo j = com.acse.ottn.b.c().j(accessibilityService, "个性化广告推荐");
        if (j != null) {
            com.acse.ottn.b.c().g(j);
        }
        com.acse.ottn.b.c().e(accessibilityService);
        com.acse.ottn.b.c().a(200L);
        com.acse.ottn.b.c().e(accessibilityService);
        com.acse.ottn.b.c().a(200L);
        com.acse.ottn.b.c().e(accessibilityService);
        com.acse.ottn.b.c().a(200L);
        com.acse.ottn.b.c().e(accessibilityService);
    }

    public static void m(AccessibilityService accessibilityService) {
        d = null;
        c = n0.a().b(t0.b().b(3000), t0.b().b(500), new f(accessibilityService));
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
        } catch (Exception e2) {
            h2.b(f2095a, Log.getStackTraceString(e2));
            return false;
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
            h2.b(f2095a, "intent is not available!");
        }
    }

    public static void c(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo j = com.acse.ottn.b.c().j(accessibilityService, "确定");
        AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(accessibilityService, "知道了");
        if (j != null) {
            n3.a().a("auto_start_button", Boolean.TRUE);
            com.acse.ottn.b.c().a(t0.b().b(200));
            com.acse.ottn.b.c().g(j);
            com.acse.ottn.b.c().a(t0.b().b(500));
            com.acse.ottn.b.c().e(accessibilityService);
        } else if (j2 != null) {
            new Handler(Looper.getMainLooper()).postDelayed(new d(j2), 100L);
            new Handler(Looper.getMainLooper()).postDelayed(new e(accessibilityService), 500L);
        }
        l0.c(true);
    }

    @RequiresApi(api = 16)
    public static void d(AccessibilityService accessibilityService) {
        d = null;
        com.acse.ottn.b.c().a(500L);
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "其他权限");
        if (g2 != null) {
            h2.a("samonp-->", "appNodeInfo is not null=");
            com.acse.ottn.b.c().g(g2);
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
        String e2 = n3.a().e("OpenPermissionName");
        h2.a("samonp-->", "找到了悬浮窗=" + e2);
        if (e2.equals("定位")) {
            return;
        }
        c = n0.a().b(t0.b().b(6000), t0.b().b(500), new b(e2, accessibilityService));
    }

    public static void a(Activity activity, int i) {
        int b2 = b();
        if (b2 == 5) {
            b(activity, i);
            return;
        }
        if (b2 == 6) {
            c(activity, i);
            return;
        }
        if (b2 == 7) {
            d(activity, i);
            return;
        }
        if (b2 == 8) {
            e(activity, i);
            return;
        }
        h2.b(f2095a, "this is a special MIUI rom version, its version code " + b2);
    }

    public class f implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2101a;

        public f(AccessibilityService accessibilityService) {
            this.f2101a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(this.f2101a, "隐私与安全");
            if (j2 == null) {
                com.acse.ottn.b.c().a(this.f2101a, n4.c(HelpShopAppUtil.getContext()) / 3, ((n4.b(HelpShopAppUtil.getContext()) * 2) / 3) + 300, (n4.c(HelpShopAppUtil.getContext()) / 3) + 100, n4.b(HelpShopAppUtil.getContext()) / 3, 300);
                return;
            }
            h2.a("samon-->111=", "333");
            com.acse.ottn.b.c().g(j2);
            n3.a().a("oaid_permission", Boolean.TRUE);
            TimerTask timerTask = p2.c;
            if (timerTask != null) {
                timerTask.cancel();
                p2.c = null;
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            p2.c = null;
        }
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
        public final /* synthetic */ AccessibilityService f2096a;
        public final /* synthetic */ String b;

        public a(AccessibilityService accessibilityService, String str) {
            this.f2096a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2096a, this.b);
                if (g == null) {
                    if (HelpShopAppUtil.getContext() == null) {
                        return;
                    }
                    h2.a("samonp-->", "开始滑动");
                    if (p2.d == null) {
                        p2.h(this.f2096a);
                        return;
                    } else {
                        com.acse.ottn.b.c().b(p2.d);
                        return;
                    }
                }
                TimerTask timerTask = p2.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    p2.c = null;
                }
                h2.a(p2.f2095a, "找到了");
                n3.a().a("battery_white", Boolean.TRUE);
                com.acse.ottn.b.c().g(g);
                if ("samsung".equals(n4.b())) {
                    com.acse.ottn.b.c().a(t0.b().b(100));
                    com.acse.ottn.b.c().e(this.f2096a);
                }
            } catch (Exception e) {
                h2.a(p2.f2095a, "e =" + e.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            p2.c = null;
        }
    }

    public class g implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2102a;

        public g(AccessibilityService accessibilityService) {
            this.f2102a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(this.f2102a, "更多安全设置");
            if (j2 == null) {
                com.acse.ottn.b.c().a(this.f2102a, n4.c(HelpShopAppUtil.getContext()) / 3, ((n4.b(HelpShopAppUtil.getContext()) * 2) / 3) + 300, (n4.c(HelpShopAppUtil.getContext()) / 3) + 100, n4.b(HelpShopAppUtil.getContext()) / 3, 300);
                return;
            }
            h2.a("samon-->111=", "333");
            com.acse.ottn.b.c().g(j2);
            com.acse.ottn.b.c().a(500L);
            AccessibilityNodeInfo j3 = com.acse.ottn.b.c().j(this.f2102a, "广告服务");
            if (j3 != null) {
                com.acse.ottn.b.c().g(j3);
                n3.a().a("oaid_permission", Boolean.TRUE);
                TimerTask timerTask = p2.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    p2.c = null;
                }
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            p2.c = null;
        }
    }

    public static boolean a(Intent intent, Activity activity) {
        return (intent == null || activity == null || activity.getPackageManager().queryIntentActivities(intent, 65536).size() <= 0) ? false : true;
    }

    @RequiresApi(api = 16)
    public static void a(String str, AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, str);
        if (g2 == null || g2.getParent() == null) {
            return;
        }
        for (int i = 0; i < g2.getParent().getChildCount(); i++) {
            if (g2.getParent().getChild(i) != null && "android.widget.CheckBox".equals(g2.getParent().getChild(i).getClassName())) {
                if (!g2.getParent().getChild(i).isChecked()) {
                    com.acse.ottn.b.c().g(g2.getParent().getChild(i));
                }
                l0.b(true);
                return;
            }
        }
    }

    @RequiresApi(api = 16)
    public static void e(AccessibilityService accessibilityService) {
        TimerTask timerTask = c;
        if (timerTask != null) {
            timerTask.cancel();
            c = null;
        }
        com.acse.ottn.b.c().a(500L);
        AccessibilityNodeInfo h = com.acse.ottn.b.c().h(accessibilityService, "允许显示在其他应用的上层");
        h2.a("samonp-->", "---------------------");
        h(accessibilityService);
        if (h == null) {
            h2.a("samonp-->", "没有找到了=允许显示在其他应用的上层");
            AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "显示在其他应用的上层");
            AccessibilityNodeInfo g3 = com.acse.ottn.b.c().g(accessibilityService, "允许此应用显示在您当前使用的其他应用的上层。此应用将能得知您点按的位置或更改屏幕上显示的内容。");
            if (g3 == null || g2 == null) {
                return;
            }
            Rect rect = new Rect();
            g2.getBoundsInScreen(rect);
            Rect rect2 = new Rect();
            g3.getBoundsInScreen(rect2);
            int i = rect.right / 2;
            int i2 = rect2.top;
            int i3 = rect.bottom;
            int i4 = ((i2 - i3) / 2) + i3;
            h2.a("samonp-->", "x= " + i + "   y = " + i4);
            com.acse.ottn.b.c().a(accessibilityService, i, i4);
            h2.a(f2095a, "点击了");
        } else {
            h2.a("samonp-->", "找到了=允许显示在其他应用的上层");
            com.acse.ottn.b.c().g(h);
        }
        com.acse.ottn.b.c().a(300L);
        com.acse.ottn.b.c().e(accessibilityService);
        if (Build.VERSION.SDK_INT >= 30) {
            com.acse.ottn.b.c().e(accessibilityService);
        }
    }

    public static void c(Activity activity) {
        a(activity);
    }

    @RequiresApi(api = 16)
    public static void b(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "自启动");
        if (g2 == null) {
            return;
        }
        com.acse.ottn.b.c().g(g2);
        com.acse.ottn.b.c().a(t0.b().b(300));
        a("允许系统唤醒", accessibilityService);
        com.acse.ottn.b.c().e(accessibilityService);
        n3.a().a("battery_white", Boolean.FALSE);
        com.acse.ottn.b.c().e(accessibilityService);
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
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @RequiresApi(api = 16)
    public static void b(String str, AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, str);
        if (g2 == null || g2.getParent() == null) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= g2.getParent().getChildCount()) {
                break;
            }
            if (g2.getParent().getChild(i) == null || !"android.widget.CheckBox".equals(g2.getParent().getChild(i).getClassName())) {
                i++;
            } else if (!g2.getParent().getChild(i).isChecked()) {
                com.acse.ottn.b.c().g(g2.getParent().getChild(i));
                com.acse.ottn.b.c().a(t0.b().b(100));
                c(accessibilityService);
                return;
            }
        }
        if (!n3.a().a("auto_start_button")) {
            com.acse.ottn.b.c().g(g2);
            c(accessibilityService);
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new c(accessibilityService), 500L);
        }
    }

    public class b implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2097a;
        public final /* synthetic */ AccessibilityService b;

        public b(String str, AccessibilityService accessibilityService) {
            this.f2097a = str;
            this.b = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            h2.a("samon-->", "clickHouTaiShowPage倒计时 =" + this.f2097a);
            try {
                if (this.f2097a == null) {
                    return;
                }
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.b, this.f2097a);
                if (g == null) {
                    h2.a("samonp-->", "appNodeInfo is null");
                    if (HelpShopAppUtil.getContext() == null) {
                        return;
                    }
                    h2.a("samonp-->", "开始滑动");
                    p2.h(this.b);
                    if (p2.d != null) {
                        com.acse.ottn.b.c().b(p2.d);
                        return;
                    }
                    return;
                }
                h2.a("samonp-->", "appNodeInfo is not null");
                TimerTask timerTask = p2.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    p2.c = null;
                }
                h2.a(p2.f2095a, "找到了");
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
                h2.a(p2.f2095a, "e =" + e.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            p2.c = null;
        }
    }

    @SuppressLint({"NewApi"})
    public static void a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo != null) {
            for (int i = 0; i < accessibilityNodeInfo.getChildCount(); i++) {
                h2.a("samonp-->", accessibilityNodeInfo.getChild(i).toString());
                if (accessibilityNodeInfo.getChild(i) != null && ("android.widget.ListView".equals(accessibilityNodeInfo.getChild(i).getClassName()) || "androidx.recyclerview.widget.RecyclerView".equals(accessibilityNodeInfo.getChild(i).getClassName()))) {
                    d = accessibilityNodeInfo.getChild(i);
                    return;
                } else {
                    if (accessibilityNodeInfo.getChild(i) != null) {
                        a(accessibilityNodeInfo.getChild(i));
                    }
                }
            }
        }
    }

    @SuppressLint({"NewApi"})
    public static void a(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        if (accessibilityNodeInfo == null || accessibilityNodeInfo.getChildCount() != 0) {
            if (accessibilityNodeInfo != null) {
                for (int i = 0; i < accessibilityNodeInfo.getChildCount(); i++) {
                    try {
                        if (accessibilityNodeInfo.getChild(i) != null) {
                            a(accessibilityNodeInfo.getChild(i), str);
                        }
                    } catch (Throwable th) {
                        h2.a(f2095a, th.getMessage());
                    }
                }
                return;
            }
            return;
        }
        h2.a("samon-->", accessibilityNodeInfo.toString());
        if (!TextUtils.isEmpty(accessibilityNodeInfo.getText())) {
            String trim = accessibilityNodeInfo.getText().toString().trim();
            h2.a("samon-->content=", trim);
            if (trim.equals(str)) {
                d = accessibilityNodeInfo;
                h2.a("samon-->111=", "1111");
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(accessibilityNodeInfo.getContentDescription())) {
            return;
        }
        String charSequence = accessibilityNodeInfo.getContentDescription().toString();
        h2.a("samon-->ContentDescription=", charSequence);
        if (charSequence.equals(str)) {
            d = accessibilityNodeInfo;
            h2.a("samon-->111=", "2222");
        }
    }
}
