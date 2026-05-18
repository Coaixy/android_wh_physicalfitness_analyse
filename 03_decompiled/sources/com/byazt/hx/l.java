package com.byazt.hx;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.bgw.dw;
import com.byazt.gxl.m;
import com.byazt.gxl.v;
import com.byazt.hd.ax;
import com.byazt.juy.Downloader;
import com.byazt.leu.BaseException;
import com.byazt.oqj.DownloadStatus;
import com.byazt.wmm.AdBaseConstants;
import com.byazt.yon.DownloadInfo;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.huawei.openalliance.ad.constant.ba;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.sensetime.stmobile.STMobileHumanActionNative;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 108, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static NotificationChannel ix;
    public static int st;

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(Context context, int i, boolean z) {
        if (com.byazt.ytr.st.st(i).ix("notification_opt_2") == 1) {
            com.byazt.nmb.ix.st().re(i);
        }
        st((Activity) dm.st().ix());
        return com.byazt.ytr.st.st(i).st("install_queue_enable", 0) == 1 ? dm.st().st(context, i, z) : ix(context, i, z);
    }

    public static String ix(long j) {
        long[] jArr = {STMobileHumanActionNative.ST_MOBILE_HAND_ILOVEYOU, 1073741824, 1048576, 1024, 1};
        String[] strArr = {"TB", "GB", "MB", "KB", "B"};
        if (j < 1) {
            return "0 " + strArr[4];
        }
        for (int i = 0; i < 5; i++) {
            long j2 = jArr[i];
            if (j >= j2) {
                return st(j, j2, strArr[i]);
            }
        }
        return null;
    }

    public static boolean l(Context context, DownloadInfo downloadInfo) {
        if (context == null || downloadInfo == null || TextUtils.isEmpty(downloadInfo.getSavePath()) || TextUtils.isEmpty(downloadInfo.getName())) {
            return false;
        }
        return ix(context, downloadInfo, st(context, downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName()));
    }

    private static String st(long j, long j2, String str, boolean z) {
        double d = j;
        if (j2 > 1) {
            d /= j2;
        }
        if (z || "GB".equals(str) || "TB".equals(str)) {
            return new DecimalFormat("#.##").format(d) + PPSLabelView.Code + str;
        }
        return new DecimalFormat("#").format(d) + PPSLabelView.Code + str;
    }

    public static boolean l(String str) {
        return !TextUtils.isEmpty(str) && str.equals(AdBaseConstants.MIME_APK);
    }

    public static String st(long j) {
        return st(j, true);
    }

    public static List<String> l() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(AdBaseConstants.MIME_APK);
        arrayList.add("application/ttpatch");
        return arrayList;
    }

    public static String st(long j, boolean z) {
        long[] jArr = {STMobileHumanActionNative.ST_MOBILE_HAND_ILOVEYOU, 1073741824, 1048576, 1024, 1};
        String[] strArr = {"TB", "GB", "MB", "KB", "B"};
        if (j < 1) {
            return "0 " + strArr[4];
        }
        for (int i = 0; i < 5; i++) {
            long j2 = jArr[i];
            if (j >= j2) {
                return st(j, j2, strArr[i], z);
            }
        }
        return null;
    }

    public static int ix(final Context context, final int i, final boolean z) {
        final DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(i);
        if (downloadInfo != null && AdBaseConstants.MIME_APK.equals(downloadInfo.getMimeType()) && !TextUtils.isEmpty(downloadInfo.getSavePath()) && !TextUtils.isEmpty(downloadInfo.getName())) {
            final File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
            if (file.exists()) {
                com.byazt.juy.l.ix(new Runnable() { // from class: com.byazt.hx.l.2
                    @Override // java.lang.Runnable
                    public void run() {
                        k.v().sl();
                        int st2 = l.st(context, i, z, downloadInfo, file);
                        if (st2 == 1 && k.v().f() != null) {
                            k.v().f().st(downloadInfo, null);
                        }
                        l.ix(downloadInfo, z, st2);
                    }
                });
                return 1;
            }
        }
        ix(downloadInfo, z, 2);
        return 2;
    }

    private static JSONObject k(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String st(long j, long j2, String str) {
        double d = j;
        if (j2 > 1) {
            d /= j2;
        }
        if ("MB".equals(str)) {
            return new DecimalFormat("#").format(d) + str;
        }
        return new DecimalFormat("#.##").format(d) + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(DownloadInfo downloadInfo, boolean z, int i) {
        if (downloadInfo == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("by_user", z ? 1 : 2);
            jSONObject.put("view_result", i);
            jSONObject.put("real_package_name", downloadInfo.getFilePackageName());
        } catch (Exception e) {
            ax.st(e);
        }
        com.byazt.juy.l.rt().st(downloadInfo.getId(), "install_view_result", jSONObject);
    }

    public static int st(final Context context, final int i, final boolean z) {
        v dm = k.v().dm();
        if (dm == null) {
            return k(context, i, z);
        }
        DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(i);
        st = 1;
        dm.st(downloadInfo, new m() { // from class: com.byazt.hx.l.1
            @Override // com.byazt.gxl.m
            public void st() {
                int unused = l.st = l.k(context, i, z);
            }
        });
        return st;
    }

    public static boolean ix(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo) {
        return st(context, downloadInfo, packageInfo, false);
    }

    public static int ix(Context context, DownloadInfo downloadInfo) {
        if (context != null && downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getSavePath()) && !TextUtils.isEmpty(downloadInfo.getName())) {
            int appVersionCode = downloadInfo.getAppVersionCode();
            if (appVersionCode > 0) {
                return appVersionCode;
            }
            try {
                PackageInfo st2 = st(context, downloadInfo, downloadInfo.getSavePath(), downloadInfo.getName());
                if (st2 != null) {
                    int i = st2.versionCode;
                    downloadInfo.setAppVersionCode(i);
                    return i;
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public static int st(Context context, int i, boolean z, DownloadInfo downloadInfo, File file) {
        Process process;
        PackageInfo packageInfo;
        Intent st2;
        if (file.getPath().startsWith(Environment.getDataDirectory().getAbsolutePath())) {
            try {
                process = Runtime.getRuntime().exec("chmod 555 " + file.getAbsolutePath());
                try {
                    process.waitFor();
                } catch (Throwable th) {
                    th = th;
                    try {
                        ax.st(th);
                    } finally {
                        if (process != null) {
                            process.destroy();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                process = null;
            }
        }
        try {
            packageInfo = st(downloadInfo, file);
            if (packageInfo != null) {
                try {
                    downloadInfo.setFilePackageName(packageInfo.packageName);
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            th = null;
        } catch (Throwable th4) {
            th = th4;
            packageInfo = null;
        }
        if (k.v().k() != null) {
            if (packageInfo == null) {
                BaseException baseException = new BaseException(2001, th);
                k.v().k().st(downloadInfo, baseException, baseException.getErrorCode());
            } else {
                k.v().k().st(downloadInfo, null, 11);
            }
        }
        if (st(context, downloadInfo, packageInfo)) {
            return 2;
        }
        if (packageInfo != null && com.byazt.ytr.st.st(downloadInfo.getId()).st("install_callback_error")) {
            downloadInfo.getTempCacheData().put("extra_apk_package_name", packageInfo.packageName);
            downloadInfo.getTempCacheData().put("extra_apk_version_code", Integer.valueOf(packageInfo.versionCode));
        }
        int[] iArr = new int[1];
        if (ix(context, downloadInfo, packageInfo)) {
            st2 = context.getPackageManager().getLaunchIntentForPackage(packageInfo.packageName);
        } else {
            if (!z && st(context, i, file)) {
                downloadInfo.getTempCacheData().put("extra_silent_install_succeed", Boolean.TRUE);
                return 1;
            }
            st2 = st(context, downloadInfo, file, z, iArr);
        }
        if (st2 == null) {
            return iArr[0] == 1 ? 2 : 0;
        }
        st2.addFlags(268435456);
        if (downloadInfo.getLinkMode() > 0 && com.byazt.ytr.st.st(downloadInfo.getId()).st("app_install_return_result", 0) == 1) {
            st2.putExtra("android.intent.extra.RETURN_RESULT", true);
        }
        if (iArr[0] == 0 && ix.st(context, downloadInfo, st2, z)) {
            return 1;
        }
        return st(context, st2);
    }

    public static String ix() {
        return com.byazt.eox.re.eb();
    }

    public static boolean ix(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            ax.st(e);
        }
        if (!jSONObject.optBoolean("bind_app", false)) {
            if (jSONObject.optBoolean("auto_install_with_notification", true)) {
                return false;
            }
        }
        return true;
    }

    @TargetApi(26)
    public static String ix(@NonNull Context context) {
        try {
            if (ix == null) {
                NotificationChannel notificationChannel = new NotificationChannel("111111", "channel_appdownloader", 3);
                ix = notificationChannel;
                notificationChannel.setSound(null, null);
                ix.setShowBadge(false);
                ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(ix);
            }
        } catch (Throwable th) {
            ax.st(th);
        }
        return "111111";
    }

    public static int st(Context context, Intent intent) {
        try {
            if (k.v().iy() != null) {
                if (k.v().iy().st(intent)) {
                    return 1;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            context.startActivity(intent);
            return 1;
        } catch (Throwable unused2) {
            return 0;
        }
    }

    public static boolean st(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo) {
        if (packageInfo == null || packageInfo.packageName.equals(downloadInfo.getPackageName())) {
            return false;
        }
        com.byazt.gxl.eb l = k.v().l();
        if (l != null) {
            l.st(downloadInfo.getId(), 8, downloadInfo.getPackageName(), packageInfo.packageName, "");
            if (l.st()) {
                return true;
            }
        }
        dw downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(downloadInfo.getId());
        if (downloadNotificationEventListener == null) {
            return false;
        }
        downloadNotificationEventListener.st(8, downloadInfo, packageInfo.packageName, "");
        com.byazt.gxl.k ix2 = k.v().ix();
        return (ix2 instanceof com.byazt.gxl.st) && ((com.byazt.gxl.st) ix2).ix();
    }

    public static boolean st(Context context, int i, File file) {
        if (com.byazt.ytr.st.st(i).st("back_miui_silent_install", 1) == 1) {
            return false;
        }
        if ((com.byazt.ho.eb.t() || com.byazt.ho.eb.ax()) && com.byazt.eox.m.st(context, "com.miui.securitycore", "com.miui.enterprise.service.EntInstallService")) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.miui.securitycore", "com.miui.enterprise.service.EntInstallService"));
            Bundle bundle = new Bundle();
            bundle.putInt(ba.r, 0);
            bundle.putInt("flag", 256);
            bundle.putString("apkPath", file.getPath());
            bundle.putString("installerPkg", "com.miui.securitycore");
            intent.putExtras(bundle);
            try {
                context.startService(intent);
                return true;
            } catch (Exception e) {
                ax.st(e);
            }
        }
        return false;
    }

    public static int st() {
        return k.v().mi() ? 16384 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.net.Uri st(int r1, com.byazt.bgw.IDownloadFileUriProvider r2, android.content.Context r3, java.lang.String r4, java.io.File r5) {
        /*
            if (r2 == 0) goto Lb
            java.lang.String r1 = r5.getAbsolutePath()     // Catch: java.lang.Throwable -> L1e
            android.net.Uri r1 = r2.getUriForFile(r4, r1)     // Catch: java.lang.Throwable -> L1e
            goto L1f
        Lb:
            com.byazt.hx.k r2 = com.byazt.hx.k.v()
            com.byazt.gxl.mi r2 = r2.re()
            if (r2 == 0) goto L1e
            java.lang.String r0 = r5.getAbsolutePath()     // Catch: java.lang.Throwable -> L1e
            android.net.Uri r1 = r2.st(r1, r4, r0)     // Catch: java.lang.Throwable -> L1e
            goto L1f
        L1e:
            r1 = 0
        L1f:
            if (r1 != 0) goto L36
            boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            android.net.Uri r1 = androidx.core.content.FileProvider.getUriForFile(r3, r4, r5)     // Catch: java.lang.Throwable -> L2c
            goto L36
        L2c:
            r2 = move-exception
            goto L33
        L2e:
            android.net.Uri r1 = android.net.Uri.fromFile(r5)     // Catch: java.lang.Throwable -> L2c
            goto L36
        L33:
            com.byazt.hd.ax.st(r2)
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hx.l.st(int, com.byazt.bgw.IDownloadFileUriProvider, android.content.Context, java.lang.String, java.io.File):android.net.Uri");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Intent st(Context context, DownloadInfo downloadInfo, @NonNull File file, boolean z, int[] iArr) {
        Uri st2 = st(downloadInfo.getId(), Downloader.getInstance(context).getDownloadFileUriProvider(downloadInfo.getId()), context, k.v().eb(), file);
        if (st2 == null) {
            return null;
        }
        Intent intent = new Intent(CommonConstant.ACTION.HWID_SCHEME_URL);
        intent.addFlags(1);
        intent.setDataAndType(st2, AdBaseConstants.MIME_APK);
        com.byazt.gxl.eb l = k.v().l();
        int st3 = l != null ? l.st(downloadInfo.getId(), z) : 0;
        dw downloadNotificationEventListener = Downloader.getInstance(context).getDownloadNotificationEventListener(downloadInfo.getId());
        int i = st3;
        if (downloadNotificationEventListener != null) {
            i = downloadNotificationEventListener.st(z);
        }
        iArr[0] = i;
        if (i != 0) {
            return null;
        }
        return intent;
    }

    public static boolean st(DownloadInfo downloadInfo, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(downloadInfo.getPackageName()) || !str.equals(downloadInfo.getPackageName())) {
            return !TextUtils.isEmpty(downloadInfo.getName()) && st(com.byazt.juy.l.zw(), downloadInfo, str);
        }
        return true;
    }

    public static boolean st(Context context, DownloadInfo downloadInfo, String str) {
        if (context == null) {
            return false;
        }
        try {
            File file = new File(downloadInfo.getSavePath(), downloadInfo.getName());
            PackageInfo packageInfo = null;
            if (file.exists()) {
                ax.k("AppDownloadUtils", "isPackageNameEqualsWithApk fileName:" + downloadInfo.getName() + " apkFileSize：" + file.length() + " fileUrl：" + downloadInfo.getUrl());
                PackageInfo st2 = st(downloadInfo, file);
                if (st2 == null || !st2.packageName.equals(str)) {
                    return false;
                }
                int i = st2.versionCode;
                try {
                    packageInfo = context.getPackageManager().getPackageInfo(str, st());
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (packageInfo == null || i != packageInfo.versionCode) {
                    return false;
                }
            } else {
                if (!com.byazt.ytr.st.st(downloadInfo.getId()).st("install_callback_error")) {
                    return false;
                }
                String st3 = com.byazt.eox.re.st(downloadInfo.getTempCacheData().get("extra_apk_package_name"), (String) null);
                int st4 = com.byazt.eox.re.st(downloadInfo.getTempCacheData().get("extra_apk_version_code"), 0);
                if (st3 == null || TextUtils.isEmpty(st3) || !st3.equals(str)) {
                    return false;
                }
                try {
                    packageInfo = context.getPackageManager().getPackageInfo(str, st());
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                if (packageInfo == null || st4 != packageInfo.versionCode) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            ax.st(e);
            return false;
        }
    }

    public static boolean st(Context context, DownloadInfo downloadInfo, PackageInfo packageInfo, boolean z) {
        PackageInfo packageInfo2;
        if (packageInfo == null) {
            return false;
        }
        String str = packageInfo.packageName;
        int i = packageInfo.versionCode;
        if (downloadInfo != null) {
            downloadInfo.setAppVersionCode(i);
        }
        try {
            packageInfo2 = context.getPackageManager().getPackageInfo(str, st());
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo2 = null;
        }
        if (packageInfo2 == null) {
            return false;
        }
        int i2 = packageInfo2.versionCode;
        return z ? i < i2 : (downloadInfo == null || com.byazt.ytr.st.st(downloadInfo.getId()).st("install_with_same_version_code", 0) != 1) ? i <= i2 : i < i2;
    }

    public static boolean st(Context context, DownloadInfo downloadInfo) {
        return st(context, downloadInfo, true);
    }

    public static boolean st(Context context, DownloadInfo downloadInfo, boolean z) {
        PackageInfo packageInfo;
        if (downloadInfo == null) {
            return false;
        }
        String packageName = downloadInfo.getPackageName();
        int appVersionCode = downloadInfo.getAppVersionCode();
        if (appVersionCode <= 0 && z) {
            return l(context, downloadInfo);
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(packageName, st());
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return false;
        }
        return com.byazt.ytr.st.st(downloadInfo.getId()).st("install_with_same_version_code", 0) == 1 ? appVersionCode < packageInfo.versionCode : appVersionCode <= packageInfo.versionCode;
    }

    public static PackageInfo st(Context context, DownloadInfo downloadInfo, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        File file = new File(str, str2);
        if (!file.exists()) {
            return null;
        }
        ax.k("AppDownloadUtils", "isApkInstalled apkFileSize：fileName:" + file.getPath() + " apkFileSize" + file.length());
        return st(downloadInfo, file);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0056, code lost:
    
        if (android.text.TextUtils.isEmpty(r4) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String st(java.lang.String r3, java.lang.String r4, java.lang.String r5, boolean r6) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            java.lang.String r1 = ""
            if (r0 == 0) goto L9
            return r1
        L9:
            android.net.Uri r3 = android.net.Uri.parse(r3)
            java.lang.String r0 = "default.apk"
            java.lang.String r2 = ".."
            if (r6 == 0) goto L34
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 == 0) goto L5a
            java.lang.String r4 = r3.getLastPathSegment()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L32
            java.lang.String r4 = r3.getLastPathSegment()
            boolean r4 = r4.contains(r2)
            if (r4 != 0) goto L32
            java.lang.String r4 = r3.getLastPathSegment()
            goto L5a
        L32:
            r4 = r0
            goto L5a
        L34:
            java.lang.String r6 = r3.getLastPathSegment()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto L4c
            java.lang.String r6 = r3.getLastPathSegment()
            boolean r6 = r6.contains(r2)
            if (r6 != 0) goto L4c
            java.lang.String r1 = r3.getLastPathSegment()
        L4c:
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 == 0) goto L59
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            if (r3 != 0) goto L32
            goto L5a
        L59:
            r4 = r1
        L5a:
            boolean r3 = l(r5)
            if (r3 == 0) goto L77
            java.lang.String r3 = ".apk"
            boolean r5 = r4.endsWith(r3)
            if (r5 != 0) goto L77
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r5.append(r3)
            java.lang.String r4 = r5.toString()
        L77:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hx.l.st(java.lang.String, java.lang.String, java.lang.String, boolean):java.lang.String");
    }

    public static String st(String str, com.byazt.ytr.st stVar) {
        JSONObject k;
        if (stVar != null && (k = stVar.k("download_dir")) != null) {
            String optString = k.optString("dir_name");
            if (!TextUtils.isEmpty(optString) && optString.startsWith("/")) {
                optString = optString.substring(1);
            }
            if (TextUtils.isEmpty(optString)) {
                return optString;
            }
            if (!optString.contains("%s")) {
                optString = optString + str;
            } else {
                try {
                    optString = String.format(optString, str);
                } catch (Throwable unused) {
                }
            }
            return optString.length() > 255 ? optString.substring(optString.length() - 255) : optString;
        }
        return "";
    }

    public static boolean st(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
        } catch (JSONException e) {
            ax.st(e);
        }
        return new JSONObject(str).optBoolean("bind_app", false);
    }

    public static int st(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == -2) {
            return 2;
        }
        if (i == 1) {
            return 4;
        }
        if (DownloadStatus.isDownloading(i) || i == 11) {
            return 1;
        }
        return DownloadStatus.isDownloadOver(i) ? 3 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0034, code lost:
    
        if (r4 == null) goto L16;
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
            int r1 = com.byazt.hx.eb.ix()     // Catch: java.lang.Throwable -> L33
            android.content.res.Resources r2 = r4.getResources()     // Catch: java.lang.Throwable -> L33
            int r1 = r2.getColor(r1)     // Catch: java.lang.Throwable -> L33
            int r2 = com.byazt.hx.eb.l()     // Catch: java.lang.Throwable -> L33
            int r3 = com.byazt.hx.eb.k()     // Catch: java.lang.Throwable -> L33
            int[] r2 = new int[]{r2, r3}     // Catch: java.lang.Throwable -> L33
            int r3 = com.byazt.hx.eb.eb()     // Catch: java.lang.Throwable -> L33
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r3, r2)     // Catch: java.lang.Throwable -> L33
            int r2 = r4.getColor(r0, r0)     // Catch: java.lang.Throwable -> L34
            if (r1 != r2) goto L2f
            r4.recycle()     // Catch: java.lang.Throwable -> L2d
        L2d:
            r4 = 1
            return r4
        L2f:
            r4.recycle()     // Catch: java.lang.Throwable -> L37
            goto L37
        L33:
            r4 = 0
        L34:
            if (r4 == 0) goto L37
            goto L2f
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hx.l.st(android.content.Context):boolean");
    }

    public static void st(DownloadInfo downloadInfo, boolean z, boolean z2) {
        k.v().st(new re(com.byazt.juy.l.zw(), downloadInfo.getUrl()).st(downloadInfo.getTitle()).ix(downloadInfo.getName()).l(downloadInfo.getSavePath()).st(downloadInfo.isShowNotification()).ix(downloadInfo.isAutoInstallWithoutNotification()).l(downloadInfo.isOnlyWifi() || z2).eb(downloadInfo.getExtra()).re(downloadInfo.getMimeType()).st(downloadInfo.getExtraHeaders()).eb(true).ix(downloadInfo.getRetryCount()).l(downloadInfo.getBackUpUrlRetryCount()).ix(downloadInfo.getBackUpUrls()).k(downloadInfo.getMinProgressTimeMsInterval()).eb(downloadInfo.getMaxProgressCount()).re(z).k(downloadInfo.isNeedHttpsToHttpRetry()).mi(downloadInfo.getPackageName()).dm(downloadInfo.getMd5()).st(downloadInfo.getExpectFileLength()).lg(downloadInfo.isNeedDefaultHttpServiceBackUp()).m(downloadInfo.isNeedReuseFirstConnection()).sl(downloadInfo.isNeedIndependentProcess()).st(downloadInfo.getEnqueueType()).ax(downloadInfo.isForce()).t(downloadInfo.isHeadConnectionAvailable()).mi(downloadInfo.isNeedRetryDelay()).lg(downloadInfo.getRetryDelayTimeArray()).st(k(downloadInfo.getDownloadSettingString())).v(downloadInfo.getIconUrl()).re(downloadInfo.getExecutorGroup()).e(downloadInfo.isAutoInstall()));
    }

    public static void st(Activity activity) {
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                activity.finish();
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    public static PackageInfo st(DownloadInfo downloadInfo, File file) {
        if (downloadInfo == null) {
            return com.byazt.yr.eb.st(com.byazt.juy.l.zw(), file, st());
        }
        PackageInfo packageInfo = downloadInfo.getPackageInfo();
        if (packageInfo != null) {
            return packageInfo;
        }
        PackageInfo st2 = com.byazt.yr.eb.st(com.byazt.juy.l.zw(), file, st());
        downloadInfo.setPackageInfo(st2);
        return st2;
    }

    public static int st(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
