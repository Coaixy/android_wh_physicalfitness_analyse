package com.byazt.xe;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 292, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st {
    public static boolean eb = false;
    public static Class<?> ix;
    public static Field k;
    public static Field l;
    public static String st;

    @NonNull
    public static String eb(Context context) {
        Class<?> mi = mi(context);
        if (l == null && mi != null) {
            try {
                l = mi.getDeclaredField("VERSION_NAME");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = l;
        if (field == null) {
            return "";
        }
        try {
            return (String) field.get(null);
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static boolean ix(Context context) {
        String k2 = k(context);
        if (k2 != null && k2.contains(":")) {
            return false;
        }
        if (k2 == null || !k2.equals(context.getPackageName())) {
            return k2 != null && k2.equals(context.getApplicationInfo().processName);
        }
        return true;
    }

    @Nullable
    public static String k(Context context) {
        String str = st;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            st = sl.st(context);
        } catch (Throwable unused) {
        }
        String str2 = st;
        return str2 == null ? "" : str2;
    }

    public static boolean l(Context context) {
        return false;
    }

    @Nullable
    private static Class<?> mi(Context context) {
        if (ix == null && !eb) {
            try {
                ix = Class.forName(context.getPackageName() + ".BuildConfig");
            } catch (ClassNotFoundException unused) {
            }
            eb = true;
        }
        return ix;
    }

    public static int re(Context context) {
        Class<?> mi = mi(context);
        if (k == null && mi != null) {
            try {
                k = mi.getDeclaredField("VERSION_CODE");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = k;
        if (field == null) {
            return -1;
        }
        try {
            return ((Integer) field.get(null)).intValue();
        } catch (Throwable unused2) {
            return -1;
        }
    }

    private static long st(int i) {
        if (i < 0) {
            return 0L;
        }
        return i * 1024;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        r4 = r4.get(0).topActivity;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean st(android.content.Context r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = r4.getPackageName()
            java.lang.String r2 = "activity"
            java.lang.Object r4 = r4.getSystemService(r2)     // Catch: java.lang.Throwable -> L37
            android.app.ActivityManager r4 = (android.app.ActivityManager) r4     // Catch: java.lang.Throwable -> L37
            if (r4 != 0) goto L13
            return r0
        L13:
            r2 = 1
            java.util.List r4 = r4.getRunningTasks(r2)     // Catch: java.lang.Throwable -> L37
            if (r4 == 0) goto L37
            boolean r3 = r4.isEmpty()     // Catch: java.lang.Throwable -> L37
            if (r3 != 0) goto L37
            java.lang.Object r4 = r4.get(r0)     // Catch: java.lang.Throwable -> L37
            android.app.ActivityManager$RunningTaskInfo r4 = (android.app.ActivityManager.RunningTaskInfo) r4     // Catch: java.lang.Throwable -> L37
            android.content.ComponentName r4 = defpackage.ut1.OooO00o(r4)     // Catch: java.lang.Throwable -> L37
            if (r4 == 0) goto L37
            java.lang.String r4 = r4.getPackageName()     // Catch: java.lang.Throwable -> L37
            boolean r4 = r1.equals(r4)     // Catch: java.lang.Throwable -> L37
            if (r4 == 0) goto L37
            return r2
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.xe.st.st(android.content.Context):boolean");
    }

    private static void ix(@NonNull JSONObject jSONObject, ActivityManager activityManager) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        jSONObject2.put("availMem", memoryInfo.availMem);
        jSONObject2.put("lowMemory", memoryInfo.lowMemory);
        jSONObject2.put("threshold", memoryInfo.threshold);
        jSONObject2.put("totalMem", mi.st(memoryInfo));
        jSONObject.put("sys_memory_info", jSONObject2);
    }

    @Nullable
    public static ActivityManager.ProcessErrorStateInfo st(Context context, int i) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            SystemClock.sleep(200L);
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.condition == 2) {
                        return processErrorStateInfo;
                    }
                }
            }
        }
        return null;
    }

    public static void st(@NonNull Context context, @NonNull JSONObject jSONObject) {
        try {
            st(jSONObject);
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ix(jSONObject, activityManager);
            }
            st(jSONObject, activityManager);
        } catch (Throwable unused) {
        }
    }

    private static void st(@NonNull JSONObject jSONObject, ActivityManager activityManager) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("native_heap_size", Debug.getNativeHeapSize());
        jSONObject2.put("native_heap_alloc_size", Debug.getNativeHeapAllocatedSize());
        jSONObject2.put("native_heap_free_size", Debug.getNativeHeapFreeSize());
        Runtime runtime = Runtime.getRuntime();
        jSONObject2.put("max_memory", runtime.maxMemory());
        jSONObject2.put("free_memory", runtime.freeMemory());
        jSONObject2.put("total_memory", runtime.totalMemory());
        if (activityManager != null) {
            jSONObject2.put("memory_class", activityManager.getMemoryClass());
            jSONObject2.put("large_memory_class", activityManager.getLargeMemoryClass());
        }
        jSONObject.put("app_memory_info", jSONObject2);
    }

    private static void st(@NonNull JSONObject jSONObject) throws JSONException {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("dalvikPrivateDirty", st(memoryInfo.dalvikPrivateDirty));
        jSONObject2.put("dalvikPss", st(memoryInfo.dalvikPss));
        jSONObject2.put("dalvikSharedDirty", st(memoryInfo.dalvikSharedDirty));
        jSONObject2.put("nativePrivateDirty", st(memoryInfo.nativePrivateDirty));
        jSONObject2.put("nativePss", st(memoryInfo.nativePss));
        jSONObject2.put("nativeSharedDirty", st(memoryInfo.nativeSharedDirty));
        jSONObject2.put("otherPrivateDirty", st(memoryInfo.otherPrivateDirty));
        jSONObject2.put("otherPss", st(memoryInfo.otherPss));
        jSONObject2.put("otherSharedDirty", memoryInfo.otherSharedDirty);
        jSONObject2.put("totalPrivateClean", ix.st(memoryInfo));
        jSONObject2.put("totalPrivateDirty", memoryInfo.getTotalPrivateDirty());
        jSONObject2.put("totalPss", st(memoryInfo.getTotalPss()));
        jSONObject2.put("totalSharedClean", ix.ix(memoryInfo));
        jSONObject2.put("totalSharedDirty", st(memoryInfo.getTotalSharedDirty()));
        jSONObject2.put("totalSwappablePss", st(ix.l(memoryInfo)));
        jSONObject.put("memory_info", jSONObject2);
    }
}
