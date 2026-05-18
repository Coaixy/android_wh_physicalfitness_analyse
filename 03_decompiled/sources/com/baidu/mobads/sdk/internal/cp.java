package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class cp implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public static String f3586a = "";
    private static final String b = "remote";
    private static final String c = "proxy";
    private static final String d = "third-mtj";
    private static final String e = "third-cpu";
    private static final String f = "third-cpu-cyber";
    private static final String g = "third-novel";
    private static final String h = "third-aigc";
    private static final String i = "third-aigc-virtual";
    private static final String j = "third-aigc-speech";
    private static final String k = "third-aigc-image";
    private static Thread.UncaughtExceptionHandler l = null;
    private static volatile cp m = null;
    private static final String p = "key_crash_source";
    private static final String q = "key_crash_trace";
    private static final String r = "key_crash_ad";
    private Context n;
    private a o;

    public interface a {
        void a(String str);
    }

    private cp(Context context) {
        this.n = context.getApplicationContext();
        l = Thread.getDefaultUncaughtExceptionHandler();
    }

    private List<String> d() {
        IXAdContainerFactory c2;
        ArrayList arrayList = new ArrayList();
        try {
            aa a2 = aa.a();
            if (a2 != null && (c2 = a2.c()) != null) {
                Object remoteParam = c2.getRemoteParam("appCommonConfig", "getCrashPackage");
                if (remoteParam instanceof List) {
                    arrayList.addAll((List) remoteParam);
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    private SharedPreferences e() throws Exception {
        return this.n.getSharedPreferences("baidu_mobads_crash", 0);
    }

    private SharedPreferences.Editor f() throws Exception {
        return e().edit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() throws Exception {
        SharedPreferences.Editor f2 = f();
        f2.clear();
        f2.apply();
    }

    public void c() {
        this.o = null;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            String a2 = a(th);
            if (a2 != null) {
                a(a2, Log.getStackTraceString(th));
                a aVar = this.o;
                if (aVar != null) {
                    aVar.a(a2);
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = l;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Exception e2) {
            bv.a().c(e2);
        }
    }

    public void b() {
        if (Thread.getDefaultUncaughtExceptionHandler() instanceof cp) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static cp a(Context context) {
        if (m == null) {
            synchronized (cp.class) {
                try {
                    if (m == null) {
                        m = new cp(context);
                    }
                } finally {
                }
            }
        }
        return m;
    }

    public void a() {
        be.a().a((j) new cq(this));
    }

    public void a(a aVar) {
        this.o = aVar;
    }

    private String a(Throwable th) {
        Throwable cause = th.getCause();
        if (cause != null) {
            th = cause;
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace == null || stackTrace.length <= 0) {
            return null;
        }
        List<String> d2 = d();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            if (className.startsWith("junit.framework")) {
                return null;
            }
            if (!className.startsWith(z.au) && !className.startsWith(z.av) && !className.startsWith(z.aw)) {
                if (!className.startsWith(z.ax) && !className.startsWith(z.ay) && !className.startsWith(z.az)) {
                    if (className.startsWith(z.aA)) {
                        return d;
                    }
                    if (className.startsWith(z.aB)) {
                        return e;
                    }
                    if (className.startsWith(z.aC) || className.startsWith(z.aD)) {
                        return f;
                    }
                    if (className.startsWith(z.aL)) {
                        return j;
                    }
                    if (!className.startsWith(z.aH) && !className.startsWith(z.aI) && !className.startsWith(z.aJ) && !className.startsWith(z.aK)) {
                        if (className.startsWith(z.aG)) {
                            return h;
                        }
                        if (!className.startsWith(z.aE) && !className.startsWith(z.aF)) {
                            if (!a(className, d2)) {
                                if (className.startsWith(z.aM)) {
                                    return k;
                                }
                            }
                        } else if (co.g.booleanValue()) {
                            return g;
                        }
                    } else {
                        return i;
                    }
                } else {
                    return c;
                }
            }
            return b;
        }
        return null;
    }

    private boolean a(String str, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    public void a(String str, String str2) throws Exception {
        SharedPreferences.Editor f2 = f();
        String str3 = "crashtime:" + System.currentTimeMillis() + PPSLabelView.Code;
        f2.putString(p, str);
        f2.putString(q, str3 + str2);
        f2.putString(r, f3586a);
        f2.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(String str) throws Exception {
        return e().getString(str, "");
    }
}
