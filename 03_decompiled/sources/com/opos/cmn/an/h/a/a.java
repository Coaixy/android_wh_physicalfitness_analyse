package com.opos.cmn.an.h.a;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static ActivityManager f7260a = null;
    private static volatile String b = "";

    public static ActivityManager a(Context context) {
        if (f7260a == null && context != null) {
            f7260a = (ActivityManager) context.getApplicationContext().getSystemService("activity");
        }
        return f7260a;
    }

    public static boolean b(Context context) {
        try {
            if (a(context, context.getPackageName())) {
                return c(context);
            }
            return false;
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ActMgrTool", "", e);
            return false;
        }
    }

    public static boolean c(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        boolean z = false;
        try {
            ActivityManager a2 = a(context);
            if (a2 != null && (runningAppProcesses = a2.getRunningAppProcesses()) != null && runningAppProcesses.size() > 0) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.pid == Process.myPid()) {
                        z = true;
                    }
                }
            }
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("ActMgrTool", "", e);
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        r3 = r3.get(0).topActivity;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.content.Context r3, java.lang.String r4) {
        /*
            r0 = 0
            android.app.ActivityManager r3 = a(r3)     // Catch: java.lang.Exception -> L30
            if (r3 == 0) goto L38
            boolean r1 = com.opos.cmn.an.d.a.a(r4)     // Catch: java.lang.Exception -> L30
            if (r1 != 0) goto L38
            r1 = 1
            java.util.List r3 = r3.getRunningTasks(r1)     // Catch: java.lang.Exception -> L30
            boolean r2 = r3.isEmpty()     // Catch: java.lang.Exception -> L30
            if (r2 != 0) goto L38
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.Exception -> L30
            android.app.ActivityManager$RunningTaskInfo r3 = (android.app.ActivityManager.RunningTaskInfo) r3     // Catch: java.lang.Exception -> L30
            android.content.ComponentName r3 = defpackage.ut1.OooO00o(r3)     // Catch: java.lang.Exception -> L30
            if (r3 == 0) goto L38
            java.lang.String r3 = r3.getPackageName()     // Catch: java.lang.Exception -> L30
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Exception -> L30
            if (r3 == 0) goto L38
            r0 = r1
            goto L38
        L30:
            r3 = move-exception
            java.lang.String r4 = "ActMgrTool"
            java.lang.String r1 = ""
            com.opos.cmn.an.f.a.c(r4, r1, r3)
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.cmn.an.h.a.a.a(android.content.Context, java.lang.String):boolean");
    }
}
