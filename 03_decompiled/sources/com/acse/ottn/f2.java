package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.RequiresApi;
import com.acse.ottn.n0;
import com.acse.ottn.service.ShopHelperService;
import com.igexin.assist.util.AssistUtils;
import java.util.TimerTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class f2 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f1968a = "LocationManager";
    public static volatile f2 b;
    public static Long c = 0L;
    public static TimerTask d = null;
    public static AccessibilityNodeInfo e;

    public static f2 c() {
        if (b == null) {
            synchronized (f2.class) {
                try {
                    if (b == null) {
                        b = new f2();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static void d(AccessibilityService accessibilityService) {
        h2.a(f1968a, "clickSamsungNeverLocation");
        com.acse.ottn.b.c().a(200L);
        AccessibilityNodeInfo h = com.acse.ottn.b.c().h(accessibilityService, "始终允许");
        if (h != null) {
            h2.a(f1968a, "找了始终允许");
            com.acse.ottn.b.c().g(h);
            b(accessibilityService, 1);
        }
    }

    @RequiresApi(api = 16)
    public static void e(AccessibilityService accessibilityService) {
        TimerTask timerTask = d;
        if (timerTask != null) {
            timerTask.cancel();
            d = null;
        }
        d = n0.a().b(t0.b().b(6000), t0.b().b(100), new a(accessibilityService, n3.a().e("OpenPermissionName")));
    }

    public static void f(AccessibilityService accessibilityService) {
        d = n0.a().b(t0.b().b(8000), t0.b().b(100), new c(accessibilityService, o1.c().b(), n4.b()));
    }

    public static void g(AccessibilityService accessibilityService) {
        h2.a(f1968a, "clickVivoLocation");
        TimerTask timerTask = d;
        if (timerTask != null) {
            timerTask.cancel();
            d = null;
        }
        d = n0.a().b(t0.b().b(12000), t0.b().b(1000), new e(accessibilityService));
    }

    @RequiresApi(api = 16)
    public static void h(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(accessibilityService, "位置");
        if (g == null) {
            TimerTask timerTask = d;
            if (timerTask != null) {
                timerTask.cancel();
                d = null;
            }
            d = n0.a().b(t0.b().b(2000), t0.b().b(300), new d(n3.a().e("OpenPermissionName"), accessibilityService));
            return;
        }
        com.acse.ottn.b.c().g(g);
        com.acse.ottn.b.c().a(100L);
        n3 a2 = n3.a();
        Boolean bool = Boolean.TRUE;
        a2.a("battery_white", bool);
        n3.a().a("is_pengpai", bool);
        a(accessibilityService, System.currentTimeMillis());
    }

    @SuppressLint({"NewApi"})
    public static void i(AccessibilityService accessibilityService) {
        a(accessibilityService.getRootInActiveWindow());
    }

    @SuppressLint({"NewApi"})
    public static void j(AccessibilityService accessibilityService) {
        h2.a(f1968a, "getPacketw");
        b(accessibilityService.getRootInActiveWindow());
    }

    @RequiresApi(api = 16)
    public static void k(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(accessibilityService, "权限管理");
        AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(accessibilityService, "应用权限");
        AccessibilityNodeInfo g3 = com.acse.ottn.b.c().g(accessibilityService, "权限");
        if (g != null) {
            h2.a(f1968a, "openOppoLocationManage nodeInfo is not null");
            n3.a().a("battery_white", Boolean.TRUE);
            com.acse.ottn.b.c().g(g);
            com.acse.ottn.b.c().a(300L);
            return;
        }
        if (g2 != null) {
            h2.a(f1968a, "openOppoLocationManage nodeInfo1 is not null");
            n3.a().a("battery_white", Boolean.TRUE);
            com.acse.ottn.b.c().g(g2);
            com.acse.ottn.b.c().a(300L);
            return;
        }
        if (g3 != null) {
            h2.a(f1968a, "openOppoLocationManage nodeInfo2 is not null");
            n3.a().a("battery_white", Boolean.TRUE);
            com.acse.ottn.b.c().g(g3);
            com.acse.ottn.b.c().a(300L);
        }
    }

    public static void l(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo h = com.acse.ottn.b.c().h(accessibilityService, "始终允许");
        if (h != null) {
            com.acse.ottn.b.c().a(500L);
            com.acse.ottn.b.c().g(h);
            AccessibilityNodeInfo h2 = com.acse.ottn.b.c().h(accessibilityService, "确定");
            if (h2 != null) {
                com.acse.ottn.b.c().g(h2);
            }
            b(accessibilityService, 4);
        }
    }

    public static void m(AccessibilityService accessibilityService) {
        h2.a(f1968a, "startOppoLocation");
        com.acse.ottn.b.c().a(500L);
        AccessibilityNodeInfo g = com.acse.ottn.b.c().g(accessibilityService, "位置信息");
        String b2 = n4.b();
        j(accessibilityService);
        if (g == null) {
            h2.a(f1968a, "startOppoLocation start");
            AccessibilityNodeInfo j = com.acse.ottn.b.c().j(accessibilityService, "始终允许");
            AccessibilityNodeInfo j2 = com.acse.ottn.b.c().j(accessibilityService, "允许");
            if (j != null) {
                h2.a(f1968a, "startOppoLocation nodeInfo1 is not null");
                com.acse.ottn.b.c().g(j);
                com.acse.ottn.b.c().a(300L);
                if (!"oneplus".equals(b2)) {
                    b(accessibilityService, 2);
                    return;
                } else {
                    n3.a().a("battery_white", Boolean.FALSE);
                    b(accessibilityService, 3);
                    return;
                }
            }
            if (j2 != null) {
                h2.a(f1968a, "startOppoLocation nodeInfo2 is not null");
                com.acse.ottn.b.c().g(j2);
                com.acse.ottn.b.c().a(300L);
                b(accessibilityService, 2);
                return;
            }
            h2.a(f1968a, "click oppo x y");
            AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
            Rect rect = new Rect();
            rootInActiveWindow.getBoundsInParent(rect);
            int i = rect.right;
            int i2 = rect.bottom;
            int i3 = i / 2;
            int i4 = (i2 / 2) - (i2 / 8);
            h2.a(f1968a, "x=" + i + "   y=" + i2 + "   x1 =" + i3 + "   y1=" + i4);
            com.acse.ottn.b.c().a(accessibilityService, i3, i4);
            b(accessibilityService, 3);
            return;
        }
        h2.a(f1968a, "startOppoLocation nodeInfo is not null");
        com.acse.ottn.b.c().g(g);
        com.acse.ottn.b.c().a(500L);
        AccessibilityNodeInfo j3 = com.acse.ottn.b.c().j(ShopHelperService.mService, "始终允许");
        AccessibilityNodeInfo j4 = com.acse.ottn.b.c().j(accessibilityService, "允许");
        if (j3 != null) {
            h2.a(f1968a, "startOppoLocation nodeInfo1 is not null");
            com.acse.ottn.b.c().g(j3);
            com.acse.ottn.b.c().a(300L);
            if ("oneplus".equals(b2)) {
                b(accessibilityService, 3);
            } else {
                b(accessibilityService, 2);
            }
        } else if (j4 != null) {
            h2.a(f1968a, "startOppoLocation nodeInfo2 is not null");
            com.acse.ottn.b.c().g(j4);
            com.acse.ottn.b.c().a(300L);
            b(accessibilityService, 2);
        } else if (Build.VERSION.SDK_INT >= 35) {
            h2.a(f1968a, "current oppo android version 15");
            TimerTask timerTask = d;
            if (timerTask != null) {
                timerTask.cancel();
                d = null;
            }
            com.acse.ottn.b.c().a(500L);
            int c2 = n4.c(accessibilityService);
            int b3 = n4.b(accessibilityService);
            StringBuilder sb = new StringBuilder();
            sb.append("current x=");
            int i5 = c2 / 2;
            sb.append(i5);
            sb.append("   current y=");
            int i6 = b3 / 3;
            sb.append(i6);
            h2.a(f1968a, sb.toString());
            com.acse.ottn.b.c().a(accessibilityService, i5, (i6 * 11) / 10);
            b(accessibilityService, 3);
        }
        if (Build.VERSION.SDK_INT != 34) {
            h2.a(f1968a, "open location is faile");
            n3.a().a("battery_white", Boolean.FALSE);
            return;
        }
        h2.a(f1968a, "current oppo android version 14");
        TimerTask timerTask2 = d;
        if (timerTask2 != null) {
            timerTask2.cancel();
            d = null;
        }
        int c3 = n4.c(accessibilityService);
        int b4 = n4.b(accessibilityService);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("current x=");
        int i7 = c3 / 2;
        sb2.append(i7);
        sb2.append("   current y=");
        int i8 = b4 / 2;
        int i9 = i8 + 100;
        sb2.append(i9);
        h2.a(f1968a, sb2.toString());
        com.acse.ottn.b.c().a(accessibilityService, i7, i8 - (b4 / 10));
        com.acse.ottn.b.c().a(500L);
        if (!g2.a().a(accessibilityService)) {
            com.acse.ottn.b.c().a(accessibilityService, i7, i9);
        }
        n3.a().a("battery_white", Boolean.FALSE);
        b(accessibilityService, 3);
    }

    @SuppressLint({"NewApi"})
    public static void b(AccessibilityService accessibilityService, boolean z) {
        AccessibilityNodeInfo rootInActiveWindow = accessibilityService.getRootInActiveWindow();
        com.acse.ottn.b.c().a(t0.b().b(200));
        if (z) {
            a(accessibilityService, rootInActiveWindow);
        } else {
            f(accessibilityService);
        }
    }

    public static void a(AccessibilityService accessibilityService, boolean z) {
        try {
            b(accessibilityService, z);
        } catch (Throwable unused) {
        }
    }

    @SuppressLint({"NewApi"})
    public static void a(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo != null) {
            d = n0.a().b(t0.b().b(3000), t0.b().b(300), new b(accessibilityService, null));
        }
    }

    public static void b(AccessibilityService accessibilityService, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            com.acse.ottn.b.c().a(t0.b().b(200));
            n3.a().a("battery_white", Boolean.FALSE);
            com.acse.ottn.b.c().e(accessibilityService);
        }
    }

    @SuppressLint({"NewApi"})
    public static void a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return;
        }
        for (int i = 0; i < accessibilityNodeInfo.getChildCount(); i++) {
            if (accessibilityNodeInfo.getChild(i) != null) {
                if ("androidx.recyclerview.widget.RecyclerView".equals(accessibilityNodeInfo.getClassName())) {
                    e = accessibilityNodeInfo;
                    return;
                }
                a(accessibilityNodeInfo.getChild(i));
            }
        }
    }

    @SuppressLint({"NewApi"})
    public static AccessibilityNodeInfo c(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return null;
        }
        for (int i = 0; i < accessibilityNodeInfo.getChildCount(); i++) {
            if (accessibilityNodeInfo.getChild(i) != null && "android.widget.ListView".equals(accessibilityNodeInfo.getChild(i).getClassName()) && accessibilityNodeInfo.getChild(i).isScrollable()) {
                return accessibilityNodeInfo.getChild(i);
            }
            if (accessibilityNodeInfo.getChild(i) != null) {
                c(accessibilityNodeInfo.getChild(i));
            }
        }
        return null;
    }

    public class a implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f1969a;
        public final /* synthetic */ String b;

        public a(AccessibilityService accessibilityService, String str) {
            this.f1969a = accessibilityService;
            this.b = str;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            try {
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f1969a, this.b);
                if (g != null) {
                    if (f2.d != null) {
                        f2.d.cancel();
                        TimerTask unused = f2.d = null;
                    }
                    com.acse.ottn.b.c().g(g);
                    if (n3.a() != null) {
                        n3 a2 = n3.a();
                        Boolean bool = Boolean.TRUE;
                        a2.a("battery_white", bool);
                        n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool);
                    }
                }
            } catch (Throwable th) {
                h2.a(f2.f1968a, "e =" + th.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            TimerTask unused = f2.d = null;
        }
    }

    public class b implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f1970a;
        public final /* synthetic */ AccessibilityNodeInfo b;

        public b(AccessibilityService accessibilityService, AccessibilityNodeInfo accessibilityNodeInfo) {
            this.f1970a = accessibilityService;
            this.b = accessibilityNodeInfo;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f1970a, "位置信息");
            if (g == null) {
                com.acse.ottn.b.c().b(this.b);
                return;
            }
            if (f2.d != null) {
                f2.d.cancel();
                TimerTask unused = f2.d = null;
            }
            com.acse.ottn.b.c().g(g);
            if (n3.a() != null) {
                n3 a2 = n3.a();
                Boolean bool = Boolean.TRUE;
                a2.a("battery_white", bool);
                n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool);
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h2.a(f2.f1968a, "结束了");
        }
    }

    public static void b(AccessibilityService accessibilityService) {
        AccessibilityNodeInfo a2 = com.acse.ottn.b.c().a(accessibilityService, "始终允许", true);
        if (a2 != null) {
            com.acse.ottn.b.c().g(a2);
            b(accessibilityService, 4);
        }
    }

    public class c implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f1971a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public c(AccessibilityService accessibilityService, String str, String str2) {
            this.f1971a = accessibilityService;
            this.b = str;
            this.c = str2;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            AccessibilityNodeInfo c = f2.c(this.f1971a.getRootInActiveWindow());
            AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.f1971a, this.b);
            if (g == null) {
                if (c != null) {
                    com.acse.ottn.b.c().b(c);
                    return;
                }
                return;
            }
            if (f2.d != null) {
                f2.d.cancel();
                TimerTask unused = f2.d = null;
            }
            if (AssistUtils.BRAND_HON.equals(this.c) || "tianyi".equals(this.c)) {
                com.acse.ottn.b.c().g(g);
                f2.l(this.f1971a);
            } else {
                n3.a().a("battery_white", Boolean.TRUE);
                com.acse.ottn.b.c().g(g);
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            h2.a(f2.f1968a, "结束了");
        }
    }

    public static void a(AccessibilityService accessibilityService, long j) {
        if (j - c.longValue() < 1000) {
            h2.a(f1968a, "间隔 t=" + j + "   System.currentTimeMillis() =" + System.currentTimeMillis());
            h2.a(f1968a, "间隔 time=" + c + "   System.currentTimeMillis()-time =" + (System.currentTimeMillis() - c.longValue()));
            return;
        }
        h2.a(f1968a, "无间隔 t=" + j + "   System.currentTimeMillis() =" + System.currentTimeMillis());
        h2.a(f1968a, "无间隔 time=" + c + "   System.currentTimeMillis()-time =" + (System.currentTimeMillis() - c.longValue()));
        c = Long.valueOf(j);
        com.acse.ottn.b.c().a(200L);
        AccessibilityNodeInfo h = com.acse.ottn.b.c().h(accessibilityService, "始终允许");
        if (h != null) {
            com.acse.ottn.b.c().g(h);
            b(accessibilityService, 2);
        }
    }

    public static void b(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            if (accessibilityNodeInfo != null) {
                for (int i = 0; i < accessibilityNodeInfo.getChildCount(); i++) {
                    if (accessibilityNodeInfo.getChild(i) != null) {
                        b(accessibilityNodeInfo.getChild(i));
                    }
                }
                return;
            }
            return;
        }
        h2.a(f1968a, "recycle1 =" + accessibilityNodeInfo.toString());
        if (accessibilityNodeInfo.getText() != null) {
            h2.a(f1968a, "recycle2 =" + accessibilityNodeInfo.getText().toString());
        }
        if (accessibilityNodeInfo.getContentDescription() != null) {
            h2.a(f1968a, "getContentDescription=" + accessibilityNodeInfo.getContentDescription().toString().trim());
        }
    }

    public static void c(AccessibilityService accessibilityService) {
        com.acse.ottn.b.c().a(100L);
        AccessibilityNodeInfo h = com.acse.ottn.b.c().h(accessibilityService, "仅在使用该应用时允许");
        if (h != null) {
            com.acse.ottn.b.c().g(h);
        }
    }

    public class d implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f1972a;
        public final /* synthetic */ AccessibilityService b;

        public d(String str, AccessibilityService accessibilityService) {
            this.f1972a = str;
            this.b = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            try {
                if (this.f1972a == null) {
                    return;
                }
                AccessibilityNodeInfo g = com.acse.ottn.b.c().g(this.b, this.f1972a);
                if (g == null) {
                    f2.i(this.b);
                    if (f2.e != null) {
                        com.acse.ottn.b.c().b(f2.e);
                        return;
                    }
                    return;
                }
                if (f2.d != null) {
                    f2.d.cancel();
                    TimerTask unused = f2.d = null;
                }
                h2.a(f2.f1968a, "找到了定位");
                com.acse.ottn.b.c().g(g);
                com.acse.ottn.b.c().a(t0.b().b(200));
                AccessibilityNodeInfo g2 = com.acse.ottn.b.c().g(this.b, "始终允许");
                AccessibilityNodeInfo a2 = com.acse.ottn.b.c().a(this.b, "允许", true);
                if (g2 != null) {
                    com.acse.ottn.b.c().g(g2);
                    f2.b(this.b, 1);
                } else if (a2 != null) {
                    com.acse.ottn.b.c().g(a2);
                    f2.b(this.b, 1);
                }
            } catch (Throwable th) {
                h2.a(f2.f1968a, "e =" + th.getMessage());
            }
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            TimerTask unused = f2.d = null;
        }
    }

    public class e implements n0.d {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f1973a;

        public e(AccessibilityService accessibilityService) {
            this.f1973a = accessibilityService;
        }

        @Override // com.acse.ottn.n0.d
        public void a(long j) {
            if (com.acse.ottn.b.c().h(this.f1973a, "定位") == null) {
                h2.a(f2.f1968a, "滑动1 ");
                com.acse.ottn.b c = com.acse.ottn.b.c();
                AccessibilityService accessibilityService = this.f1973a;
                c.a(accessibilityService, n4.c(accessibilityService) / 3, ((n4.b(this.f1973a) * 2) / 3) + 300, (n4.c(this.f1973a) / 3) + 100, n4.b(this.f1973a) / 3, 500);
                return;
            }
            com.acse.ottn.b.c().i(this.f1973a, "定位");
            com.acse.ottn.b.c().a(500L);
            AccessibilityNodeInfo h = com.acse.ottn.b.c().h(this.f1973a, "始终允许");
            if (h != null) {
                if (f2.d != null) {
                    f2.d.cancel();
                    TimerTask unused = f2.d = null;
                }
                h2.a(f2.f1968a, "clickVivoLocation appNodeInfo is not null");
                com.acse.ottn.b.c().g(h);
                if (Build.VERSION.SDK_INT >= 35) {
                    f2.b(this.f1973a, 2);
                    return;
                } else {
                    f2.b(this.f1973a, 1);
                    return;
                }
            }
            if (Build.VERSION.SDK_INT < 35) {
                h2.a(f2.f1968a, "clickVivoLocation appNodeInfo is null");
                h2.a(f2.f1968a, "滑动2");
                com.acse.ottn.b c2 = com.acse.ottn.b.c();
                AccessibilityService accessibilityService2 = this.f1973a;
                c2.a(accessibilityService2, n4.c(accessibilityService2) / 3, ((n4.b(this.f1973a) * 2) / 3) + 300, (n4.c(this.f1973a) / 3) + 100, n4.b(this.f1973a) / 3, 500);
                return;
            }
            if (f2.d != null) {
                f2.d.cancel();
                TimerTask unused2 = f2.d = null;
            }
            com.acse.ottn.b.c().a(500L);
            int c3 = n4.c(this.f1973a);
            int b = n4.b(this.f1973a);
            StringBuilder sb = new StringBuilder();
            sb.append("current x=");
            int i = c3 / 2;
            sb.append(i);
            sb.append("   current y=");
            int i2 = ((b / 3) * 9) / 10;
            sb.append(i2);
            h2.a(f2.f1968a, sb.toString());
            com.acse.ottn.b.c().a(this.f1973a, i, i2);
            f2.b(this.f1973a, 2);
        }

        @Override // com.acse.ottn.n0.d
        public void a() {
            TimerTask unused = f2.d = null;
        }
    }
}
