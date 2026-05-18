package com.byazt.ys;

import android.os.Build;
import android.text.TextUtils;
import com.acse.ottn.r3;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.framework.common.BundleUtil;
import com.igexin.assist.control.xiaomi.XmSystemUtils;
import com.igexin.assist.util.AssistUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 999, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class gi {
    public static final CharSequence l = "sony";
    public static final CharSequence k = "amigo";
    public static final CharSequence eb = "funtouch";
    public static final ExecutorService re = com.byazt.orw.eb.st("romutils", 2, new RejectedExecutionHandler() { // from class: com.byazt.ys.gi.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    });
    public static boolean st = false;
    public static boolean ix = false;

    @com.byazt.od.st(st = {0, 1, 999, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME})
    public static class st implements Callable<String> {
        public final String st;

        public st(String str) {
            this.st = str;
        }

        @Override // java.util.concurrent.Callable
        public String call() throws Exception {
            long currentTimeMillis = System.currentTimeMillis();
            String ix = gi.ix(this.st);
            com.byazt.orw.ix.st(r3.f2146a, "property:" + ix + ",getSystemProperty use time :" + (System.currentTimeMillis() - currentTimeMillis));
            if (!TextUtils.isEmpty(ix)) {
                try {
                    com.byazt.orw.ix.l(r3.f2146a, "SP-getPropertyFromSP:".concat(String.valueOf(ix)));
                    qj.st("rom_info", com.byazt.cm.ix.getContext()).st("rom_property_info", ix);
                } catch (Throwable unused) {
                }
            }
            return ix;
        }
    }

    public static String ax() {
        return l("ro.build.version.emui");
    }

    public static boolean dm() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(k);
    }

    public static String e() {
        if (ek()) {
            try {
                return "smartisan_".concat(String.valueOf(l("ro.smartisan.version")));
            } catch (Throwable unused) {
            }
        }
        return Build.DISPLAY;
    }

    public static boolean eb() {
        if (!ix) {
            try {
                Class.forName("miui.os.Build");
                st = true;
                ix = true;
                return true;
            } catch (Exception unused) {
                ix = true;
            }
        }
        return st;
    }

    public static boolean ek() {
        return "smartisan".equalsIgnoreCase(Build.MANUFACTURER) || "smartisan".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean f() {
        String str = Build.MANUFACTURER;
        return !TextUtils.isEmpty(str) && str.toLowerCase().contains(AssistUtils.BRAND_OPPO);
    }

    private static String g() {
        try {
            String ix2 = qj.st("rom_info", com.byazt.cm.ix.getContext()).ix("rom_property_info", "");
            com.byazt.orw.ix.ix(r3.f2146a, "get Property From SP...=".concat(String.valueOf(ix2)));
            return ix2;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean ix() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    public static String iy() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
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
        return l("ro.build.uiversion") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static String lg() {
        return Build.DISPLAY + BundleUtil.UNDERLINE_TAG + l("ro.gn.sv.version");
    }

    public static String m() {
        if (!v()) {
            return "";
        }
        return "eui_" + l("ro.letv.release.version") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static boolean mi() {
        String l2 = l("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(l2) && l2.toLowerCase().contains(eb);
    }

    public static String q() {
        if (!f()) {
            return "";
        }
        return "coloros_" + l("ro.build.version.opporom") + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static String re() {
        return l("ro.vivo.os.build.display.id") + BundleUtil.UNDERLINE_TAG + l("ro.vivo.product.version");
    }

    public static String sl() {
        if (!eb()) {
            return "";
        }
        return "miui_" + l(XmSystemUtils.KEY_VERSION_MIUI) + BundleUtil.UNDERLINE_TAG + Build.VERSION.INCREMENTAL;
    }

    public static String t() {
        String ax = ax();
        if (ax == null || !ax.toLowerCase().contains("emotionui")) {
            return "";
        }
        return ax + BundleUtil.UNDERLINE_TAG + Build.DISPLAY;
    }

    public static boolean v() {
        return !TextUtils.isEmpty(l("ro.letv.release.version"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String ix(String str) {
        com.byazt.ze.iy iyVar = (com.byazt.ze.iy) com.byazt.zx.l.st("system_info");
        return iyVar != null ? iyVar.get(str) : "";
    }

    private static String l(String str) {
        String str2;
        try {
            str2 = g();
            try {
                if (TextUtils.isEmpty(str2)) {
                    FutureTask futureTask = new FutureTask(new st(str));
                    re.execute(futureTask);
                    str2 = (String) futureTask.get(1L, TimeUnit.SECONDS);
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str2 = "";
        }
        return str2 == null ? "" : str2;
    }

    public static String st() {
        if (ek()) {
            return e();
        }
        if (eb()) {
            return sl();
        }
        if (ix()) {
            return iy();
        }
        if (f()) {
            return q();
        }
        String t = t();
        if (!TextUtils.isEmpty(t)) {
            return t;
        }
        if (mi()) {
            return re();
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
}
