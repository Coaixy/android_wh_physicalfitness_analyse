package com.geetest.core;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class t5 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4375a;

    public t5(Context context) {
        this.f4375a = context;
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        Context context = this.f4375a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4375a == null || a5Var == null) {
            return;
        }
        try {
            Cursor query = this.f4375a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{com.hihonor.adsdk.base.g.j.e.a.hnadsw}, null);
            try {
                Objects.requireNonNull(query);
                query.moveToFirst();
                String string = query.getString(query.getColumnIndex("value"));
                if (string != null && string.length() != 0) {
                    y4 y4Var = (y4) a5Var;
                    y4Var.f4396a[0] = string;
                    y4Var.b.countDown();
                    query.close();
                    return;
                }
                throw new c5("OAID query failed");
            } finally {
            }
        } catch (Exception unused) {
            ((y4) a5Var).b.countDown();
        }
    }
}
