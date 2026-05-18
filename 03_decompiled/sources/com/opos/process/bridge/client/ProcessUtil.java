package com.opos.process.bridge.client;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.yfanads.android.qapp.Val;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ProcessUtil {
    private static ActivityManager sActivityManager = null;
    private static volatile String sProcessName = "";

    public static ActivityManager getActivityManager(Context context) {
        if (sActivityManager == null && context != null) {
            sActivityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
        }
        return sActivityManager;
    }

    public static int getMyPid(Context context) {
        int i;
        try {
            i = Process.myPid();
        } catch (Exception e) {
            ProcessBridgeLog.w("ProcessUtil", "", e);
            i = -1;
        }
        ProcessBridgeLog.d("ProcessUtil", "getMyPid pid=" + i);
        return i;
    }

    public static String getMyProcessName(Context context) {
        try {
            if (TextUtils.isEmpty(sProcessName)) {
                sProcessName = getProcessNameByApplication();
                if (TextUtils.isEmpty(sProcessName)) {
                    sProcessName = getProcessNameByActivityThread();
                }
                if (TextUtils.isEmpty(sProcessName)) {
                    sProcessName = getProcessNameByCmd();
                }
                if (TextUtils.isEmpty(sProcessName)) {
                    sProcessName = getProcessNameByAms(context);
                }
            }
        } catch (Throwable th) {
            ProcessBridgeLog.w("ProcessUtil", "getMyProName", th);
        }
        if (sProcessName == null) {
            sProcessName = "";
        }
        ProcessBridgeLog.d("ProcessUtil", "getMyProName = " + sProcessName);
        return sProcessName;
    }

    private static String getProcessNameByActivityThread() {
        try {
            Method declaredMethod = Class.forName(Val.AT, false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, null);
            if (invoke instanceof String) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable th) {
            ProcessBridgeLog.w("ProcessUtil", "getProcessNameByActivityThread", th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        r1 = r3.processName;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String getProcessNameByAms(android.content.Context r6) {
        /*
            java.lang.String r0 = "ProcessUtil"
            java.lang.String r1 = ""
            android.app.ActivityManager r2 = getActivityManager(r6)     // Catch: java.lang.Exception -> L29
            if (r2 == 0) goto L2f
            java.util.List r2 = r2.getRunningAppProcesses()     // Catch: java.lang.Exception -> L29
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L29
        L12:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L29
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L29
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3     // Catch: java.lang.Exception -> L29
            int r4 = r3.pid     // Catch: java.lang.Exception -> L29
            int r5 = getMyPid(r6)     // Catch: java.lang.Exception -> L29
            if (r4 != r5) goto L12
            java.lang.String r1 = r3.processName     // Catch: java.lang.Exception -> L29
            goto L2f
        L29:
            r6 = move-exception
            java.lang.String r2 = "getProcessNameByAms"
            com.opos.process.bridge.provider.ProcessBridgeLog.w(r0, r2, r6)
        L2f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r2 = "getProcessNameByAms = "
            r6.append(r2)
            if (r1 == 0) goto L3d
            r2 = r1
            goto L3f
        L3d:
            java.lang.String r2 = " null "
        L3f:
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            com.opos.process.bridge.provider.ProcessBridgeLog.d(r0, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.process.bridge.client.ProcessUtil.getProcessNameByAms(android.content.Context):java.lang.String");
    }

    private static String getProcessNameByApplication() {
        String processName;
        try {
            if (Build.VERSION.SDK_INT < 28) {
                return null;
            }
            processName = Application.getProcessName();
            return processName;
        } catch (Throwable th) {
            ProcessBridgeLog.w("ProcessUtil", "getProcessNameByApplication", th);
            return null;
        }
    }

    private static String getProcessNameByCmd() {
        String str = null;
        if (TextUtils.isEmpty(null)) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/cmdline"));
                try {
                    str = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(str)) {
                        str = str.trim();
                    }
                    bufferedReader.close();
                } finally {
                }
            } catch (Exception e) {
                ProcessBridgeLog.w("ProcessUtil", "getProcessNameByCmd", e);
            }
        }
        return str;
    }
}
