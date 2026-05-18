package com.opos.cmn.d;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.opos.cmn.i.j;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a {
    public static String a() {
        return com.opos.cmn.an.e.b.a.b() + File.separator + "MobDownload";
    }

    public static String b(Context context) {
        return c(context);
    }

    public static String c(Context context) {
        return context.getExternalFilesDir("MobDownload").getAbsolutePath();
    }

    public static String a(Context context, String str) {
        return !com.opos.cmn.an.e.b.a.a() ? "" : b(context, str);
    }

    private static String b(Context context, String str) {
        if (com.opos.cmn.an.d.a.a(str)) {
            return "";
        }
        return context.getExternalFilesDir("MobDownload").getAbsolutePath() + File.separator + b.a(str);
    }

    public static boolean a(Context context) {
        boolean isExternalStorageLegacy;
        if (!j.a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return true;
        }
        isExternalStorageLegacy = Environment.isExternalStorageLegacy();
        return isExternalStorageLegacy;
    }
}
