package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.TbsLog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class CookieManager {
    public static String LOGTAG = "CookieManager";
    private static CookieManager d;

    /* renamed from: a, reason: collision with root package name */
    CopyOnWriteArrayList<b> f10077a;
    String b;
    a c = a.MODE_NONE;
    private boolean e = false;
    private boolean f = false;

    public enum a {
        MODE_NONE,
        MODE_KEYS,
        MODE_ALL
    }

    public class b {

        /* renamed from: a, reason: collision with root package name */
        int f10079a;
        String b;
        String c;
        ValueCallback<Boolean> d;

        public b() {
        }
    }

    private CookieManager() {
    }

    public static CookieManager getInstance() {
        if (d == null) {
            synchronized (CookieManager.class) {
                try {
                    if (d == null) {
                        d = new CookieManager();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public static int getROMCookieDBVersion(Context context) {
        return context.getSharedPreferences("cookiedb_info", 4).getInt("db_version", -1);
    }

    public static void setROMCookieDBVersion(Context context, int i) {
        SharedPreferences.Editor edit = context.getSharedPreferences("cookiedb_info", 4).edit();
        edit.putInt("db_version", i);
        edit.commit();
    }

    public synchronized void a() {
        try {
            this.f = true;
            CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f10077a;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() != 0) {
                x a2 = x.a();
                if (a2 == null || !a2.b()) {
                    Iterator<b> it = this.f10077a.iterator();
                    while (it.hasNext()) {
                        b next = it.next();
                        int i = next.f10079a;
                        if (i == 1) {
                            com.tencent.smtt.utils.i.a(android.webkit.CookieManager.getInstance(), "setCookie", (Class<?>[]) new Class[]{String.class, String.class, android.webkit.ValueCallback.class}, next.b, next.c, next.d);
                        } else if (i == 2) {
                            android.webkit.CookieManager.getInstance().setCookie(next.b, next.c);
                        }
                    }
                } else {
                    Iterator<b> it2 = this.f10077a.iterator();
                    while (it2.hasNext()) {
                        b next2 = it2.next();
                        int i2 = next2.f10079a;
                        if (i2 == 1) {
                            setCookie(next2.b, next2.c, next2.d);
                        } else if (i2 == 2) {
                            setCookie(next2.b, next2.c);
                        }
                    }
                }
                this.f10077a.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean acceptCookie() {
        x a2 = x.a();
        return (a2 == null || !a2.b()) ? android.webkit.CookieManager.getInstance().acceptCookie() : a2.c().d();
    }

    public synchronized boolean acceptThirdPartyCookies(WebView webView) {
        x a2 = x.a();
        if (a2 == null || !a2.b()) {
            Object a3 = com.tencent.smtt.utils.i.a(android.webkit.CookieManager.getInstance(), "acceptThirdPartyCookies", (Class<?>[]) new Class[]{android.webkit.WebView.class}, webView.getView());
            if (a3 == null) {
                return false;
            }
            return ((Boolean) a3).booleanValue();
        }
        Object invokeStaticMethod = a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_acceptThirdPartyCookies", new Class[]{Object.class}, webView.getView());
        if (invokeStaticMethod == null) {
            return true;
        }
        return ((Boolean) invokeStaticMethod).booleanValue();
    }

    public void flush() {
        x a2 = x.a();
        if (a2 == null || !a2.b()) {
            com.tencent.smtt.utils.i.a(android.webkit.CookieManager.getInstance(), "flush", (Class<?>[]) new Class[0], new Object[0]);
        } else {
            a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_flush", new Class[0], new Object[0]);
        }
    }

    public String getCookie(String str) {
        x a2 = x.a();
        if (a2 != null && a2.b()) {
            return a2.c().a(str);
        }
        try {
            return android.webkit.CookieManager.getInstance().getCookie(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public boolean hasCookies() {
        x a2 = x.a();
        return (a2 == null || !a2.b()) ? android.webkit.CookieManager.getInstance().hasCookies() : a2.c().h();
    }

    @Deprecated
    public void removeAllCookie() {
        CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f10077a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        x a2 = x.a();
        if (a2 == null || !a2.b()) {
            android.webkit.CookieManager.getInstance().removeAllCookie();
        } else {
            a2.c().e();
        }
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        CopyOnWriteArrayList<b> copyOnWriteArrayList = this.f10077a;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
        x a2 = x.a();
        if (a2 == null || !a2.b()) {
            com.tencent.smtt.utils.i.a(android.webkit.CookieManager.getInstance(), "removeAllCookies", (Class<?>[]) new Class[]{android.webkit.ValueCallback.class}, valueCallback);
        } else {
            a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeAllCookies", new Class[]{android.webkit.ValueCallback.class}, valueCallback);
        }
    }

    @Deprecated
    public void removeExpiredCookie() {
        x a2 = x.a();
        if (a2 == null || !a2.b()) {
            android.webkit.CookieManager.getInstance().removeExpiredCookie();
        } else {
            a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeExpiredCookie", new Class[0], new Object[0]);
        }
    }

    @Deprecated
    public void removeSessionCookie() {
        x a2 = x.a();
        if (a2 == null || !a2.b()) {
            android.webkit.CookieManager.getInstance().removeSessionCookie();
        } else {
            a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookie", new Class[0], new Object[0]);
        }
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        x a2 = x.a();
        if (a2 == null || !a2.b()) {
            com.tencent.smtt.utils.i.a(android.webkit.CookieManager.getInstance(), "removeSessionCookies", (Class<?>[]) new Class[]{android.webkit.ValueCallback.class}, valueCallback);
        } else {
            a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_removeSessionCookies", new Class[]{android.webkit.ValueCallback.class}, valueCallback);
        }
    }

    public synchronized void setAcceptCookie(boolean z) {
        x a2 = x.a();
        if (a2 == null || !a2.b()) {
            try {
                android.webkit.CookieManager.getInstance().setAcceptCookie(z);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptCookie", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        }
    }

    public synchronized void setAcceptThirdPartyCookies(WebView webView, boolean z) {
        try {
            x a2 = x.a();
            if (a2 == null || !a2.b()) {
                com.tencent.smtt.utils.i.a(android.webkit.CookieManager.getInstance(), "setAcceptThirdPartyCookies", (Class<?>[]) new Class[]{android.webkit.WebView.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
            } else {
                a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setAcceptThirdPartyCookies", new Class[]{Object.class, Boolean.TYPE}, webView.getView(), Boolean.valueOf(z));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setCookie(String str, String str2) {
        setCookie(str, str2, false);
    }

    public boolean setCookieCompatialbeMode(Context context, a aVar, String str, boolean z) {
        System.currentTimeMillis();
        if (context == null || !TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME)) {
            return false;
        }
        this.c = aVar;
        if (str != null) {
            this.b = str;
        }
        if (aVar == a.MODE_NONE || !z || x.a().d()) {
            return true;
        }
        x.a().a(context);
        return true;
    }

    public void setCookies(Map<String, String[]> map) {
        x a2 = x.a();
        if ((a2 == null || !a2.b()) ? false : a2.c().a(map)) {
            return;
        }
        for (String str : map.keySet()) {
            for (String str2 : map.get(str)) {
                setCookie(str, str2);
            }
        }
    }

    public synchronized void a(Context context, boolean z, boolean z2) {
        int i;
        int d2;
        if (this.c != a.MODE_NONE && context != null && TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.COOKIE_SWITCH_FILE_NAME) && !this.e) {
            long currentTimeMillis = System.currentTimeMillis();
            TbsLog.i(LOGTAG, "compatiableCookieDatabaseIfNeed,isX5Inited:" + z + ",useX5:" + z2);
            if (!z && !QbSdk.getIsSysWebViewForcedByOuter() && !QbSdk.f10093a) {
                x.a().a(context);
                return;
            }
            int i2 = 0;
            r2 = false;
            r2 = false;
            boolean z3 = false;
            if (QbSdk.getIsSysWebViewForcedByOuter() || QbSdk.f10093a) {
                z2 = false;
            }
            boolean canUseFunction = TbsExtensionFunctionManager.getInstance().canUseFunction(context, TbsExtensionFunctionManager.USEX5_FILE_NAME);
            TbsLog.i(LOGTAG, "usex5 : mUseX5LastProcess->" + canUseFunction + ",useX5:" + z2);
            TbsExtensionFunctionManager.getInstance().setFunctionEnable(context, TbsExtensionFunctionManager.USEX5_FILE_NAME, z2);
            if (canUseFunction == z2) {
                return;
            }
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            long j = 0;
            if (TextUtils.isEmpty(this.b)) {
                tbsLogInfo.setErrorCode(701);
                i = 0;
            } else {
                if (p.a().j(context) > 0 && p.a().j(context) < 36001) {
                    return;
                }
                if (canUseFunction) {
                    d2 = k.d(context);
                    if (d2 > 0) {
                        i = getROMCookieDBVersion(context);
                        if (i <= 0) {
                            z3 = true;
                        }
                    }
                    i = 0;
                } else {
                    d2 = k.d(context);
                    if (d2 > 0) {
                        String d3 = p.a().d(context, "cookies_database_version");
                        if (!TextUtils.isEmpty(d3)) {
                            try {
                                i = Integer.parseInt(d3);
                            } catch (Exception unused) {
                            }
                        }
                    }
                    i = 0;
                }
                if (!z3 && (d2 <= 0 || i <= 0)) {
                    tbsLogInfo.setErrorCode(702);
                } else if (i >= d2) {
                    tbsLogInfo.setErrorCode(703);
                } else {
                    k.a(context, this.c, this.b, z3, z2);
                    tbsLogInfo.setErrorCode(704);
                    j = System.currentTimeMillis() - currentTimeMillis;
                }
                i2 = d2;
            }
            tbsLogInfo.setFailDetail("x5->sys:" + canUseFunction + " from:" + i2 + " to:" + i + ",timeused:" + j);
            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_COOKIE_DB_SWITCH, tbsLogInfo);
        }
    }

    public synchronized void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        try {
            x a2 = x.a();
            if (a2 == null || !a2.b()) {
                if (!x.a().d()) {
                    b bVar = new b();
                    bVar.f10079a = 1;
                    bVar.b = str;
                    bVar.c = str2;
                    bVar.d = valueCallback;
                    if (this.f10077a == null) {
                        this.f10077a = new CopyOnWriteArrayList<>();
                    }
                    this.f10077a.add(bVar);
                }
                if (this.f) {
                    com.tencent.smtt.utils.i.a(android.webkit.CookieManager.getInstance(), "setCookie", (Class<?>[]) new Class[]{String.class, String.class, android.webkit.ValueCallback.class}, str, str2, valueCallback);
                }
            } else {
                a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class, android.webkit.ValueCallback.class}, str, str2, valueCallback);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setCookie(String str, String str2, boolean z) {
        try {
            x a2 = x.a();
            if (a2 == null || !a2.b()) {
                if (this.f || z) {
                    android.webkit.CookieManager.getInstance().setCookie(str, str2);
                }
                if (!x.a().d()) {
                    b bVar = new b();
                    bVar.f10079a = 2;
                    bVar.b = str;
                    bVar.c = str2;
                    bVar.d = null;
                    if (this.f10077a == null) {
                        this.f10077a = new CopyOnWriteArrayList<>();
                    }
                    this.f10077a.add(bVar);
                }
            } else {
                a2.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieManager_setCookie", new Class[]{String.class, String.class}, str, str2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
