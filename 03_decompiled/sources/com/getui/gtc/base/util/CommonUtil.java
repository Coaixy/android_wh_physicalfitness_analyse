package com.getui.gtc.base.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.ProcessSwitchContract;
import com.getui.gtc.base.publish.Broker;
import com.getui.gtc.base.publish.Subscriber;
import com.yfanads.android.qapp.Val;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class CommonUtil {
    private static File externalFilesDir;
    private static Boolean isAppDebug;

    public static class CommonUtilSubscriber implements Subscriber {
        private static final CommonUtilSubscriber INSTANCE = new CommonUtilSubscriber();
        private static String getInstanceMethodName;
        private ApplicationInfo applicationInfo;
        private PackageInfo packageInfo;

        private CommonUtilSubscriber() {
        }

        private Bundle createBundle() {
            Bundle bundle = new Bundle();
            bundle.putString(ProcessSwitchContract.CLASS_NAME, getClass().getName());
            bundle.putString(ProcessSwitchContract.GET_INSTANCE, getInstanceMethodName);
            return bundle;
        }

        public static CommonUtilSubscriber getInstance() {
            getInstanceMethodName = Thread.currentThread().getStackTrace()[2].getMethodName();
            return INSTANCE;
        }

        public ApplicationInfo getAppInfoForSelf(Context context) {
            try {
                if (!CommonUtil.isGtcProcess()) {
                    GtcProvider.setContext(context);
                    Bundle createBundle = createBundle();
                    createBundle.putString(ProcessSwitchContract.METHOD_NAME, "base-1-3-1");
                    return (ApplicationInfo) Broker.getInstance().subscribe(createBundle).getParcelable(ProcessSwitchContract.METHOD_RETURN);
                }
                if (this.applicationInfo == null) {
                    if (context == null) {
                        context = CommonUtil.findAppContext();
                    }
                    this.applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                }
                return this.applicationInfo;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        public PackageInfo getPackageInfoForSelf(Context context) {
            try {
                if (!CommonUtil.isGtcProcess()) {
                    GtcProvider.setContext(context);
                    Bundle createBundle = createBundle();
                    createBundle.putString(ProcessSwitchContract.METHOD_NAME, "base-1-2-1");
                    return (PackageInfo) Broker.getInstance().subscribe(createBundle).getParcelable(ProcessSwitchContract.METHOD_RETURN);
                }
                if (this.packageInfo == null) {
                    if (context == null) {
                        context = CommonUtil.findAppContext();
                    }
                    this.packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 79);
                }
                return this.packageInfo;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        public boolean isAppForeground() {
            try {
                if (CommonUtil.isGtcProcess()) {
                    return GtcProvider.isForeground();
                }
                Bundle createBundle = createBundle();
                createBundle.putString(ProcessSwitchContract.METHOD_NAME, "base-1-1-1");
                return Broker.getInstance().subscribe(createBundle).getBoolean(ProcessSwitchContract.METHOD_RETURN);
            } catch (Throwable unused) {
                return false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0086 A[DONT_GENERATE, LOOP:0: B:23:0x0080->B:25:0x0086, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0075 A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #1 {all -> 0x0013, blocks: (B:3:0x0005, B:5:0x000f, B:6:0x0016, B:8:0x0022, B:20:0x0060, B:21:0x0068, B:29:0x006c, B:30:0x0075, B:31:0x0038, B:34:0x0042, B:37:0x004c, B:40:0x0091, B:41:0x0098), top: B:2:0x0005 }] */
        @Override // com.getui.gtc.base.publish.Subscriber
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void receive(android.os.Bundle r6, android.os.Bundle r7) {
            /*
                r5 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.lang.String r1 = "base-4"
                java.io.Serializable r1 = r7.getSerializable(r1)     // Catch: java.lang.Throwable -> L13
                java.lang.Throwable r1 = (java.lang.Throwable) r1     // Catch: java.lang.Throwable -> L13
                if (r1 == 0) goto L16
                r0.add(r1)     // Catch: java.lang.Throwable -> L13
                goto L16
            L13:
                r6 = move-exception
                goto L99
            L16:
                java.lang.String r1 = "base-2"
                java.lang.String r6 = r6.getString(r1)     // Catch: java.lang.Throwable -> L13
                boolean r1 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L13
                if (r1 != 0) goto L91
                int r1 = r6.hashCode()     // Catch: java.lang.Throwable -> L13
                r2 = -1969640451(0xffffffff8a99abfd, float:-1.4798059E-32)
                r3 = 1
                r4 = 2
                if (r1 == r2) goto L4c
                r2 = -1969639490(0xffffffff8a99afbe, float:-1.4799471E-32)
                if (r1 == r2) goto L42
                r2 = -1969638529(0xffffffff8a99b37f, float:-1.4800883E-32)
                if (r1 == r2) goto L38
                goto L56
            L38:
                java.lang.String r1 = "base-1-3-1"
                boolean r6 = r6.equals(r1)     // Catch: java.lang.Throwable -> L13
                if (r6 == 0) goto L56
                r6 = r4
                goto L57
            L42:
                java.lang.String r1 = "base-1-2-1"
                boolean r6 = r6.equals(r1)     // Catch: java.lang.Throwable -> L13
                if (r6 == 0) goto L56
                r6 = r3
                goto L57
            L4c:
                java.lang.String r1 = "base-1-1-1"
                boolean r6 = r6.equals(r1)     // Catch: java.lang.Throwable -> L13
                if (r6 == 0) goto L56
                r6 = 0
                goto L57
            L56:
                r6 = -1
            L57:
                java.lang.String r1 = "base-3"
                if (r6 == 0) goto L75
                if (r6 == r3) goto L6c
                if (r6 == r4) goto L60
                goto L7c
            L60:
                android.content.Context r6 = com.getui.gtc.base.GtcProvider.context()     // Catch: java.lang.Throwable -> L13
                android.content.pm.ApplicationInfo r6 = r5.getAppInfoForSelf(r6)     // Catch: java.lang.Throwable -> L13
            L68:
                r7.putParcelable(r1, r6)     // Catch: java.lang.Throwable -> L13
                goto L7c
            L6c:
                android.content.Context r6 = com.getui.gtc.base.GtcProvider.context()     // Catch: java.lang.Throwable -> L13
                android.content.pm.PackageInfo r6 = r5.getPackageInfoForSelf(r6)     // Catch: java.lang.Throwable -> L13
                goto L68
            L75:
                boolean r6 = r5.isAppForeground()     // Catch: java.lang.Throwable -> L13
                r7.putBoolean(r1, r6)     // Catch: java.lang.Throwable -> L13
            L7c:
                java.util.Iterator r6 = r0.iterator()
            L80:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto L90
                java.lang.Object r7 = r6.next()
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                r7.printStackTrace()
                goto L80
            L90:
                return
            L91:
                java.lang.RuntimeException r6 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L13
                java.lang.String r7 = "methodName missed"
                r6.<init>(r7)     // Catch: java.lang.Throwable -> L13
                throw r6     // Catch: java.lang.Throwable -> L13
            L99:
                r0.add(r6)     // Catch: java.lang.Throwable -> Lb1
                java.util.Iterator r6 = r0.iterator()
            La0:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto Lb0
                java.lang.Object r7 = r6.next()
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                r7.printStackTrace()
                goto La0
            Lb0:
                return
            Lb1:
                r6 = move-exception
                java.util.Iterator r7 = r0.iterator()
            Lb6:
                boolean r0 = r7.hasNext()
                if (r0 == 0) goto Lc6
                java.lang.Object r0 = r7.next()
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                r0.printStackTrace()
                goto Lb6
            Lc6:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.base.util.CommonUtil.CommonUtilSubscriber.receive(android.os.Bundle, android.os.Bundle):void");
        }
    }

    public static void checkRuntimePermission(Context context, String str, boolean z) throws Throwable {
        if (hasPermission(context, str, z)) {
            return;
        }
        throw new IllegalStateException("permission " + str + " not granted");
    }

    public static Context findAppContext() {
        try {
            Method declaredMethod = Class.forName(Val.AT).getDeclaredMethod("currentApplication", null);
            declaredMethod.setAccessible(true);
            return (Context) declaredMethod.invoke(null, null);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static ApplicationInfo getAppInfoForSelf(Context context) throws PackageManager.NameNotFoundException {
        ApplicationInfo appInfoForSelf = CommonUtilSubscriber.getInstance().getAppInfoForSelf(context);
        if (appInfoForSelf != null) {
            return appInfoForSelf;
        }
        throw new PackageManager.NameNotFoundException();
    }

    public static File getExternalFilesDir(Context context) {
        if (externalFilesDir == null) {
            if (context == null) {
                context = findAppContext();
            }
            externalFilesDir = context.getExternalFilesDir(null);
        }
        return externalFilesDir;
    }

    public static PackageInfo getPackageInfoForSelf(Context context) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfoForSelf = CommonUtilSubscriber.getInstance().getPackageInfoForSelf(context);
        if (packageInfoForSelf != null) {
            return packageInfoForSelf;
        }
        throw new PackageManager.NameNotFoundException();
    }

    public static String getProcessName() {
        String str;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                str = Application.getProcessName();
            } else {
                Method declaredMethod = Class.forName(Val.AT).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                str = (String) declaredMethod.invoke(null, null);
            }
            return str;
        } catch (Throwable th) {
            th.printStackTrace();
            String processNameByPid = getProcessNameByPid(Process.myPid());
            return !TextUtils.isEmpty(processNameByPid) ? processNameByPid : "unknown.process";
        }
    }

    private static String getProcessNameByPid(int i) {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + i + "/cmdline"));
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            String readLine = bufferedReader.readLine();
            if (!TextUtils.isEmpty(readLine)) {
                readLine = readLine.trim();
            }
            try {
                bufferedReader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return readLine;
        } catch (Throwable th2) {
            th = th2;
            try {
                th.printStackTrace();
                return null;
            } finally {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    public static Activity getTopActivity() {
        ArrayMap arrayMap;
        try {
            Class<?> cls = Class.forName(Val.AT);
            Object invoke = cls.getMethod(Val.CAT, null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            arrayMap = (ArrayMap) declaredField.get(invoke);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (arrayMap.size() <= 0) {
            return null;
        }
        for (Object obj : arrayMap.values()) {
            Class<?> cls2 = obj.getClass();
            Field declaredField2 = cls2.getDeclaredField("paused");
            declaredField2.setAccessible(true);
            if (!declaredField2.getBoolean(obj)) {
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                return (Activity) declaredField3.get(obj);
            }
        }
        return null;
    }

    public static boolean hasPermission(Context context, String str, boolean z) {
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Throwable unused) {
            return z;
        }
    }

    public static boolean isAppDebugEnable() {
        if (GtcProvider.context() == null) {
            return false;
        }
        if (isAppDebug == null) {
            try {
                isAppDebug = Boolean.valueOf((GtcProvider.context().getApplicationInfo().flags & 2) != 0);
            } catch (Throwable unused) {
                return false;
            }
        }
        return isAppDebug.booleanValue();
    }

    public static boolean isAppForeground() {
        return CommonUtilSubscriber.getInstance().isAppForeground();
    }

    public static boolean isGtcProcess() {
        return Process.myPid() == GtcProvider.gtcPid();
    }

    public static boolean isMainProcess() {
        return isMainProcess(GtcProvider.context());
    }

    public static boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean isMainProcess(Context context) {
        if (context == null) {
            try {
                context = findAppContext();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (context != null) {
            String str = context.getApplicationInfo().processName;
            String processName = getProcessName();
            if (str != null) {
                if (str.equals(processName)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
