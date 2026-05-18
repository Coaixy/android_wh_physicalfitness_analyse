package com.getui.gs.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Base64;
import com.amap.api.col.p0003nsl.nt;
import com.getui.gs.d.a;
import com.getui.gs.h.b;
import com.getui.gtc.base.db.AbstractTable;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class c extends AbstractTable {
    private long b(com.getui.gs.d.a aVar) {
        try {
            e();
            ContentValues contentValues = new ContentValues();
            contentValues.put("i", aVar.b);
            contentValues.put("t", String.valueOf(aVar.c));
            contentValues.put("y", String.valueOf(aVar.d.ordinal()));
            contentValues.put("s", aVar.f);
            contentValues.put(nt.i, aVar.g);
            contentValues.put(nt.h, aVar.h);
            contentValues.put("p", Base64.encodeToString(aVar.e.toString().getBytes(), 0));
            contentValues.put("inn", aVar.i.toString());
            return insert(contentValues);
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
            return -1L;
        }
    }

    private synchronized void e() {
        try {
            Cursor query = getReadableDatabase().query(getTableName(), new String[]{"COUNT(*)"}, null, null, null, null, null);
            query.moveToNext();
            long j = query.getLong(0);
            query.close();
            long h = j - com.getui.gs.ias.core.a.h();
            if (h > 0) {
                getWritableDatabase().delete(getTableName(), "id IN(SELECT id FROM " + getTableName() + " ORDER BY t ASC LIMIT " + h + ")", null);
                b.a.f4600a.f4599a.d("delete old expired event from event table");
            }
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
    }

    public final long a() {
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().query(getTableName(), new String[]{"COUNT(*)"}, "y IN(" + (a.EnumC0389a.TYPE_NORMAL.ordinal() + ", " + a.EnumC0389a.TYPE_DURATION.ordinal()) + ")", null, null, null, null);
            cursor.moveToNext();
            long j = cursor.getLong(0);
            cursor.close();
            return j;
        } catch (Throwable th) {
            try {
                b.a.f4600a.f4599a.e(th);
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }

    public final long c() {
        Cursor cursor = null;
        try {
            cursor = getReadableDatabase().query(getTableName(), new String[]{"COUNT(*)"}, "y=".concat(String.valueOf(String.valueOf(a.EnumC0389a.TYPE_PROFILE.ordinal()))), null, null, null, null);
            cursor.moveToNext();
            long j = cursor.getLong(0);
            cursor.close();
            return j;
        } catch (Throwable th) {
            try {
                b.a.f4600a.f4599a.e(th);
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public String createSql() {
        return "CREATE TABLE IF NOT EXISTS e (id INTEGER PRIMARY KEY AUTOINCREMENT, i TEXT, t TEXT, y TEXT, s TEXT, e TEXT, f TEXT, inn TEXT, p BLOB)";
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r1 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.getui.gs.d.a> d() {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            com.getui.gs.d.a$a r2 = com.getui.gs.d.a.EnumC0389a.TYPE_PROFILE     // Catch: java.lang.Throwable -> L3c
            int r2 = r2.ordinal()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L3c
            android.database.sqlite.SQLiteDatabase r3 = r11.getReadableDatabase()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r4 = r11.getTableName()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r5 = "y ="
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r6 = r5.concat(r2)     // Catch: java.lang.Throwable -> L3c
            r9 = 0
            r10 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L3c
        L2c:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L3e
            com.getui.gs.d.a r2 = r11.a(r1)     // Catch: java.lang.Throwable -> L3c
            if (r2 == 0) goto L2c
            r0.add(r2)     // Catch: java.lang.Throwable -> L3c
            goto L2c
        L3c:
            r2 = move-exception
            goto L42
        L3e:
            r1.close()
            goto L4e
        L42:
            com.getui.gs.h.b r3 = com.getui.gs.h.b.a.a()     // Catch: java.lang.Throwable -> L4f
            com.getui.gtc.base.log.Logger r3 = r3.f4599a     // Catch: java.lang.Throwable -> L4f
            r3.e(r2)     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto L4e
            goto L3e
        L4e:
            return r0
        L4f:
            r0 = move-exception
            if (r1 == 0) goto L55
            r1.close()
        L55:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gs.b.c.d():java.util.List");
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public String getTableName() {
        return nt.h;
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 2) {
            d.a(sQLiteDatabase, getTableName(), "s TEXT");
            d.a(sQLiteDatabase, getTableName(), "e TEXT");
        }
        if (i < 3) {
            d.a(sQLiteDatabase, getTableName(), "f TEXT");
        }
        if (i < 4) {
            d.a(sQLiteDatabase, getTableName(), "inn TEXT");
        }
    }

    private com.getui.gs.d.a a(Cursor cursor) {
        com.getui.gs.d.a aVar = new com.getui.gs.d.a();
        try {
            aVar.f4578a = cursor.getInt(cursor.getColumnIndex("id"));
            aVar.b = cursor.getString(cursor.getColumnIndex("i"));
            aVar.c = Long.parseLong(cursor.getString(cursor.getColumnIndex("t")));
            int parseInt = Integer.parseInt(cursor.getString(cursor.getColumnIndex("y")));
            a.EnumC0389a[] values = a.EnumC0389a.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                a.EnumC0389a enumC0389a = values[i];
                if (enumC0389a.ordinal() == parseInt) {
                    aVar.d = enumC0389a;
                    break;
                }
                i++;
            }
            aVar.f = cursor.getString(cursor.getColumnIndex("s"));
            aVar.g = cursor.getString(cursor.getColumnIndex(nt.i));
            aVar.a(cursor.getString(cursor.getColumnIndex(nt.h)));
            aVar.e = new JSONObject(new String(Base64.decode(cursor.getString(cursor.getColumnIndex("p")), 0)));
            aVar.i = new JSONObject(cursor.getString(cursor.getColumnIndex("inn")));
            return aVar;
        } catch (Throwable unused) {
            b.a.f4600a.f4599a.e("removed invalid offline event: id = " + aVar.f4578a + ", eventId = " + aVar.b);
            a(aVar.f4578a);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006a, code lost:
    
        if (r1 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.getui.gs.d.a> b() {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5b
            r2.<init>()     // Catch: java.lang.Throwable -> L5b
            com.getui.gs.d.a$a r3 = com.getui.gs.d.a.EnumC0389a.TYPE_NORMAL     // Catch: java.lang.Throwable -> L5b
            int r3 = r3.ordinal()     // Catch: java.lang.Throwable -> L5b
            r2.append(r3)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r3 = ", "
            r2.append(r3)     // Catch: java.lang.Throwable -> L5b
            com.getui.gs.d.a$a r3 = com.getui.gs.d.a.EnumC0389a.TYPE_DURATION     // Catch: java.lang.Throwable -> L5b
            int r3 = r3.ordinal()     // Catch: java.lang.Throwable -> L5b
            r2.append(r3)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L5b
            android.database.sqlite.SQLiteDatabase r3 = r11.getReadableDatabase()     // Catch: java.lang.Throwable -> L5b
            java.lang.String r4 = r11.getTableName()     // Catch: java.lang.Throwable -> L5b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5b
            java.lang.String r6 = "y IN("
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L5b
            r5.append(r2)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r2 = ")"
            r5.append(r2)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r6 = r5.toString()     // Catch: java.lang.Throwable -> L5b
            r9 = 0
            r10 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5b
        L4b:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L5b
            if (r2 == 0) goto L5d
            com.getui.gs.d.a r2 = r11.a(r1)     // Catch: java.lang.Throwable -> L5b
            if (r2 == 0) goto L4b
            r0.add(r2)     // Catch: java.lang.Throwable -> L5b
            goto L4b
        L5b:
            r2 = move-exception
            goto L61
        L5d:
            r1.close()
            goto L6d
        L61:
            com.getui.gs.h.b r3 = com.getui.gs.h.b.a.a()     // Catch: java.lang.Throwable -> L6e
            com.getui.gtc.base.log.Logger r3 = r3.f4599a     // Catch: java.lang.Throwable -> L6e
            r3.e(r2)     // Catch: java.lang.Throwable -> L6e
            if (r1 == 0) goto L6d
            goto L5d
        L6d:
            return r0
        L6e:
            r0 = move-exception
            if (r1 == 0) goto L74
            r1.close()
        L74:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gs.b.c.b():java.util.List");
    }

    public final void a(com.getui.gs.d.a aVar) {
        String f;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            writableDatabase.beginTransaction();
            JSONObject jSONObject = aVar.i;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
                aVar.i = jSONObject;
            }
            a.EnumC0389a enumC0389a = aVar.d;
            if (enumC0389a == a.EnumC0389a.TYPE_PROFILE) {
                f = com.getui.gs.g.c.g();
            } else {
                if (enumC0389a != a.EnumC0389a.TYPE_NORMAL && enumC0389a != a.EnumC0389a.TYPE_DURATION) {
                    throw new IllegalArgumentException("eventData illegal type : ".concat(String.valueOf(enumC0389a)));
                }
                f = com.getui.gs.g.c.f();
            }
            jSONObject.put(FileDownloadModel.TOTAL, f);
            b(aVar);
            writableDatabase.setTransactionSuccessful();
        } catch (Throwable th) {
            try {
                b.a.f4600a.f4599a.e(th);
            } finally {
                writableDatabase.endTransaction();
            }
        }
    }

    private boolean a(long j) {
        try {
            return delete("id=?", new String[]{String.valueOf(j)}) > 0;
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
            return false;
        }
    }

    public final boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            String tableName = getTableName();
            StringBuilder sb = new StringBuilder("id IN (");
            sb.append(str);
            sb.append(")");
            return writableDatabase.delete(tableName, sb.toString(), null) > 0;
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
            return false;
        }
    }
}
