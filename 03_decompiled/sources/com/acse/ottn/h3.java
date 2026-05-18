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
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.RequiresApi;
import com.acse.ottn.n0;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.List;
import java.util.TimerTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class h3 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1998a = "OppoUtils";
    public static TimerTask c;
    public static Long b = 0L;
    public static AccessibilityNodeInfo d = null;

    public class f implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2005a;

        public f(AccessibilityService accessibilityService) {
            this.f2005a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
        }

        @Override // com.acse.ottn.n0.d
        @RequiresApi(api = 16)
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2005a, "应用");
                if (g == null) {
                    h3.g(this.f2005a);
                    if (h3.d != null) {
                        com.acse.ottn.b.c().b(h3.d);
                        return;
                    }
                    return;
                }
                TimerTask timerTask = h3.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    h3.c = null;
                }
                h2.a(h3.f1998a, "找到了");
                n3.a().a("battery_white", Boolean.TRUE);
                com.acse.ottn.b.c().g(g);
            } catch (Throwable th) {
                h2.a(h3.f1998a, "e =" + th.getMessage());
            }
        }
    }

    public class g implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2006a;

        public g(AccessibilityService accessibilityService) {
            this.f2006a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
        }

        @Override // com.acse.ottn.n0.d
        @RequiresApi(api = 16)
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2006a, "密码与安全");
                if (g == null) {
                    h3.g(this.f2006a);
                    if (h3.d != null) {
                        com.acse.ottn.b.c().b(h3.d);
                        return;
                    }
                    return;
                }
                TimerTask timerTask = h3.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    h3.c = null;
                }
                h2.a(h3.f1998a, "找到了");
                n3.a().a("pay_secure", Boolean.TRUE);
                if (Build.VERSION.SDK_INT == 35) {
                    n3.a().b("sys_text", "系统安全");
                }
                com.acse.ottn.b.c().g(g);
            } catch (Throwable th) {
                h2.a(h3.f1998a, "e =" + th.getMessage());
            }
        }
    }

    public class i implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2008a;
        public final /* synthetic */ String b;

        public i(AccessibilityService accessibilityService, String str) {
            this.f2008a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
        }

        @Override // com.acse.ottn.n0.d
        @RequiresApi(api = 16)
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2008a, this.b);
                if (g == null) {
                    h3.g(this.f2008a);
                    if (h3.d != null) {
                        com.acse.ottn.b.c().b(h3.d);
                        return;
                    }
                    return;
                }
                TimerTask timerTask = h3.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    h3.c = null;
                }
                h2.a(h3.f1998a, "找到了");
                com.acse.ottn.b.c().g(g);
                com.acse.ottn.b.c().a(200L);
                try {
                    t0.a(this.f2008a, "oppo_permission");
                } catch (Exception unused) {
                }
                n3.a().a("oppo_35_autostart", Boolean.TRUE);
                com.acse.ottn.b.c().a(100L);
                com.acse.ottn.b.c().e(this.f2008a);
                com.acse.ottn.b.c().a(100L);
                com.acse.ottn.b.c().e(this.f2008a);
                com.acse.ottn.b.c().a(100L);
                com.acse.ottn.b.c().e(this.f2008a);
            } catch (Throwable th) {
                h2.a(h3.f1998a, "e =" + th.getMessage());
            }
        }
    }

    public static void c(AccessibilityService accessibilityService) {
        c = n0.a().b(t0.b().b(400), t0.b().b(200), new e(accessibilityService));
    }

    @RequiresApi(api = 16)
    public static void d(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "耗电管理");
        AccessibilityNodeInfo g3 = com.acse.ottn.b.c().g(accessibilityService, "耗电保护");
        if (g2 == null && g3 == null) {
            e3.a(accessibilityService);
            return;
        }
        if (g2 != null) {
            h2.a(f1998a, "nodeInfo is null");
            com.acse.ottn.b.c().g(g2);
        } else {
            com.acse.ottn.b.c().g(g3);
        }
        n3.a().a("battery_white", Boolean.TRUE);
        com.acse.ottn.b.c().a(500L);
        a(accessibilityService, System.currentTimeMillis());
        n3.a().a("battery_white");
    }

    public static void e(AccessibilityService accessibilityService) {
        if (com.acse.ottn.b.c().h(accessibilityService, o1.c().b()) != null) {
            AccessibilityNodeInfo j = com.acse.ottn.b.c().j(accessibilityService, "始终允许打开");
            if (j != null) {
                com.acse.ottn.b.c().g(j);
                return;
            }
            AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(accessibilityService, "打开");
            if (j2 != null) {
                com.acse.ottn.b.c().g(j2);
            }
        }
    }

    public static void f(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "自启动");
        if (g2 != null) {
            com.acse.ottn.b.c().g(g2);
            com.acse.ottn.b.c().a(300L);
            c = n0.a().b(t0.b().b(10000), t0.b().b(400), new i(accessibilityService, o1.c().b()));
        }
    }

    @SuppressLint({"NewApi"})
    public static void g(AccessibilityService accessibilityService) {
        a(accessibilityService.getRootInActiveWindow());
    }

    public static void h(AccessibilityService accessibilityService) {
        c = n0.a().b(t0.b().b(20000), t0.b().b(100), new c(accessibilityService, o1.c().b()));
    }

    public static void i(AccessibilityService accessibilityService) {
        c = n0.a().b(t0.b().b(20000), t0.b().b(100), new b(accessibilityService, o1.c().b()));
    }

    @RequiresApi(api = 16)
    public static void j(AccessibilityService accessibilityService) {
        c = n0.a().b(t0.b().b(20000), t0.b().b(100), new a(accessibilityService, o1.c().b()));
    }

    public static void k(AccessibilityService accessibilityService) {
        c = n0.a().b(t0.b().b(3000), t0.b().b(500), new f(accessibilityService));
    }

    public static void l(AccessibilityService accessibilityService) {
        try {
            AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "支付保护");
            if (g2 != null) {
                h2.a(f1998a, "找到了");
                n3.a().a("pay_secure", Boolean.TRUE);
                com.acse.ottn.b.c().g(g2);
            }
        } catch (Throwable th) {
            h2.a(f1998a, "e =" + th.getMessage());
        }
    }

    public static void m(AccessibilityService accessibilityService) {
        String b2 = o1.c().b();
        n3.a().b("sys_dialog_text", "\"支付保护\"");
        c = n0.a().b(t0.b().b(10000), t0.b().b(500), new h(accessibilityService, b2));
    }

    public static void n(AccessibilityService accessibilityService) {
        try {
            AccessibilityNodeInfo j = com.acse.ottn.b.c().j(accessibilityService, "允许");
            if (j != null) {
                h2.a(f1998a, "找到了 确定");
                com.acse.ottn.b.c().g(j);
            }
        } catch (Throwable th) {
            h2.a(f1998a, "e =" + th.getMessage());
        }
    }

    public static void o(AccessibilityService accessibilityService) {
        c = n0.a().b(t0.b().b(2000), t0.b().b(500), new g(accessibilityService));
    }

    public static void p(AccessibilityService accessibilityService) {
        try {
            AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "系统安全");
            if (g2 != null) {
                h2.a(f1998a, "找到了");
                n3.a().a("pay_secure", Boolean.TRUE);
                com.acse.ottn.b.c().g(g2);
            }
        } catch (Throwable th) {
            h2.a(f1998a, "e =" + th.getMessage());
        }
    }

    public static void q(AccessibilityService accessibilityService) {
        try {
            AccessibilityNodeInfo j = com.acse.ottn.b.c().j(accessibilityService, "确定");
            if (j != null) {
                h2.a(f1998a, "找到了 确定");
                com.acse.ottn.b.c().g(j);
                r1.c("1");
                n3.a().b("oppo_pay_secure_click_state", "1");
                com.acse.ottn.b.c().a(100L);
                com.acse.ottn.b.c().e(accessibilityService);
                com.acse.ottn.b.c().a(100L);
                com.acse.ottn.b.c().e(accessibilityService);
                com.acse.ottn.b.c().a(100L);
                com.acse.ottn.b.c().e(accessibilityService);
                com.acse.ottn.b.c().a(100L);
                com.acse.ottn.b.c().e(accessibilityService);
            }
        } catch (Throwable th) {
            h2.a(f1998a, "e =" + th.getMessage());
        }
    }

    public static boolean a(Context context) {
        return a(context, 24);
    }

    @TargetApi(19)
    public static boolean a(Context context, int i2) {
        if ("".equals(l0.w)) {
            return false;
        }
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            Class cls = Integer.TYPE;
            return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class).invoke(appOpsManager, Integer.valueOf(i2), Integer.valueOf(Binder.getCallingUid()), l0.w)).intValue() == 0;
        } catch (Throwable th) {
            h2.b(f1998a, Log.getStackTraceString(th));
            return false;
        }
    }

    public class e implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2003a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.acse.ottn.b.c().e(e.this.f2003a);
            }
        }

        public e(AccessibilityService accessibilityService) {
            this.f2003a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        @RequiresApi(api = 16)
        public void a(long j) {
            h2.a("samon-->", "backClick  倒计时");
            AccessibilityNodeInfo a2 = com.acse.ottn.b.c().a(this.f2003a, "允许", true);
            AccessibilityNodeInfo a3 = com.acse.ottn.b.c().a(this.f2003a, "通知管理", true);
            if (a2 == null || a3 != null) {
                return;
            }
            TimerTask timerTask = h3.c;
            if (timerTask != null) {
                timerTask.cancel();
                h3.c = null;
            }
            com.acse.ottn.b.c().g(a2);
            l0.b(true);
            com.acse.ottn.b.c().e(this.f2003a);
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            TimerTask timerTask = h3.c;
            if (timerTask != null) {
                timerTask.cancel();
                h3.c = null;
            }
            h2.a("samon-->", "backClick  onFinish");
            l0.b(true);
            com.acse.ottn.b.c().e(this.f2003a);
            new Handler(Looper.getMainLooper()).postDelayed(new a(), 200L);
        }
    }

    public static void a(Activity activity, int i2) {
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.sysfloatwindow.FloatWindowListActivity"));
            activity.startActivityForResult(intent, i2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public class a implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f1999a;
        public final /* synthetic */ String b;

        public a(AccessibilityService accessibilityService, String str) {
            this.f1999a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f1999a, this.b);
                if (g == null) {
                    h3.g(this.f1999a);
                    if (h3.d != null) {
                        com.acse.ottn.b.c().b(h3.d);
                        return;
                    }
                    return;
                }
                TimerTask timerTask = h3.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    h3.c = null;
                }
                h2.a(h3.f1998a, "找到了");
                com.acse.ottn.b.c().g(g);
                com.acse.ottn.b.c().e(this.f1999a);
            } catch (Throwable th) {
                h2.a(h3.f1998a, "e =" + th.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h3.c = null;
            h2.a(h3.f1998a, "结束了");
        }
    }

    public class b implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2000a;
        public final /* synthetic */ String b;

        public b(AccessibilityService accessibilityService, String str) {
            this.f2000a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            h2.a("samon-->", "openAndroidElevenOppoFlowWindowPermission  倒计时");
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2000a, this.b);
                if (g == null) {
                    h3.g(this.f2000a);
                    if (h3.d != null) {
                        com.acse.ottn.b.c().b(h3.d);
                        return;
                    }
                    return;
                }
                TimerTask timerTask = h3.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    h3.c = null;
                }
                h2.a(h3.f1998a, "找到了");
                com.acse.ottn.b.c().g(g);
                com.acse.ottn.b.c().e(this.f2000a);
            } catch (Throwable th) {
                h2.a(h3.f1998a, "e =" + th.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h3.c = null;
            h2.a(h3.f1998a, "结束了");
        }
    }

    public static void a(AccessibilityService accessibilityService, long j) {
        n3.a().a("battery_white", Boolean.FALSE);
        if (j - b.longValue() < 1000) {
            h2.a(f1998a, "间隔 t=" + j + "   System.currentTimeMillis() =" + System.currentTimeMillis());
            h2.a(f1998a, "间隔 time=" + b + "   System.currentTimeMillis()-time =" + (System.currentTimeMillis() - b.longValue()));
            return;
        }
        h2.a(f1998a, "无间隔 t=" + j + "   System.currentTimeMillis() =" + System.currentTimeMillis());
        h2.a(f1998a, "无间隔 time=" + b + "   System.currentTimeMillis()-time =" + (System.currentTimeMillis() - b.longValue()));
        b = Long.valueOf(j);
        c = n0.a().b(t0.b().b(1500), t0.b().b(500), new d(accessibilityService));
    }

    public class c implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2001a;
        public final /* synthetic */ String b;

        public c(AccessibilityService accessibilityService, String str) {
            this.f2001a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            h2.a("samon-->", "openAndroid12OppoFlowWindowPermission  倒计时");
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2001a, this.b);
                if (g == null) {
                    h3.g(this.f2001a);
                    if (h3.d != null) {
                        com.acse.ottn.b.c().b(h3.d);
                        return;
                    }
                    return;
                }
                TimerTask timerTask = h3.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    h3.c = null;
                    h2.a(h3.f1998a, "取消倒计时");
                }
                h2.a(h3.f1998a, "找到了");
                com.acse.ottn.b.c().g(g);
                com.acse.ottn.b.c().a(t0.b().b(500));
                h2.a(h3.f1998a, "点击1=" + System.currentTimeMillis());
                AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(this.f2001a, "允许");
                if (g2 != null) {
                    h2.a(h3.f1998a, "点击2=" + System.currentTimeMillis());
                    com.acse.ottn.b.c().g(g2);
                    com.acse.ottn.b.c().e(this.f2001a);
                    com.acse.ottn.b.c().e(this.f2001a);
                }
            } catch (Throwable th) {
                h2.a(h3.f1998a, "e =" + th.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h3.c = null;
            h2.a(h3.f1998a, "结束了");
        }
    }

    public static void a(Activity activity) {
        if ("".equals(l0.w)) {
            return;
        }
        n3.a().a("open_battery_white", Boolean.TRUE);
        Intent intent = new Intent();
        try {
            try {
                intent.setFlags(268435456);
                intent.putExtra(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, l0.w);
                intent.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity"));
                activity.startActivity(intent);
            } catch (Exception unused) {
                intent.setFlags(268435456);
                intent.putExtra("pkg_name", l0.w);
                intent.putExtra("app_name", o1.c().b());
                intent.putExtra("class_name", "com.welab.notificationdemo.MainActivity");
                intent.setComponent(new ComponentName("com.coloros.notificationmanager", "com.coloros.notificationmanager.AppDetailPreferenceActivity"));
                activity.startActivity(intent);
            }
        } catch (Exception unused2) {
            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent2.setData(Uri.fromParts("package", l0.w, null));
            activity.startActivity(intent2);
        }
    }

    public class h implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2007a;
        public final /* synthetic */ String b;

        public h(AccessibilityService accessibilityService, String str) {
            this.f2007a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        @RequiresApi(api = 16)
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2007a, this.b);
                if (com.acse.ottn.b.c().g(this.f2007a, "无应用正在通过无障碍服务控制设备") != null) {
                    TimerTask timerTask = h3.c;
                    if (timerTask != null) {
                        timerTask.cancel();
                        h3.c = null;
                    }
                    h2.a(h3.f1998a, "找到了 =无应用正在通过无障碍服务控制设备");
                    r1.c("2");
                    n3.a().b("oppo_pay_secure_click_state", "2");
                    com.acse.ottn.b.c().a(100L);
                    com.acse.ottn.b.c().e(this.f2007a);
                    com.acse.ottn.b.c().a(100L);
                    com.acse.ottn.b.c().e(this.f2007a);
                    com.acse.ottn.b.c().a(100L);
                    com.acse.ottn.b.c().e(this.f2007a);
                    com.acse.ottn.b.c().a(100L);
                    com.acse.ottn.b.c().e(this.f2007a);
                    return;
                }
                if (g != null) {
                    TimerTask timerTask2 = h3.c;
                    if (timerTask2 != null) {
                        timerTask2.cancel();
                        h3.c = null;
                    }
                    h2.a(h3.f1998a, "找到了 =" + this.b);
                    com.acse.ottn.b.c().a(500L);
                    List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = g.getParent().findAccessibilityNodeInfosByText("信任此应用");
                    List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText2 = g.getParent().getParent().findAccessibilityNodeInfosByText("信任此应用");
                    if (findAccessibilityNodeInfosByText2 != null && !findAccessibilityNodeInfosByText2.isEmpty()) {
                        for (AccessibilityNodeInfo accessibilityNodeInfo : findAccessibilityNodeInfosByText2) {
                            if (accessibilityNodeInfo != null && accessibilityNodeInfo.getText() != null && "信任此应用".equals(accessibilityNodeInfo.getText().toString().trim())) {
                                h2.a(h3.f1998a, "找到了 =信任此应用");
                                n3.a().a("pay_secure", Boolean.TRUE);
                                com.acse.ottn.b.c().g(accessibilityNodeInfo);
                            }
                        }
                        return;
                    }
                    if (findAccessibilityNodeInfosByText == null || findAccessibilityNodeInfosByText.isEmpty()) {
                        return;
                    }
                    for (AccessibilityNodeInfo accessibilityNodeInfo2 : findAccessibilityNodeInfosByText) {
                        if (accessibilityNodeInfo2 != null && accessibilityNodeInfo2.getText() != null && "信任此应用".equals(accessibilityNodeInfo2.getText().toString().trim())) {
                            h2.a(h3.f1998a, "找到了 =信任此应用");
                            n3.a().a("pay_secure", Boolean.TRUE);
                            com.acse.ottn.b.c().g(accessibilityNodeInfo2);
                        }
                    }
                }
            } catch (Throwable th) {
                h2.a(h3.f1998a, "e =" + th.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            TimerTask timerTask = h3.c;
            if (timerTask != null) {
                timerTask.cancel();
                h3.c = null;
            }
            r1.c("3");
            n3.a().b("oppo_pay_secure_click_state", "3");
            com.acse.ottn.b.c().a(100L);
            com.acse.ottn.b.c().e(this.f2007a);
            com.acse.ottn.b.c().a(100L);
            com.acse.ottn.b.c().e(this.f2007a);
            com.acse.ottn.b.c().a(100L);
            com.acse.ottn.b.c().e(this.f2007a);
            com.acse.ottn.b.c().a(100L);
            com.acse.ottn.b.c().e(this.f2007a);
        }
    }

    @SuppressLint({"NewApi"})
    public static void a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo != null) {
            for (int i2 = 0; i2 < accessibilityNodeInfo.getChildCount(); i2++) {
                if (accessibilityNodeInfo.getChild(i2) != null && "androidx.recyclerview.widget.RecyclerView".equals(accessibilityNodeInfo.getChild(i2).getClassName())) {
                    d = accessibilityNodeInfo.getChild(i2);
                    return;
                } else {
                    if (accessibilityNodeInfo.getChild(i2) != null) {
                        a(accessibilityNodeInfo.getChild(i2));
                    }
                }
            }
        }
    }

    public static void a(AccessibilityService accessibilityService, String str) {
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, str);
        if (g2 != null) {
            com.acse.ottn.b.c().g(g2);
        }
    }

    public class d implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2002a;

        public d(AccessibilityService accessibilityService) {
            this.f2002a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            h2.a(h3.f1998a, "openOppenBatteryButton  倒计时");
            AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(this.f2002a, "允许应用后台行为");
            AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2002a, "允许应用自启动");
            AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(this.f2002a, "允许完全后台行为");
            AccessibilityNodeInfo g3 = com.acse.ottn.b.c().g(this.f2002a, "允许后台运行");
            AccessibilityNodeInfo g4 = com.acse.ottn.b.c().g(this.f2002a, "完全允许后台行为");
            if (j2 != null) {
                com.acse.ottn.b.c().g(j2);
                com.acse.ottn.b.c().a(100L);
                h3.c(this.f2002a);
                com.acse.ottn.b.c().a(100L);
                com.acse.ottn.b.c().e(this.f2002a);
                h2.a(h3.f1998a, "openOppenBatteryButton  1111");
                return;
            }
            int i = 0;
            if (g != null && g.getParent() != null) {
                h2.a(h3.f1998a, "openOppenBatteryButton  6666");
                h2.a(h3.f1998a, "infochild is not null");
                com.acse.ottn.b.c().a(200L);
                for (int i2 = 0; i2 < g.getParent().getChildCount(); i2++) {
                    if (g.getParent().getChild(i2) != null && "android.widget.Switch".equals(g.getParent().getChild(i2).getClassName())) {
                        h2.a(h3.f1998a, "infochild android.widget.Switch");
                        if (!g.getParent().getChild(i2).isChecked()) {
                            h2.a(h3.f1998a, "点击infochild");
                            com.acse.ottn.b.c().g(g);
                        }
                    }
                }
            }
            if (g2 != null && g2.getParent() != null) {
                h2.a(h3.f1998a, "openOppenBatteryButton  2222");
                h2.a(h3.f1998a, "nodeInfochild is not null");
                com.acse.ottn.b.c().a(100L);
                while (i < g2.getParent().getChildCount()) {
                    if (g2.getParent().getChild(i) != null && "android.widget.Switch".equals(g2.getParent().getChild(i).getClassName())) {
                        h2.a(h3.f1998a, "nodeInfochild android.widget.Switch");
                        if (!g2.getParent().getChild(i).isChecked()) {
                            h2.a(h3.f1998a, "点击nodeInfochild = ");
                            com.acse.ottn.b.c().g(g2);
                        }
                    }
                    i++;
                }
                TimerTask timerTask = h3.c;
                if (timerTask != null) {
                    timerTask.cancel();
                    h3.c = null;
                }
                h3.c(this.f2002a);
                com.acse.ottn.b.c().a(100L);
                com.acse.ottn.b.c().e(this.f2002a);
                return;
            }
            if (g3 == null || g3.getParent() == null) {
                if (g4 != null) {
                    com.acse.ottn.b.c().g(g4);
                    h3.c(this.f2002a);
                    com.acse.ottn.b.c().a(300L);
                    com.acse.ottn.b.c().e(this.f2002a);
                    return;
                }
                return;
            }
            h2.a(h3.f1998a, "openOppenBatteryButton  3333");
            TimerTask timerTask2 = h3.c;
            if (timerTask2 != null) {
                timerTask2.cancel();
                h3.c = null;
            }
            h2.a(h3.f1998a, "nodeInfochild1 is not null");
            com.acse.ottn.b.c().a(100L);
            boolean z = false;
            while (i < g3.getParent().getChildCount()) {
                if (g3.getParent().getChild(i) != null && "android.widget.Switch".equals(g3.getParent().getChild(i).getClassName())) {
                    h2.a(h3.f1998a, "nodeInfochild1 android.widget.Switch");
                    if (!g3.getParent().getChild(i).isChecked()) {
                        h2.a(h3.f1998a, "点击nodeInfochild1");
                        com.acse.ottn.b.c().g(g3);
                    }
                    z = true;
                }
                i++;
            }
            h2.a(h3.f1998a, "openOppenBatteryButton  4444");
            if (!z) {
                com.acse.ottn.b.c().g(g3);
            }
            h3.c(this.f2002a);
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h2.a(h3.f1998a, "openOppenBatteryButton  5555");
            TimerTask timerTask = h3.c;
            if (timerTask != null) {
                timerTask.cancel();
                h3.c = null;
            }
        }
    }
}
