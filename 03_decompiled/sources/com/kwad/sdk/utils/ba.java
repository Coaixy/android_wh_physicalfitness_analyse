package com.kwad.sdk.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yfanads.android.qapp.Val;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ba {
    private static String boY = "";
    private static volatile Boolean boZ;

    private static String VP() {
        String processName;
        if (Build.VERSION.SDK_INT < 28) {
            return "";
        }
        processName = Application.getProcessName();
        return processName;
    }

    private static String VQ() {
        try {
            Object callStaticMethod = ab.callStaticMethod(Class.forName(Val.AT, false, Application.class.getClassLoader()), "currentProcessName", new Object[0]);
            return callStaticMethod instanceof String ? (String) callStaticMethod : "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    private static String dL(@NonNull Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return "";
        }
        int myPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return "";
    }

    public static String getProcessName(@NonNull Context context) {
        if (!TextUtils.isEmpty(boY)) {
            return boY;
        }
        String VP = VP();
        boY = VP;
        if (!TextUtils.isEmpty(VP)) {
            return boY;
        }
        String VQ = VQ();
        boY = VQ;
        if (!TextUtils.isEmpty(VQ)) {
            return boY;
        }
        String dL = dL(context);
        boY = dL;
        return dL;
    }

    public static boolean isInMainProcess(Context context) {
        if (boZ == null) {
            String processName = getProcessName(context);
            boZ = Boolean.valueOf(!TextUtils.isEmpty(processName) && processName.equals(context.getPackageName()));
        }
        return boZ.booleanValue();
    }
}
