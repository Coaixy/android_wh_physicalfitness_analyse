package com.byazt.xe;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;

@com.byazt.od.st(st = {0, 1, 292, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static File ix(@NonNull Context context) {
        return new File(l(context), "crash_history");
    }

    @SuppressLint({"SdCardPath"})
    private static String l(@NonNull Context context) {
        String path;
        try {
            if (com.byazt.nt.ix.st(context) != null) {
                path = com.byazt.nt.ix.st(context).getPath();
            } else {
                File st = com.byazt.nt.ix.st(context, "/data/data/" + context.getPackageName() + "/files/", 0);
                path = st != null ? st.getPath() : null;
            }
            return path != null ? path : "/sdcard/";
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return "/sdcard/";
        }
    }

    public static File st(@NonNull Context context) {
        return new File(l(context), "CrashLogJava");
    }

    public static String ix() {
        return String.format("anr_%s.npth", String.valueOf(System.nanoTime()));
    }

    public static String st() {
        return String.format("java_%s.npth", String.valueOf(System.nanoTime()));
    }
}
