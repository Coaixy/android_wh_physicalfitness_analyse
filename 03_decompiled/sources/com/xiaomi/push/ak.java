package com.xiaomi.push;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class ak implements aj, InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    private static final String[][] f12045a = {new String[]{"com.bun.supplier.IIdentifierListener", "com.bun.supplier.IdSupplier"}, new String[]{"com.bun.miitmdid.core.IIdentifierListener", "com.bun.miitmdid.supplier.IdSupplier"}};

    /* renamed from: a, reason: collision with other field name */
    private Context f145a;

    /* renamed from: a, reason: collision with other field name */
    private Class f147a = null;
    private Class b = null;

    /* renamed from: a, reason: collision with other field name */
    private Method f149a = null;

    /* renamed from: b, reason: collision with other field name */
    private Method f150b = null;
    private Method c = null;
    private Method d = null;
    private Method e = null;
    private Method f = null;
    private Method g = null;

    /* renamed from: a, reason: collision with other field name */
    private final Object f148a = new Object();

    /* renamed from: a, reason: collision with other field name */
    private volatile int f143a = 0;

    /* renamed from: a, reason: collision with other field name */
    private volatile long f144a = 0;

    /* renamed from: a, reason: collision with other field name */
    private volatile a f146a = null;

    public class a {

        /* renamed from: a, reason: collision with other field name */
        Boolean f151a;

        /* renamed from: a, reason: collision with other field name */
        String f152a;
        String b;
        String c;
        String d;

        private a() {
            this.f151a = null;
            this.f152a = null;
            this.b = null;
            this.c = null;
            this.d = null;
        }

        public boolean a() {
            if (!TextUtils.isEmpty(this.f152a) || !TextUtils.isEmpty(this.b) || !TextUtils.isEmpty(this.c) || !TextUtils.isEmpty(this.d)) {
                this.f151a = Boolean.TRUE;
            }
            return this.f151a != null;
        }
    }

    public ak(Context context) {
        this.f145a = context.getApplicationContext();
        a(context);
        b(context);
    }

    private static Class<?> a(Context context, String str) {
        try {
            return s.a(context, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void b(Context context) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = -elapsedRealtime;
        Class cls = this.b;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    classLoader = context.getClassLoader();
                }
                a(this.f149a, this.f147a.newInstance(), context, Proxy.newProxyInstance(classLoader, new Class[]{this.b}, this));
            } catch (Throwable th) {
                b("call init sdk error:".concat(String.valueOf(th)));
            }
            this.f144a = elapsedRealtime;
        }
        elapsedRealtime = j;
        this.f144a = elapsedRealtime;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        this.f144a = SystemClock.elapsedRealtime();
        if (objArr != null) {
            a aVar = new a();
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Object obj2 = objArr[i];
                if (obj2 != null && !a(obj2)) {
                    aVar.b = (String) a(this.c, obj2, new Object[0]);
                    aVar.f151a = (Boolean) a(this.f, obj2, new Object[0]);
                    a(this.g, obj2, new Object[0]);
                    if (aVar.a()) {
                        StringBuilder sb = new StringBuilder("has get succ, check duplicate:");
                        sb.append(this.f146a != null);
                        b(sb.toString());
                        synchronized (ak.class) {
                            try {
                                if (this.f146a == null) {
                                    this.f146a = aVar;
                                }
                            } finally {
                            }
                        }
                    }
                }
                i++;
            }
        }
        a();
        return null;
    }

    private static <T> T a(Method method, Object obj, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            T t = (T) method.invoke(obj, objArr);
            if (t != null) {
                return t;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void b(String str) {
        com.xiaomi.channel.commonutils.logger.b.m131a("mdid:".concat(String.valueOf(str)));
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public String mo219a() {
        a("getOAID");
        if (this.f146a == null) {
            return null;
        }
        return this.f146a.b;
    }

    private static Method a(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod(str, clsArr);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void a() {
        synchronized (this.f148a) {
            try {
                this.f148a.notifyAll();
            } catch (Exception unused) {
            }
        }
    }

    private void a(Context context) {
        Class<?> a2 = a(context, "com.bun.miitmdid.core.MdidSdk");
        Class<?> cls = null;
        Class<?> cls2 = null;
        int i = 0;
        while (true) {
            String[][] strArr = f12045a;
            if (i >= strArr.length) {
                break;
            }
            String[] strArr2 = strArr[i];
            Class<?> a3 = a(context, strArr2[0]);
            Class<?> a4 = a(context, strArr2[1]);
            if (a3 != null && a4 != null) {
                b("found class in index ".concat(String.valueOf(i)));
                cls2 = a4;
                cls = a3;
                break;
            } else {
                i++;
                cls2 = a4;
                cls = a3;
            }
        }
        this.f147a = a2;
        this.f149a = a(a2, "InitSdk", (Class<?>[]) new Class[]{Context.class, cls});
        this.b = cls;
        this.c = a(cls2, "getOAID", (Class<?>[]) new Class[0]);
        this.f = a(cls2, "isSupported", (Class<?>[]) new Class[0]);
        this.g = a(cls2, "shutDown", (Class<?>[]) new Class[0]);
    }

    private void a(String str) {
        if (this.f146a != null) {
            return;
        }
        long j = this.f144a;
        long elapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
        int i = this.f143a;
        if (elapsedRealtime > 3000 && i < 3) {
            synchronized (this.f148a) {
                try {
                    if (this.f144a == j && this.f143a == i) {
                        b("retry, current count is ".concat(String.valueOf(i)));
                        this.f143a++;
                        b(this.f145a);
                        j = this.f144a;
                        elapsedRealtime = SystemClock.elapsedRealtime() - Math.abs(j);
                    }
                } finally {
                }
            }
        }
        if (this.f146a != null || j < 0 || elapsedRealtime > 3000 || Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        synchronized (this.f148a) {
            if (this.f146a == null) {
                try {
                    b(str + " wait...");
                    this.f148a.wait(3000L);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public boolean mo220a() {
        a("isSupported");
        return this.f146a != null && Boolean.TRUE.equals(this.f146a.f151a);
    }

    private static boolean a(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof Character) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Double);
    }
}
