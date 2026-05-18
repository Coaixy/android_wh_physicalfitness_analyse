package com.byazt.flx;

import android.app.Application;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.ip.re;
import com.byazt.qi.lg;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.igexin.push.core.b;
import java.io.File;
import java.io.FileFilter;

@com.byazt.od.st(st = {0, 1, 1231, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static File ix;
    public static File l;
    public static File st;

    public static String dm(String str, int i) {
        return lg.ax() ? st(str, "version-".concat(String.valueOf(i)), "apk", "temp", "oat", com.byazt.hiw.ix.st()) : st(str, "version-".concat(String.valueOf(i)), "dalvik-cache");
    }

    private static void eb() {
        if (st == null) {
            File file = new File(Zeus.getAppApplication().getFilesDir(), MediationConstant.ADN_PANGLE + com.byazt.cjq.lg.l);
            st = file;
            st(file);
        }
    }

    public static String ix() {
        Application appApplication = Zeus.getAppApplication();
        if (ix == null) {
            File downloadDir = GlobalParam.getInstance().getDownloadDir();
            if (downloadDir == null) {
                downloadDir = new File(appApplication.getFilesDir(), ".pangle" + com.byazt.cjq.lg.ix);
            }
            ix = downloadDir;
        }
        return st(ix);
    }

    public static String k() {
        Application appApplication = Zeus.getAppApplication();
        try {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                return null;
            }
            File externalFilesDir = appApplication.getExternalFilesDir(".pangle" + com.byazt.cjq.lg.ix);
            if (externalFilesDir != null) {
                return st(externalFilesDir);
            }
            return null;
        } catch (Exception e) {
            re.st(e);
            return null;
        }
    }

    public static String l() {
        Application appApplication = Zeus.getAppApplication();
        if (l == null) {
            l = new File(appApplication.getFilesDir(), ".pangle" + com.byazt.cjq.lg.st);
        }
        return st(l);
    }

    public static String lg(String str, int i) {
        return st(str, "version-".concat(String.valueOf(i)), "secondary-dexes");
    }

    public static boolean m(@NonNull String str, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(st());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(str);
        sb.append(str2);
        sb.append("version-");
        sb.append(i);
        return new File(sb.toString()).exists();
    }

    public static String mi(String str, int i) {
        return new File(st(str, "version-".concat(String.valueOf(i)), "apk", "temp")).getPath();
    }

    public static String re(String str, int i) {
        return new File(st(str, "version-".concat(String.valueOf(i)), "apk")).getPath();
    }

    public static String sl(String str, int i) {
        return new File(st(str, "version-".concat(String.valueOf(i)), b.X), "config.json").getPath();
    }

    public static String st(File file) {
        if (file == null) {
            return null;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getPath();
    }

    public static File[] v(String str, int i) {
        String st2 = st(str, "version-".concat(String.valueOf(i)), "dex");
        if (TextUtils.isEmpty(st2)) {
            return null;
        }
        return new File(st2).listFiles(new FileFilter() { // from class: com.byazt.flx.l.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file.isFile() && file.getName().endsWith(".dex");
            }
        });
    }

    public static String eb(String str, int i) {
        return new File(st(str, "version-".concat(String.valueOf(i)), "apk", "temp"), "base-1.apk").getPath();
    }

    private static String st(String... strArr) {
        eb();
        File file = st;
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    file = new File(file, str);
                }
            }
        }
        return st(file);
    }

    public static String l(String str, int i) {
        if (lg.ax()) {
            return st(str, "version-".concat(String.valueOf(i)), "apk", "oat", com.byazt.hiw.ix.st());
        }
        return st(str, "version-".concat(String.valueOf(i)), "dalvik-cache");
    }

    public static String k(String str, int i) {
        return st(str, "version-".concat(String.valueOf(i)), "lib");
    }

    public static String ix(String str, int i) {
        return new File(st(str, "version-".concat(String.valueOf(i)), "apk"), "base-1.apk").getPath();
    }

    public static String st() {
        eb();
        return st.getPath();
    }

    public static String st(String str, int i) {
        eb();
        File file = st;
        String[] strArr = {str, "version-".concat(String.valueOf(i))};
        for (int i2 = 0; i2 < 2; i2++) {
            String str2 = strArr[i2];
            if (!TextUtils.isEmpty(str2)) {
                file = new File(file, str2);
            }
        }
        if (file != null) {
            return file.getPath();
        }
        return null;
    }

    public static String st(String str) {
        return st(str);
    }

    public static String st(String str, int i, String str2) {
        return new File(st(str, "version-".concat(String.valueOf(i)), "dex"), str2).getPath();
    }
}
