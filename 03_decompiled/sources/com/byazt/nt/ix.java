package com.byazt.nt;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.io.FileFilter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@com.byazt.od.st(st = {0, 1, 1028, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class ix {
    public static File ix(Context context) {
        return st(new File(context.getCacheDir(), "pangle_com.byted.pangle"));
    }

    public static boolean k(Context context) {
        File file = new File(context.getFilesDir(), "/pangle_p/com.byted.pangle");
        if (!file.exists()) {
            return false;
        }
        final StringBuilder sb = new StringBuilder("^version-(\\d+)$");
        File[] listFiles = file.listFiles(new FileFilter() { // from class: com.byazt.nt.ix.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                if (file2 == null) {
                    return false;
                }
                try {
                    Matcher matcher = Pattern.compile(sb.toString()).matcher(file2.getName());
                    String group = matcher.find() ? matcher.group() : "";
                    return (TextUtils.isEmpty(group) ? 0 : Integer.parseInt(group.substring(8))) > 7421;
                } catch (Exception e) {
                    com.byazt.ip.re.st(e);
                    return file2.getName().matches(sb.toString());
                }
            }
        });
        return (listFiles == null || listFiles.length == 0) ? false : true;
    }

    public static File l(Context context) {
        return st(new File(context.getExternalCacheDir(), "pangle_com.byted.pangle"));
    }

    private static File st(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static SharedPreferences ix(Context context, String str, int i) {
        return i == 0 ? com.byazt.zx.k.st(context, st(str), i) : com.byazt.zx.k.st(context, str, i);
    }

    public static File st(Context context) {
        return st(new File(context.getFilesDir(), "pangle_com.byted.pangle"));
    }

    public static File st(Context context, String str) {
        return st(new File(context.getExternalFilesDir(str), "pangle_com.byted.pangle"));
    }

    public static File st(Context context, String str, int i) {
        return i == 0 ? st(new File(context.getDir(str, i), "pangle_com.byted.pangle")) : context.getDir(str, i);
    }

    private static String st(String str) {
        return "pangle_com.byted.pangle_" + str;
    }
}
