package com.opos.mobad.f;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class i implements g {

    /* renamed from: a, reason: collision with root package name */
    public Context f8236a;

    public i(Context context) {
        this.f8236a = context;
    }

    @Override // com.opos.mobad.f.g
    public File a(String str) {
        if (this.f8236a == null || TextUtils.isEmpty(str) || !com.opos.cmn.an.e.b.a.a()) {
            return null;
        }
        String a2 = com.opos.cmn.d.c.a(this.f8236a);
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

    @Override // com.opos.mobad.f.g
    public File a(String str, String str2) {
        if (this.f8236a == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !com.opos.cmn.an.e.b.a.a()) {
            return null;
        }
        String a2 = com.opos.cmn.d.c.a(this.f8236a);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        File file = new File(a2 + File.separator + str2);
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
}
