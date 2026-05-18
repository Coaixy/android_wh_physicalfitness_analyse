package com.efs.sdk.base.core.b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.f.f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.ProcessUtil;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.util.Comparator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4051a;
    public boolean b;
    public com.efs.sdk.base.core.b.b c;
    public C0368a d;

    /* renamed from: com.efs.sdk.base.core.b.a$a, reason: collision with other inner class name */
    public static class C0368a implements Comparator<File> {
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(File file, File file2) {
            long lastModified = file.lastModified() - file2.lastModified();
            if (lastModified > 0) {
                return 1;
            }
            return lastModified == 0 ? 0 : -1;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final a f4052a = new a(0);
    }

    public /* synthetic */ a(byte b2) {
        this();
    }

    public static void b(@NonNull File file) {
        com.efs.sdk.base.core.f.f fVar;
        if (!file.getName().startsWith("wa_")) {
            fVar = f.a.f4091a;
            fVar.c.e();
        }
        com.efs.sdk.base.core.util.b.b(file);
    }

    public static void c(File file) {
        com.efs.sdk.base.core.f.f fVar;
        StringBuilder sb = new StringBuilder("file is expire: ");
        sb.append(file.getName());
        sb.append(", now is ");
        com.efs.sdk.base.core.a.a.a();
        sb.append(com.efs.sdk.base.core.a.a.b());
        Log.i("efs.cache", sb.toString());
        if (!file.getName().startsWith("wa_")) {
            fVar = f.a.f4091a;
            fVar.c.d();
        }
        com.efs.sdk.base.core.util.b.b(file);
    }

    public final void a() {
        String[] list;
        File d = com.efs.sdk.base.core.util.a.d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (!d.exists() || !d.isDirectory() || (list = d.list()) == null || list.length <= 0) {
            return;
        }
        for (String str : list) {
            if (!ProcessUtil.isProcessExist(ControllerCenter.getGlobalEnvStruct().mAppContext, str)) {
                File file = new File(d, str);
                List<File> d2 = com.efs.sdk.base.core.util.b.d(file);
                if (!d2.isEmpty()) {
                    for (File file2 : d2) {
                        if (a(file2.getName())) {
                            c(file2);
                        } else {
                            com.efs.sdk.base.core.d.b b2 = com.efs.sdk.base.core.util.b.b(file2.getName());
                            if (b2 == null) {
                                b(file2);
                            } else {
                                e a2 = this.c.a(b2.f4080a.b);
                                if (a2 == null) {
                                    b(file2);
                                } else {
                                    a2.a(file2);
                                }
                            }
                        }
                    }
                }
                com.efs.sdk.base.core.util.b.b(file);
            }
        }
    }

    private a() {
        this.f4051a = false;
        this.b = true;
        this.c = new com.efs.sdk.base.core.b.b();
        this.d = new C0368a();
    }

    public static boolean a(String str) {
        try {
            long parseLong = Long.parseLong(str.substring(str.lastIndexOf(BundleUtil.UNDERLINE_TAG) + 1));
            com.efs.sdk.base.core.a.a.a();
            return Math.abs(com.efs.sdk.base.core.a.a.b() - parseLong) >= 604800000;
        } catch (Throwable unused) {
            return true;
        }
    }

    @Nullable
    public final com.efs.sdk.base.core.d.b a(File file) {
        try {
            if (!file.exists()) {
                return null;
            }
            if (a(file.getName())) {
                c(file);
                return null;
            }
            com.efs.sdk.base.core.d.b b2 = com.efs.sdk.base.core.util.b.b(file.getName());
            if (b2 == null) {
                b(file);
                return null;
            }
            e a2 = this.c.a(b2.f4080a.b);
            if (a2 == null) {
                b(file);
                return null;
            }
            if (a2.a(file, b2)) {
                return b2;
            }
            b(file);
            return null;
        } catch (Throwable th) {
            Log.w("efs.cache", th);
            b(file);
            return null;
        }
    }
}
