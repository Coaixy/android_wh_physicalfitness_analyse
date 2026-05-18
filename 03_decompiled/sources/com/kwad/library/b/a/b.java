package com.kwad.library.b.a;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.idst.nui.FileUtil;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends BaseDexClassLoader {
    private final List<String> aDf;
    private final List<String> aDg;
    private final ClassLoader aDh;

    public b(ClassLoader classLoader, String str, @Nullable File file, String str2, List<String> list, List<String> list2) {
        super(str, file, str2, classLoader);
        this.aDh = classLoader;
        this.aDf = list;
        this.aDg = list2;
        while (classLoader.getParent() != null) {
            classLoader = classLoader.getParent();
        }
        new StringBuilder("mParent is ").append(classLoader.getClass().getName());
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public final String findLibrary(String str) {
        String findLibrary = super.findLibrary(str);
        return (TextUtils.isEmpty(findLibrary) && (this.aDh instanceof BaseDexClassLoader)) ? ((BaseDexClassLoader) this.aDh).findLibrary(str) : findLibrary;
    }

    @Override // java.lang.ClassLoader
    public final Class<?> loadClass(String str, boolean z) {
        List<String> list = this.aDf;
        if (list != null && list.contains(str)) {
            StringBuilder sb = new StringBuilder("loadClass ");
            sb.append(str);
            sb.append(" from host by interface");
            return super.loadClass(str, z);
        }
        List<String> list2 = this.aDg;
        if (list2 != null) {
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                if (str.startsWith(it.next() + FileUtil.FILE_EXTENSION_SEPARATOR)) {
                    return super.loadClass(str, z);
                }
            }
        }
        Class<?> findLoadedClass = findLoadedClass(str);
        if (findLoadedClass != null) {
            return findLoadedClass;
        }
        try {
            return findClass(str);
        } catch (ClassNotFoundException e) {
            try {
                return getParent().loadClass(str);
            } catch (ClassNotFoundException e2) {
                e2.addSuppressed(e);
                throw e2;
            }
        }
    }
}
