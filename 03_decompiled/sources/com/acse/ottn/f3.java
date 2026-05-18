package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import java.io.ObjectStreamException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class f3 {

    /* renamed from: a, reason: collision with root package name */
    public static f3 f1974a = null;
    public static String b = "OpenMobileLocationPermissionUtil";

    public static f3 a() {
        if (f1974a == null) {
            synchronized (f3.class) {
                try {
                    if (f1974a == null) {
                        f1974a = new f3();
                    }
                } finally {
                }
            }
        }
        return f1974a;
    }

    public final Object b() throws ObjectStreamException {
        return f1974a;
    }

    public boolean a(AccessibilityService accessibilityService, String str) {
        h2.a(b, "openPermission");
        if (!str.contains("com.android") || !str.contains(".ui.GrantPermissionsActivity")) {
            return false;
        }
        d.d().e(accessibilityService);
        if (!n3.a().a("battery_white")) {
            return true;
        }
        n3.a().a("battery_white", Boolean.FALSE);
        b.c().a(300L);
        String e = n3.a().e("location_permission_state");
        if (e.equals("1")) {
            AccessibilityNodeInfo a2 = b.c().a(accessibilityService, "允许本次使用", true);
            if (a2 != null) {
                b.c().g(a2);
                return true;
            }
            AccessibilityNodeInfo a3 = b.c().a(accessibilityService, "仅在使用中允许", true);
            if (a3 != null) {
                b.c().g(a3);
                return true;
            }
            AccessibilityNodeInfo a4 = b.c().a(accessibilityService, "仅使用期间允许", true);
            if (a4 != null) {
                b.c().g(a4);
                return true;
            }
            AccessibilityNodeInfo a5 = b.c().a(accessibilityService, "本次使用允许", true);
            if (a5 != null) {
                b.c().g(a5);
                return true;
            }
            AccessibilityNodeInfo a6 = b.c().a(accessibilityService, "本次运行允许", true);
            if (a6 != null) {
                b.c().g(a6);
                return true;
            }
            AccessibilityNodeInfo a7 = b.c().a(accessibilityService, "本次使用时允许", true);
            if (a7 != null) {
                b.c().g(a7);
                return true;
            }
            AccessibilityNodeInfo a8 = b.c().a(accessibilityService, "仅本次使用时允许", true);
            if (a8 != null) {
                b.c().g(a8);
                return true;
            }
            AccessibilityNodeInfo a9 = b.c().a(accessibilityService, "允许", true);
            if (a9 != null) {
                b.c().g(a9);
                return true;
            }
        } else if (e.equals("2")) {
            AccessibilityNodeInfo h = b.c().h(accessibilityService, "权限管理");
            if (h != null) {
                Rect rect = new Rect();
                h.getBoundsInScreen(rect);
                int i = (rect.left + rect.right) / 2;
                h2.a(b, "x=" + i);
                int i2 = rect.bottom;
                int i3 = rect.top;
                int i4 = ((i2 - i3) / 2) + i3;
                n3.a().a("battery_white", Boolean.TRUE);
                try {
                    b.c().a(accessibilityService, i, i4);
                } catch (Throwable unused) {
                }
                h2.a(b, "点击了");
                return true;
            }
            AccessibilityNodeInfo h2 = b.c().h(accessibilityService, "始终允许");
            if (h2 != null && h2.getText() != null) {
                h2.a(b, h2.toString());
                if (h2.getText().equals("始终允许")) {
                    b.c().g(h2);
                    return true;
                }
                if (h2.getText().toString().equals("若同意，您可以去设置为始终允许。")) {
                    Rect rect2 = new Rect();
                    h2.getBoundsInScreen(rect2);
                    int i5 = rect2.right - rect2.left;
                    h2.a(b, "x=" + i5);
                    int i6 = rect2.bottom;
                    int i7 = rect2.top;
                    int i8 = ((i6 - i7) / 2) + i7;
                    if (b.c().a(accessibilityService, i5, i8)) {
                        b.c().a(1000L);
                        b.c().a(accessibilityService, i5, i8);
                    }
                    h2.a(b, "点击了");
                    n3.a().a("battery_white", Boolean.TRUE);
                    return true;
                }
            }
            AccessibilityNodeInfo h3 = b.c().h(accessibilityService, "在“设置”中允许");
            if (h3 != null) {
                h2.a(b, "在“设置”中允许");
                Rect rect3 = new Rect();
                h3.getBoundsInScreen(rect3);
                int i9 = (rect3.left + rect3.right) / 2;
                h2.a(b, "x=" + i9);
                b.c().a(accessibilityService, i9, rect3.bottom + (-30));
                h2.a(b, "点击了");
                n3.a().a("battery_white", Boolean.TRUE);
                return true;
            }
            AccessibilityNodeInfo h4 = b.c().h(accessibilityService, "去设为始终允许");
            if (h4 != null) {
                Rect rect4 = new Rect();
                h4.getBoundsInScreen(rect4);
                int i10 = (rect4.left + rect4.right) / 2;
                h2.a(b, "x=" + i10);
                b.c().a(accessibilityService, i10, rect4.bottom + (-30));
                h2.a(b, "点击了");
                n3.a().a("battery_white", Boolean.TRUE);
                return true;
            }
            AccessibilityNodeInfo a10 = b.c().a(accessibilityService, "允许", true);
            if (a10 != null) {
                b.c().g(a10);
            }
        }
        return true;
    }
}
