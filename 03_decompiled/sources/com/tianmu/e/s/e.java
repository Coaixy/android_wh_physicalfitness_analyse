package com.tianmu.e.s;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final Context f11084a;

    public e(Context context) {
        this.f11084a = context;
    }

    private static c a(String str) {
        StringBuilder sb;
        String str2;
        c cVar = null;
        try {
            Object newInstance = Class.forName(str, false, e.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null);
            if ((newInstance instanceof c) && newInstance.getClass().getPackage() != null && newInstance.getClass().getPackage().getName().startsWith("com.tianmu.")) {
                cVar = (c) newInstance;
            } else if (Log.isLoggable("ManifestParser", 3)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Ignoring GlideModule from external package: ");
                sb2.append(str);
            }
        } catch (ClassNotFoundException unused) {
            sb = new StringBuilder();
            str2 = "ClassNotFoundException GlideModule class not found, ignored: ";
            sb.append(str2);
            sb.append(str);
            return cVar;
        } catch (Exception unused2) {
            sb = new StringBuilder();
            str2 = "GlideModule class not found, ignored: ";
            sb.append(str2);
            sb.append(str);
            return cVar;
        }
        return cVar;
    }

    @Nullable
    private ApplicationInfo b() {
        PackageManager packageManager = this.f11084a.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        return packageManager.getApplicationInfo(this.f11084a.getPackageName(), 128);
    }

    public List<c> a() {
        c a2;
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo b = b();
            if (b != null && b.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Got app info metadata: ");
                    sb.append(b.metaData);
                }
                for (String str : b.metaData.keySet()) {
                    Object obj = b.metaData.get(str);
                    if ((obj instanceof String) && "GlideModule".equals(obj) && (a2 = a(str)) != null) {
                        arrayList.add(a2);
                        if (Log.isLoggable("ManifestParser", 3)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Loaded Glide module: ");
                            sb2.append(str);
                        }
                    }
                }
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e);
        }
    }
}
