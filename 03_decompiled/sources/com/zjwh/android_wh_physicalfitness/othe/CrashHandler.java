package com.zjwh.android_wh_physicalfitness.othe;

import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CrashHandler implements Thread.UncaughtExceptionHandler {
    private static CrashHandler INSTANCE = new CrashHandler();
    public static final String TAG = "CrashHandler";
    private Thread.UncaughtExceptionHandler mDefaultHandler;
    private boolean mIsDebugMode = false;

    private CrashHandler() {
    }

    private String getErrorInfoFromException(Exception e) {
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            e.printStackTrace(printWriter);
            String str = "\r\n" + stringWriter.toString() + "\r\n";
            stringWriter.close();
            printWriter.close();
            return str;
        } catch (Exception unused) {
            return "ErrorInfoFromException";
        }
    }

    public static CrashHandler getInstance() {
        return INSTANCE;
    }

    public void init() {
        this.mDefaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable ex) {
        if (this.mIsDebugMode) {
            Log.d("uncaughtException", getErrorInfoFromException((Exception) ex));
        }
        this.mDefaultHandler.uncaughtException(thread, ex);
    }
}
