package com.byazt.iv;

import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.igexin.assist.control.xiaomi.XmSystemUtils;
import com.igexin.assist.util.AssistUtils;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 111, 11})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class qj {
    public static int dm = Integer.MAX_VALUE;
    public static int ix;
    public static String lg;
    public static String mi;
    public static int st;
    public static final CharSequence l = "sony";
    public static final CharSequence k = "amigo";
    public static final CharSequence eb = "funtouch";
    public static final CharSequence re = "origin";

    @com.byazt.od.st(st = {0, 1, 111, 1215})
    public static class st implements Callable<String> {
        public String st;

        public st(String str) {
            this.st = str;
        }

        @Override // java.util.concurrent.Callable
        public String call() throws Exception {
            System.currentTimeMillis();
            String ix = qj.ix(this.st);
            System.currentTimeMillis();
            if (!TextUtils.isEmpty(ix)) {
                try {
                    vr.st("rom_info").put("rom_property_info", ix);
                } catch (Throwable unused) {
                }
            }
            return ix;
        }
    }

    public static boolean ax() {
        return !TextUtils.isEmpty(ix("ro.letv.release.version"));
    }

    public static int c() {
        try {
            return (int) Os.sysconf(OsConstants._SC_PAGESIZE);
        } catch (Throwable unused) {
            return 4097;
        }
    }

    public static String dm() {
        return "vivo_" + ix("ro.vivo.os.build.display.id") + BundleUtil.UNDERLINE_TAG + ix("ro.vivo.product.version");
    }

    private static String dw() {
        if (e()) {
            return l();
        }
        if (g()) {
            return k();
        }
        if (i()) {
            return eb();
        }
        String re2 = re();
        if (!TextUtils.isEmpty(re2)) {
            return re2;
        }
        if (mi()) {
            return dm();
        }
        if (lg()) {
            return v();
        }
        if (sl()) {
            return ix();
        }
        String t = t();
        if (!TextUtils.isEmpty(t)) {
            return t;
        }
        if (Build.MANUFACTURER.toLowerCase(Locale.ROOT).contains("oneplus")) {
            return "oneplus_" + Build.DISPLAY + BundleUtil.UNDERLINE_TAG + Build.VERSION.INCREMENTAL;
        }
        if (x()) {
            return "honor_" + jf();
        }
        if (m()) {
            return "freeme_" + jf();
        }
        return Build.DISPLAY + BundleUtil.UNDERLINE_TAG + Build.VERSION.INCREMENTAL;
    }

    public static boolean e() {
        if (st == 0) {
            try {
                Class.forName("miui.os.Build");
                st = 1;
            } catch (Exception unused) {
            }
        }
        return st == 1;
    }

    public static String eb() {
        if (!i()) {
            return "";
        }
        return "coloros_" + ix("ro.build.version.kllkrom") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static String ek() {
        if (TextUtils.isEmpty(lg)) {
            lg = dw();
        }
        return lg;
    }

    public static boolean f() {
        try {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str)) {
                if (str.toLowerCase().contains(AssistUtils.BRAND_OPPO)) {
                    return true;
                }
                return str.toLowerCase().contains("realme");
            }
        } catch (Exception e) {
            com.byazt.hd.ax.k("romUtil", e.getMessage());
        }
        return false;
    }

    public static boolean g() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    private static String gi() {
        String str = Build.DISPLAY + BundleUtil.UNDERLINE_TAG + Build.VERSION.INCREMENTAL;
        String str2 = Build.MANUFACTURER;
        if (e()) {
            return "miui_".concat(String.valueOf(str));
        }
        if (iy()) {
            return "huawei_".concat(String.valueOf(str));
        }
        Locale locale = Locale.ROOT;
        return str2.toLowerCase(locale).contains(AssistUtils.BRAND_OPPO) ? "oppo_".concat(String.valueOf(str)) : str2.toLowerCase(locale).contains(AssistUtils.BRAND_VIVO) ? "vivo_".concat(String.valueOf(str)) : str2.toLowerCase(locale).contains("oneplus") ? "oneplus_".concat(String.valueOf(str)) : str;
    }

    public static boolean i() {
        if (dm == Integer.MAX_VALUE) {
            String str = Build.MANUFACTURER;
            String sl = uh.sl("kllk");
            if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.ROOT).contains(sl)) {
                dm = 0;
            } else {
                dm = 1;
            }
        }
        return dm == 1;
    }

    public static String ix() {
        return ix("ro.build.uiversion") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static boolean iy() {
        if (ix == 0) {
            try {
                Class.forName("com.huawei.system.BuildEx");
                ix = 1;
            } catch (Exception unused) {
            }
        }
        return ix == 1;
    }

    public static String jf() {
        return l("ro.build.version.emui");
    }

    public static String k() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static String l() {
        if (!e()) {
            return "";
        }
        return "miui_" + ix(XmSystemUtils.KEY_VERSION_MIUI) + BundleUtil.UNDERLINE_TAG + Build.VERSION.INCREMENTAL;
    }

    public static boolean lg() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(k);
    }

    public static boolean m() {
        try {
            return "FreemeOS".equalsIgnoreCase(ix("ro.build.freemeos_label"));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean mi() {
        String ix2 = ix("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(ix2)) {
            return false;
        }
        return ix2.toLowerCase().contains(eb) || ix2.toLowerCase().contains("origin");
    }

    public static boolean p() {
        try {
            String str = Build.BRAND;
            if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith(AssistUtils.BRAND_HW)) {
                String str2 = Build.MANUFACTURER;
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                if (!str2.toLowerCase().startsWith(AssistUtils.BRAND_HW)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean q() {
        try {
            String str = Build.MANUFACTURER;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.toLowerCase().contains(AssistUtils.BRAND_VIVO);
        } catch (Exception e) {
            com.byazt.hd.ax.k("romUtils", e.getMessage());
            return false;
        }
    }

    private static String qj() {
        try {
            return vr.st("rom_info").get("rom_property_info", "");
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String re() {
        String jf = jf();
        if (jf == null) {
            return "";
        }
        if (!jf.toLowerCase().contains("emotionui") && !jf.toLowerCase().contains("magicui")) {
            return "";
        }
        return jf + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static boolean sl() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static String st() {
        if (TextUtils.isEmpty(mi)) {
            mi = gi();
        }
        return mi;
    }

    public static String t() {
        if (!ax()) {
            return "";
        }
        return "eui_" + ix("ro.letv.release.version") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static String v() {
        return Build.DISPLAY + BundleUtil.UNDERLINE_TAG + ix("ro.gn.sv.version");
    }

    public static boolean x() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(AssistUtils.BRAND_HON)) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith(AssistUtils.BRAND_HON)) || "HONOR".equalsIgnoreCase(str2);
    }

    public static String ix(String str) {
        com.byazt.ze.iy iyVar = (com.byazt.ze.iy) com.byazt.zx.l.st("system_info");
        return iyVar != null ? iyVar.get(str) : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String l(String str) {
        String str2;
        try {
            str2 = qj();
            try {
                if (TextUtils.isEmpty(str2)) {
                    final com.byazt.id.dm dmVar = new com.byazt.id.dm(new st(str), 5, 2);
                    com.byazt.id.mi.l(new com.byazt.id.lg("getSystemPropertyTask") { // from class: com.byazt.iv.qj.1
                        @Override // java.lang.Runnable
                        public void run() {
                            dmVar.run();
                        }
                    });
                    str2 = (String) dmVar.get(1L, TimeUnit.SECONDS);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str2 = "";
        }
        return str2 == null ? "" : str2;
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            str = jf();
        }
        return (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("emotionui")) || p();
    }
}
