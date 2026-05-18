package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.RequiresApi;
import com.acse.ottn.n0;
import com.acse.ottn.service.ShopHelperService;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.TimerTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class x2 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2266a = "NubiaUtils";
    public static TimerTask b;
    public static AccessibilityNodeInfo c;

    public static void c(ShopHelperService shopHelperService) {
        b = n0.a().b(1000, 100, new d(shopHelperService));
    }

    @RequiresApi(api = 16)
    public static void d(ShopHelperService shopHelperService) {
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(shopHelperService, "耗电管理");
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(shopHelperService, "耗电保护");
        if (g == null && g2 == null) {
            return;
        }
        if (n3.a() != null) {
            n3.a().a("battery_white", Boolean.TRUE);
        }
        if (g != null) {
            com.acse.ottn.b.c().g(g);
        } else {
            com.acse.ottn.b.c().g(g2);
        }
        b = n0.a().b(1500, 200, new c(shopHelperService));
    }

    @RequiresApi(api = 16)
    public static void e(ShopHelperService shopHelperService) {
        if (com.acse.ottn.b.c().a()) {
            h2.a(f2266a, "悬浮窗权限已开启");
            return;
        }
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(shopHelperService, "允许显示在其他应用的上层");
        if (g == null) {
            return;
        }
        com.acse.ottn.b.c().g(g);
        com.acse.ottn.b.c().e(shopHelperService);
        if (Build.VERSION.SDK_INT >= 30) {
            com.acse.ottn.b.c().e(shopHelperService);
        }
    }

    @SuppressLint({"NewApi"})
    public static void f(ShopHelperService shopHelperService) {
        a(shopHelperService.getRootInActiveWindow());
    }

    public static void g(ShopHelperService shopHelperService) {
        if (com.acse.ottn.b.c().a()) {
            h2.a(f2266a, "悬浮窗权限已开启");
        } else {
            b = n0.a().b(20000, 100, new b(shopHelperService, o1.c().b()));
        }
    }

    @RequiresApi(api = 16)
    public static void h(ShopHelperService shopHelperService) {
        if (com.acse.ottn.b.c().a()) {
            h2.a(f2266a, "悬浮窗权限已开启");
        } else {
            b = n0.a().b(20000, 100, new a(shopHelperService, o1.c().b()));
        }
    }

    public static boolean a(Context context) {
        return a(context, 24);
    }

    @TargetApi(19)
    public static boolean a(Context context, int i) {
        if ("".equals(l0.w)) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            Class cls = Integer.TYPE;
            return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class).invoke(appOpsManager, Integer.valueOf(i), Integer.valueOf(Binder.getCallingUid()), l0.w)).intValue() == 0;
        } catch (Exception e) {
            h2.b(f2266a, Log.getStackTraceString(e));
            return false;
        }
    }

    public class d implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ShopHelperService f2270a;

        public d(ShopHelperService shopHelperService) {
            this.f2270a = shopHelperService;
        }

        @Override // com.acse.ottn.n0.d
        @RequiresApi(api = 16)
        public void a(long j) {
            AccessibilityNodeInfo a2 = com.acse.ottn.b.c().a((AccessibilityService) this.f2270a, "允许", true);
            if (a2 != null) {
                TimerTask timerTask = x2.b;
                if (timerTask != null) {
                    timerTask.cancel();
                    x2.b = null;
                }
                com.acse.ottn.b.c().g(a2);
                l0.b(true);
                com.acse.ottn.b.c().e(this.f2270a);
                com.acse.ottn.b.c().e(this.f2270a);
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            TimerTask timerTask = x2.b;
            if (timerTask != null) {
                timerTask.cancel();
                x2.b = null;
            }
            l0.b(true);
            com.acse.ottn.b.c().e(this.f2270a);
            com.acse.ottn.b.c().e(this.f2270a);
        }
    }

    public static void a(Activity activity, int i) {
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.sysfloatwindow.FloatWindowListActivity"));
            activity.startActivityForResult(intent, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public class a implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ShopHelperService f2267a;
        public final /* synthetic */ String b;

        public a(ShopHelperService shopHelperService, String str) {
            this.f2267a = shopHelperService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2267a, this.b);
                if (g == null) {
                    x2.f(this.f2267a);
                    if (x2.c == null) {
                        return;
                    }
                    com.acse.ottn.b.c().b(x2.c);
                    return;
                }
                TimerTask timerTask = x2.b;
                if (timerTask != null) {
                    timerTask.cancel();
                    x2.b = null;
                }
                h2.a(x2.f2266a, "找到了");
                com.acse.ottn.b.c().g(g);
                com.acse.ottn.b.c().e(this.f2267a);
            } catch (Exception e) {
                h2.a(x2.f2266a, "e =" + e.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            x2.b = null;
            h2.a(x2.f2266a, "结束了");
        }
    }

    public class b implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ShopHelperService f2268a;
        public final /* synthetic */ String b;

        public b(ShopHelperService shopHelperService, String str) {
            this.f2268a = shopHelperService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2268a, this.b);
                if (g == null) {
                    x2.f(this.f2268a);
                    if (x2.c == null) {
                        return;
                    }
                    com.acse.ottn.b.c().b(x2.c);
                    return;
                }
                TimerTask timerTask = x2.b;
                if (timerTask != null) {
                    timerTask.cancel();
                    x2.b = null;
                }
                h2.a(x2.f2266a, "找到了");
                com.acse.ottn.b.c().g(g);
                com.acse.ottn.b.c().e(this.f2268a);
            } catch (Exception e) {
                h2.a(x2.f2266a, "e =" + e.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            x2.b = null;
            h2.a(x2.f2266a, "结束了");
        }
    }

    public static void a(Activity activity) {
        if ("".equals(l0.w)) {
            return;
        }
        Intent intent = new Intent();
        try {
            try {
                intent.setFlags(268435456);
                intent.putExtra(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, l0.w);
                intent.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity"));
                activity.startActivityForResult(intent, 10013);
            } catch (Exception unused) {
                intent.setFlags(268435456);
                intent.putExtra("pkg_name", l0.w);
                intent.putExtra("app_name", o1.c().b());
                intent.putExtra("class_name", "com.welab.notificationdemo.MainActivity");
                intent.setComponent(new ComponentName("com.coloros.notificationmanager", "com.coloros.notificationmanager.AppDetailPreferenceActivity"));
                activity.startActivityForResult(intent, 10013);
            }
        } catch (Exception unused2) {
            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent2.setData(Uri.fromParts("package", l0.w, null));
            activity.startActivityForResult(intent2, 10013);
        }
    }

    public class c implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ShopHelperService f2269a;

        public c(ShopHelperService shopHelperService) {
            this.f2269a = shopHelperService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2269a, "允许完全后台行为");
            AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(this.f2269a, "允许后台运行");
            AccessibilityNodeInfo g3 = com.acse.ottn.b.c().g(this.f2269a, "允许应用自启动");
            if (g3 != null && g3.getParent() != null) {
                TimerTask timerTask = x2.b;
                if (timerTask != null) {
                    timerTask.cancel();
                    x2.b = null;
                }
                for (int i = 0; i < g3.getParent().getChildCount(); i++) {
                    if (g3.getParent().getChild(i) != null && "android.widget.Switch".equals(g3.getParent().getChild(i).getClassName()) && !g3.getParent().getChild(i).isChecked()) {
                        com.acse.ottn.b.c().g(g3);
                    }
                }
            }
            if (g == null || g.getParent() == null) {
                if (g2 != null) {
                    TimerTask timerTask2 = x2.b;
                    if (timerTask2 != null) {
                        timerTask2.cancel();
                        x2.b = null;
                    }
                    com.acse.ottn.b.c().g(g2);
                    x2.c(this.f2269a);
                    return;
                }
                return;
            }
            TimerTask timerTask3 = x2.b;
            if (timerTask3 != null) {
                timerTask3.cancel();
                x2.b = null;
            }
            for (int i2 = 0; i2 < g.getParent().getChildCount(); i2++) {
                if ("android.widget.Switch".equals(g.getParent().getChild(i2).getClassName()) && !g.getParent().getChild(i2).isChecked()) {
                    com.acse.ottn.b.c().g(g);
                }
            }
            x2.c(this.f2269a);
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            TimerTask timerTask = x2.b;
            if (timerTask != null) {
                timerTask.cancel();
                x2.b = null;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public static void a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo != null) {
            for (int i = 0; i < accessibilityNodeInfo.getChildCount(); i++) {
                if ("android.support.v7.widget.RecyclerView".equals(accessibilityNodeInfo.getChild(i).getClassName())) {
                    c = accessibilityNodeInfo.getChild(i);
                    return;
                } else {
                    if (accessibilityNodeInfo.getChild(i) != null) {
                        a(accessibilityNodeInfo.getChild(i));
                    }
                }
            }
        }
    }
}
