package com.umeng.socialize.c.b;

import android.content.Context;
import com.umeng.socialize.utils.SLog;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {
    public static void a() {
    }

    private static void b(Context context) {
        File[] listFiles = new File(context.getExternalFilesDir(null), c.f11513a).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (File file : listFiles) {
            file.delete();
        }
    }

    public static void a(Context context) {
        try {
            b(context);
        } catch (Exception e) {
            SLog.error(e);
        }
    }
}
