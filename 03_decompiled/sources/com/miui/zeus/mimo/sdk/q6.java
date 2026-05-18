package com.miui.zeus.mimo.sdk;

import android.os.Build;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class q6 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6846a = ijiami_1011.s.s.s.d(new byte[]{72, 5}, "93a92c");

    public static Field a(Object obj, String str) {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        throw new NoSuchFieldException(ijiami_1011.s.s.s.d(new byte[]{126, 92, 86, 9, 5, 17}, "853ea1") + str + ijiami_1011.s.s.s.d(new byte[]{Ascii.CAN, 92, 89, 68, Ascii.ETB, 84, 14, 16, 92, 84, Ascii.ETB, 15, 86, Ascii.DC2}, "826072") + obj.getClass());
    }

    public static Method a(Object obj, String str, Class<?>... clsArr) {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, clsArr);
        if (!declaredMethod.isAccessible()) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }

    public static synchronized void a(ClassLoader classLoader, File file) {
        synchronized (q6.class) {
            if (file != null) {
                if (file.exists()) {
                    try {
                        b.a(classLoader, file);
                    } catch (Throwable th) {
                        m.e(f6846a, ijiami_1011.s.s.s.d(new byte[]{91, 11, 16, 17, 5, 10, 13, 54, 93, 96, 86, Ascii.DC2, 90, 73, 67, 19, 86, 83, 65, 3, 83, 89, 91, 74, Ascii.DC2, Ascii.SYN, 7, 14, 94, 70, 77}, "2ecedf") + Build.VERSION.SDK_INT + ijiami_1011.s.s.s.d(new byte[]{Ascii.DC2, 83, 65, 65, 92, 17, 91, 69}, "26333c") + th.getMessage() + ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 67, Ascii.NAK, 71, Ascii.CAN, Ascii.NAK, Ascii.NAK, 10, Ascii.DC2, 86, 86, 10, 84, 1, 0, 86, 10, Ascii.NAK, Ascii.NAK, 10, Ascii.DC2, 102, 5, 85}, "8ca5a5"));
                        b.b(classLoader, file);
                    }
                    return;
                }
            }
            m.d(f6846a, ijiami_1011.s.s.s.d(new byte[]{11, 15, 71, 17, 0, 14, 13, 54, 93, 96, 86, Ascii.DC2, 10, 77, Ascii.DC4, 3, 14, 14, 5, 0, SignedBytes.MAX_POWER_OF_TWO, 16}, "ba4eab") + file + ijiami_1011.s.s.s.d(new byte[]{Ascii.DC4, 13, 75, 17, 92, 90, 13, 0, 85, 81, 91}, "4d8156"));
        }
    }
}
