package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.RequiresApi;
import com.acse.ottn.n0;
import com.acse.ottn.util.HelpShopAppUtil;
import com.igexin.assist.util.AssistUtils;
import java.util.TimerTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class s1 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2150a = "acse_HuaweiUtils";
    public static boolean b = true;
    public static TimerTask d;
    public static TimerTask h;
    public static Long c = 0L;
    public static AccessibilityNodeInfo e = null;
    public static AccessibilityNodeInfo f = null;
    public static final String g = o1.c().b();

    @SuppressLint({"NewApi"})
    public static void d(AccessibilityService accessibilityService, boolean z) {
        f = null;
        f(accessibilityService, z);
    }

    @SuppressLint({"NewApi"})
    public static void e(AccessibilityService accessibilityService) {
        g(accessibilityService.getRootInActiveWindow());
    }

    @SuppressLint({"NewApi"})
    public static void f(AccessibilityService accessibilityService) {
        i(accessibilityService.getRootInActiveWindow());
    }

    @SuppressLint({"NewApi"})
    public static void g(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo != null) {
            for (int i2 = 0; i2 < accessibilityNodeInfo.getChildCount(); i2++) {
                if (accessibilityNodeInfo.getChild(i2) != null) {
                    h2.a(f2150a, accessibilityNodeInfo.getChild(i2).toString());
                }
                if (accessibilityNodeInfo.getChild(i2) != null && "android.widget.ListView".equals(accessibilityNodeInfo.getChild(i2).getClassName())) {
                    e = accessibilityNodeInfo.getChild(i2);
                    return;
                } else {
                    if (accessibilityNodeInfo.getChild(i2) != null) {
                        g(accessibilityNodeInfo.getChild(i2));
                    }
                }
            }
        }
    }

    @RequiresApi(api = 16)
    public static void h(AccessibilityService accessibilityService) {
        h2.a(f2150a, "openHonorFlowWindowPermission");
        d = n0.a().b(t0.b().b(10000), t0.b().b(400), new e(accessibilityService, o1.c().b()));
    }

    @SuppressLint({"NewApi"})
    public static void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null || accessibilityNodeInfo.getChildCount() != 0) {
            if (accessibilityNodeInfo != null) {
                for (int i2 = 0; i2 < accessibilityNodeInfo.getChildCount(); i2++) {
                    if (accessibilityNodeInfo.getChild(i2) != null) {
                        i(accessibilityNodeInfo.getChild(i2));
                    }
                }
                return;
            }
            return;
        }
        String charSequence = accessibilityNodeInfo.getClassName().toString();
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        int c2 = n4.c(HelpShopAppUtil.getContext());
        if (accessibilityNodeInfo.getText() != null) {
            h2.a(f2150a, accessibilityNodeInfo.getText().toString() + "      info.getBoundsInScreen=" + rect.toString());
            return;
        }
        if (accessibilityNodeInfo.getClassName() != null) {
            h2.a(f2150a, "--------------------");
            h2.a(f2150a, "width=" + c2);
            h2.a(f2150a, charSequence + "info.getBoundsInScreen=" + rect.toString());
        }
    }

    public static void j(AccessibilityService accessibilityService) {
        e = null;
        d = n0.a().b(t0.b().b(2000), t0.b().b(500), new b(accessibilityService));
    }

    public static void k(AccessibilityService accessibilityService) {
        e = null;
        d = n0.a().b(t0.b().b(3000), t0.b().b(500), new k(accessibilityService));
    }

    public class j implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2161a;

        public j(AccessibilityService accessibilityService) {
            this.f2161a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            try {
                s1.a(this.f2161a.getRootInActiveWindow(), this.f2161a);
            } catch (Exception unused) {
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h2.a(s1.f2150a, "结束了");
            TimerTask timerTask = s1.h;
            if (timerTask != null) {
                timerTask.cancel();
                s1.h = null;
            }
        }
    }

    @RequiresApi(api = 16)
    public static void c(AccessibilityService accessibilityService) {
        TimerTask timerTask = d;
        if (timerTask != null) {
            timerTask.cancel();
            d = null;
        }
        d = n0.a().b(t0.b().b(8000), t0.b().b(100), new d(accessibilityService, n3.a().e("OpenPermissionName")));
    }

    public static void d(AccessibilityService accessibilityService) {
        d = n0.a().b(t0.b().b(com.xiaomi.onetrack.g.b.b), t0.b().b(100), new i(accessibilityService, o1.c().b()));
    }

    public static void e(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return;
        }
        for (int i2 = 0; i2 < accessibilityNodeInfo.getChildCount(); i2++) {
            try {
                if (accessibilityNodeInfo.getChild(i2) != null && "android.widget.ListView".equals(accessibilityNodeInfo.getChild(i2).getClassName())) {
                    h2.a(f2150a, "android.widget.ListView = " + accessibilityNodeInfo.getChild(i2).getChildCount());
                    if (accessibilityNodeInfo.getChild(i2).getChildCount() > 0) {
                        f = accessibilityNodeInfo.getChild(i2);
                    }
                }
                if (accessibilityNodeInfo.getChild(i2) != null) {
                    e(accessibilityNodeInfo.getChild(i2));
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public static void f(AccessibilityService accessibilityService, boolean z) {
        h2.a(f2150a, "recycle 开始");
        d = n0.a().b(t0.b().b(6000), t0.b().b(100), new f(accessibilityService, o1.c().b(), z));
    }

    @RequiresApi(api = 16)
    public static void b(AccessibilityService accessibilityService, boolean z) {
        com.acse.ottn.b.c().a(t0.b().b(200));
        if (com.acse.ottn.b.c().h(accessibilityService, "应用启动管理") == null) {
            h2.a(f2150a, "clickOpenBatteryManage");
            return;
        }
        h2.a(f2150a, "找到");
        try {
            d(accessibilityService, z);
        } catch (Throwable unused) {
        }
    }

    @SuppressLint({"NewApi"})
    public static AccessibilityNodeInfo h(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return null;
        }
        for (int i2 = 0; i2 < accessibilityNodeInfo.getChildCount(); i2++) {
            if (accessibilityNodeInfo.getChild(i2) != null && "android.widget.ListView".equals(accessibilityNodeInfo.getChild(i2).getClassName()) && accessibilityNodeInfo.getChild(i2).isScrollable()) {
                return accessibilityNodeInfo.getChild(i2);
            }
            if (accessibilityNodeInfo.getChild(i2) != null) {
                h(accessibilityNodeInfo.getChild(i2));
            }
        }
        return null;
    }

    public static boolean a(Context context) {
        return a(context, 24);
    }

    public static void d(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null || accessibilityNodeInfo.getParent() == null) {
            return;
        }
        AccessibilityNodeInfo a2 = com.acse.ottn.b.c().a(accessibilityNodeInfo.getParent(), "com.huawei.hms.ads:id/app_track_switch");
        h2.a("samon-->", a2.toString());
        if (a2.isChecked()) {
            return;
        }
        com.acse.ottn.b.c().g(a2);
    }

    public static void a(Activity activity, int i2) {
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity"));
            if (r3.f() == 3.1d) {
                activity.startActivityForResult(intent, i2);
            } else {
                intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.notificationmanager.ui.NotificationManagmentActivity"));
                activity.startActivity(intent);
            }
        } catch (ActivityNotFoundException e2) {
            Intent intent2 = new Intent();
            intent2.setFlags(268435456);
            intent2.setComponent(new ComponentName("com.Android.settings", "com.android.settings.permission.TabItem"));
            activity.startActivityForResult(intent2, i2);
            e2.printStackTrace();
            h2.b(f2150a, Log.getStackTraceString(e2));
        } catch (SecurityException e3) {
            Intent intent3 = new Intent();
            intent3.setFlags(268435456);
            intent3.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
            activity.startActivityForResult(intent3, i2);
            h2.b(f2150a, Log.getStackTraceString(e3));
        } catch (Exception e4) {
            h2.b(f2150a, Log.getStackTraceString(e4));
        }
    }

    @RequiresApi(api = 16)
    public static void f(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null || accessibilityNodeInfo.getParent() == null) {
            return;
        }
        for (int i2 = 0; i2 < accessibilityNodeInfo.getParent().getChildCount(); i2++) {
            if (accessibilityNodeInfo.getParent().getChild(i2) != null && "android.widget.Switch".equals(accessibilityNodeInfo.getParent().getChild(i2).getClassName())) {
                if (accessibilityNodeInfo.getParent().getChild(i2).isChecked()) {
                    com.acse.ottn.b.c().g(accessibilityNodeInfo.getParent().getChild(i2));
                    return;
                }
                return;
            }
        }
    }

    public static void c(AccessibilityService accessibilityService, boolean z) {
        e(accessibilityService, z);
    }

    public class h implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2159a;
        public final /* synthetic */ AccessibilityNodeInfo b;

        public h(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
            this.f2159a = accessibilityService;
            this.b = accessibilityNodeInfo;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2159a, "后台弹窗");
            if (g == null) {
                com.acse.ottn.b.c().b(this.b);
                return;
            }
            TimerTask timerTask = s1.d;
            if (timerTask != null) {
                timerTask.cancel();
                s1.d = null;
            }
            com.acse.ottn.b.c().g(g);
            if (n3.a() != null) {
                n3.a().a("battery_white", Boolean.TRUE);
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h2.a(s1.f2150a, "结束了");
        }
    }

    @SuppressLint({"NewApi"})
    public static void g(AccessibilityService accessibilityService) {
        h = n0.a().b(8000, 500, new j(accessibilityService));
    }

    public class d implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2155a;
        public final /* synthetic */ String b;

        public d(AccessibilityService accessibilityService, String str) {
            this.f2155a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2155a, this.b);
                if (g != null) {
                    TimerTask timerTask = s1.d;
                    if (timerTask != null) {
                        timerTask.cancel();
                        s1.d = null;
                    }
                    com.acse.ottn.b.c().g(g);
                    if (n3.a() != null) {
                        h2.a(s1.f2150a, "set battery_white is true");
                        n3.a().a("battery_white", Boolean.TRUE);
                    }
                }
            } catch (Throwable th) {
                h2.a(s1.f2150a, "e =" + th.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            s1.d = null;
        }
    }

    @RequiresApi(api = 16)
    public static void b(String str, AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, str);
        if (g2 == null || g2.getParent() == null) {
            return;
        }
        for (int i2 = 0; i2 < g2.getParent().getChildCount(); i2++) {
            h2.a("samon-->", g2.getParent().getClassName().toString());
            if (g2.getParent().getChild(i2) != null && "android.widget.Switch".equals(g2.getParent().getChild(i2).getClassName())) {
                if (g2.getParent().getChild(i2).isChecked()) {
                    return;
                }
                com.acse.ottn.b.c().g(g2.getParent().getChild(i2));
                return;
            }
        }
    }

    public class f implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2157a;
        public final /* synthetic */ String b;
        public final /* synthetic */ boolean c;

        public f(AccessibilityService accessibilityService, String str, boolean z) {
            this.f2157a = accessibilityService;
            this.b = str;
            this.c = z;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            s1.e(this.f2157a.getRootInActiveWindow());
            if (s1.f != null) {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2157a, this.b);
                if (g == null) {
                    com.acse.ottn.b.c().b(s1.f);
                    return;
                }
                TimerTask timerTask = s1.d;
                if (timerTask != null) {
                    timerTask.cancel();
                    s1.d = null;
                }
                s1.f(g);
                s1.a(this.f2157a, this.c);
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h2.a(s1.f2150a, "结束了");
        }
    }

    @SuppressLint({"NewApi"})
    public static void e(AccessibilityService accessibilityService, boolean z) {
        AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        com.acse.ottn.b.c().a(t0.b().b(1000));
        if (z) {
            a(accessibilityService, rootInActiveWindow);
        } else {
            d(accessibilityService);
        }
    }

    public class i implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2160a;
        public final /* synthetic */ String b;

        public i(AccessibilityService accessibilityService, String str) {
            this.f2160a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            AccessibilityNodeInfo h = s1.h(this.f2160a.getRootInActiveWindow());
            if (com.acse.ottn.b.c().g(this.f2160a, this.b) == null) {
                if (h != null) {
                    com.acse.ottn.b.c().b(h);
                    return;
                }
                return;
            }
            TimerTask timerTask = s1.d;
            if (timerTask != null) {
                timerTask.cancel();
                s1.d = null;
            }
            s1.b(this.b, this.f2160a);
            l0.c(true);
            com.acse.ottn.b.c().e(this.f2160a);
            com.acse.ottn.b.c().e(this.f2160a);
            com.acse.ottn.b.c().e(this.f2160a);
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h2.a(s1.f2150a, "结束了");
        }
    }

    public class b implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2153a;

        public b(AccessibilityService accessibilityService) {
            this.f2153a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(this.f2153a, "跟踪管理");
            if (j2 == null) {
                com.acse.ottn.b.c().a(this.f2153a, n4.c(HelpShopAppUtil.getContext()) / 3, ((n4.b(HelpShopAppUtil.getContext()) * 2) / 3) + 300, (n4.c(HelpShopAppUtil.getContext()) / 3) + 100, n4.b(HelpShopAppUtil.getContext()) / 3, 300);
                return;
            }
            h2.a("samon-->111=", "333");
            com.acse.ottn.b.c().g(j2);
            n3.a().a("oaid_permission", Boolean.TRUE);
            TimerTask timerTask = s1.d;
            if (timerTask != null) {
                timerTask.cancel();
                s1.d = null;
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            s1.d = null;
        }
    }

    public class k implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2162a;

        public k(AccessibilityService accessibilityService) {
            this.f2162a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(this.f2162a, "应用");
            if (j2 == null) {
                com.acse.ottn.b.c().a(this.f2162a, n4.c(HelpShopAppUtil.getContext()) / 3, ((n4.b(HelpShopAppUtil.getContext()) * 2) / 3) + 300, (n4.c(HelpShopAppUtil.getContext()) / 3) + 100, n4.b(HelpShopAppUtil.getContext()) / 3, 300);
                return;
            }
            h2.a("samon-->111=", "333");
            n3.a().a("battery_white", Boolean.TRUE);
            com.acse.ottn.b.c().g(j2);
            TimerTask timerTask = s1.d;
            if (timerTask != null) {
                timerTask.cancel();
                s1.d = null;
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            s1.d = null;
        }
    }

    public class e implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2156a;
        public final /* synthetic */ String b;

        public e(AccessibilityService accessibilityService, String str) {
            this.f2156a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            h2.a(s1.f2150a, "openHonorFlowWindowPermission start");
            s1.e(this.f2156a);
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2156a, this.b);
                if (g != null) {
                    TimerTask timerTask = s1.d;
                    if (timerTask != null) {
                        timerTask.cancel();
                        s1.d = null;
                        h2.a(s1.f2150a, "openHonorFlowWindowPermission find name");
                        com.acse.ottn.b.c().g(g);
                        com.acse.ottn.b.c().a(200L);
                        s1.a(this.f2156a, System.currentTimeMillis(), true);
                    }
                } else if (s1.e != null) {
                    h2.a(s1.f2150a, "openHonorFlowWindowPermission ScrollForward");
                    com.acse.ottn.b.c().b(s1.e);
                }
            } catch (Throwable th) {
                h2.a(s1.f2150a, "e =" + th.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            s1.d = null;
        }
    }

    public class g implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2158a;

        public g(AccessibilityService accessibilityService) {
            this.f2158a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            if (com.acse.ottn.b.c().g(this.f2158a, "手动管理") != null) {
                TimerTask timerTask = s1.d;
                if (timerTask != null) {
                    timerTask.cancel();
                    s1.d = null;
                }
                s1.b("允许自启动", this.f2158a);
                s1.b("允许后台活动", this.f2158a);
                l0.b(true);
                com.acse.ottn.b.c().e(this.f2158a);
                com.acse.ottn.b.c().e(this.f2158a);
                com.acse.ottn.b.c().e(this.f2158a);
                if (AssistUtils.BRAND_HON.equals(n4.b()) && Build.VERSION.SDK_INT >= 36) {
                    com.acse.ottn.b.c().e(this.f2158a);
                }
                if (n3.a() != null) {
                    n3.a().a("battery_white", Boolean.FALSE);
                }
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h2.a(s1.f2150a, "结束了");
            s1.d = null;
        }
    }

    public static void b(Activity activity) {
        Intent intent = new Intent();
        try {
            intent.setComponent(new ComponentName("com.android.settings", "com.android.settings.HWSettings"));
            activity.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public static void i(AccessibilityService accessibilityService) {
        String b2 = o1.c().b();
        com.acse.ottn.b.c().a(1000L);
        d = n0.a().b(t0.b().b(20000), t0.b().b(500), new c(accessibilityService, b2));
    }

    public class c implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2154a;
        public final /* synthetic */ String b;

        public c(AccessibilityService accessibilityService, String str) {
            this.f2154a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(this.f2154a, this.b);
            if (j2 == null) {
                com.acse.ottn.b.c().a(this.f2154a, n4.c(HelpShopAppUtil.getContext()) / 3, ((n4.b(HelpShopAppUtil.getContext()) * 2) / 3) + 300, (n4.c(HelpShopAppUtil.getContext()) / 3) + 100, n4.b(HelpShopAppUtil.getContext()) / 3, 300);
                return;
            }
            h2.a("samon-->111=", "333");
            s1.d(j2);
            TimerTask timerTask = s1.d;
            if (timerTask != null) {
                timerTask.cancel();
                s1.d = null;
            }
            com.acse.ottn.b.c().e(this.f2154a);
            com.acse.ottn.b.c().a(200L);
            com.acse.ottn.b.c().e(this.f2154a);
            com.acse.ottn.b.c().a(200L);
            com.acse.ottn.b.c().e(this.f2154a);
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            s1.d = null;
        }
    }

    public class a implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2151a;
        public final /* synthetic */ boolean b;

        /* renamed from: com.acse.ottn.s1$a$a, reason: collision with other inner class name */
        public class RunnableC0067a implements Runnable {
            public RunnableC0067a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Settings.canDrawOverlays(a.this.f2151a)) {
                    com.acse.ottn.b.c().e(a.this.f2151a);
                    if (a.this.b) {
                        com.acse.ottn.b.c().e(a.this.f2151a);
                    }
                }
            }
        }

        public a(AccessibilityService accessibilityService, boolean z) {
            this.f2151a = accessibilityService;
            this.b = z;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2151a, "在其他应用上层显示");
                if (g != null || n4.t()) {
                    if (g == null || g.getParent() == null) {
                        return;
                    }
                    TimerTask timerTask = s1.d;
                    if (timerTask != null) {
                        timerTask.cancel();
                        s1.d = null;
                    }
                    for (int i = 0; i < g.getParent().getChildCount(); i++) {
                        if (g.getParent().getChild(i) != null && "android.widget.Switch".equals(g.getParent().getChild(i).getClassName())) {
                            com.acse.ottn.b.c().g(g.getParent().getChild(i));
                            com.acse.ottn.b.c().e(this.f2151a);
                            if (this.b) {
                                com.acse.ottn.b.c().e(this.f2151a);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                h2.a(s1.f2150a, "找到  在其他应用上层显示");
                if (g == null) {
                    g = com.acse.ottn.b.c().f(this.f2151a, "android:id/summary");
                }
                if (g == null || g.getParent().getParent() == null) {
                    return;
                }
                TimerTask timerTask2 = s1.d;
                if (timerTask2 != null) {
                    timerTask2.cancel();
                    s1.d = null;
                }
                Rect rect = new Rect();
                g.getBoundsInScreen(rect);
                Rect rect2 = new Rect();
                g.getBoundsInParent(rect2);
                s1.f(this.f2151a);
                int c = n4.c(HelpShopAppUtil.getContext());
                com.acse.ottn.b.c().a(this.f2151a, c - 80, (rect.top - (rect2.bottom / 2)) - 30);
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0067a(), 300L);
            } catch (Throwable th) {
                h2.a(s1.f2150a, "e =" + th.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            s1.d = null;
        }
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
        } catch (Exception e2) {
            h2.b(f2150a, Log.getStackTraceString(e2));
            return false;
        }
    }

    @RequiresApi(api = 16)
    public static void a(AccessibilityService accessibilityService, long j2, boolean z) {
        if (j2 - c.longValue() < 1000) {
            h2.a(f2150a, "间隔 t=" + j2 + "   System.currentTimeMillis() =" + System.currentTimeMillis());
            h2.a(f2150a, "间隔 time=" + c + "   System.currentTimeMillis()-time =" + (System.currentTimeMillis() - c.longValue()));
            return;
        }
        h2.a(f2150a, "无间隔 t=" + j2 + "   System.currentTimeMillis() =" + System.currentTimeMillis());
        h2.a(f2150a, "无间隔 time=" + c + "   System.currentTimeMillis()-time =" + (System.currentTimeMillis() - c.longValue()));
        TimerTask timerTask = d;
        if (timerTask != null) {
            timerTask.cancel();
            d = null;
        }
        c = Long.valueOf(j2);
        d = n0.a().b(t0.b().b(2000), t0.b().b(400), new a(accessibilityService, z));
    }

    @RequiresApi(api = 16)
    public static void a(AccessibilityService accessibilityService, boolean z) {
        d = n0.a().b(t0.b().b(6000), t0.b().b(100), new g(accessibilityService));
    }

    public static void a(Activity activity) {
        ComponentName unflattenFromString;
        if (n3.a().e("OpenPermissionName").equals("权限管理")) {
            n3.a().a("background_battery_hignt", Boolean.TRUE);
        }
        int i2 = Build.VERSION.SDK_INT;
        Intent intent = new Intent();
        try {
            if (i2 >= 36) {
                unflattenFromString = new ComponentName("com.android.settings", "com.android.settings.HWSettings");
            } else if (i2 >= 28) {
                unflattenFromString = ComponentName.unflattenFromString("com.huawei.systemmanager/.startupmgr.ui.StartupNormalAppListActivity");
            } else {
                unflattenFromString = ComponentName.unflattenFromString("com.huawei.systemmanager/.appcontrol.activity.StartupAppControlActivity");
            }
            intent.setComponent(unflattenFromString);
            activity.startActivity(intent);
        } catch (Exception e2) {
            try {
                intent.setComponent(ComponentName.unflattenFromString("com.android.settings/.Settings$AppAndNotificationDashboardActivity"));
                activity.startActivity(intent);
            } catch (Exception unused) {
                h2.b(f2150a, e2.getMessage().toString());
            }
        }
    }

    @SuppressLint({"NewApi"})
    public static void a(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo accessibilityNodeInfo2;
        if (accessibilityNodeInfo != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= accessibilityNodeInfo.getChildCount()) {
                    accessibilityNodeInfo2 = null;
                    break;
                }
                if (accessibilityNodeInfo.getChild(i2) != null && "android.widget.ListView".equals(accessibilityNodeInfo.getChild(i2).getClassName()) && accessibilityNodeInfo.getChild(i2).getChildCount() > 0) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo.getChild(i2);
                    break;
                } else {
                    if (accessibilityNodeInfo.getChild(i2) != null) {
                        a(accessibilityService, accessibilityNodeInfo.getChild(i2));
                    }
                    i2++;
                }
            }
            if (accessibilityNodeInfo2 == null) {
                return;
            }
            d = n0.a().b(t0.b().b(3000), t0.b().b(100), new h(accessibilityService, accessibilityNodeInfo2));
        }
    }

    @SuppressLint({"NewApi"})
    public static void a(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityService accessibilityService) {
        if (accessibilityNodeInfo == null || accessibilityNodeInfo.getChildCount() != 0) {
            if (accessibilityNodeInfo != null) {
                for (int i2 = 0; i2 < accessibilityNodeInfo.getChildCount(); i2++) {
                    try {
                        if (accessibilityNodeInfo.getChild(i2) != null) {
                            a(accessibilityNodeInfo.getChild(i2), accessibilityService);
                        }
                    } catch (Throwable th) {
                        h2.a(f2150a, th.getMessage());
                    }
                }
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(accessibilityNodeInfo.getText())) {
            return;
        }
        String trim = accessibilityNodeInfo.getText().toString().trim();
        if (g.equals(trim)) {
            TimerTask timerTask = h;
            if (timerTask != null) {
                timerTask.cancel();
                h = null;
            }
            com.acse.ottn.b.c().e(accessibilityService);
            return;
        }
        h2.c("samon-->12", "getText = " + trim);
    }
}
