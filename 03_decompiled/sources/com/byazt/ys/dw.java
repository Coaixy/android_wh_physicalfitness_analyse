package com.byazt.ys;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.yfanads.android.qapp.Val;
import java.lang.reflect.Method;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 999, 25})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dw {
    public static String st;

    public static String ix(Context context) {
        if (!TextUtils.isEmpty(st)) {
            return st;
        }
        String st2 = st();
        st = st2;
        if (!TextUtils.isEmpty(st2)) {
            return st;
        }
        String ix = ix();
        st = ix;
        if (!TextUtils.isEmpty(ix)) {
            return st;
        }
        String l = l(context);
        st = l;
        return l;
    }

    private static String l(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return null;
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
        return null;
    }

    public static boolean st(Context context) {
        String packageName;
        try {
            packageName = context.getPackageName();
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
        if (TextUtils.isEmpty(packageName)) {
            return false;
        }
        return packageName.equalsIgnoreCase(ix(context));
    }

    private static String st() {
        String processName;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            processName = Application.getProcessName();
            return processName;
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return null;
        }
    }

    private static String ix() {
        try {
            Method declaredMethod = Class.forName(Val.AT, false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, null);
            if (invoke instanceof String) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return null;
        }
    }
}
