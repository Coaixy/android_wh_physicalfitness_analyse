package com.tianmu.biz.utils;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.AttributionReporter;
import com.huawei.openalliance.ad.constant.ba;
import com.tianmu.TianmuSDK;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.Thread;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeoutException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class r implements Thread.UncaughtExceptionHandler {
    private static r d;

    /* renamed from: a, reason: collision with root package name */
    private Context f10393a;
    private DateFormat b = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
    private Thread.UncaughtExceptionHandler c = Thread.getDefaultUncaughtExceptionHandler();

    private r(Context context) {
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f10393a = context;
    }

    public static r a(Context context) {
        r rVar = d;
        if (rVar == null) {
            synchronized (r.class) {
                try {
                    rVar = d;
                    if (rVar == null) {
                        rVar = new r(context.getApplicationContext());
                        d = rVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return rVar;
    }

    private void b(String str) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            String str2 = "crash-" + this.b.format(new Date()) + "-" + currentTimeMillis + ".txt";
            String str3 = TianmuSDK.getInstance().getContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath() + "/crashinfo/";
            File file = new File(str3);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(str3 + str2);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.close();
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (thread != null && "FinalizerWatchdogDaemon".equals(thread.getName()) && (th instanceof TimeoutException)) {
            return;
        }
        a(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.c;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
            System.exit(0);
        }
    }

    private String a(String str) {
        Context context = TianmuSDK.getInstance().getContext();
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sdkVersion", "3.0.8.3");
        jSONObject.put(AttributionReporter.APP_VERSION, k0.b(context));
        jSONObject.put(CacheDataUtils.DEVICE_KEY_OS_VERSION, com.tianmu.c.p.j.L().p());
        jSONObject.put(CrashHianalyticsData.TIME, t.a());
        jSONObject.put(ba.as, str);
        return jSONObject.toString();
    }

    private void b(Throwable th) {
        if (th == null || this.f10393a == null || !a()) {
            return;
        }
        try {
            String a2 = a(Log.getStackTraceString(th));
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            b(a2);
        } catch (Exception unused) {
        }
    }

    private void a(Throwable th) {
        if (th == null) {
            return;
        }
        b(th);
    }

    public boolean a() {
        return com.tianmu.c.p.r.L().c();
    }
}
