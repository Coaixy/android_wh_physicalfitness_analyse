package com.baidu.mobads.sdk.internal;

import dalvik.system.DexClassLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class bq extends DexClassLoader {
    public bq(String str, String str2, String str3, ClassLoader classLoader) {
        super(str, str2, str3, classLoader);
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        Class<?> findLoadedClass = findLoadedClass(str);
        if (findLoadedClass != null) {
            return findLoadedClass;
        }
        try {
            Class<?> findClass = findClass(str);
            if (findClass != null) {
                return findClass;
            }
        } catch (ClassNotFoundException e) {
            az.e("XAdDexClassLoader", "loadClass failed: " + e.getMessage());
        }
        return super.loadClass(str, z);
    }
}
