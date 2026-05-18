package com.qq.e.comm.managers.plugin;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class g {

    /* renamed from: a, reason: collision with root package name */
    private final File f9831a;
    private final File b;
    private String c;
    private int d;
    private String e;

    public g(File file, File file2) {
        this.f9831a = file;
        this.b = file2;
    }

    public boolean a(Context context, boolean z) {
        try {
            if (this.b.exists() && this.f9831a.exists()) {
                String a2 = h.a(this.b);
                this.e = a2;
                if (TextUtils.isEmpty(a2)) {
                    return false;
                }
                String[] split = this.e.split("#####");
                if (split.length == 2) {
                    String str = split[1];
                    int a3 = a(split[0], 0);
                    if (c.a().a(str, this.f9831a)) {
                        this.c = str;
                        this.d = a3;
                        if (Build.VERSION.SDK_INT < 34 || context == null || context.getApplicationInfo() == null || context.getApplicationInfo().targetSdkVersion < 34 || !z) {
                            return true;
                        }
                        if (!this.f9831a.canWrite() && !this.f9831a.canExecute()) {
                            return this.f9831a.canRead();
                        }
                        return this.f9831a.setReadOnly();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public int b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public String a() {
        return this.c;
    }

    public boolean a(File file, File file2, Context context) {
        if (file == null || file2 == null) {
            return false;
        }
        if (file.equals(this.f9831a) || h.a(this.f9831a, file, context, true)) {
            return file2.equals(this.b) || h.a(this.b, file2, context, false);
        }
        return false;
    }

    private int a(String str, int i) {
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return i;
        }
    }
}
