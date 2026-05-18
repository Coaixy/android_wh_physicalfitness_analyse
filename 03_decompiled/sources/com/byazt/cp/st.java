package com.byazt.cp;

import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.FieldUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 2117, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static Map<String, Field> st = new HashMap();
    public static Map<String, Method> ix = new HashMap();
    public static Map<String, Constructor> l = new HashMap();
    public static Map<String, Class> k = new HashMap();

    static {
        try {
            FieldUtils.writeField(ix.class, "classLoader", (Object) null);
            ZeusLogger.w(ZeusLogger.TAG_INIT, "HackHelper HackHelperImpl use BootClassLoader");
        } catch (Exception e) {
            ZeusLogger.errReport(ZeusLogger.TAG_INIT, "HackHelperinit failed", e);
        }
    }

    private static String ix(Class<?> cls, String str) {
        return cls.getName() + "#" + str;
    }

    public static Field st(Class<?> cls, String str) {
        Field field;
        String ix2 = ix(cls, str);
        synchronized (st) {
            field = st.get(ix2);
        }
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        try {
            Field st2 = ix.st(cls, str);
            if (st2 != null) {
                synchronized (st) {
                    st.put(ix2, st2);
                }
            }
            return st2;
        } catch (Throwable th) {
            ZeusLogger.w(ZeusLogger.TAG, "HackHelper" + String.format("getField %s#%s failed !!!", cls.getName(), str), th);
            return null;
        }
    }

    private static String ix(Class<?> cls, String str, Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getName());
        sb.append("#");
        sb.append(str);
        if (clsArr == null || clsArr.length <= 0) {
            sb.append(Void.class.getName());
        } else {
            for (Class<?> cls2 : clsArr) {
                sb.append(cls2.getName());
                sb.append("#");
            }
        }
        return sb.toString();
    }

    public static Method st(Class<?> cls, String str, Class<?>... clsArr) {
        Method method;
        String ix2 = ix(cls, str, clsArr);
        synchronized (ix) {
            method = ix.get(ix2);
        }
        if (method != null) {
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            return method;
        }
        try {
            Method st2 = ix.st(cls, str, clsArr);
            if (st2 != null) {
                synchronized (ix) {
                    ix.put(ix2, st2);
                }
            }
            return st2;
        } catch (Throwable th) {
            ZeusLogger.w(ZeusLogger.TAG, "HackHelper" + String.format("getMethod %s#%s failed !!!", cls.getName(), str), th);
            return null;
        }
    }

    public static Constructor st(Class<?> cls, Class<?>... clsArr) {
        Constructor constructor;
        String ix2 = ix(cls, "clinit", clsArr);
        synchronized (l) {
            constructor = l.get(ix2);
        }
        if (constructor != null) {
            if (!constructor.isAccessible()) {
                constructor.setAccessible(true);
            }
            return constructor;
        }
        try {
            Constructor st2 = ix.st(cls, clsArr);
            if (st2 != null) {
                synchronized (l) {
                    l.put(ix2, st2);
                }
            }
            return st2;
        } catch (Throwable th) {
            ZeusLogger.w(ZeusLogger.TAG, "HackHelper" + String.format("getConstructor %s failed !!!", cls.getName()), th);
            return null;
        }
    }
}
