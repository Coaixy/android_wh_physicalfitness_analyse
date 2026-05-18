package com.tianmu.c.h.c;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.tianmu.c.h.b;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    private static a f10640a;

    public a(Context context, int i) {
        super(context, "com.tianmu.db", (SQLiteDatabase.CursorFactory) null, i);
    }

    public static a a(Context context, int i) {
        if (f10640a == null) {
            synchronized (a.class) {
                try {
                    if (f10640a == null) {
                        f10640a = new a(context, i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10640a;
    }

    public SQLiteDatabase b() {
        b.a();
        return getReadableDatabase();
    }

    public SQLiteDatabase c() {
        b.a();
        return getWritableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase, com.tianmu.c.h.d.b.o());
        a(sQLiteDatabase, com.tianmu.c.h.d.a.j());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i != i2) {
            a(sQLiteDatabase, com.tianmu.c.h.d.b.p(), com.tianmu.c.h.d.b.o(), com.tianmu.c.h.d.a.k(), com.tianmu.c.h.d.a.j());
        }
    }

    public void a() {
        b.a(this);
    }

    private void a(SQLiteDatabase sQLiteDatabase, String... strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        try {
            sQLiteDatabase.beginTransaction();
            for (String str : strArr) {
                sQLiteDatabase.execSQL(str);
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
