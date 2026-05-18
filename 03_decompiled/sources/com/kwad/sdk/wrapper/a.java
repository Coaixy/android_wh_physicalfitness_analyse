package com.kwad.sdk.wrapper;

import android.content.Context;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class a {
    private static File aHv;

    private static File bq(Context context) {
        if (aHv == null) {
            aHv = i(new File(context.getApplicationInfo().dataDir, "ksad_dynamic"));
        }
        return aHv;
    }

    private static File i(File file) {
        if (file.exists() && file.isFile()) {
            file.delete();
        }
        if (file.exists() && file.isDirectory()) {
            return file;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.exists()) {
            file.isDirectory();
        }
        return file;
    }

    private static String w(Context context, String str) {
        return i(new File(bq(context), "apk-" + str)).getPath();
    }

    public static String y(Context context, String str) {
        File file = new File(w(context, str), "dynamic.apk");
        return file.exists() ? file.getPath() : new File(w(context, str), "dynamic_apk").getPath();
    }
}
