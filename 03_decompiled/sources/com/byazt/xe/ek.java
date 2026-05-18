package com.byazt.xe;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 292, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek {
    private static long eb() {
        try {
            if (st()) {
                return Environment.getExternalStorageDirectory().getTotalSpace();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static long ix(Context context) {
        try {
            return l(com.byazt.nt.ix.st(context).getParentFile());
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static long k() {
        try {
            if (st()) {
                return Environment.getExternalStorageDirectory().getFreeSpace();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static long l() {
        try {
            return st(Environment.getRootDirectory());
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static JSONObject st(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inner_app_used", ix(context));
            jSONObject.put("inner_free", ix());
            jSONObject.put("inner_total", l());
            jSONObject.put("sdcard_app_used", l(context));
            jSONObject.put("sdcard_free", k());
            jSONObject.put("sdcard_total", eb());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static long l(Context context) {
        File st;
        try {
            if (!st() || (st = com.byazt.nt.ix.st(context, null)) == null) {
                return 0L;
            }
            return l(st.getParentFile());
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static long ix() {
        try {
            return ix(Environment.getRootDirectory());
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static long ix(File file) {
        try {
            return new StatFs(file.getPath()).getFreeBytes();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static long l(File file) {
        long length;
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles == null) {
            return 0L;
        }
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                length = l(file2);
            } else {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }

    public static boolean st() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static long st(File file) {
        try {
            return new StatFs(file.getPath()).getTotalBytes();
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
