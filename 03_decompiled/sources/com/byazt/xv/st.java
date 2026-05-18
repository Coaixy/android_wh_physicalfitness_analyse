package com.byazt.xv;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.acse.ottn.n4;
import com.acse.ottn.p3;
import com.byazt.hd.ax;
import com.byazt.oeb.lg;
import com.byazt.oeb.t;
import com.huawei.hms.framework.common.BundleUtil;
import com.igexin.assist.control.xiaomi.XmSystemUtils;
import com.igexin.assist.util.AssistUtils;
import java.util.Locale;

@com.byazt.od.st(st = {0, 1, 783, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final CharSequence st = "sony";
    public static final CharSequence ix = "amigo";
    public static final CharSequence l = "funtouch";
    public static final AbstractC0313st<Boolean> k = new AbstractC0313st<Boolean>() { // from class: com.byazt.xv.st.1
        @Override // com.byazt.xv.st.AbstractC0313st
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public Boolean ix(Object... objArr) {
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                return Boolean.valueOf(n4.f2076a.equals(cls.getMethod("getOsBrand", null).invoke(cls, null)));
            } catch (Throwable unused) {
                return Boolean.FALSE;
            }
        }
    };

    @com.byazt.od.st(st = {0, 1, 783, 230})
    /* renamed from: com.byazt.xv.st$st, reason: collision with other inner class name */
    public static abstract class AbstractC0313st<T> {
        public volatile T st;

        public abstract T ix(Object... objArr);

        public final T l(Object... objArr) {
            if (this.st == null) {
                synchronized (this) {
                    try {
                        if (this.st == null) {
                            this.st = ix(objArr);
                        }
                    } finally {
                    }
                }
            }
            return this.st;
        }
    }

    public static boolean ax() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return !TextUtils.isEmpty((String) cls.getDeclaredMethod(p3.f, String.class).invoke(cls, "ro.build.version.emui"));
        } catch (Exception e) {
            ax.k("Honor", e.getMessage());
            return false;
        }
    }

    public static boolean c() {
        if ("lenovo".equalsIgnoreCase(Build.BRAND) || "motorola".equalsIgnoreCase(Build.MANUFACTURER)) {
            return true;
        }
        String str = Build.FINGERPRINT;
        if (!TextUtils.isEmpty(str)) {
            return str.contains("VIBEUI_V2");
        }
        String ix2 = ix("ro.build.version.incremental");
        return !TextUtils.isEmpty(ix2) && ix2.contains("VIBEUI_V2");
    }

    public static boolean dm() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(ix);
    }

    public static boolean dw() {
        return qj().toUpperCase().contains("NUBIA");
    }

    public static String e() {
        if (!ek()) {
            return "";
        }
        return "miui_" + ix(XmSystemUtils.KEY_VERSION_MIUI) + BundleUtil.UNDERLINE_TAG + Build.VERSION.INCREMENTAL;
    }

    public static String eb() {
        return ix("ro.vivo.os.build.display.id") + BundleUtil.UNDERLINE_TAG + ix("ro.vivo.product.version");
    }

    public static boolean ek() {
        try {
            return Class.forName("miui.os.Build").getName().length() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String f() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static boolean g() {
        if (Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            return true;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("XIAOMI") || str.equalsIgnoreCase("REDMI");
    }

    public static boolean gi() {
        return qj().toUpperCase().contains("ASUS");
    }

    public static boolean i() {
        String str = Build.BRAND;
        if (str == null) {
            return false;
        }
        return str.toLowerCase(Locale.ENGLISH).contains(AssistUtils.BRAND_MZ);
    }

    public static String ix() {
        if (ek()) {
            return e();
        }
        if (re()) {
            return f();
        }
        if (q()) {
            return jf();
        }
        String iy = iy();
        if (!TextUtils.isEmpty(iy)) {
            return iy;
        }
        if (mi()) {
            return eb();
        }
        if (dm()) {
            return lg();
        }
        if (k()) {
            return l();
        }
        String m = m();
        return !TextUtils.isEmpty(m) ? m : Build.DISPLAY;
    }

    public static String iy() {
        String st2 = st();
        if (st2 == null) {
            return "";
        }
        if (!st2.toLowerCase().contains("emotionui") && !st2.toLowerCase().contains("magicui")) {
            return "";
        }
        return st2 + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static String jf() {
        if (!q()) {
            return "";
        }
        return "coloros_" + ix("ro.build.version.opporom") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static boolean k() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static String l() {
        return ix("ro.build.uiversion") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static String lg() {
        return Build.DISPLAY + BundleUtil.UNDERLINE_TAG + ix("ro.gn.sv.version");
    }

    public static String m() {
        if (!v()) {
            return "";
        }
        return "eui_" + ix("ro.letv.release.version") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static boolean mi() {
        String ix2 = ix("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(ix2) && ix2.toLowerCase().contains(l);
    }

    public static boolean p() {
        return "OnePlus".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean q() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().contains(AssistUtils.BRAND_OPPO) || str.toLowerCase().contains("realme");
    }

    private static String qj() {
        String str = Build.MANUFACTURER;
        return str == null ? "" : str.trim();
    }

    public static boolean re() {
        String str = Build.DISPLAY;
        return (!TextUtils.isEmpty(str) && str.contains("Flyme")) || "flyme".equals(Build.USER);
    }

    public static boolean sl() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(AssistUtils.BRAND_HW)) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith(AssistUtils.BRAND_HW);
    }

    public static String st() {
        return ix("ro.build.version.emui");
    }

    public static boolean t() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith(AssistUtils.BRAND_HON)) {
            return true;
        }
        String str2 = Build.MANUFACTURER;
        return (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith(AssistUtils.BRAND_HON)) || "HONOR".equalsIgnoreCase(str2);
    }

    public static boolean v() {
        return !TextUtils.isEmpty(ix("ro.letv.release.version"));
    }

    public static boolean x() {
        return "samsung".equalsIgnoreCase(Build.BRAND) || "samsung".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            str = st();
        }
        return (!TextUtils.isEmpty(str) && (str.toLowerCase().contains("emotionui") || str.toLowerCase().contains("magicui"))) || sl() || t();
    }

    public static boolean st(Context context) {
        return qj().toUpperCase().contains("HUAWEI");
    }

    private static String ix(String str) {
        String st2 = lg.st(str);
        return !TextUtils.isEmpty(st2) ? st2 : t.st(str);
    }
}
