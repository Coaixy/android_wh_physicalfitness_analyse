package com.opos.mobad.service.b;

import android.content.Context;
import android.text.TextUtils;
import com.opos.mobad.f.g;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f implements g {

    /* renamed from: a, reason: collision with root package name */
    public Context f8668a;

    public f(Context context) {
        this.f8668a = context;
    }

    public static final File a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        File file2 = new File(b(context));
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return new File(file2, file.getName());
    }

    public static final String b(Context context) {
        if (context == null) {
            return null;
        }
        return a(context) + File.separator + ".unzip";
    }

    @Override // com.opos.mobad.f.g
    public File a(String str) {
        if (this.f8668a == null || TextUtils.isEmpty(str) || !com.opos.cmn.an.e.b.a.a()) {
            return null;
        }
        String a2 = a(this.f8668a);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        File file = new File(a2);
        if (!file.exists()) {
            file.mkdirs();
            return null;
        }
        String a3 = com.opos.cmn.d.c.a(str);
        if (TextUtils.isEmpty(a3)) {
            return null;
        }
        return new File(file, a3);
    }

    public String b(String str) {
        File a2 = a(str);
        if (a2 != null) {
            return a2.getAbsolutePath();
        }
        return null;
    }

    @Override // com.opos.mobad.f.g
    public File a(String str, String str2) {
        if (this.f8668a == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !com.opos.cmn.an.e.b.a.a()) {
            return null;
        }
        String a2 = a(this.f8668a);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        File file = new File(a2 + File.separator + ".dynamic");
        if (!file.exists()) {
            file.mkdirs();
            return null;
        }
        String a3 = com.opos.cmn.d.c.a(str);
        if (TextUtils.isEmpty(a3)) {
            return null;
        }
        return new File(file, a3);
    }

    public static final String a(Context context) {
        if (context == null) {
            return null;
        }
        String a2 = com.opos.cmn.d.c.a(context);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        return a2 + File.separator + ".dynamic";
    }
}
