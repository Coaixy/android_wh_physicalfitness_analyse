package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.igexin.assist.util.AssistUtils;
import java.io.ObjectStreamException;
import kotlin.text.Typography;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class g3 {

    /* renamed from: a, reason: collision with root package name */
    public static g3 f1990a = null;
    public static String b = "OpenMobilePermissionUtil";

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AccessibilityService f1991a;

        public a(AccessibilityService accessibilityService) {
            this.f1991a = accessibilityService;
        }

        @Override // java.lang.Runnable
        public void run() {
            z4.b(this.f1991a);
        }
    }

    public static g3 a() {
        if (f1990a == null) {
            synchronized (g3.class) {
                try {
                    if (f1990a == null) {
                        f1990a = new g3();
                    }
                } finally {
                }
            }
        }
        return f1990a;
    }

    public boolean b() {
        String b2 = n4.b();
        return AssistUtils.BRAND_HW.equals(b2) || AssistUtils.BRAND_HON.equals(b2) || "tdtech".equals(b2) || "tyh612m".equals(b2);
    }

    public boolean c() {
        String b2 = n4.b();
        return AssistUtils.BRAND_HW.equals(b2) || AssistUtils.BRAND_HON.equals(b2) || AssistUtils.BRAND_OPPO.equals(b2) || AssistUtils.BRAND_VIVO.equals(b2) || "xiaomi".equals(b2) || "redmi".equals(b2) || "realme".equals(b2) || "oneplus".equals(b2) || "blackshark".equals(b2) || "samsung".equals(b2);
    }

    public boolean d() {
        return e() || c();
    }

    public boolean e() {
        return "tyh612m".equals(n4.p());
    }

    public final Object f() throws ObjectStreamException {
        return f1990a;
    }

    public boolean a(AccessibilityService accessibilityService, String str) {
        String str2;
        char c;
        String str3;
        if (n3.a() == null) {
            return false;
        }
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1837416467:
                str2 = "battery_white_samsung";
                if (str.equals("com.iqoo.powersaving.fuelgauge.PowerRankActivity")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1818146895:
                str2 = "battery_white_samsung";
                if (str.equals("com.huawei.systemmanager.power.ui.DetailOfSoftConsumptionActivity")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1736638048:
                str2 = "battery_white_samsung";
                if (str.equals("com.oplusos.securitypermission.permission.PermissionGroupsActivity")) {
                    c = 2;
                    c2 = c;
                    break;
                }
                break;
            case -1711619133:
                str2 = "battery_white_samsung";
                if (str.equals("com.originui.widget.dialog.f")) {
                    c = 3;
                    c2 = c;
                    break;
                }
                break;
            case -1711619131:
                str2 = "battery_white_samsung";
                if (str.equals("com.originui.widget.dialog.h")) {
                    c = 4;
                    c2 = c;
                    break;
                }
                break;
            case -1697916220:
                str2 = "battery_white_samsung";
                if (str.equals("com.android.packageinstaller.permission.ui.AppPermissionActivity")) {
                    c = 5;
                    c2 = c;
                    break;
                }
                break;
            case -1510049100:
                str2 = "battery_white_samsung";
                if (str.equals("android.app.Dialog")) {
                    c = 6;
                    c2 = c;
                    break;
                }
                break;
            case -1508581269:
                str2 = "battery_white_samsung";
                if (str.equals("com.huawei.securitycenter.permission.ui.activity.PermissionSettingActivity")) {
                    c = 7;
                    c2 = c;
                    break;
                }
                break;
            case -1504769691:
                str2 = "battery_white_samsung";
                if (str.equals("com.iqoo.powersaving.PowerSavingManagerActivity")) {
                    c = '\b';
                    c2 = c;
                    break;
                }
                break;
            case -1473395485:
                str2 = "battery_white_samsung";
                if (str.equals("com.miui.permcenter.autostart.AutoStartDetailManagementActivity")) {
                    c = '\t';
                    c2 = c;
                    break;
                }
                break;
            case -1213771616:
                str2 = "battery_white_samsung";
                if (str.equals("com.huawei.security.permission.ui.activity.PermissionSettingActivity")) {
                    c = '\n';
                    c2 = c;
                    break;
                }
                break;
            case -1180184559:
                str2 = "battery_white_samsung";
                if (str.equals("com.android.settings.HWSettings")) {
                    c = 11;
                    c2 = c;
                    break;
                }
                break;
            case -1150447007:
                str2 = "battery_white_samsung";
                if (str.equals("com.oplus.powermanager.fuelgaue.PowerControlActivity")) {
                    c = '\f';
                    c2 = c;
                    break;
                }
                break;
            case -1138471325:
                str2 = "battery_white_samsung";
                if (str.equals("com.coloros.powermanager.fuelgaue.PowerControlActivity")) {
                    c = '\r';
                    c2 = c;
                    break;
                }
                break;
            case -888547196:
                str2 = "battery_white_samsung";
                if (str.equals("com.android.settings.SubSettings")) {
                    c = 14;
                    c2 = c;
                    break;
                }
                break;
            case -801027931:
                str2 = "battery_white_samsung";
                if (str.equals("com.hihonor.securitycenter.permission.ui.activity.MainActivity")) {
                    c = 15;
                    c2 = c;
                    break;
                }
                break;
            case -694209271:
                str2 = "battery_white_samsung";
                if (str.equals("com.hihonor.systemmanager.power.ui.DetailOfSoftConsumptionActivity")) {
                    c = 16;
                    c2 = c;
                    break;
                }
                break;
            case -671860274:
                str2 = "battery_white_samsung";
                if (str.equals("com.android.settings.Settings$PasswordGuideActivity")) {
                    c = 17;
                    c2 = c;
                    break;
                }
                break;
            case -638199557:
                str2 = "battery_white_samsung";
                if (str.equals("com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity")) {
                    c = 18;
                    c2 = c;
                    break;
                }
                break;
            case -590540374:
                str2 = "battery_white_samsung";
                if (str.equals("com.oplus.securepay.SecurePayMainActivity")) {
                    c = 19;
                    c2 = c;
                    break;
                }
                break;
            case -520510470:
                str2 = "battery_white_samsung";
                if (str.equals("com.oplus.settings.feature.homepage.OplusSettingsHomepageActivity")) {
                    c = 20;
                    c2 = c;
                    break;
                }
                break;
            case -347181517:
                str2 = "battery_white_samsung";
                if (str.equals("com.vivo.permissionmanager.activity.SoftPermissionDetailActivity")) {
                    c = 21;
                    c2 = c;
                    break;
                }
                break;
            case -102088186:
                str2 = "battery_white_samsung";
                if (str.equals("com.coloros.securitypermission.permission.PermissionGroupsActivity")) {
                    c = 22;
                    c2 = c;
                    break;
                }
                break;
            case -3605999:
                str2 = "battery_white_samsung";
                if (str.equals("com.huawei.systemmanager.appcontrol.activity.StartupAppControlActivity")) {
                    c = 23;
                    c2 = c;
                    break;
                }
                break;
            case 335974848:
                str2 = "battery_white_samsung";
                if (str.equals("com.android.settings.Settings$AppAndNotificationDashboardActivity")) {
                    c = 24;
                    c2 = c;
                    break;
                }
                break;
            case 362914745:
                str2 = "battery_white_samsung";
                if (str.equals("com.hihonor.systemmanager.appcontrol.activity.StartupAppControlActivity")) {
                    c = 25;
                    c2 = c;
                    break;
                }
                break;
            case 366917116:
                str2 = "battery_white_samsung";
                if (str.equals("com.android.permissioncontroller.permission.ui.ManagePermissionsActivity")) {
                    c = 26;
                    c2 = c;
                    break;
                }
                break;
            case 408505592:
                str2 = "battery_white_samsung";
                if (str.equals("com.huawei.security.permission.ui.activity.MainActivity")) {
                    c = 27;
                    c2 = c;
                    break;
                }
                break;
            case 626548678:
                str2 = "battery_white_samsung";
                if (str.equals("com.android.settings.applications.InstalledAppDetailsTop")) {
                    c = 28;
                    c2 = c;
                    break;
                }
                break;
            case 688371313:
                str2 = "battery_white_samsung";
                if (str.equals("com.oplus.settings.OplusSettingsActivity$AppSettingsActivity")) {
                    c = 29;
                    c2 = c;
                    break;
                }
                break;
            case 695606089:
                str2 = "battery_white_samsung";
                if (str.equals("com.android.permissioncontroller.permission.ui.GrantPermissionsActivity")) {
                    c2 = 30;
                    break;
                }
                break;
            case 844891404:
                str2 = "battery_white_samsung";
                if (str.equals("com.miui.permcenter.permissions.PermissionAppsModifyActivity")) {
                    c = 31;
                    c2 = c;
                    break;
                }
                break;
            case 1064378975:
                str2 = "battery_white_samsung";
                if (str.equals("com.vivo.applicationbehaviorengine.ui.ExcessivePowerManagerActivity")) {
                    c = ' ';
                    c2 = c;
                    break;
                }
                break;
            case 1157708154:
                str2 = "battery_white_samsung";
                if (str.equals("com.oplusos.floatwindow.sysfloatwindow.FloatWindowListActivity")) {
                    c2 = '!';
                    break;
                }
                break;
            case 1356567262:
                str2 = "battery_white_samsung";
                if (str.equals("com.vivo.permissionmanager.activity.BgStartUpManagerActivity")) {
                    c = '\"';
                    c2 = c;
                    break;
                }
                break;
            case 1388125120:
                str2 = "battery_white_samsung";
                if (str.equals("com.android.settings.Settings$OverlaySettingsActivity")) {
                    c2 = '#';
                    break;
                }
                break;
            case 1535820958:
                str2 = "battery_white_samsung";
                if (str.equals("com.miui.permcenter.permissions.PermissionsEditorActivity")) {
                    c = Typography.dollar;
                    c2 = c;
                    break;
                }
                break;
            case 1570829571:
                str2 = "battery_white_samsung";
                if (str.equals("com.iqoo.powersaving.activity.ExcessivePowerManagerActivity")) {
                    c = '%';
                    c2 = c;
                    break;
                }
                break;
            case 1577225874:
                str2 = "battery_white_samsung";
                if (str.equals("com.oplusos.securitypermission.permission.ui.handheld.PermissionAppsActivityNew")) {
                    c = Typography.amp;
                    c2 = c;
                    break;
                }
                break;
            case 1647376138:
                str2 = "battery_white_samsung";
                if (str.equals("com.vivo.permissionmanager.activity.FloatWindowManagerActivity")) {
                    c = '\'';
                    c2 = c;
                    break;
                }
                break;
            case 1664890045:
                str2 = "battery_white_samsung";
                if (str.equals("com.miui.appmanager.ApplicationsDetailsActivity")) {
                    c = '(';
                    c2 = c;
                    break;
                }
                break;
            case 1722840595:
                str2 = "battery_white_samsung";
                if (str.equals("com.hihonor.securitycenter.permission.ui.activity.PermissionSettingActivity")) {
                    c = ')';
                    c2 = c;
                    break;
                }
                break;
            case 1784217206:
                str2 = "battery_white_samsung";
                if (str.equals("com.miui.permcenter.settings.OtherPermissionsActivity")) {
                    c = '*';
                    c2 = c;
                    break;
                }
                break;
            case 1799810893:
                str2 = "battery_white_samsung";
                if (str.equals("com.huawei.securitycenter.permission.ui.activity.MainActivity")) {
                    c = '+';
                    c2 = c;
                    break;
                }
                break;
            case 1916443872:
                str2 = "battery_white_samsung";
                if (str.equals("com.coloros.floatwindow.sysfloatwindow.FloatWindowListActivity")) {
                    c = ',';
                    c2 = c;
                    break;
                }
                break;
            case 2095881023:
                str2 = "battery_white_samsung";
                if (str.equals("com.android.settings.Settings$AppDrawOverlaySettingsActivity")) {
                    c = '-';
                    c2 = c;
                    break;
                }
                break;
            case 2141154850:
                str2 = "battery_white_samsung";
                if (str.equals("com.coloros.safecenter.sysfloatwindow.FloatWindowListActivity")) {
                    c = '.';
                    c2 = c;
                    break;
                }
                break;
            default:
                str2 = "battery_white_samsung";
                break;
        }
        switch (c2) {
            case 0:
            case '\b':
                z4.b();
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                z4.d(accessibilityService);
                return true;
            case 1:
            case 16:
                String a2 = s0.d().a();
                String e = n3.a().e("notification_data");
                String a3 = n3.a().a("notification_data", "0");
                if (a2.equals(e) || !a3.equals("0")) {
                    return true;
                }
                n3.a().b("notification_data", a2);
                s1.g(accessibilityService);
                return true;
            case 2:
            case 22:
            case 26:
                String b2 = n4.b();
                if ("samsung".equals(b2)) {
                    str3 = str2;
                    if (!n3.a().a(str3)) {
                        return true;
                    }
                } else {
                    str3 = str2;
                    if (!n3.a().a("battery_white")) {
                        return true;
                    }
                }
                h2.a(b, "oppo location");
                d.d().e(accessibilityService);
                n3 a4 = n3.a();
                Boolean bool = Boolean.FALSE;
                a4.a("battery_white", bool);
                n3.a().a(str3, bool);
                if (!"realme".equals(b2) && !AssistUtils.BRAND_OPPO.equals(b2) && !"oneplus".equals(b2)) {
                    if (!AssistUtils.BRAND_HW.equals(b2) && !AssistUtils.BRAND_HON.equals(b2)) {
                        if (!"samsung".equals(b2)) {
                            return true;
                        }
                        h2.a(b, "samsungoppo location");
                        d.d().e(accessibilityService);
                        n3.a().a("battery_white", bool);
                        f2.d(accessibilityService);
                        return true;
                    }
                    b.c().a(200L);
                    f2.b(accessibilityService);
                    return true;
                }
                b.c().a(200L);
                f2.m(accessibilityService);
                return true;
            case 3:
            case 4:
                if (!n3.a().a("allow_button")) {
                    return true;
                }
                z4.c = "1";
                n3.a().a("allow_button", Boolean.FALSE);
                b.c().a(t0.b().b(100));
                AccessibilityNodeInfo g = b.c().g(accessibilityService, "允许");
                if (g != null) {
                    h2.a(b, "找到允许");
                    n3.a().a("correlation_start", Boolean.TRUE);
                    b.c().g(g);
                    b.c().a(t0.b().b(500));
                    z4.h(accessibilityService);
                    return true;
                }
                h2.a(b, "info1 is null");
                return true;
            case 5:
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                f2.l(accessibilityService);
                return true;
            case 6:
                if (!n3.a().a("battery_white") || !"samsung".equals(n4.b())) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                b.c().a(100L);
                AccessibilityNodeInfo h = b.c().h(accessibilityService, "允许");
                if (h == null) {
                    return true;
                }
                b.c().g(h);
                return true;
            case 7:
            case '\n':
            case ')':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3 a5 = n3.a();
                Boolean bool2 = Boolean.FALSE;
                a5.a("battery_white", bool2);
                if (n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0)) {
                    n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool2);
                    f2.a(accessibilityService, false);
                    return true;
                }
                s1.c(accessibilityService, false);
                return true;
            case '\t':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                p2.i(accessibilityService);
                return true;
            case 11:
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                n3.a().a("battery_white", Boolean.FALSE);
                s1.k(accessibilityService);
                return false;
            case '\f':
            case '\r':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                h3.a(accessibilityService, System.currentTimeMillis());
                return true;
            case 14:
                String b3 = n4.b();
                if (n3.a().a("pay_secure")) {
                    n3.a().a("pay_secure", Boolean.FALSE);
                    b.c().a(500L);
                    if (n3.a().e("sys_text").equals("系统安全") && Build.VERSION.SDK_INT == 35) {
                        n3.a().b("sys_text", "");
                        h3.p(accessibilityService);
                        return true;
                    }
                    h3.l(accessibilityService);
                    return true;
                }
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                if (("redmi".equals(b3) || "xiaomi".equals(b3)) && Build.VERSION.SDK_INT >= 30) {
                    p2.e(accessibilityService);
                    return true;
                }
                if (!"oneplus".equals(b3) && !AssistUtils.BRAND_OPPO.equals(b3) && !"realme".equals(b3)) {
                    return true;
                }
                if (!b.c().a()) {
                    e3.c(accessibilityService);
                    return true;
                }
                if (Build.VERSION.SDK_INT < 35) {
                    return true;
                }
                h3.f(accessibilityService);
                return true;
            case 15:
            case 27:
            case '+':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3 a6 = n3.a();
                Boolean bool3 = Boolean.FALSE;
                a6.a("battery_white", bool3);
                if (n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0)) {
                    b.c().a(100L);
                    n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool3);
                    f2.a(accessibilityService, true);
                    return true;
                }
                s1.c(accessibilityService, true);
                return true;
            case 17:
                if (!n3.a().a("pay_secure")) {
                    return true;
                }
                n3.a().b("sys_text", "");
                n3.a().a("pay_secure", Boolean.FALSE);
                b.c().a(300L);
                h3.p(accessibilityService);
                return true;
            case 18:
            case 23:
            case 25:
                h2.a(s1.f2150a, "find");
                if (!n3.a().a("battery_white")) {
                    h2.a(s1.f2150a, "battery_white is false");
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                if (b()) {
                    h2.a(s1.f2150a, com.igexin.push.core.b.B);
                    s1.b(accessibilityService, true);
                }
                return true;
            case 19:
                if (!n3.a().a("pay_secure")) {
                    return true;
                }
                n3.a().a("pay_secure", Boolean.FALSE);
                b.c().a(300L);
                h3.m(accessibilityService);
                return true;
            case 20:
                if (n3.a().a("pay_secure")) {
                    n3.a().a("pay_secure", Boolean.FALSE);
                    h3.o(accessibilityService);
                    return true;
                }
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                n3.a().a("battery_white", Boolean.FALSE);
                h3.k(accessibilityService);
                return true;
            case 21:
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3 a7 = n3.a();
                Boolean bool4 = Boolean.FALSE;
                a7.a("battery_white", bool4);
                if (n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0)) {
                    n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool4);
                    b.c().a(200L);
                    f2.g(accessibilityService);
                    return true;
                }
                new Handler(Looper.getMainLooper()).postDelayed(new a(accessibilityService), 200L);
                return true;
            case 24:
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3 a8 = n3.a();
                Boolean bool5 = Boolean.FALSE;
                a8.a("battery_white", bool5);
                if (!b()) {
                    return true;
                }
                if (n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0)) {
                    n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool5);
                    f2.e(accessibilityService);
                    return true;
                }
                s1.c(accessibilityService);
                return true;
            case 28:
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                String b4 = n4.b();
                d.d().e(accessibilityService);
                n3 a9 = n3.a();
                Boolean bool6 = Boolean.FALSE;
                a9.a("battery_white", bool6);
                if (!AssistUtils.BRAND_OPPO.equals(b4) && !"realme".equals(b4) && !"oneplus".equals(b4)) {
                    return true;
                }
                if (n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0)) {
                    n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool6);
                    b.c().a(300L);
                    f2.k(accessibilityService);
                    return true;
                }
                h3.d(accessibilityService);
                return true;
            case 29:
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                if (Build.VERSION.SDK_INT >= 35) {
                    h3.f(accessibilityService);
                    break;
                }
                break;
            case 30:
                if (!TextUtils.isEmpty(n3.a().e("sys_dialog_text"))) {
                    h3.n(accessibilityService);
                    return true;
                }
                if (n3.a().a("pay_secure")) {
                    n3.a().a("pay_secure", Boolean.FALSE);
                    b.c().a(300L);
                    h3.q(accessibilityService);
                    return true;
                }
                if (!n3.a().a("click_state")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                f2.c(accessibilityService);
                return true;
            case 31:
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                f2.a(accessibilityService, System.currentTimeMillis());
                return true;
            case ' ':
            case '%':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                h2.a(b, "clickServiceBackgroundHight init");
                n3.a().a("battery_white", Boolean.FALSE);
                d.d().e(accessibilityService);
                b.c().a(200L);
                z4.a(accessibilityService, System.currentTimeMillis());
                return true;
            case '!':
            case ',':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                String b5 = n4.b();
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                if ((!"realme".equals(b5) && !AssistUtils.BRAND_OPPO.equals(b5) && !"oneplus".equals(b5)) || b.c().f()) {
                    return true;
                }
                h3.i(accessibilityService);
                return true;
            case '\"':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                z4.a(accessibilityService, true);
                return true;
            case '#':
                if (!n3.a().a("battery_white")) {
                    h2.a(b, "settings.Settings$OverlaySettingsActivity is fasle");
                    return true;
                }
                String b6 = n4.b();
                h2.a(b, "settings.Settings$OverlaySettingsActivity is fasle");
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                if (!"redmi".equals(b6) && !"xiaomi".equals(b6) && !"blackshark".equals(b6)) {
                    if ("oneplus".equals(b6)) {
                        h2.a(b, "settings.Settings$OverlaySettingsActivity is oneplus");
                        b.c().a(true);
                        e3.f(accessibilityService);
                        return true;
                    }
                    if ("samsung".equals(b6)) {
                        h2.a(b, "settings.Settings$OverlaySettingsActivity is samsung");
                        b.c().a(true);
                        y3.e(accessibilityService);
                        return true;
                    }
                    if (!AssistUtils.BRAND_OPPO.equals(b6) && !"realme".equals(b6)) {
                        if (!b()) {
                            return true;
                        }
                        h2.a(b, "settings.Settings$OverlaySettingsActivity is huawei");
                        b.c().a(true);
                        s1.h(accessibilityService);
                        return true;
                    }
                    if (Build.VERSION.SDK_INT < 33) {
                        return true;
                    }
                    h2.a(b, "settings.Settings$OverlaySettingsActivity is oppo");
                    b.c().a(true);
                    e3.f(accessibilityService);
                    return true;
                }
                h2.a(b, "settings.Settings$OverlaySettingsActivity is xiaomi");
                n3.a().a("battery_white", Boolean.TRUE);
                b.c().a(true);
                p2.j(accessibilityService);
                return true;
            case '$':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3 a10 = n3.a();
                Boolean bool7 = Boolean.FALSE;
                a10.a("battery_white", bool7);
                h2.a(b, "clickHouTaiShowPage倒计时 =3" + n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0));
                if (n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0)) {
                    n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool7);
                    f2.h(accessibilityService);
                    return true;
                }
                h2.a(b, "clickHouTaiShowPage倒计时 =1");
                p2.d(accessibilityService);
                return true;
            case '&':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                String b7 = n4.b();
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                if ((!"realme".equals(b7) && !AssistUtils.BRAND_OPPO.equals(b7) && !"oneplus".equals(b7)) || b.c().f()) {
                    return true;
                }
                h3.h(accessibilityService);
                return true;
            case '\'':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                z4.a(accessibilityService, false);
                return true;
            case '(':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                b.c().a(300L);
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                p2.b("自启动", accessibilityService);
                return true;
            case '*':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                h2.a(b, "clickHouTaiShowPage倒计时 =2");
                p2.d(accessibilityService);
                return true;
            case '-':
                break;
            case '.':
                if (!n3.a().a("battery_white")) {
                    return true;
                }
                String b8 = n4.b();
                d.d().e(accessibilityService);
                n3.a().a("battery_white", Boolean.FALSE);
                if ((!AssistUtils.BRAND_OPPO.equals(b8) && !"realme".equals(b8)) || b.c().f()) {
                    return true;
                }
                h3.j(accessibilityService);
                return true;
            default:
                return false;
        }
        String b9 = n4.b();
        h2.a(b, "current phone is " + b9);
        if (!n3.a().a("battery_white")) {
            return true;
        }
        d.d().e(accessibilityService);
        n3.a().a("battery_white", Boolean.FALSE);
        if (b()) {
            s1.a(accessibilityService, System.currentTimeMillis(), false);
            return true;
        }
        if (AssistUtils.BRAND_VIVO.equals(b9)) {
            z4.c(accessibilityService);
            return true;
        }
        if (!"redmi".equals(b9) && !"xiaomi".equals(b9) && !"blackshark".equals(b9)) {
            if (!"oneplus".equals(b9)) {
                return true;
            }
            e3.c(accessibilityService);
            return true;
        }
        p2.e(accessibilityService);
        return true;
    }
}
