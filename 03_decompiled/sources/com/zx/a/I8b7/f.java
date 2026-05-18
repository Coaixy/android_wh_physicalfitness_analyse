package com.zx.a.I8b7;

import android.database.sqlite.SQLiteDatabase;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public e f12634a;

    public abstract String a();

    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public final SQLiteDatabase b() {
        e eVar = this.f12634a;
        if (eVar != null) {
            return eVar.b().getReadableDatabase();
        }
        StringBuilder a2 = q3.a("table ");
        a2.append(c());
        a2.append(" has not been added to a db");
        throw new RuntimeException(a2.toString());
    }

    public abstract String c();

    public final SQLiteDatabase d() {
        e eVar = this.f12634a;
        if (eVar != null) {
            return eVar.b().getWritableDatabase();
        }
        throw new RuntimeException("table zx_table has not been added to a db");
    }
}
