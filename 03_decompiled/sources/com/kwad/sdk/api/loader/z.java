package com.kwad.sdk.api.loader;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;

@SuppressLint({"LongLogTag"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class z {

    public static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static String c(ClassLoader classLoader) {
            Object obj = z.c(classLoader, "pathList").get(classLoader);
            return z.A(Arrays.asList((File[]) z.c(obj, "nativeLibraryDirectories").get(obj)));
        }
    }

    public static final class b {
        /* JADX INFO: Access modifiers changed from: private */
        public static String c(ClassLoader classLoader) {
            Object obj = z.c(classLoader, "pathList").get(classLoader);
            return z.A((List) z.c(obj, "nativeLibraryDirectories").get(obj));
        }
    }

    public static final class c {
        /* JADX INFO: Access modifiers changed from: private */
        public static String c(ClassLoader classLoader) {
            Object obj = z.c(classLoader, "pathList").get(classLoader);
            return z.A((List) z.c(obj, "nativeLibraryDirectories").get(obj));
        }
    }

    public static final class d {
        /* JADX INFO: Access modifiers changed from: private */
        public static String g(ClassLoader classLoader) {
            Object obj = z.c(classLoader, "pathList").get(classLoader);
            return z.A((List) z.c(obj, "nativeLibraryDirectories").get(obj));
        }
    }

    public static final class e {
        /* JADX INFO: Access modifiers changed from: private */
        public static String c(ClassLoader classLoader) {
            return String.valueOf(z.c(classLoader, "libPath").get(classLoader));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String A(List<File> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i).getAbsolutePath());
            if (i < list.size() - 1) {
                sb.append(File.pathSeparator);
            }
        }
        return sb.toString();
    }

    public static synchronized String b(ClassLoader classLoader) {
        String c2;
        synchronized (z.class) {
            try {
                c2 = d.g(classLoader);
            } catch (Throwable th) {
                Log.e("ShareLibraryGetter", String.format("installNativeLibraryPath, v25 fail, sdk: %d, error: %s, try to fallback to V23", Integer.valueOf(Build.VERSION.SDK_INT), th.getMessage()));
                c2 = b.c(classLoader);
            }
        }
        return c2;
    }

    public static Field c(Object obj, String str) {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
