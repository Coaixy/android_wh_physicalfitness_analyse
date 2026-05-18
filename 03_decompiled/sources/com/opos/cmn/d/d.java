package com.opos.cmn.d;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.opos.cmn.i.j;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d {
    public static String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(com.opos.cmn.an.e.b.a.b());
        String str = File.separator;
        sb.append(str);
        sb.append(".mob_ad");
        sb.append(str);
        sb.append(".material");
        sb.append(str);
        sb.append(".video");
        return sb.toString();
    }

    public static String b(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getExternalFilesDir(".mob_ad").getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append(".material");
        sb.append(str);
        sb.append(".video");
        return sb.toString();
    }

    private static String c(Context context, String str) {
        if (com.opos.cmn.an.d.a.a(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getExternalFilesDir(".mob_ad").getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(".material");
        sb.append(str2);
        sb.append(".video");
        sb.append(str2);
        sb.append(b.a(str));
        return sb.toString();
    }

    public static String a(Context context, String str) {
        if (!com.opos.cmn.an.e.b.a.a()) {
            return "";
        }
        if (a(context)) {
            String a2 = a(str);
            if (com.opos.cmn.an.e.b.a.a(a2)) {
                return a2;
            }
        }
        String c = c(context, str);
        return com.opos.cmn.an.e.b.a.a(c) ? c : "";
    }

    @TargetApi(29)
    public static String b(Context context, String str) {
        return (!com.opos.cmn.an.e.b.a.a() || com.opos.cmn.an.d.a.a(str)) ? "" : c(context, str);
    }

    public static String a(Context context, String str, String str2) {
        if (!com.opos.cmn.an.e.b.a.a()) {
            return "";
        }
        if (a(context)) {
            String a2 = a(str);
            if (b.a(a2, str2)) {
                return a2;
            }
        }
        String c = c(context, str);
        return b.a(c, str2) ? c : "";
    }

    private static String a(String str) {
        if (com.opos.cmn.an.d.a.a(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(com.opos.cmn.an.e.b.a.b());
        String str2 = File.separator;
        sb.append(str2);
        sb.append(".mob_ad");
        sb.append(str2);
        sb.append(".material");
        sb.append(str2);
        sb.append(".video");
        sb.append(str2);
        sb.append(b.a(str));
        return sb.toString();
    }

    public static boolean a(Context context) {
        int i;
        boolean isExternalStorageLegacy;
        if (j.a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}) && (i = Build.VERSION.SDK_INT) < 33) {
            if (i < 29) {
                return true;
            }
            isExternalStorageLegacy = Environment.isExternalStorageLegacy();
            if (isExternalStorageLegacy) {
                return true;
            }
        }
        return false;
    }
}
