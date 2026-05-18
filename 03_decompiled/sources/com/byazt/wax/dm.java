package com.byazt.wax;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 201, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class dm {

    @com.byazt.od.st(st = {0, 1, 201, 109})
    public static class st implements Runnable {
        public final String ix;
        public final String l = Log.getStackTraceString(new RuntimeException("origin stacktrace"));
        public final Runnable st;

        public st(Runnable runnable, String str) {
            this.st = runnable;
            this.ix = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.st.run();
            } catch (Exception e) {
                com.byazt.oeb.m.l("Thread:" + this.ix + " exception\n" + this.l, e);
            }
        }
    }

    public static boolean st(Context context, String str) {
        return context.getPackageManager().getPackageInfo(str, 128) != null;
    }

    public static boolean st(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) == null && packageManager.getPackageInfo("com.huawei.hwid.tv", 0) == null) {
                if (packageManager.getPackageInfo("com.huawei.hms", 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    public static void st(@Nullable String str, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "TrackerDr";
        }
        new com.byazt.yo.l(new st(runnable, str), str).start();
    }
}
