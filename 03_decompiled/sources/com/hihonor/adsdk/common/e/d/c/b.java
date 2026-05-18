package com.hihonor.adsdk.common.e.d.c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.idst.nui.FileUtil;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b {
    private static final String hnadsa = "HwReflectUtil";
    public static final String hnadsb = "com.hihonor.adsdk.common.uikit.hncompatibletools.utils.NameConstants";

    private b() {
    }

    public static void hnadsa(@NonNull String str, @Nullable Object obj, @NonNull Object obj2, @NonNull Class<?> cls) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.set(obj, obj2);
        } catch (IllegalAccessException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In set object, IllegalAccessException in reflect " + str, new Object[0]);
        } catch (IllegalArgumentException unused2) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In set object, IllegalArgumentException in reflect " + str, new Object[0]);
        } catch (NoSuchFieldException unused3) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In set object, No field in reflect " + str, new Object[0]);
        } catch (SecurityException unused4) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In set object, SecurityException in reflect " + str, new Object[0]);
        }
    }

    @Nullable
    public static Method hnadsb(@NonNull String str, @Nullable Class[] clsArr, @NonNull String str2) {
        try {
            return hnadsa(str, clsArr, Class.forName(str2));
        } catch (ClassNotFoundException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "ClassNotFoundException in reflect call " + str, new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Object hnadsa(@Nullable Object obj, @NonNull String str, @NonNull Class<?> cls) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (IllegalAccessException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In get object, IllegalAccessException in reflect " + str, new Object[0]);
            return null;
        } catch (NoSuchFieldException unused2) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In get object, No field in reflect " + str, new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Object hnadsa(@Nullable Object obj, @NonNull String str, @NonNull String str2) {
        try {
            return hnadsa(obj, str, Class.forName(str2));
        } catch (ClassNotFoundException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "ClassNotFoundException in reflect call " + str + "in class " + str2, new Object[0]);
            return null;
        }
    }

    public static int hnadsa(@Nullable Object obj, @NonNull String str, @NonNull Class<?> cls, int i) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.getInt(obj);
        } catch (IllegalAccessException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In get int, IllegalAccessException in reflect " + str, new Object[0]);
            return i;
        } catch (NoSuchFieldException unused2) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In get int, No field in reflect " + str, new Object[0]);
            return i;
        }
    }

    public static void hnadsa(@NonNull String str, @Nullable Object obj, int i, @NonNull Class<?> cls) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            declaredField.setInt(obj, i);
        } catch (IllegalAccessException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In set int, IllegalAccessException in reflect " + str, new Object[0]);
        } catch (IllegalArgumentException unused2) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In set int, IllegalArgumentException in reflect " + str, new Object[0]);
        } catch (NoSuchFieldException unused3) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In set int, No field in reflect " + str, new Object[0]);
        } catch (SecurityException unused4) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "In set int, SecurityException in reflect " + str, new Object[0]);
        }
    }

    @Nullable
    public static Object hnadsa(@Nullable Object obj, @NonNull String str, @Nullable Class[] clsArr, @Nullable Object[] objArr, @NonNull Class<?> cls) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, objArr);
        } catch (IllegalAccessException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "IllegalAccessException in reflect call " + str, new Object[0]);
            return null;
        } catch (IllegalArgumentException unused2) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "IllegalArgumentException in reflect call " + str, new Object[0]);
            return null;
        } catch (NoSuchMethodException unused3) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "there is no " + str + " method", new Object[0]);
            return null;
        } catch (InvocationTargetException unused4) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "InvocationTargetException in reflect call " + str, new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Object hnadsa(@Nullable Object obj, @NonNull String str, @Nullable Class[] clsArr, @Nullable Object[] objArr, @NonNull String str2) {
        try {
            return hnadsa(obj, str, clsArr, objArr, Class.forName(str2));
        } catch (ClassNotFoundException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "callMethod: class not fount " + str2, new Object[0]);
            return null;
        }
    }

    public static int hnadsa(@NonNull String str, @NonNull String str2) {
        try {
            Field field = Class.forName("com.android.internal.R$" + str).getField(str2);
            field.setAccessible(true);
            return field.getInt(null);
        } catch (ClassNotFoundException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getInternalId: com.android.internal.R." + str + " not found", new Object[0]);
            return 0;
        } catch (IllegalAccessException unused2) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getInternalId: IllegalAccessException of com.android.internal.R." + str + FileUtil.FILE_EXTENSION_SEPARATOR + str2, new Object[0]);
            return 0;
        } catch (NoSuchFieldException unused3) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "getInternalId: com.android.internal.R." + str + FileUtil.FILE_EXTENSION_SEPARATOR + str2 + " not found", new Object[0]);
            return 0;
        }
    }

    @Nullable
    public static Method hnadsa(@NonNull String str, @Nullable Class[] clsArr, @NonNull Class<?> cls) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "there is no " + str + " method", new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Object hnadsa(@Nullable Object obj, @NonNull Method method, @Nullable Object[] objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "IllegalAccessException in reflect call " + method.getName(), new Object[0]);
            return null;
        } catch (InvocationTargetException unused2) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "InvocationTargetException in reflect call " + method.getName(), new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Object hnadsa(@Nullable Object obj, @NonNull Method method) {
        return hnadsa(obj, method, (Object[]) null);
    }

    @Nullable
    public static Object hnadsa(@NonNull Method method) {
        return hnadsa((Object) null, method, (Object[]) null);
    }

    @Nullable
    public static Object hnadsa(@NonNull String str, @Nullable Class[] clsArr, @Nullable Object[] objArr) {
        try {
            return hnadsa(Class.forName(str), clsArr, objArr);
        } catch (ClassNotFoundException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "ClassNotFoundException in reflect call " + str, new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Object hnadsa(@NonNull Class<?> cls, @Nullable Class[] clsArr, @Nullable Object[] objArr) {
        try {
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(objArr);
        } catch (IllegalAccessException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "IllegalAccessException in reflect call " + cls, new Object[0]);
            return null;
        } catch (InstantiationException unused2) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "IllegalAccessException in reflect call " + cls, new Object[0]);
            return null;
        } catch (NoSuchMethodException unused3) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "there is no " + cls + " construct method", new Object[0]);
            return null;
        } catch (InvocationTargetException unused4) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "InvocationTargetException in reflect call " + cls, new Object[0]);
            return null;
        }
    }

    @Nullable
    public static boolean hnadsa(@NonNull String str, @Nullable Class[] clsArr, @NonNull String str2) {
        try {
            return hnadsa(str, clsArr, Class.forName(str2)) != null;
        } catch (ClassNotFoundException unused) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "ClassNotFoundException in reflect call " + str, new Object[0]);
            return false;
        }
    }
}
