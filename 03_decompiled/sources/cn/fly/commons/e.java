package cn.fly.commons;

import android.os.SystemClock;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class e {
    public static boolean a() {
        return a(o.a("0036dkdiJd")) && CSCenter.getInstance().isOaidEnable();
    }

    public static boolean b() {
        return a(o.a("003dgd"));
    }

    public static boolean c() {
        return a(o.a("003AfgdiFd"));
    }

    public static boolean d() {
        return a(o.a("003(fgUgd"));
    }

    public static boolean e() {
        return a(o.a("002gd")) && CSCenter.getInstance().isLocationDataEnable();
    }

    public static boolean f() {
        return a(o.a("003Rdk*gd")) && CSCenter.getInstance().isLocationDataEnable();
    }

    public static boolean g() {
        return a(o.a("003[efdkYd")) && CSCenter.getInstance().isLocationDataEnable();
    }

    public static boolean h() {
        return a(o.a("003WfffiVd"));
    }

    public static boolean i() {
        return a("na");
    }

    public static boolean j() {
        return SystemClock.elapsedRealtime() - m.a().c() <= ((long) ((Integer) c.a(o.a("003'fidi9i"), 600)).intValue()) * 1000;
    }

    private static boolean a(String str) {
        List list = (List) c.a(o.a("003<fidkBc"), (Object) null);
        if (o.a("003'dkdi$d").equals(str)) {
            if (list == null || !list.contains(o.a("003SdkdiNd"))) {
                return false;
            }
        } else if ("na".equals(str)) {
            if (list == null || !list.contains("na")) {
                return false;
            }
        } else if (list != null && !list.contains(str)) {
            return false;
        }
        return true;
    }
}
