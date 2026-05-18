package com.hihonor.hianalytics.module;

import androidx.annotation.NonNull;
import com.hihonor.hianalytics.hnha.h;
import com.hihonor.hianalytics.hnha.j2;
import com.hihonor.hianalytics.module.config.HiAnalyticsAutoConfig;
import com.hihonor.hianalytics.process.HiAnalyticsInstance;
import com.hihonor.hianalytics.util.SystemUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<String, ISubModule> f5145a = new HashMap();
    private static HiAnalyticsInstance b;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0091 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:8:0x000e, B:10:0x0016, B:12:0x001b, B:15:0x0027, B:16:0x003b, B:24:0x0091, B:25:0x0096, B:30:0x006f), top: B:7:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.hihonor.hianalytics.module.ISubModule a(@androidx.annotation.NonNull java.lang.String r7) {
        /*
            java.util.Map<java.lang.String, com.hihonor.hianalytics.module.ISubModule> r0 = com.hihonor.hianalytics.module.a.f5145a
            java.lang.Object r1 = r0.get(r7)
            com.hihonor.hianalytics.module.ISubModule r1 = (com.hihonor.hianalytics.module.ISubModule) r1
            if (r1 == 0) goto Lb
            return r1
        Lb:
            java.lang.Class<com.hihonor.hianalytics.module.a> r1 = com.hihonor.hianalytics.module.a.class
            monitor-enter(r1)
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Throwable -> L18
            com.hihonor.hianalytics.module.ISubModule r0 = (com.hihonor.hianalytics.module.ISubModule) r0     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L1b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L18
            return r0
        L18:
            r7 = move-exception
            goto L98
        L1b:
            java.lang.String r2 = c(r7)     // Catch: java.lang.Throwable -> L18
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L18
            if (r3 == 0) goto L3e
            java.lang.String r0 = "SubModuleManager"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L18
            r2.<init>()     // Catch: java.lang.Throwable -> L18
            java.lang.String r3 = "checkAndLoadSubModule illegal moduleName="
            r2.append(r3)     // Catch: java.lang.Throwable -> L18
            r2.append(r7)     // Catch: java.lang.Throwable -> L18
            java.lang.String r7 = r2.toString()     // Catch: java.lang.Throwable -> L18
            com.hihonor.hianalytics.hnha.j2.g(r0, r7)     // Catch: java.lang.Throwable -> L18
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L18
            r7 = 0
            return r7
        L3e:
            java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch: java.lang.Throwable -> L69
            java.lang.Object r2 = r2.newInstance()     // Catch: java.lang.Throwable -> L69
            com.hihonor.hianalytics.module.ISubModule r2 = (com.hihonor.hianalytics.module.ISubModule) r2     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = "SubModuleManager"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L67
            r3.<init>()     // Catch: java.lang.Throwable -> L67
            java.lang.String r4 = "checkAndLoadSubModule moduleName="
            r3.append(r4)     // Catch: java.lang.Throwable -> L67
            r3.append(r7)     // Catch: java.lang.Throwable -> L67
            java.lang.String r4 = ",subModule="
            r3.append(r4)     // Catch: java.lang.Throwable -> L67
            r3.append(r2)     // Catch: java.lang.Throwable -> L67
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L67
            com.hihonor.hianalytics.hnha.j2.c(r0, r3)     // Catch: java.lang.Throwable -> L67
            goto L8f
        L67:
            r0 = move-exception
            goto L6d
        L69:
            r2 = move-exception
            r6 = r2
            r2 = r0
            r0 = r6
        L6d:
            java.lang.String r3 = "SubModuleManager"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L18
            r4.<init>()     // Catch: java.lang.Throwable -> L18
            java.lang.String r5 = "checkAndLoadSubModule moduleName="
            r4.append(r5)     // Catch: java.lang.Throwable -> L18
            r4.append(r7)     // Catch: java.lang.Throwable -> L18
            java.lang.String r5 = ",failE="
            r4.append(r5)     // Catch: java.lang.Throwable -> L18
            java.lang.String r0 = com.hihonor.hianalytics.util.SystemUtils.getDesensitizedException(r0)     // Catch: java.lang.Throwable -> L18
            r4.append(r0)     // Catch: java.lang.Throwable -> L18
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L18
            com.hihonor.hianalytics.hnha.j2.c(r3, r0)     // Catch: java.lang.Throwable -> L18
        L8f:
            if (r2 == 0) goto L96
            java.util.Map<java.lang.String, com.hihonor.hianalytics.module.ISubModule> r0 = com.hihonor.hianalytics.module.a.f5145a     // Catch: java.lang.Throwable -> L18
            r0.put(r7, r2)     // Catch: java.lang.Throwable -> L18
        L96:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L18
            return r2
        L98:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L18
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.module.a.a(java.lang.String):com.hihonor.hianalytics.module.ISubModule");
    }

    public static void b(String str) {
        if (b != null) {
            return;
        }
        synchronized (a.class) {
            try {
                if (b != null) {
                    return;
                }
                HiAnalyticsAutoConfig d = h.d(str);
                if (d == null) {
                    j2.a("SubModuleManager", "checkModuleInstance tag=" + str + ",autoConfig is null");
                    return;
                }
                b = h.g(str);
                j2.c("SubModuleManager", "checkModuleInstance tag=" + str + ",autoConfig=" + d + ",instance=" + b);
                a(ModuleConstants.SUB_MODULE_AUTO, 1, b, d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static String c(@NonNull String str) {
        if (ModuleConstants.SUB_MODULE_AUTO.equals(str)) {
            return "com.hihonor.hianalytics.auto.AutoTrackModule";
        }
        return null;
    }

    public static void a(@NonNull String str, int i, Object... objArr) {
        ISubModule a2 = a(str);
        if (a2 == null) {
            j2.g("SubModuleManager", "callModule failModuleName=" + str + ",methodType=" + i + ",params=" + objArr.length);
            return;
        }
        try {
            a2.call(i, objArr);
        } catch (Throwable th) {
            j2.g("SubModuleManager", "callModule moduleName=" + str + ",methodType=" + i + ",failE=" + SystemUtils.getDesensitizedException(th));
        }
    }
}
