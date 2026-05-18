package com.kwad.sdk.crash.a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ab;
import com.kwad.sdk.utils.y;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static Context aVU;
    private static String bdo;

    public static boolean A(File file) {
        if (file == null) {
            return false;
        }
        return file.exists() || file.mkdirs();
    }

    public static File Qc() {
        File file;
        if (TextUtils.isEmpty(bdo)) {
            Context context = aVU;
            if (context == null) {
                context = ServiceProvider.TU();
            }
            if (context == null) {
                try {
                    context = ab.Hz();
                } catch (Throwable unused) {
                }
            }
            file = context != null ? new File(getDataDir(context), "kwad_ex") : null;
        } else {
            file = new File(bdo);
        }
        if (file != null && !file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public static File Qd() {
        return new File(Qc(), "java_crash/dump");
    }

    public static File Qe() {
        return new File(Qc(), "anr_log/dump");
    }

    public static File Qf() {
        return new File(Qc(), "native_crash_log/dump");
    }

    private static File getDataDir(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return new File(context.getExternalFilesDir(null).getAbsolutePath());
        }
        File dataDir = context.getDataDir();
        if (dataDir != null) {
            return dataDir;
        }
        File file = new File(Environment.getDataDirectory().getPath() + "/data/" + context.getPackageName());
        if (file.exists()) {
            return file;
        }
        return new File("/data/data/" + context.getPackageName());
    }

    public static void init(@NonNull Context context, @Nullable String str) {
        aVU = context;
        bdo = str;
        bdo = y.T(context, "kwad_ex");
    }
}
