package com.geetest.gtc4;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class s5 implements x4 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4513a;

    public s5(Context context) {
        this.f4513a = context;
    }

    @Override // com.geetest.gtc4.x4
    public final boolean a() {
        Context context = this.f4513a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.geetest.gtc4.x4
    public final void a(i3 i3Var) {
        if (this.f4513a != null) {
            try {
                Cursor query = this.f4513a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{com.hihonor.adsdk.base.g.j.e.a.hnadsw}, null);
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
