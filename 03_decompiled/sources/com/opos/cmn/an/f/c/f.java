package com.opos.cmn.an.f.c;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.acse.ottn.p3;
import com.opos.cmn.an.f.b.g;
import com.yfanads.android.qapp.Val;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static final String f7249a = b("ZGVidWcuY29tLm9wb3MuY21uLmxvZw==");
    private static volatile Boolean b = null;
    private static volatile Boolean c = null;
    private static volatile String d = "";

    private static String a(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date(j));
        } catch (Exception unused) {
            return "";
        }
    }

    public static String b(Context context) {
        if (Build.VERSION.SDK_INT >= 29 || context == null) {
            return "";
        }
        try {
            g.a(context);
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static void c() {
        if (b()) {
            c = Boolean.TRUE;
        }
    }

    public static boolean d() {
        if (c == null) {
            return false;
        }
        return c.booleanValue();
    }

    public static boolean e() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Exception unused) {
            return false;
        }
    }

    public static String f() {
        if (!TextUtils.isEmpty(d)) {
            return d;
        }
        d = g();
        if (TextUtils.isEmpty(d)) {
            d = h();
        }
        if (TextUtils.isEmpty(d)) {
            d = i();
        }
        return d;
    }

    public static String g() {
        String processName;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        processName = Application.getProcessName();
        return processName;
    }

    public static String h() {
        try {
            Method declaredMethod = Class.forName(Val.AT, false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, null);
            if (invoke instanceof String) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String i() {
        String str = null;
        if (TextUtils.isEmpty(null)) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/cmdline"));
                try {
                    str = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(str)) {
                        str = str.trim();
                    }
                    bufferedReader.close();
                } finally {
                }
            } catch (Exception unused) {
            }
        }
        return str;
    }

    public static String a(com.opos.cmn.an.f.b.b.d dVar) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(dVar.f7233a);
        sb.append("][");
        sb.append(a(dVar.g));
        sb.append("][");
        sb.append(Process.myPid());
        sb.append("][");
        sb.append(dVar.f);
        sb.append(":");
        sb.append(dVar.e);
        sb.append("]:");
        if (dVar.h == 2) {
            Object[] objArr = (Object[]) dVar.b;
            int length = objArr.length;
            if (length > 0) {
                for (int i = 0; i < length; i++) {
                    sb.append(objArr[i]);
                    if (i < length - 1) {
                        sb.append(",");
                    }
                }
            }
        } else {
            sb.append(dVar.b);
        }
        if (dVar.c != null) {
            sb.append("\n");
            sb.append(Log.getStackTraceString(dVar.c));
        }
        return sb.toString();
    }

    public static String b(String str) {
        return !com.opos.cmn.an.d.a.a(str) ? a(str.getBytes()) : "";
    }

    public static String a(String str) {
        try {
            if (com.opos.cmn.an.d.a.a(str)) {
                return "";
            }
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getMethod(p3.f, String.class, String.class).invoke(cls, str, "unknown");
            return str2 != null ? str2 : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static synchronized boolean b() {
        synchronized (f.class) {
            if (b == null) {
                return false;
            }
            return b.booleanValue();
        }
    }

    public static String a(byte[] bArr) {
        return bArr != null ? new String(Base64.decode(bArr, 2)) : "";
    }

    public static void a() {
        boolean z;
        String a2;
        if (b == null) {
            try {
                a2 = a(f7249a);
            } catch (Throwable unused) {
            }
            if (!TextUtils.isEmpty(a2)) {
                if (a2.contentEquals("true")) {
                    z = true;
                    b = Boolean.valueOf(z);
                }
            }
            z = false;
            b = Boolean.valueOf(z);
        }
    }

    public static void a(Context context) {
        if (c == null) {
            boolean z = false;
            try {
                if ((context.getApplicationInfo().flags & 2) != 0) {
                    z = true;
                }
            } catch (Throwable unused) {
            }
            c = Boolean.valueOf(z);
        }
    }
}
