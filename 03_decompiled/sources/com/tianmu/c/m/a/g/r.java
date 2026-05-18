package com.tianmu.c.m.a.g;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class r implements com.tianmu.c.m.a.c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f10726a;

    public r(Context context) {
        this.f10726a = context;
    }

    @Override // com.tianmu.c.m.a.c
    public void a(com.tianmu.c.m.a.b bVar) {
        if (this.f10726a == null || bVar == null) {
            return;
        }
        try {
            Cursor query = this.f10726a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            if (query != null) {
                query.moveToFirst();
                String string = query.getString(query.getColumnIndex("value"));
                if (string == null || string.length() == 0) {
                    throw new com.tianmu.c.m.a.d("OAID query failed");
                }
                com.tianmu.c.m.a.e.a("OAID query success: " + string);
                bVar.a(string);
            }
        } catch (Exception e) {
            com.tianmu.c.m.a.e.a(e);
            bVar.a(e);
        }
    }

    @Override // com.tianmu.c.m.a.c
    public boolean a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return com.tianmu.c.m.a.f.a("persist.sys.identifierid.supported", "0").equals("1");
    }
}
