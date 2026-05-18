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
import android.provider.Settings;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.RequiresApi;
import com.acse.ottn.n0;
import com.acse.ottn.util.HelpShopAppUtil;
import com.igexin.assist.util.AssistUtils;
import com.opos.acs.st.STManager;
import java.util.TimerTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class z4 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f2289a = "acse_VivoUtils";
    public static TimerTask d;
    public static Long b = 0L;
    public static String c = "0";
    public static AccessibilityNodeInfo e = null;

    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2292a;

        public c(AccessibilityService accessibilityService) {
            this.f2292a = accessibilityService;
        }

        @Override // java.lang.Runnable
        public void run() {
            z4.a(this.f2292a, System.currentTimeMillis());
        }
    }

    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2293a;

        public d(AccessibilityService accessibilityService) {
            this.f2293a = accessibilityService;
        }

        @Override // java.lang.Runnable
        public void run() {
            z4.a(this.f2293a, System.currentTimeMillis());
        }
    }

    public class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2295a;
        public final /* synthetic */ AccessibilityService b;

        public f(String str, AccessibilityService accessibilityService) {
            this.f2295a = str;
            this.b = accessibilityService;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f2295a.equals("2") || Settings.canDrawOverlays(this.b)) {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.b, "自启动");
                if (g == null || g.getParent() == null) {
                    h2.a(z4.f2289a, "not find auto start");
                    return;
                }
                h2.a(z4.f2289a, "find auto start");
                if (!z4.c(this.b, g.getParent(), true)) {
                    z4.c(this.b, g.getParent().getParent(), false);
                }
                l0.b(true);
            }
        }
    }

    public class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2296a;

        public g(AccessibilityService accessibilityService) {
            this.f2296a = accessibilityService;
        }

        @Override // java.lang.Runnable
        public void run() {
            AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2296a, "后台弹出界面");
            if (g == null || g.getParent() == null) {
                return;
            }
            h2.a(z4.f2289a, "后台弹出界面");
            if (z4.c(this.f2296a, g.getParent(), true)) {
                return;
            }
            z4.c(this.f2296a, g.getParent().getParent(), false);
        }
    }

    public class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2297a;

        public h(AccessibilityService accessibilityService) {
            this.f2297a = accessibilityService;
        }

        @Override // java.lang.Runnable
        public void run() {
            AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2297a, "悬浮窗");
            if (g == null || g.getParent() == null) {
                return;
            }
            h2.a(z4.f2289a, "悬浮窗");
            if (z4.c(this.f2297a, g.getParent(), true)) {
                return;
            }
            z4.c(this.f2297a, g.getParent().getParent(), false);
        }
    }

    public class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2298a;
        public final /* synthetic */ AccessibilityService b;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (z4.c.equals("0")) {
                    z4.h(i.this.b);
                }
            }
        }

        public i(String str, AccessibilityService accessibilityService) {
            this.f2298a = str;
            this.b = accessibilityService;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (n3.a().a("correlation_start") && this.f2298a.equals("2")) {
                z4.h(this.b);
                return;
            }
            AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.b, "关联启动");
            if (g == null || g.getParent() == null) {
                return;
            }
            h2.a(z4.f2289a, "关联启动");
            l0.b(true);
            n3.a().a("allow_button", Boolean.TRUE);
            if (!z4.c(this.b, g.getParent(), true)) {
                z4.c(this.b, g.getParent().getParent(), false);
            }
            new Handler(Looper.getMainLooper()).postDelayed(new a(), 1000L);
        }
    }

    @RequiresApi(api = 16)
    public static void c(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "允许显示在其他应用的上层");
        if (g2 != null || g2.getParent() == null) {
            for (int i2 = 0; i2 < g2.getParent().getChildCount(); i2++) {
                if (g2.getParent().getChild(i2) != null && "android.widget.Switch".equals(g2.getParent().getChild(i2).getClassName())) {
                    com.acse.ottn.b.c().g(g2.getParent().getChild(i2));
                    com.acse.ottn.b.c().e(accessibilityService);
                    return;
                }
            }
        }
    }

    public static void d(AccessibilityService accessibilityService) {
        com.acse.ottn.b.c().a(t0.b().b(200));
        AccessibilityNodeInfo j = com.acse.ottn.b.c().j(accessibilityService, "后台耗电管理");
        AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(accessibilityService, "后台高耗电");
        if (j != null) {
            h2.a(f2289a, "clickServiceBackgroundHight info is not null");
            if (n3.a() != null) {
                n3.a().a("battery_white", Boolean.TRUE);
            }
            com.acse.ottn.b.c().g(j);
            new Handler(Looper.getMainLooper()).postDelayed(new c(accessibilityService), 1000L);
            return;
        }
        if (j2 != null) {
            h2.a(f2289a, "clickServiceBackgroundHight info2 is not null");
            if (n3.a() != null) {
                h2.a(f2289a, "clickServiceBackgroundHight QuickPreference is not null");
                n3.a().a("battery_white", Boolean.TRUE);
            }
            com.acse.ottn.b.c().g(j2);
            new Handler(Looper.getMainLooper()).postDelayed(new d(accessibilityService), 1000L);
        }
    }

    public static void e(AccessibilityService accessibilityService) {
        String b2 = o1.c().b();
        com.acse.ottn.b.c().a(500L);
        if (com.acse.ottn.b.c().h(accessibilityService, b2) == null) {
            h2.a(f2289a, "findAppName 不存在=" + b2);
            return;
        }
        AccessibilityNodeInfo j = com.acse.ottn.b.c().j(accessibilityService, "今日不再提醒");
        if (j != null) {
            com.acse.ottn.b.c().g(j);
        }
        h2.a(f2289a, "findAppName 存在=" + b2);
        AccessibilityNodeInfo h2 = com.acse.ottn.b.c().h(accessibilityService, "始终打开");
        h2.a(f2289a, "findAppName 存在始终打开");
        if (h2 != null) {
            Rect rect = new Rect();
            h2.getBoundsInScreen(rect);
            int i2 = rect.right;
            int i3 = rect.left;
            int i4 = ((i2 - i3) / 2) + i3;
            int i5 = rect.bottom;
            int i6 = rect.top;
            int i7 = ((i5 - i6) / 2) + i6;
            h2.a(f2289a, "findAppName x=" + i4 + "     y=" + i7);
            com.acse.ottn.b.c().a(accessibilityService, i4, i7);
            return;
        }
        AccessibilityNodeInfo h3 = com.acse.ottn.b.c().h(accessibilityService, "30天内允许");
        h2.a(f2289a, "findAppName 存在始终打开");
        if (h3 != null) {
            Rect rect2 = new Rect();
            h3.getBoundsInScreen(rect2);
            int i8 = rect2.right;
            int i9 = rect2.left;
            int i10 = ((i8 - i9) / 2) + i9;
            int i11 = rect2.bottom;
            int i12 = rect2.top;
            int i13 = ((i11 - i12) / 2) + i12;
            h2.a(f2289a, "findAppName x=" + i10 + "     y=" + i13);
            com.acse.ottn.b.c().a(accessibilityService, i10, i13);
            return;
        }
        AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(accessibilityService, "始终允许");
        if (j2 != null) {
            h2.a(f2289a, "findAppName 始终允许");
            com.acse.ottn.b.c().g(j2);
            return;
        }
        AccessibilityNodeInfo j3 = com.acse.ottn.b.c().j(accessibilityService, "允许");
        if (j3 != null) {
            h2.a(f2289a, "findAppName 允许");
            com.acse.ottn.b.c().g(j3);
            return;
        }
        AccessibilityNodeInfo j4 = com.acse.ottn.b.c().j(accessibilityService, "始终允许打开");
        if (j4 != null) {
            h2.a(f2289a, "findAppName 始终允许打开");
            com.acse.ottn.b.c().g(j4);
        }
        AccessibilityNodeInfo j5 = com.acse.ottn.b.c().j(accessibilityService, "打开");
        if (j5 != null) {
            h2.a(f2289a, "findAppName 打开");
            com.acse.ottn.b.c().g(j5);
        }
        com.acse.ottn.b.c().i(accessibilityService, "允许");
    }

    @SuppressLint({"NewApi"})
    public static void f(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        }
        a(rootInActiveWindow);
    }

    @SuppressLint({"NewApi"})
    public static void g(AccessibilityService accessibilityService) {
        h2.a(f2289a, "findAppName 开始");
        AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            h2.a(f2289a, "findAppName null");
            rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        }
        b(rootInActiveWindow);
    }

    public static void h(AccessibilityService accessibilityService) {
        try {
            t0.a(accessibilityService, "vivo_permission");
        } catch (Exception unused) {
        }
        com.acse.ottn.b.c().e(accessibilityService);
    }

    public static void i(AccessibilityService accessibilityService) {
        com.acse.ottn.b.c().g(com.acse.ottn.b.c().a(accessibilityService, "权限", true));
        com.acse.ottn.b.c().a(t0.b().b(500));
        AccessibilityNodeInfo a2 = com.acse.ottn.b.c().a(accessibilityService, "自启动", true);
        if (a2 != null) {
            com.acse.ottn.b.c().g(a2);
        }
    }

    @RequiresApi(api = 16)
    public static void j(AccessibilityService accessibilityService) {
        String b2 = o1.c().b();
        h2.a(f2289a, b2);
        d = n0.a().b(t0.b().b(20000), t0.b().b(100), new a(accessibilityService, b2));
    }

    public static void b(Activity activity) {
        if (n3.a() != null) {
            n3.a().a("battery_white", Boolean.TRUE);
        }
        if ("".equals(l0.w)) {
            return;
        }
        try {
            String a2 = n3.a().a("flow_window_state", "1");
            if (!n4.b().equals(AssistUtils.BRAND_VIVO) || a2.equals("2")) {
                Intent intent = new Intent();
                intent.setClassName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.BgStartUpManagerActivity");
                intent.putExtra("packagename", l0.w);
                intent.putExtra(STManager.KEY_TAB_ID, "1");
                activity.startActivityForResult(intent, 10013);
            } else {
                c = "0";
                n3.a().b("flow_window_state", "2");
                Intent intent2 = new Intent();
                intent2.setClassName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity");
                intent2.putExtra("packagename", l0.w);
                intent2.putExtra(STManager.KEY_TAB_ID, "1");
                activity.startActivityForResult(intent2, 10013);
            }
        } catch (Exception unused) {
            Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent3.setData(Uri.fromParts("package", l0.w, null));
            activity.startActivityForResult(intent3, 10013);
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
        } catch (Exception e2) {
            h2.b(f2289a, Log.getStackTraceString(e2));
            return false;
        }
    }

    public static boolean c(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        int i2;
        for (int i3 = 0; i3 < accessibilityNodeInfo.getChildCount(); i3++) {
            if (accessibilityNodeInfo.getChild(i3) != null && ("android.widget.Switch".equals(accessibilityNodeInfo.getChild(i3).getClassName()) || "android.widget.SeekBar".equals(accessibilityNodeInfo.getChild(i3).getClassName()))) {
                h2.a(f2289a, "find auto Switch");
                if (!accessibilityNodeInfo.getChild(i3).isChecked()) {
                    Rect rect = new Rect();
                    accessibilityNodeInfo.getChild(i3).getBoundsInScreen(rect);
                    h2.a(f2289a, "left=" + rect.left + "   right=" + rect.right);
                    int c2 = n4.c(accessibilityService);
                    if (Build.VERSION.SDK_INT > 34) {
                        int i4 = rect.right;
                        if (i4 > c2) {
                            int i5 = rect.left;
                            i4 = ((i4 - i5) / 2) + i5;
                        } else if (z) {
                            int i6 = rect.left;
                            i2 = ((i4 - i6) / 2) + i6;
                        } else {
                            c2 = rect.left / 2;
                        }
                        i2 = i4 - c2;
                    } else {
                        i2 = rect.right - 130;
                    }
                    int i7 = rect.bottom;
                    int i8 = rect.top;
                    int i9 = ((i7 - i8) / 2) + i8;
                    h2.a(f2289a, "start  click Switch x=" + i2 + "  y=" + i9);
                    com.acse.ottn.b.c().a(accessibilityService, i2 + (-30), i9);
                    return true;
                }
                h2.a(f2289a, "start is open");
            }
        }
        return false;
    }

    public class a implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2290a;
        public final /* synthetic */ String b;

        public a(AccessibilityService accessibilityService, String str) {
            this.f2290a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            z4.f(this.f2290a);
            try {
                if (com.acse.ottn.b.c().g(this.f2290a, this.b) != null) {
                    TimerTask timerTask = z4.d;
                    if (timerTask != null) {
                        timerTask.cancel();
                        z4.d = null;
                    }
                } else if (z4.e != null) {
                    com.acse.ottn.b.c().b(z4.e);
                }
            } catch (Exception e) {
                h2.a(z4.f2289a, "e =" + e.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            z4.d = null;
        }
    }

    public static void a(Activity activity, int i2) {
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.sysfloatwindow.FloatWindowListActivity"));
            activity.startActivityForResult(intent, i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static boolean d(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, boolean z) {
        int i2;
        for (int i3 = 0; i3 < accessibilityNodeInfo.getChildCount(); i3++) {
            if (accessibilityNodeInfo.getChild(i3) != null && ("android.widget.Switch".equals(accessibilityNodeInfo.getChild(i3).getClassName()) || "android.widget.SeekBar".equals(accessibilityNodeInfo.getChild(i3).getClassName()))) {
                h2.a(f2289a, "find auto Switch");
                if (!accessibilityNodeInfo.getChild(i3).isChecked()) {
                    Rect rect = new Rect();
                    accessibilityNodeInfo.getChild(i3).getBoundsInScreen(rect);
                    h2.a(f2289a, "left=" + rect.left + "   right=" + rect.right);
                    h2.a(f2289a, "top=" + rect.top + "   bottom=" + rect.bottom);
                    int i4 = rect.bottom;
                    int i5 = rect.top;
                    int i6 = ((i4 - i5) / 2) + i5;
                    if (z) {
                        int i7 = rect.right;
                        int i8 = rect.left;
                        i2 = ((i7 - i8) / 2) + i8;
                    } else {
                        i2 = (rect.right - rect.left) - 50;
                    }
                    h2.a(f2289a, "start  click Switch x=" + i2 + "  y=" + i6);
                    com.acse.ottn.b.c().a(accessibilityService, i2, i6);
                    return true;
                }
                h2.a(f2289a, "start is open");
            }
        }
        return false;
    }

    public static void a(Activity activity) {
        try {
            if (n3.a() != null) {
                n3.a().a("battery_white", Boolean.TRUE);
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.iqoo.powersaving", "com.iqoo.powersaving.PowerSavingManagerActivity"));
            activity.startActivityForResult(intent, 10014);
        } catch (Exception e2) {
            h2.a(f2289a, e2.getMessage());
            l0.c(true);
            n3.a().b("battery_hignt_size", "2");
        }
    }

    public class b implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2291a;
        public final /* synthetic */ String b;
        public final /* synthetic */ boolean c;

        public b(AccessibilityService accessibilityService, String str, boolean z) {
            this.f2291a = accessibilityService;
            this.b = str;
            this.c = z;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            z4.f(this.f2291a);
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2291a, this.b);
                if (g == null) {
                    if (z4.e != null) {
                        com.acse.ottn.b.c().a(this.f2291a, n4.c(HelpShopAppUtil.getContext()) / 3, ((n4.b(HelpShopAppUtil.getContext()) * 2) / 3) + 300, (n4.c(HelpShopAppUtil.getContext()) / 3) + 100, n4.b(HelpShopAppUtil.getContext()) / 3, 500);
                        return;
                    }
                    return;
                }
                TimerTask timerTask = z4.d;
                if (timerTask != null) {
                    timerTask.cancel();
                    z4.d = null;
                }
                h2.a(z4.f2289a, "找到了 =" + this.b);
                if (g.getParent() != null) {
                    com.acse.ottn.b.c().a(t0.b().b(2000));
                    z4.d(this.f2291a, com.acse.ottn.b.c().g(this.f2291a, this.b).getParent().getParent(), false);
                    if (this.c) {
                        h2.a(z4.f2289a, "电池");
                        l0.b(true);
                    }
                    com.acse.ottn.b.c().a(t0.b().b(500));
                    com.acse.ottn.b.c().e(this.f2291a);
                }
            } catch (Exception e) {
                h2.a(z4.f2289a, "clickSoftList e =" + e.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            z4.d = null;
        }
    }

    public static void b() {
        TimerTask timerTask = d;
        if (timerTask != null) {
            timerTask.cancel();
            d = null;
        }
    }

    @SuppressLint({"NewApi"})
    public static void a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo != null) {
            for (int i2 = 0; i2 < accessibilityNodeInfo.getChildCount(); i2++) {
                if (accessibilityNodeInfo.getChild(i2) != null && ("android.widget.ListView".equals(accessibilityNodeInfo.getChild(i2).getClassName()) || "androidx.recyclerview.widget.RecyclerView".equals(accessibilityNodeInfo.getChild(i2).getClassName()))) {
                    e = accessibilityNodeInfo.getChild(i2);
                    return;
                } else {
                    if (accessibilityNodeInfo.getChild(i2) != null) {
                        a(accessibilityNodeInfo.getChild(i2));
                    }
                }
            }
        }
    }

    public static void b(AccessibilityService accessibilityService) {
        String e2 = n3.a().e("auto_start");
        String e3 = n3.a().e("relevancy_start");
        String e4 = n3.a().e("service_show_view");
        b = 200L;
        if (!e2.equals("1")) {
            new Handler(Looper.getMainLooper()).postDelayed(new f(e2, accessibilityService), b.longValue());
            b = Long.valueOf(b.longValue() + 350);
        }
        if (!e4.equals("1")) {
            new Handler(Looper.getMainLooper()).postDelayed(new g(accessibilityService), b.longValue());
            b = Long.valueOf(b.longValue() + 350);
        }
        if (!Settings.canDrawOverlays(accessibilityService)) {
            new Handler(Looper.getMainLooper()).postDelayed(new h(accessibilityService), b.longValue());
            b = Long.valueOf(b.longValue() + 350);
        }
        if (!e3.equals("1")) {
            new Handler(Looper.getMainLooper()).postDelayed(new i(e3, accessibilityService), b.longValue());
            b = 0L;
        } else {
            h(accessibilityService);
        }
    }

    @RequiresApi(api = 16)
    public static void a(AccessibilityService accessibilityService, boolean z) {
        d = n0.a().b(t0.b().b(com.xiaomi.onetrack.g.b.b), t0.b().b(500), new b(accessibilityService, o1.c().b(), z));
    }

    @RequiresApi(api = 16)
    public static void a(AccessibilityService accessibilityService, long j) {
        n3.a().a("battery_white", Boolean.FALSE);
        if (j - b.longValue() < 5000) {
            h2.a(f2289a, "间隔 t=" + j + "   System.currentTimeMillis() =" + System.currentTimeMillis());
            h2.a(f2289a, "间隔 time=" + b + "   System.currentTimeMillis()-time =" + (System.currentTimeMillis() - b.longValue()));
            return;
        }
        h2.a(f2289a, "无间隔 t=" + j + "   System.currentTimeMillis() =" + System.currentTimeMillis());
        h2.a(f2289a, "无间隔 time=" + b + "   System.currentTimeMillis()-time =" + (System.currentTimeMillis() - b.longValue()));
        b = Long.valueOf(j);
        h2.a(f2289a, "buttery backgroundHightBattery");
        d = n0.a().b(t0.b().b(5000), t0.b().b(150), new e(accessibilityService, o1.c().b()));
    }

    public class e implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f2294a;
        public final /* synthetic */ String b;

        public e(AccessibilityService accessibilityService, String str) {
            this.f2294a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            z4.f(this.f2294a);
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f2294a, this.b);
                if (g == null) {
                    if (z4.e != null) {
                        com.acse.ottn.b.c().b(z4.e);
                        return;
                    }
                    return;
                }
                TimerTask timerTask = z4.d;
                if (timerTask != null) {
                    timerTask.cancel();
                    z4.d = null;
                }
                h2.a(z4.f2289a, "buttery find");
                com.acse.ottn.b.c().g(g);
                com.acse.ottn.b.c().a(t0.b().b(200));
                AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(this.f2294a, "允许后台高耗电");
                AccessibilityNodeInfo g3 = com.acse.ottn.b.c().g(this.f2294a, "允许后台耗电");
                if (g2 != null) {
                    h2.a(z4.f2289a, "buttery info is not null");
                    com.acse.ottn.b.c().g(g2);
                    l0.c(true);
                } else if (g3 != null) {
                    com.acse.ottn.b.c().g(g3);
                    l0.c(true);
                } else {
                    h2.a(z4.f2289a, "buttery info is null");
                    if (g.getParent() != null) {
                        h2.a(z4.f2289a, "buttery start");
                        for (int i = 0; i < g.getParent().getChildCount(); i++) {
                            if (g.getParent().getChild(i) != null && "android.widget.Switch".equals(g.getParent().getChild(i).getClassName())) {
                                h2.a(z4.f2289a, "find buttery Switch");
                                if (!g.getParent().getChild(i).isChecked()) {
                                    Rect rect = new Rect();
                                    g.getParent().getChild(i).getBoundsInScreen(rect);
                                    int i2 = rect.right;
                                    int i3 = rect.left;
                                    int i4 = ((i2 - i3) / 2) + i3;
                                    int i5 = rect.bottom;
                                    int i6 = rect.top;
                                    com.acse.ottn.b.c().a(this.f2294a, i4, ((i5 - i6) / 2) + i6);
                                }
                            }
                        }
                    }
                }
                h2.a(z4.f2289a, "backgroundHightBattery comeBack");
                com.acse.ottn.b.c().a(t0.b().b(100));
                com.acse.ottn.b.c().e(this.f2294a);
                com.acse.ottn.b.c().a(t0.b().b(100));
                com.acse.ottn.b.c().e(this.f2294a);
                com.acse.ottn.b.c().a(t0.b().b(100));
                com.acse.ottn.b.c().e(this.f2294a);
            } catch (Exception e) {
                h2.a(z4.f2289a, "backgroundHightBattery e =" + e.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            z4.d = null;
        }
    }

    @SuppressLint({"NewApi"})
    public static void b(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo != null) {
            for (int i2 = 0; i2 < accessibilityNodeInfo.getChildCount(); i2++) {
                if (accessibilityNodeInfo.getChild(i2) != null) {
                    h2.a(f2289a, "info.getChild(i)=" + accessibilityNodeInfo.getChild(i2).toString());
                    if (accessibilityNodeInfo.getText() != null) {
                        h2.c("findAppName-->", "找到标题title= in.getClassName()=" + accessibilityNodeInfo.getText().toString().trim());
                    }
                    if (accessibilityNodeInfo.getContentDescription() != null) {
                        h2.c("findAppName-->", "找到标题title= in.getContentDescription()=" + accessibilityNodeInfo.getContentDescription().toString().trim());
                    }
                } else if (accessibilityNodeInfo.getChild(i2) != null) {
                    b(accessibilityNodeInfo.getChild(i2));
                }
            }
        }
    }
}
