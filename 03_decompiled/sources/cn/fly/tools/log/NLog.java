package cn.fly.tools.log;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import cn.fly.commons.a.l;
import cn.fly.commons.c;
import cn.fly.commons.w;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.ClassKeeper;
import cn.fly.tools.proguard.PublicMemberKeeper;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class NLog implements ClassKeeper, PublicMemberKeeper {
    public static final int LEVEL_CRASH = 1;
    public static final int LEVEL_NATIVE_CRASH = 4;
    public static final int LEVEL_NORMAL = 0;
    private static final HashMap<String, NLog> b = new HashMap<>();

    /* renamed from: a, reason: collision with root package name */
    protected boolean f1471a;
    private String c;
    private int d;

    private NLog() {
        this.f1471a = false;
        this.c = null;
        this.d = -1;
    }

    private int a(int i, int i2, String str) {
        try {
            String str2 = Process.myPid() + "-" + Process.myTid() + "(" + Thread.currentThread().getName() + ") " + str;
            boolean z = true;
            if (i2 == 1 || i2 == 4) {
                if (((Integer) c.c(l.a("004dg*ekek"), 1)).intValue() != 1) {
                    z = false;
                }
                FlyLog.getInstance().d("[LGSM] Ck cerr: " + z, new Object[0]);
                if (z) {
                    w.a().a(i2, this.c, this.d, str2);
                }
            }
            w.a().a(i, str2);
        } catch (Throwable unused) {
        }
        return 0;
    }

    private static String b(Throwable th) {
        String message = th.getMessage();
        if (TextUtils.isEmpty(message)) {
            return "";
        }
        if (message.length() <= 1000) {
            return message;
        }
        return message.substring(0, 1000) + "\n[Message over limit size:1000, cut!]";
    }

    public static NLog getInstance(String str, int i, String str2) {
        NLog nLog;
        HashMap<String, NLog> hashMap = b;
        synchronized (hashMap) {
            try {
                nLog = hashMap.get(str);
                if (nLog == null) {
                    nLog = new NLog(str, i);
                    hashMap.put(str, nLog);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nLog;
    }

    public static String getStackTraceString(Throwable th) {
        try {
            return Log.getStackTraceString(th);
        } catch (Throwable th2) {
            return th2 instanceof OutOfMemoryError ? l.a("0234fkYgjKfm'jed_figdek6edgMfm:j1ekej7f+fkjgeleleg") : th2.getMessage();
        }
    }

    public final void crash(Throwable th) {
        a(6, 1, a(th));
    }

    public final int d(Throwable th) {
        return log(3, th);
    }

    public final void dg() {
        this.f1471a = true;
    }

    public final int e(Throwable th) {
        return log(6, th);
    }

    public final void error(Throwable th) {
        error(getStackTraceString(th));
    }

    public final int i(Throwable th) {
        return log(4, th);
    }

    public final int log(int i, Throwable th) {
        return a(i, 0, getStackTraceString(th));
    }

    public final int v(Throwable th) {
        return log(2, th);
    }

    public final int w(Throwable th) {
        return log(5, th);
    }

    public final void crash(int i, String str) {
        a(6, i, str);
    }

    public final int d(Object obj, Object... objArr) {
        return log(3, obj, objArr);
    }

    public final int e(Throwable th, Object obj, Object... objArr) {
        return log(6, th, obj, objArr);
    }

    public final void error(String str) {
        e(str);
    }

    public final int i(Throwable th, Object obj, Object... objArr) {
        return log(4, th, obj, objArr);
    }

    public final int log(int i, Object obj, Object... objArr) {
        String obj2 = obj.toString();
        if (objArr.length > 0) {
            obj2 = String.format(obj2, objArr);
        }
        return a(i, 0, obj2);
    }

    public final int v(Object obj, Object... objArr) {
        return log(2, obj, objArr);
    }

    public final int w(Object obj, Object... objArr) {
        return log(5, obj, objArr);
    }

    public final int d(Throwable th, Object obj, Object... objArr) {
        return log(3, th, obj, objArr);
    }

    public final int e(Object obj, Object... objArr) {
        return log(6, obj, objArr);
    }

    public final int i(Object obj, Object... objArr) {
        return log(4, obj, objArr);
    }

    public final int v(Throwable th, Object obj, Object... objArr) {
        return log(2, th, obj, objArr);
    }

    public final int w(Throwable th, Object obj, Object... objArr) {
        return log(5, th, obj, objArr);
    }

    public final int e(String str) {
        return log(6, str, new Object[0]);
    }

    public final int i(String str) {
        return log(4, str, new Object[0]);
    }

    public final int w(String str) {
        return log(5, str, new Object[0]);
    }

    private NLog(String str, int i) {
        this.f1471a = false;
        this.c = str;
        this.d = i;
    }

    public final int log(int i, Throwable th, Object obj, Object... objArr) {
        String obj2 = obj.toString();
        StringBuilder sb = new StringBuilder();
        if (objArr.length > 0) {
            obj2 = String.format(obj2, objArr);
        }
        sb.append(obj2);
        sb.append('\n');
        sb.append(getStackTraceString(th));
        return a(i, 0, sb.toString());
    }

    private String a(Throwable th) {
        try {
            String name = th.getClass().getName();
            String b2 = b(th);
            String str = "";
            if (th.getStackTrace().length > 0) {
                str = th.getStackTrace()[0].toString();
            }
            Throwable th2 = th;
            while (th2 != null && th2.getCause() != null) {
                th2 = th2.getCause();
            }
            if (th2 != null && th2 != th) {
                return name + ":" + b2 + "\n" + str + "\n......\nCaused by:\n" + getStackTraceString(th2);
            }
            return getStackTraceString(th);
        } catch (Throwable unused) {
            return getStackTraceString(th);
        }
    }
}
