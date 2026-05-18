package com.geetest.mobinfo;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.cdo.oaps.ad.Launcher;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kuaishou.weapon.p0.an;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashSet;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class u {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069 A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:3:0x000c, B:5:0x001f, B:9:0x0029, B:11:0x0041, B:13:0x0047, B:17:0x0051, B:19:0x0069, B:23:0x0071), top: B:2:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject a(android.content.Context r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r0 = ""
            com.geetest.mobinfo.r r1 = new com.geetest.mobinfo.r
            r1.<init>()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            a(r1)     // Catch: java.lang.Exception -> L7e
            b(r1)     // Catch: java.lang.Exception -> L7e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7e
            r3.<init>()     // Catch: java.lang.Exception -> L7e
            boolean r4 = r1.e()     // Catch: java.lang.Exception -> L7e
            r5 = 1
            r6 = 0
            if (r4 != 0) goto L28
            boolean r4 = r1.f()     // Catch: java.lang.Exception -> L7e
            if (r4 == 0) goto L26
            goto L28
        L26:
            r4 = r6
            goto L29
        L28:
            r4 = r5
        L29:
            r3.append(r4)     // Catch: java.lang.Exception -> L7e
            r3.append(r0)     // Catch: java.lang.Exception -> L7e
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L7e
            r2.put(r8, r3)     // Catch: java.lang.Exception -> L7e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7e
            r8.<init>()     // Catch: java.lang.Exception -> L7e
            boolean r3 = r1.d()     // Catch: java.lang.Exception -> L7e
            if (r3 != 0) goto L50
            boolean r3 = r1.b()     // Catch: java.lang.Exception -> L7e
            if (r3 != 0) goto L50
            boolean r3 = r1.c()     // Catch: java.lang.Exception -> L7e
            if (r3 == 0) goto L4e
            goto L50
        L4e:
            r3 = r6
            goto L51
        L50:
            r3 = r5
        L51:
            r8.append(r3)     // Catch: java.lang.Exception -> L7e
            r8.append(r0)     // Catch: java.lang.Exception -> L7e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> L7e
            r2.put(r9, r8)     // Catch: java.lang.Exception -> L7e
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7e
            r8.<init>()     // Catch: java.lang.Exception -> L7e
            boolean r7 = a(r7)     // Catch: java.lang.Exception -> L7e
            if (r7 != 0) goto L71
            boolean r7 = r1.a()     // Catch: java.lang.Exception -> L7e
            if (r7 == 0) goto L70
            goto L71
        L70:
            r5 = r6
        L71:
            r8.append(r5)     // Catch: java.lang.Exception -> L7e
            r8.append(r0)     // Catch: java.lang.Exception -> L7e
            java.lang.String r7 = r8.toString()     // Catch: java.lang.Exception -> L7e
            r2.put(r10, r7)     // Catch: java.lang.Exception -> L7e
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.geetest.mobinfo.u.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String):org.json.JSONObject");
    }

    private static void b(r rVar) {
        HashSet<String> hashSet = new HashSet();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/maps"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (readLine.toLowerCase().contains("frida")) {
                    rVar.a(true);
                }
                if (readLine.endsWith(".so") || readLine.endsWith(".jar")) {
                    hashSet.add(readLine.substring(readLine.lastIndexOf(PPSLabelView.Code) + 1));
                }
            }
            for (String str : hashSet) {
                if (str.contains("com.saurik.substrate")) {
                    rVar.c(true);
                }
                if (str.contains("XposedBridge.jar")) {
                    rVar.e(true);
                }
            }
            bufferedReader.close();
        } catch (Exception unused) {
        }
    }

    private static boolean a(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        List<ActivityManager.RunningServiceInfo> runningServices = activityManager != null ? activityManager.getRunningServices(300) : null;
        if (runningServices == null) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < runningServices.size(); i++) {
            if (runningServices.get(i).process.contains("fridaserver")) {
                z = true;
            }
        }
        return z;
    }

    private static void a(r rVar) {
        try {
            throw new Exception("Deteck hook");
        } catch (Exception e) {
            int i = 0;
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if ("com.android.internal.os.ZygoteInit".equals(stackTraceElement.getClassName()) && (i = i + 1) == 2) {
                    rVar.b(true);
                }
                if ("com.saurik.substrate.MS$2".equals(stackTraceElement.getClassName()) && Launcher.Method.INVOKE_CALLBACK.equals(stackTraceElement.getMethodName())) {
                    rVar.b(true);
                }
                if (an.b.equals(stackTraceElement.getClassName()) && "main".equals(stackTraceElement.getMethodName())) {
                    rVar.d(true);
                }
                if (an.b.equals(stackTraceElement.getClassName()) && "handleHookedMethod".equals(stackTraceElement.getMethodName())) {
                    rVar.d(true);
                }
            }
        }
    }
}
