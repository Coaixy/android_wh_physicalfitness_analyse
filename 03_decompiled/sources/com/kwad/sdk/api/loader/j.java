package com.kwad.sdk.api.loader;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class j {
    private static File aHv;
    private static final String aHw;

    static {
        aHw = Eu() ? "dynamic_apk" : "dynamic.apk";
    }

    public static String A(Context context, String str) {
        return i(new File(w(context, str), "libs")).getPath();
    }

    public static void B(final Context context, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.kwad.sdk.api.a.a.a(new com.kwad.sdk.api.a.b() { // from class: com.kwad.sdk.api.loader.j.1
            @Override // com.kwad.sdk.api.a.b
            public final void doTask() {
                try {
                    File[] listFiles = j.x(context, str).getParentFile().listFiles();
                    if (listFiles == null || listFiles.length <= 0) {
                        return;
                    }
                    for (File file : listFiles) {
                        if (i.M(str, file.getName().substring(file.getName().indexOf("-") + 1))) {
                            j.h(file);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        });
    }

    private static boolean Eu() {
        int i = Build.VERSION.SDK_INT;
        return i == 30 || i == 31 || i == 32;
    }

    private static File bq(Context context) {
        if (aHv == null) {
            aHv = i(new File(context.getApplicationInfo().dataDir, "ksad_dynamic"));
        }
        return aHv;
    }

    public static void h(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                h(file2);
            }
        }
        file.delete();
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
        if ((file.exists() && file.isDirectory()) || !com.kwad.sdk.api.a.oF.booleanValue()) {
            return file;
        }
        throw new RuntimeException("Can not ensureDir:" + file);
    }

    public static void j(File file) {
        try {
            h(file);
        } catch (Exception unused) {
        }
    }

    public static File v(Context context, String str) {
        return new File(bq(context), "dynamic-" + System.currentTimeMillis() + "-" + str + com.huawei.hms.ads.dynamicloader.b.b);
    }

    public static String w(Context context, String str) {
        return i(new File(bq(context), "apk-" + str)).getPath();
    }

    public static File x(Context context, String str) {
        return i(new File(bq(context), "apk-" + str));
    }

    public static String y(Context context, String str) {
        return new File(w(context, str), aHw).getPath();
    }

    public static String z(Context context, String str) {
        return i(new File(w(context, str), "dex")).getPath();
    }
}
