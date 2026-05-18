package com.byazt.xe;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.BundleUtil;
import com.igexin.assist.control.xiaomi.XmSystemUtils;
import com.igexin.assist.util.AssistUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;

@com.byazt.od.st(st = {0, 1, 292, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t {
    public static final CharSequence st = "sony";
    public static final CharSequence ix = "amigo";
    public static final CharSequence l = "funtouch";

    public static String ax() {
        if (!t()) {
            return "";
        }
        return "coloros_" + st("ro.build.version.opporom") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static String dm() {
        if (!lg()) {
            return "";
        }
        return "eui_" + st("ro.letv.release.version") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static boolean eb() {
        String st2 = st("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(st2) && st2.toLowerCase(Locale.getDefault()).contains(l);
    }

    public static String ix() {
        return st("ro.build.uiversion") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static String k() {
        return st("ro.vivo.os.build.display.id") + BundleUtil.UNDERLINE_TAG + st("ro.vivo.product.version");
    }

    public static boolean l() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static boolean lg() {
        return !TextUtils.isEmpty(st("ro.letv.release.version"));
    }

    public static String m() {
        if (!l.l()) {
            return "";
        }
        return "miui_" + st(XmSystemUtils.KEY_VERSION_MIUI) + BundleUtil.UNDERLINE_TAG + Build.VERSION.INCREMENTAL;
    }

    public static String mi() {
        return Build.DISPLAY + BundleUtil.UNDERLINE_TAG + st("ro.gn.sv.version");
    }

    public static boolean re() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase(Locale.getDefault()).contains(ix);
    }

    public static String sl() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase(Locale.getDefault()).contains("flyme")) ? "" : str;
    }

    public static String st() {
        if (l.l()) {
            return m();
        }
        if (l.k()) {
            return sl();
        }
        if (t()) {
            return ax();
        }
        String v = v();
        if (!TextUtils.isEmpty(v)) {
            return v;
        }
        if (eb()) {
            return k();
        }
        if (re()) {
            return mi();
        }
        if (l()) {
            return ix();
        }
        String dm = dm();
        return !TextUtils.isEmpty(dm) ? dm : Build.DISPLAY;
    }

    public static boolean t() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase(Locale.getDefault()).contains(AssistUtils.BRAND_OPPO);
    }

    public static String v() {
        String st2 = l.st();
        if (st2 == null || !st2.toLowerCase(Locale.getDefault()).contains("emotionui")) {
            return "";
        }
        return st2 + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    private static String st(String str) {
        BufferedReader bufferedReader;
        String str2 = "";
        try {
            Process exec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
            bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()), 1024);
            try {
                str2 = bufferedReader.readLine();
                exec.destroy();
                re.st(bufferedReader);
                return str2;
            } catch (Throwable unused) {
                re.st(bufferedReader);
                return str2;
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
    }
}
