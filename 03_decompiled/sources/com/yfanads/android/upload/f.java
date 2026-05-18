package com.yfanads.android.upload;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.common.BundleUtil;
import com.yfanads.android.YFAdsManager;
import com.yfanads.android.libs.utils.DeviceUtils;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.model.YFAdsPhone;
import com.yfanads.android.upload.b;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class f implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public static Thread.UncaughtExceptionHandler f12576a = null;
    public static volatile boolean b = false;
    public static String c = null;
    public static String d = null;
    public static boolean e = false;

    public f() {
        a();
    }

    public static void a() {
        try {
            Context context = YFAdsManager.getInstance().getContext();
            c = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            d = TextUtils.isEmpty(DeviceUtils.getCacheOAID()) ? DeviceUtils.getClientId() : DeviceUtils.getCacheOAID();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
        PrintWriter printWriter;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        Context context;
        try {
            boolean z = b.e;
            b.a.f12572a.a(YFAdsConst.ReportETypeValue.APP_CRASH.getValue(), "");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        PrintWriter printWriter2 = null;
        try {
            try {
                context = YFAdsManager.getInstance().getContext();
                File file = new File(context.getCacheDir(), "yfcrash_info");
                if (!file.exists()) {
                    file.mkdirs();
                }
                printWriter = new PrintWriter(new FileWriter(new File(file, a(a(th)))));
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
            printWriter = printWriter2;
        }
        try {
            printWriter.println("time: " + System.currentTimeMillis());
            printWriter.println("thread: " + thread.getName());
            th.printStackTrace(printWriter);
            printWriter.println(a(context));
            printWriter.flush();
            Util.closeIO(printWriter);
            uncaughtExceptionHandler = f12576a;
            if (uncaughtExceptionHandler == null) {
                return;
            }
        } catch (Exception e4) {
            e = e4;
            printWriter2 = printWriter;
            e.printStackTrace();
            YFLog.error("uncaughtException " + e.getMessage());
            if (printWriter2 != null) {
                Util.closeIO(printWriter2);
            }
            uncaughtExceptionHandler = f12576a;
            if (uncaughtExceptionHandler == null) {
                return;
            }
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } catch (Throwable th3) {
            th = th3;
            if (printWriter != null) {
                Util.closeIO(printWriter);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = f12576a;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
            throw th;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    public static boolean a(Throwable th) {
        if (th == null) {
            return false;
        }
        if (th.toString().contains("yfanads") || th.getClass().getName().contains("yfanads")) {
            return true;
        }
        if (th.getMessage() != null && th.getMessage().contains("yfanads")) {
            return true;
        }
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (stackTraceElement.getClassName().contains("yfanads")) {
                return true;
            }
        }
        return th.getCause() != null && a(th.getCause());
    }

    public static String a(boolean z) {
        return c + BundleUtil.UNDERLINE_TAG + d + BundleUtil.UNDERLINE_TAG + new SimpleDateFormat("MM-dd HH_mm_ss", Locale.getDefault()).format(new Date()) + "_crash.log" + (z ? ".yf" : ".app");
    }

    public static String a(Context context) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 1);
        return "SDK Version: " + YFAdsPhone.getInstance().getSDKVersion() + "\nApp Version: " + packageInfo.versionName + BundleUtil.UNDERLINE_TAG + packageInfo.versionCode + "\nOS Version: " + Build.VERSION.RELEASE + BundleUtil.UNDERLINE_TAG + Build.VERSION.SDK_INT + "\nVendor: " + Build.MANUFACTURER + "\nModel: " + Build.MODEL + "\n";
    }
}
