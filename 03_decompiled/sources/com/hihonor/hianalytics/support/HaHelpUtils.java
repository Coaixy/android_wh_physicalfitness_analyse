package com.hihonor.hianalytics.support;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.hihonor.hianalytics.util.SystemUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class HaHelpUtils {
    public static boolean canDirectAccessStorage() {
        return SystemUtils.a();
    }

    public static Application getApp() {
        return SystemUtils.getApp();
    }

    public static Context getContext() {
        return SystemUtils.getContext();
    }

    public static String getDesensitizedException(Throwable th) {
        return SystemUtils.getDesensitizedException(th);
    }

    public static Context getDeviceProtectedContext() {
        return SystemUtils.e();
    }

    @NonNull
    public static String getProcessName() {
        return SystemUtils.getProcessName();
    }

    public static boolean isBackground() {
        return SystemUtils.k();
    }
}
