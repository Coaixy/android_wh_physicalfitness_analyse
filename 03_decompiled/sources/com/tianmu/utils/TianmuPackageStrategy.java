package com.tianmu.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.tianmu.c.p.j;
import java.util.Arrays;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TianmuPackageStrategy {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f11157a;
    private static String[] b = {"NUBIANX563J", "NUBIANX629J", "ONEPLUSONEPLUSA5010"};
    private static boolean c;

    public static String getProcessName(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String str;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && runningAppProcesses.size() > 0) {
                for (int i = 0; i < runningAppProcesses.size(); i++) {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(i);
                    if (runningAppProcessInfo.pid == Process.myPid() && (str = runningAppProcessInfo.processName) != null) {
                        return str;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        if ("getAll".equalsIgnoreCase(r5.getMethodName()) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
    
        com.tianmu.utils.TianmuPackageStrategy.f11157a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return "";
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getTianmuPackageName(android.app.Application r8) {
        /*
            java.lang.String r0 = ""
            if (r8 == 0) goto L7f
            android.content.Context r1 = r8.getBaseContext()
            if (r1 != 0) goto Lc
            goto L7f
        Lc:
            android.content.Context r1 = r8.getBaseContext()
            java.lang.String r1 = r1.getPackageName()
            boolean r2 = com.tianmu.utils.TianmuPackageStrategy.f11157a
            if (r2 != 0) goto L7e
            boolean r2 = com.tianmu.utils.TianmuPackageStrategy.c
            if (r2 != 0) goto L7e
            boolean r2 = withoutLowSystem()
            if (r2 != 0) goto L7e
            boolean r2 = isShieldDevice()
            if (r2 != 0) goto L7e
            com.tianmu.TianmuSDK r2 = com.tianmu.TianmuSDK.getInstance()
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto L7e
            com.tianmu.biz.utils.s0 r2 = com.tianmu.biz.utils.s0.a()
            java.lang.String r3 = "tm_is_use_package_strategy"
            r4 = 1
            r2.a(r3, r4)
            com.tianmu.biz.utils.s0 r2 = com.tianmu.biz.utils.s0.a()
            java.lang.String r3 = "tm_request_header_ctl"
            boolean r2 = r2.a(r3)
            if (r2 == 0) goto L7e
            java.lang.String r8 = getProcessName(r8)
            boolean r8 = r1.equals(r8)
            if (r8 == 0) goto L7e
            java.lang.Thread r8 = java.lang.Thread.currentThread()     // Catch: java.lang.Exception -> L7e
            java.lang.StackTraceElement[] r8 = r8.getStackTrace()     // Catch: java.lang.Exception -> L7e
            int r2 = r8.length     // Catch: java.lang.Exception -> L7e
            r3 = 0
        L5c:
            if (r3 >= r2) goto L7e
            r5 = r8[r3]
            java.lang.String r6 = "org.chromium.base.BuildInfo"
            java.lang.String r7 = r5.getClassName()     // Catch: java.lang.Exception -> L7e
            boolean r6 = r6.equalsIgnoreCase(r7)     // Catch: java.lang.Exception -> L7e
            if (r6 == 0) goto L7b
            java.lang.String r8 = "getAll"
            java.lang.String r2 = r5.getMethodName()     // Catch: java.lang.Exception -> L7e
            boolean r8 = r8.equalsIgnoreCase(r2)     // Catch: java.lang.Exception -> L7e
            if (r8 == 0) goto L7e
            com.tianmu.utils.TianmuPackageStrategy.f11157a = r4     // Catch: java.lang.Exception -> L7e
            goto L7f
        L7b:
            int r3 = r3 + 1
            goto L5c
        L7e:
            r0 = r1
        L7f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tianmu.utils.TianmuPackageStrategy.getTianmuPackageName(android.app.Application):java.lang.String");
    }

    public static boolean isShieldDevice() {
        if (!Arrays.asList(b).contains((j.L().s() + j.L().l()).replaceAll(" +", ""))) {
            return false;
        }
        c = true;
        return true;
    }

    public static boolean withoutLowSystem() {
        if (Build.VERSION.SDK_INT > 27) {
            return false;
        }
        c = true;
        return true;
    }
}
