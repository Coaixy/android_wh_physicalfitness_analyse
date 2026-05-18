package com.hihonor.hianalytics.util;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.hianalytics.hnha.j2;
import com.hihonor.hianalytics.hnha.t3;
import com.hihonor.hianalytics.util.SystemUtils;
import com.umeng.analytics.pro.aw;
import com.yfanads.android.qapp.Val;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class SystemUtils {

    /* renamed from: a, reason: collision with root package name */
    private static String f5156a;
    private static Context b;
    private static Application c;
    private static final long d = SystemClock.elapsedRealtime();
    private static boolean e = true;
    private static boolean f = false;
    private static boolean g = false;

    static {
        new Thread(new Runnable() { // from class: ex0
            @Override // java.lang.Runnable
            public final void run() {
                SystemUtils.q();
            }
        }).start();
    }

    public static String a(String str) {
        return a(str, 0, 4);
    }

    @NonNull
    public static List<String> b() {
        Object systemService;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        Context context = getContext();
        if (context == null) {
            j2.g("SystemUtils", "getAliveProcessList context null");
            return Collections.emptyList();
        }
        LinkedList linkedList = new LinkedList();
        try {
            systemService = context.getSystemService("activity");
        } catch (Throwable th) {
            j2.g("SystemUtils", "getAliveProcessList size=" + linkedList.size() + ",failE=" + getDesensitizedException(th));
        }
        if ((systemService instanceof ActivityManager) && (runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses()) != null && !runningAppProcesses.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (!linkedList.contains(runningAppProcessInfo.processName)) {
                    linkedList.add(runningAppProcessInfo.processName);
                }
            }
            return linkedList;
        }
        return linkedList;
    }

    private static void c() {
        try {
            Class<?> cls = Class.forName(Val.AT);
            Object invoke = cls.getMethod("getApplication", null).invoke(cls.getMethod(Val.CAT, null).invoke(null, null), null);
            j2.a("SystemUtils", "getApplicationByReflect app=" + invoke);
            if (invoke instanceof Application) {
                Application application = (Application) invoke;
                if (c == null) {
                    c = application;
                }
                if (b == null) {
                    b = application;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static String d() {
        return f5156a;
    }

    public static Context e() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return context.createDeviceProtectedStorageContext();
    }

    public static String f() {
        Context context = b;
        return context == null ? "" : context.getPackageName();
    }

    @Nullable
    private static String g() {
        int myPid;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            myPid = Process.myPid();
            Object systemService = getContext().getSystemService("activity");
            runningAppProcesses = systemService instanceof ActivityManager ? ((ActivityManager) systemService).getRunningAppProcesses() : null;
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder();
            sb.append("getProcessNameByAm exception,e=");
            sb.append(th);
        }
        if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        }
        return null;
    }

    public static Application getApp() {
        if (c == null) {
            c();
        }
        return c;
    }

    public static Context getContext() {
        Context context = b;
        if (context != null) {
            return context;
        }
        Application application = c;
        if (application != null) {
            return application;
        }
        c();
        return b;
    }

    public static String getDesensitizedException(Throwable th) {
        if (th == null) {
            return "null Exception";
        }
        if (!(th instanceof IOException)) {
            String stackTraceString = Log.getStackTraceString(th);
            if (TextUtils.isEmpty(stackTraceString) || (!stackTraceString.contains("IOE") && !stackTraceString.contains("FileNotFound"))) {
                return stackTraceString;
            }
        }
        return th.getClass().getSimpleName();
    }

    @NonNull
    public static String getProcessName() {
        StringBuilder sb;
        String str;
        if (!TextUtils.isEmpty(f5156a)) {
            return f5156a;
        }
        String h = h();
        if (h == null || h.trim().length() <= 0) {
            h = g();
            if (h == null || h.trim().length() <= 0) {
                h = i();
                if (h == null || h.trim().length() <= 0) {
                    return "";
                }
                f5156a = h;
                sb = new StringBuilder();
                str = "getProcessName thirdStepProcessName=";
            } else {
                f5156a = h;
                sb = new StringBuilder();
                str = "getProcessName secondStepProcessName=";
            }
        } else {
            f5156a = h;
            sb = new StringBuilder();
            str = "getProcessName firstStepProcessName=";
        }
        sb.append(str);
        sb.append(h);
        j2.c("SystemUtils", sb.toString());
        return h;
    }

    @Nullable
    private static String h() {
        String processName;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        processName = Application.getProcessName();
        return processName;
    }

    @Nullable
    private static String i() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/cmdline"));
            try {
                return bufferedReader.readLine().trim();
            } catch (Throwable th) {
                th = th;
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("getProcessNameByFile exception,e=");
                    sb.append(getDesensitizedException(th));
                    return null;
                } finally {
                    k.a(bufferedReader);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static long j() {
        return SystemClock.elapsedRealtime() - d;
    }

    public static boolean k() {
        return e;
    }

    public static boolean l() {
        Context e2;
        if (g) {
            return true;
        }
        Context context = getContext();
        if (context == null) {
            j2.e("SystemUtils", "isDefaultToDeviceProtectedStorage context null");
            return false;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            Method method = ApplicationInfo.class.getMethod("isDefaultToDeviceProtectedStorage", null);
            method.setAccessible(true);
            Object invoke = method.invoke(applicationInfo, null);
            boolean booleanValue = invoke instanceof Boolean ? ((Boolean) invoke).booleanValue() : false;
            j2.a("SystemUtils", "isDefaultToDeviceProtectedStorage object=" + invoke + ",isDefault=" + booleanValue);
            if (!booleanValue) {
                return g;
            }
            g = true;
            return true;
        } catch (Throwable th) {
            j2.c("SystemUtils", "isDefaultToDeviceProtectedStorage failEx=" + getDesensitizedException(th));
            try {
                e2 = e();
            } catch (Throwable th2) {
                j2.g("SystemUtils", "isDefaultToDeviceProtectedStorage failEx2=" + getDesensitizedException(th2));
            }
            if (e2 == null) {
                j2.g("SystemUtils", "isDefaultToDeviceProtectedStorage protectedContext null");
                return false;
            }
            String canonicalPath = context.getFilesDir().getCanonicalPath();
            String canonicalPath2 = e2.getFilesDir().getCanonicalPath();
            j2.a("SystemUtils", "isDefaultToDeviceProtectedStorage filePath=" + canonicalPath + ",protectedFilePath=" + canonicalPath2);
            if (Objects.equals(canonicalPath, canonicalPath2)) {
                g = true;
                return true;
            }
            return g;
        }
    }

    public static boolean m() {
        return true;
    }

    public static boolean n() {
        return false;
    }

    public static boolean o() {
        return false;
    }

    public static boolean p() {
        if (f) {
            return true;
        }
        Context context = getContext();
        if (context == null) {
            j2.e("SystemUtils", "isUserUnLock context null");
            return false;
        }
        try {
            UserManager userManager = (UserManager) context.getSystemService(aw.m);
            if (userManager != null) {
                f = userManager.isUserUnlocked();
            } else {
                j2.e("SystemUtils", "isUserUnLock userManager null");
            }
        } catch (Throwable th) {
            j2.e("SystemUtils", "isUserUnLock failEx=" + getDesensitizedException(th));
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q() {
        getProcessName();
        t3.d();
    }

    public static String a(String str, int i, int i2) {
        int i3 = 0;
        int max = Math.max(0, i);
        int max2 = Math.max(i2, 4);
        int length = str == null ? 0 : str.length();
        if (length == 0 || j2.b()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (length <= max2 + max) {
            while (i3 < length) {
                sb.append(i3 == length + (-1) ? str.charAt(i3) : '*');
                i3++;
            }
        } else {
            while (i3 < length) {
                sb.append((i3 < max || i3 > length - max2) ? str.charAt(i3) : '*');
                i3++;
            }
        }
        return sb.toString();
    }

    public static boolean b(String str) {
        Object systemService;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        StringBuilder sb;
        String str2;
        if (TextUtils.isEmpty(str)) {
            sb = new StringBuilder();
            str2 = "isProcessAlive illegal processName=";
        } else {
            if (Objects.equals(str, getProcessName())) {
                return true;
            }
            Context context = getContext();
            if (context != null) {
                try {
                    systemService = context.getSystemService("activity");
                } catch (Throwable th) {
                    j2.g("SystemUtils", "isProcessAlive name=" + str + ",failE=" + getDesensitizedException(th));
                }
                if ((systemService instanceof ActivityManager) && (runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses()) != null && !runningAppProcesses.isEmpty()) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (it.hasNext()) {
                        if (Objects.equals(it.next().processName, str)) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            }
            sb = new StringBuilder();
            str2 = "isProcessAlive context null withName=";
        }
        sb.append(str2);
        sb.append(str);
        j2.g("SystemUtils", sb.toString());
        return false;
    }

    public static void a(Context context) {
        Context context2;
        if (context == null) {
            return;
        }
        if (context instanceof Application) {
            Application application = (Application) context;
            if (c == null) {
                c = application;
            }
            context2 = application;
            if (b != null) {
                return;
            }
        } else {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                if ((applicationContext instanceof Application) && c == null) {
                    c = (Application) applicationContext;
                }
                if (b == null) {
                    b = applicationContext;
                    return;
                }
                return;
            }
            context2 = context;
            if (b != null) {
                return;
            }
        }
        b = context2;
    }

    public static void a(boolean z) {
        e = z;
    }

    public static boolean a() {
        return p() || l();
    }
}
