package com.tianmu.d.a;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class r {
    private static File a(Context context) {
        String c = c(context);
        a(c);
        return new File(c);
    }

    public static File b(Context context) {
        return new File(a(context, true), "video-cache");
    }

    public static String c(Context context) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        if (externalFilesDir != null) {
            return externalFilesDir.getAbsolutePath();
        }
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return "";
        }
        return cacheDir.getAbsolutePath() + File.separator + Environment.DIRECTORY_MOVIES;
    }

    private static File a(Context context, boolean z) {
        File file;
        try {
            file = a(context);
        } catch (Exception unused) {
            file = null;
        }
        if (file == null) {
            file = context.getCacheDir();
        }
        if (file != null) {
            return file;
        }
        String str = "/data/data/" + context.getPackageName() + "/cache/";
        StringBuilder sb = new StringBuilder();
        sb.append("Can't define system cache directory! '");
        sb.append(str);
        sb.append("%s' will be used.");
        return new File(str);
    }

    private static boolean a(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        return file.mkdirs();
    }
}
