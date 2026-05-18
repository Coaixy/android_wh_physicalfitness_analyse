package com.geetest.gtc4;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class w7 implements x4 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4537a;

    public w7(Context context) {
        this.f4537a = context;
    }

    @Override // com.geetest.gtc4.x4
    public final boolean a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return g6.a("persist.sys.identifierid.supported", "0").equals("1");
    }

    @Override // com.geetest.gtc4.x4
    public final void a(i3 i3Var) {
        if (this.f4537a != null) {
            try {
                Cursor query = this.f4537a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
                try {
                    Objects.requireNonNull(query);
                    query.moveToFirst();
                    String string = query.getString(query.getColumnIndex("value"));
                    if (string != null && !string.isEmpty()) {
                        i3Var.f4468a.set(string);
                        i3Var.b.countDown();
                        query.close();
                        return;
                    }
                    throw new e6("OAID query failed");
                } finally {
                }
            } catch (Exception unused) {
                i3Var.b.countDown();
            }
        }
    }
}
