package com.byazt.cvx;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.juy.Downloader;
import com.byazt.qjk.DownloadModel;
import com.byazt.suh.e;
import com.byazt.yon.DownloadInfo;
import java.io.File;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 294, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t {
    public static Object[] ix = new Object[0];
    public static Object[] l = new Object[73];
    public static final char[] st = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static String k = null;

    public static Signature[] dm(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
            if (packageInfo != null) {
                return packageInfo.signatures;
            }
            return null;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return null;
        }
    }

    public static boolean eb(Context context, String str) {
        if (context == null) {
            context = com.byazt.yyx.sl.getContext();
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean ix(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    public static Drawable k(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                return packageManager.getApplicationInfo(str, 0).loadIcon(packageManager);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return null;
    }

    public static String l(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            return packageInfo != null ? packageInfo.versionName : "";
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static Signature[] lg(Context context, String str) {
        try {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 64);
            if (packageArchiveInfo != null) {
                return packageArchiveInfo.signatures;
            }
            return null;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return null;
        }
    }

    public static File m(Context context, String str) {
        File parentFile = context.getExternalFilesDir(null).getParentFile();
        File file = new File((parentFile != null ? parentFile.getParent() : null) + File.separator + str);
        StringBuilder sb = new StringBuilder("getExtDir: file.toString()-->");
        sb.append(file.toString());
        com.byazt.vej.st.ix("ToolUtils", sb.toString());
        return file;
    }

    public static Intent mi(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static boolean re(Context context, String str) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null) {
                return false;
            }
            String str2 = packageArchiveInfo.packageName;
            int i = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return i <= packageInfo.versionCode;
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static int ix(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return -1;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    public static long st(JSONObject jSONObject, String str) {
        return com.byazt.lfu.ix.st(jSONObject, str);
    }

    public static JSONObject st(JSONObject jSONObject, JSONObject jSONObject2) {
        return com.byazt.lfu.ix.st(jSONObject, jSONObject2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r3 != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r1 > 29) goto L16;
     */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean l(java.lang.String r7) {
        /*
            android.content.Context r0 = com.byazt.yyx.sl.getContext()
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            r2 = 0
            if (r1 == 0) goto Lc
            return r2
        Lc:
            boolean r1 = eb(r0, r7)
            if (r1 != 0) goto L13
            return r2
        L13:
            android.content.pm.ApplicationInfo r1 = r0.getApplicationInfo()
            int r1 = r1.targetSdkVersion
            org.json.JSONObject r3 = com.byazt.yyx.sl.lg()
            java.lang.String r4 = "get_ext_dir_mode"
            int r3 = r3.optInt(r4)
            r5 = 1
            r6 = 29
            if (r3 != 0) goto L37
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r6) goto L37
            if (r1 != r6) goto L34
            boolean r3 = defpackage.bl0.OooO00o()
            if (r3 == 0) goto L36
        L34:
            if (r1 <= r6) goto L37
        L36:
            return r5
        L37:
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L52
            if (r1 < r6) goto L54
            android.content.pm.ApplicationInfo r1 = r0.getApplicationInfo()     // Catch: java.lang.Exception -> L52
            int r1 = r1.targetSdkVersion     // Catch: java.lang.Exception -> L52
            if (r1 < r6) goto L54
            org.json.JSONObject r1 = com.byazt.yyx.sl.lg()     // Catch: java.lang.Exception -> L52
            int r1 = r1.optInt(r4)     // Catch: java.lang.Exception -> L52
            if (r1 != r5) goto L54
            java.io.File r1 = m(r0, r7)     // Catch: java.lang.Exception -> L52
            goto L6b
        L52:
            r7 = move-exception
            goto L88
        L54:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L52
            java.io.File r3 = android.os.Environment.getExternalStorageDirectory()     // Catch: java.lang.Exception -> L52
            java.lang.String r3 = r3.getPath()     // Catch: java.lang.Exception -> L52
            java.lang.String r4 = "android/data/"
            java.lang.String r6 = java.lang.String.valueOf(r7)     // Catch: java.lang.Exception -> L52
            java.lang.String r4 = r4.concat(r6)     // Catch: java.lang.Exception -> L52
            r1.<init>(r3, r4)     // Catch: java.lang.Exception -> L52
        L6b:
            boolean r3 = r1.exists()     // Catch: java.lang.Exception -> L52
            if (r3 != 0) goto L72
            return r2
        L72:
            long r3 = com.byazt.cvx.mi.st(r1)     // Catch: java.lang.Exception -> L52
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Exception -> L52
            android.content.pm.PackageInfo r7 = r0.getPackageInfo(r7, r2)     // Catch: java.lang.Exception -> L52
            if (r7 == 0) goto L87
            long r0 = r7.lastUpdateTime     // Catch: java.lang.Exception -> L52
            int r7 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r7 >= 0) goto L87
            return r5
        L87:
            return r2
        L88:
            com.byazt.hd.ax.st(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.cvx.t.l(java.lang.String):boolean");
    }

    @NonNull
    public static JSONObject st(JSONObject jSONObject) {
        return com.byazt.lfu.ix.st(jSONObject);
    }

    @NonNull
    public static JSONObject st(JSONObject... jSONObjectArr) {
        return com.byazt.lfu.ix.st(jSONObjectArr);
    }

    public static boolean ix(com.byazt.js.ix ixVar) {
        if (ixVar == null) {
            return false;
        }
        return st(ixVar.eb(), ixVar.ut(), ixVar.by()).st();
    }

    public static boolean st(Context context, Intent intent) {
        try {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            if (queryIntentActivities != null) {
                if (!queryIntentActivities.isEmpty()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean ix(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        if (context == null) {
            context = com.byazt.yyx.sl.getContext();
        }
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        return queryIntentActivities != null && queryIntentActivities.size() > 0;
    }

    public static String st(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        if (j >= 1073741824) {
            return (j / 1073741824) + "G";
        }
        if (j >= 1048576) {
            return (j / 1048576) + "M";
        }
        return decimalFormat.format(j / 1048576.0f) + "M";
    }

    public static long ix(long j) {
        try {
            return st(Environment.getExternalStorageDirectory(), j);
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return j;
        }
    }

    public static boolean ix() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @NonNull
    public static HashMap<String, String> ix(JSONObject jSONObject) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (jSONObject != null) {
            try {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, jSONObject.optString(next));
                }
                return hashMap;
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }
        return hashMap;
    }

    public static PackageInfo st(com.byazt.js.ix ixVar) {
        DownloadInfo downloadInfo;
        if (ixVar == null || (downloadInfo = Downloader.getInstance(com.byazt.yyx.sl.getContext()).getDownloadInfo(ixVar.q())) == null) {
            return null;
        }
        try {
            return com.byazt.hx.l.st(com.byazt.yyx.sl.getContext(), downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Drawable st(Context context, String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (context != null && !TextUtils.isEmpty(str) && (packageArchiveInfo = (packageManager = context.getPackageManager()).getPackageArchiveInfo(str, 0)) != null) {
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            try {
                return applicationInfo.loadIcon(packageManager);
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }
        return null;
    }

    @SuppressLint({"MissingPermission"})
    public static void l() {
        ComponentName componentName;
        try {
            if (com.byazt.yyx.sl.eb().st(com.byazt.yyx.sl.getContext(), "android.permission.REORDER_TASKS")) {
                ActivityManager activityManager = (ActivityManager) com.byazt.yyx.sl.getContext().getSystemService("activity");
                for (ActivityManager.RunningTaskInfo runningTaskInfo : activityManager.getRunningTasks(20)) {
                    String packageName = com.byazt.yyx.sl.getContext().getPackageName();
                    componentName = runningTaskInfo.topActivity;
                    if (packageName.equals(componentName.getPackageName())) {
                        activityManager.moveTaskToFront(runningTaskInfo.id, 1);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static com.byazt.bgu.l st(String str, int i, String str2) {
        com.byazt.bgu.l lVar = new com.byazt.bgu.l();
        if (TextUtils.isEmpty(str)) {
            return lVar;
        }
        try {
            PackageInfo packageInfo = com.byazt.yyx.sl.getContext().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                lVar.ix(packageInfo.versionCode);
                lVar.st(com.byazt.bgu.l.ix);
                e mi = com.byazt.yyx.sl.mi();
                if (mi != null && mi.st() && !st(packageInfo.versionCode, i, packageInfo.versionName, str2)) {
                    lVar.st(com.byazt.bgu.l.l);
                }
            }
        } catch (Exception e) {
            com.byazt.vej.st.eb("ToolUtils", "getInstalledAppInfo:" + e.getMessage());
        }
        return lVar;
    }

    private static boolean st(int i, int i2, String str, String str2) {
        if (i2 == 0 && TextUtils.isEmpty(str2)) {
            return true;
        }
        return (i2 > 0 && i >= i2) || st(str, str2) >= 0;
    }

    public static boolean st(DownloadModel downloadModel) {
        if (downloadModel == null) {
            return false;
        }
        return st(downloadModel.getPackageName(), downloadModel.getVersionCode(), downloadModel.getVersionName()).st();
    }

    public static boolean st(Context context, String str, String str2) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null || !packageArchiveInfo.packageName.equals(str2)) {
                return false;
            }
            int i = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return i == packageInfo.versionCode;
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    public static boolean st(Signature[] signatureArr, Signature[] signatureArr2) {
        if (signatureArr == signatureArr2) {
            return true;
        }
        if (signatureArr == null || signatureArr2 == null || signatureArr.length != signatureArr2.length) {
            return false;
        }
        for (int i = 0; i < signatureArr.length; i++) {
            Signature signature = signatureArr[i];
            if ((signature == null && signatureArr2[i] != null) || (signature != null && !signature.equals(signatureArr2[i]))) {
                return false;
            }
        }
        return true;
    }

    public static int st(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static String st(String str, int i) {
        if (i == 0) {
            return "";
        }
        return (TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    public static int st(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (str.equals(str2)) {
                    return 0;
                }
                String[] split = str.split("\\.");
                String[] split2 = str2.split("\\.");
                int min = Math.min(split.length, split2.length);
                int i = 0;
                int i2 = 0;
                while (i < min) {
                    i2 = Integer.parseInt(split[i]) - Integer.parseInt(split2[i]);
                    if (i2 != 0) {
                        break;
                    }
                    i++;
                }
                if (i2 != 0) {
                    return i2 > 0 ? 1 : -1;
                }
                for (int i3 = i; i3 < split.length; i3++) {
                    if (Integer.parseInt(split[i3]) > 0) {
                        return 1;
                    }
                }
                while (i < split2.length) {
                    if (Integer.parseInt(split2[i]) > 0) {
                        return -1;
                    }
                    i++;
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return -2;
    }

    public static String st(String... strArr) {
        return com.byazt.lfu.ix.st(strArr);
    }

    @NonNull
    public static <T> T st(T... tArr) {
        if (tArr != null) {
            for (T t : tArr) {
                if (t != null) {
                    return t;
                }
            }
            throw new IllegalArgumentException("args is null");
        }
        throw new IllegalArgumentException("args is null");
    }

    public static boolean st() {
        try {
            if (com.byazt.yyx.sl.getContext().getPackageManager().getPackageInfo(com.byazt.yyx.sl.getContext().getPackageName(), 0).applicationInfo.targetSdkVersion >= 33) {
                if (Build.VERSION.SDK_INT >= 33) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            com.byazt.hd.ax.st(e);
            return false;
        }
    }

    public static long st(File file, long j) {
        if (file == null) {
            return j;
        }
        try {
            return com.byazt.eox.re.k(file.getAbsolutePath());
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return j;
        }
    }

    public static long st(File file) {
        if (file == null) {
            return -1L;
        }
        try {
            return new StatFs(file.getAbsolutePath()).getTotalBytes();
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return -1L;
        }
    }

    public static void st(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.putOpt(str, obj);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }
}
