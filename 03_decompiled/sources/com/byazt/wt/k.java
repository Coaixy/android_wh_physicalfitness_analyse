package com.byazt.wt;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 916, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k<T> {
    public final String ix;
    public final Class[] l;
    public final Class<?> st;

    public k(Class<?> cls, String str, Class... clsArr) {
        this.st = cls;
        this.ix = str;
        this.l = clsArr;
    }

    public Object ix(T t, Object... objArr) {
        try {
            return st(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public Object k(T t, Object... objArr) {
        try {
            return l(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public Object l(T t, Object... objArr) throws InvocationTargetException {
        Method st = st(t.getClass());
        if (st != null) {
            try {
                return st.invoke(t, objArr);
            } catch (IllegalAccessException e) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: ".concat(String.valueOf(st)));
                assertionError.initCause(e);
                throw assertionError;
            }
        }
        throw new AssertionError("Method " + this.ix + " not supported for object " + t);
    }

    public boolean st(T t) {
        return st(t.getClass()) != null;
    }

    public Object st(T t, Object... objArr) throws InvocationTargetException {
        Method st = st(t.getClass());
        if (st == null) {
            return null;
        }
        try {
            return st.invoke(t, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    private Method st(Class<?> cls) {
        Class<?> cls2;
        String str = this.ix;
        if (str == null) {
            return null;
        }
        Method st = st(cls, str, this.l);
        if (st == null || (cls2 = this.st) == null || cls2.isAssignableFrom(st.getReturnType())) {
            return st;
        }
        return null;
    }

    private static Method st(Class<?> cls, String str, Class[] clsArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }
}
