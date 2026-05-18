package com.acse.ottn;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.acse.ottn.util.HelpShopAppUtil;
import com.alibaba.idst.nui.FileUtil;
import com.hjq.permissions.Permission;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.igexin.assist.util.AssistUtils;
import com.opos.acs.st.STManager;
import java.io.ObjectStreamException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class g2 {
    public static g2 c = null;
    public static String d = "acse_LocationRequsesPermissionUtil";

    /* renamed from: a, reason: collision with root package name */
    public LocationManager f1987a;
    public LocationListener b = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g2 g2Var = g2.this;
            LocationManager locationManager = g2Var.f1987a;
            if (locationManager != null) {
                locationManager.removeUpdates(g2Var.b);
                g2.this.f1987a = null;
            }
        }
    }

    public class b implements LocationListener {
        public b() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(@NonNull Location location) {
            g2 g2Var = g2.this;
            LocationManager locationManager = g2Var.f1987a;
            if (locationManager != null) {
                locationManager.removeUpdates(g2Var.b);
                g2.this.f1987a = null;
            }
            String a2 = g2.this.a(location.getLongitude());
            String a3 = g2.this.a(location.getLatitude());
            n3.a().b("longitude", a3);
            n3.a().b("latitude", a2);
            h2.a("liuqiang-->", a3 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + a2);
            p4.a().b(6, "获取到定位", " lat + lon=" + a2 + a3);
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(@NonNull String str) {
            p4.a().b(6, "获取到定位", "定位结束");
            h2.a("liuqiang-->", "定位结束");
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(@NonNull String str) {
            p4.a().b(6, "获取到定位", "定位完成");
            h2.a("liuqiang-->", "定位完成");
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            p4.a().b(6, "获取到定位", "位置变化");
            h2.a("liuqiang-->", "位置变化");
        }
    }

    public static void e(Activity activity) {
        n3.a().b("OpenPermissionName", "权限管理");
        n3 a2 = n3.a();
        Boolean bool = Boolean.TRUE;
        a2.a("battery_white", bool);
        n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool);
        int i = Build.VERSION.SDK_INT;
        Intent intent = new Intent();
        try {
            try {
                intent.setComponent(i >= 28 ? ComponentName.unflattenFromString("com.huawei.systemmanager/.startupmgr.ui.StartupNormalAppListActivity") : ComponentName.unflattenFromString("com.huawei.systemmanager/.appcontrol.activity.StartupAppControlActivity"));
                activity.startActivity(intent);
            } catch (Exception unused) {
                intent.setComponent(ComponentName.unflattenFromString("com.android.settings/.Settings$AppAndNotificationDashboardActivity"));
                activity.startActivityForResult(intent, 10010);
            }
        } catch (Exception unused2) {
        }
    }

    public final Object b() throws ObjectStreamException {
        return c;
    }

    public void c(Context context) {
        if (context.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0 && context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
            return;
        }
        ActivityCompat.requestPermissions((Activity) context, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 1000);
    }

    public void d(Activity activity) {
        Intent intent = new Intent();
        try {
            intent.setComponent(new ComponentName("com.android.settings", "com.android.settings.HWSettings"));
            activity.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public void f(Activity activity) {
        String b2 = n4.b();
        if (o1.c().e()) {
            e(activity);
            return;
        }
        if (AssistUtils.BRAND_VIVO.equals(b2)) {
            h(activity);
            return;
        }
        if (AssistUtils.BRAND_OPPO.equals(b2) || "realme".equals(b2)) {
            g(activity);
            return;
        }
        if ("xiaomi".equals(b2) || "redmi".equals(b2) || "blackshark".equals(b2)) {
            i(activity);
            return;
        }
        if ("oneplus".equals(b2)) {
            g(activity);
            return;
        }
        int c2 = n3.a().c("location_permission_size");
        if (c2 == 1) {
            n3.a().a("location_permission_size", 2);
            a().c(activity);
        } else if (c2 == 2) {
            n3.a().a("location_permission_size", 3);
        }
        a().b(activity);
    }

    public final void g(Activity activity) {
        if ("".equals(l0.w)) {
            return;
        }
        Intent intent = new Intent();
        n3 a2 = n3.a();
        Boolean bool = Boolean.TRUE;
        a2.a(com.hihonor.adsdk.base.g.j.e.a.n0, bool);
        n3.a().a("battery_white", bool);
        try {
            try {
                intent.setFlags(268435456);
                intent.putExtra(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, l0.w);
                intent.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity"));
                activity.startActivityForResult(intent, 10010);
            } catch (Exception unused) {
                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.setData(Uri.fromParts("package", l0.w, null));
                activity.startActivityForResult(intent2, 10010);
            }
        } catch (Exception unused2) {
            intent.setFlags(268435456);
            intent.putExtra("pkg_name", l0.w);
            intent.putExtra("app_name", o1.c().b());
            intent.putExtra("class_name", "com.welab.notificationdemo.MainActivity");
            intent.setComponent(new ComponentName("com.coloros.notificationmanager", "com.coloros.notificationmanager.AppDetailPreferenceActivity"));
            activity.startActivityForResult(intent, 10010);
        }
    }

    public final void h(Activity activity) {
        n3 a2 = n3.a();
        Boolean bool = Boolean.TRUE;
        a2.a("battery_white", bool);
        n3.a().b("location_permission_state", "2");
        try {
            n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, bool);
            Intent intent = new Intent();
            intent.setClassName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.SoftPermissionDetailActivity");
            intent.putExtra("packagename", l0.w);
            intent.putExtra(STManager.KEY_TAB_ID, "1");
            activity.startActivityForResult(intent, 10010);
        } catch (Exception unused) {
            n3.a().a(com.hihonor.adsdk.base.g.j.e.a.n0, Boolean.FALSE);
        }
    }

    public final void i(Activity activity) {
        n3 a2 = n3.a();
        Boolean bool = Boolean.TRUE;
        a2.a(com.hihonor.adsdk.base.g.j.e.a.n0, bool);
        n3.a().a("battery_white", bool);
        n3.a().b("location_permission_state", "2");
        try {
            String b2 = n4.b();
            if ("xiaomi".equals(b2) || "redmi".equals(b2) || "blackshark".equals(b2)) {
                n3.a().b("OpenPermissionName", "定位");
                Intent intent = new Intent();
                ComponentName componentName = new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
                intent.putExtra("extra_pkgname", activity.getPackageName());
                intent.setComponent(componentName);
                intent.addFlags(268435456);
                activity.startActivityForResult(intent, 10010);
            }
        } catch (Exception unused) {
            Intent intent2 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent2.setData(Uri.parse("package:" + activity.getPackageName()));
            n3.a().a("battery_white", Boolean.TRUE);
            activity.startActivityForResult(intent2, 10010);
        }
    }

    public boolean b(Context context) {
        return context.checkSelfPermission(Permission.ACCESS_BACKGROUND_LOCATION) == 0;
    }

    public static g2 a() {
        if (c == null) {
            synchronized (g2.class) {
                try {
                    if (c == null) {
                        c = new g2();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void b(Activity activity) {
        n3.a().b("location_permission_state", "2");
        ActivityCompat.requestPermissions(activity, new String[]{Permission.ACCESS_BACKGROUND_LOCATION}, 1000);
    }

    public void c(Activity activity) {
        n3.a().b("location_permission_state", "1");
        ActivityCompat.requestPermissions(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 1018);
    }

    public void c() {
        String str;
        if (HelpShopAppUtil.getContext() != null && a("request_startLocation", 10000)) {
            p4.a().b(4, "开始定位", " 0000");
            h2.a("liuqiang-->", "开始定位=");
            this.f1987a = (LocationManager) HelpShopAppUtil.getContext().getSystemService("location");
            boolean z = ContextCompat.checkSelfPermission(HelpShopAppUtil.getContext(), "android.permission.ACCESS_FINE_LOCATION") == 0;
            boolean z2 = ContextCompat.checkSelfPermission(HelpShopAppUtil.getContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0;
            if (z) {
                str = "1";
            } else if (z2) {
                str = "2";
            } else {
                str = "3";
            }
            n3.a().b("location_state", str);
            if (z || z2) {
                this.f1987a.requestLocationUpdates("network", 0L, 0.0f, this.b);
                new Handler().postDelayed(new a(), 5000L);
            }
        }
    }

    public boolean a(Context context) {
        return context.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0 && context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public void a(Activity activity) {
        if (activity.checkSelfPermission(Permission.ACCESS_BACKGROUND_LOCATION) == 0) {
            return;
        }
        n3.a().a("battery_white", Boolean.TRUE);
        n3.a().b("location_permission_state", "2");
        ActivityCompat.requestPermissions(activity, new String[]{Permission.ACCESS_BACKGROUND_LOCATION}, 10019);
    }

    public final boolean a(String str, int i) {
        if (i == 0) {
            i = 500;
        }
        long d2 = n3.a().d("coupon_" + str);
        h2.a(d, "controlCouponShow appPageName =" + str + "-----" + (System.currentTimeMillis() - d2));
        if (System.currentTimeMillis() - d2 < i) {
            h2.a(d, "controlCouponShow return false ");
            return false;
        }
        n3.a().a("coupon_" + str, System.currentTimeMillis());
        h2.a(d, "controlCouponShow return true");
        return true;
    }

    public final String a(double d2) {
        String str;
        double abs = Math.abs(d2);
        String replace = String.valueOf(Double.valueOf(abs)).replace(FileUtil.FILE_EXTENSION_SEPARATOR, "");
        if (abs >= 100.0d) {
            str = "3";
        } else if (abs < 10.0d) {
            str = abs > 1.0d ? "1" : "0";
        } else {
            str = "2";
        }
        if (d2 > 0.0d) {
            return "1" + str + replace;
        }
        return "0" + str + replace;
    }
}
