package com.tianmu.c.i.b;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    public static String a(Context context) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir != null) {
            return externalFilesDir.getAbsolutePath();
        }
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return "";
        }
        return cacheDir.getAbsolutePath() + File.separator + Environment.DIRECTORY_DOWNLOADS;
    }

    public static String a(String str, Context context) {
        String a2 = a(context);
        if (!TextUtils.isEmpty(a2)) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(a2);
            if (a(stringBuffer.toString())) {
                return stringBuffer.toString() + File.separator + str;
            }
        }
        return null;
    }

    private static boolean a(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        return file.mkdirs();
    }
}
