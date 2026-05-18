package com.hihonor.hianalytics.hnha;

import android.content.Context;
import java.lang.Thread;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class q0 implements Thread.UncaughtExceptionHandler {
    private static q0 f;

    /* renamed from: a, reason: collision with root package name */
    private r0 f5115a;
    private Thread.UncaughtExceptionHandler b;
    private volatile boolean c;
    private String d = "";
    private String e = "";

    private synchronized void a() {
        if (this.b == null) {
            this.b = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public static q0 b() {
        q0 q0Var;
        synchronized (q0.class) {
            try {
                if (f == null) {
                    f = new q0();
                }
                q0Var = f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q0Var;
    }

    public void c() {
        this.c = false;
    }

    public boolean d(Throwable th) {
        if (th == null) {
            return false;
        }
        a(th);
        if (!this.c) {
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_crash_class", this.d);
            jSONObject.put("_crash_stack", this.e);
        } catch (JSONException unused) {
            j2.g("CrashHandler", "eventManager handlerEx json put error!");
        }
        this.f5115a.a(jSONObject);
        this.d = "";
        this.e = "";
        return true;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        j2.b("CrashHandler", "uncaughtException occur");
        if (this.b != null) {
            if (d(th)) {
                j2.b("CrashHandler", "Throwable is doing.");
            }
            this.b.uncaughtException(thread, th);
        }
    }

    private String b(Throwable th) {
        StringBuffer stringBuffer = new StringBuffer();
        Throwable cause = th.getCause();
        for (StackTraceElement stackTraceElement : cause != null ? cause.getStackTrace() : th.getStackTrace()) {
            stringBuffer.append(stackTraceElement.toString().trim());
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    private void c(Throwable th) {
        String str;
        String name = th.getClass().getName();
        j2.c("CrashHandler", "crash error is Grey list");
        if (a(name)) {
            this.d = name;
            str = b(th);
        } else {
            str = "An exception occurred";
        }
        this.e = str;
    }

    public void a(Context context, r0 r0Var) {
        this.f5115a = r0Var;
        this.c = true;
        a();
    }

    private void a(Throwable th) {
        c(th);
    }

    private boolean a(String str) {
        String[] strArr = {"java.io.FileNotFoundException", "java.sql.SQLException", "java.net.BindException", "java.util.ConcurrentModificationException", "javax.naming.InsufficientResourcesException", "java.util.MissingResourceException", "java.util.jar.JarException", "java.lang.OutOfMemoryError", "java.lang.StackOverflowError", "java.security.acl.NotOwnerException"};
        for (int i = 0; i < 10; i++) {
            if (str.equals(strArr[i])) {
                return false;
            }
        }
        return true;
    }
}
