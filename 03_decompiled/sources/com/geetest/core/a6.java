package com.geetest.core;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class a6 implements b5 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4273a;

    public a6(Context context) {
        this.f4273a = context;
    }

    @Override // com.geetest.core.b5
    public boolean a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return c.a("persist.sys.identifierid.supported", "0").equals("1");
    }

    @Override // com.geetest.core.b5
    public void a(a5 a5Var) {
        if (this.f4273a == null || a5Var == null) {
            return;
        }
        try {
            Cursor query = this.f4273a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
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
