package com.amap.api.col.p0003nsl;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ek {
    private boolean b = false;

    /* renamed from: a, reason: collision with root package name */
    ArrayList<a> f2574a = new ArrayList<>();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f2575a;
        private Object b;
        private Class<?>[] c;
        private Object[] d;

        public a(Object obj, String str, Object... objArr) {
            this.b = obj;
            this.f2575a = str;
            if (objArr == null || objArr.length <= 0) {
                return;
            }
            this.c = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                this.c[i] = objArr[i].getClass();
            }
            this.d = new Object[objArr.length];
            for (int i2 = 0; i2 < objArr.length; i2++) {
                this.d[i2] = objArr[i2];
            }
        }
    }

    public final synchronized void a() {
        Method method;
        if (this.b) {
            return;
        }
        this.b = true;
        for (int i = 0; i < this.f2574a.size(); i++) {
            a aVar = this.f2574a.get(i);
            try {
                try {
                    try {
                        if (aVar.b != null) {
                            Class<?> cls = aVar.b.getClass();
                            try {
                                method = cls.getDeclaredMethod(aVar.f2575a, aVar.c);
                            } catch (NoSuchMethodException unused) {
                                if (aVar.c.length > 0) {
                                    Class<?>[] clsArr = new Class[aVar.c.length];
                                    for (int i2 = 0; i2 < aVar.c.length; i2++) {
                                        if (aVar.c[i2].getInterfaces().length > 0) {
                                            clsArr[i2] = aVar.c[i2].getInterfaces()[0];
                                        }
                                    }
                                    method = cls.getDeclaredMethod(aVar.f2575a, clsArr);
                                } else {
                                    method = null;
                                }
                            }
                            if (method != null) {
                                method.setAccessible(true);
                                method.invoke(aVar.b, aVar.d);
                            }
                        }
                    } catch (NoSuchMethodException e) {
                        e.printStackTrace();
                    }
                } catch (IllegalAccessException e2) {
                    e2.printStackTrace();
                } catch (SecurityException e3) {
                    e3.printStackTrace();
                }
            } catch (IllegalArgumentException e4) {
                e4.printStackTrace();
            } catch (InvocationTargetException e5) {
                e5.printStackTrace();
            }
        }
        this.f2574a.clear();
    }

    public final synchronized void a(Object obj, Object... objArr) {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace != null && stackTrace.length >= 3) {
                this.f2574a.add(new a(obj, stackTrace[3].getMethodName(), objArr));
            }
        } catch (Throwable unused) {
        }
        this.b = false;
    }
}
