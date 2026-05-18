package com.getui.gs.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.nt;
import com.getui.gs.h.b;
import com.getui.gtc.base.db.AbstractTable;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.kuaishou.weapon.p0.t;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class f extends AbstractTable {
    private long b(com.getui.gs.g.e eVar) {
        try {
            a();
            ContentValues contentValues = new ContentValues();
            contentValues.put("b", String.valueOf(eVar.c));
            contentValues.put("c", String.valueOf(eVar.b));
            contentValues.put("s", eVar.e);
            contentValues.put(nt.h, eVar.f);
            contentValues.put(nt.i, eVar.g);
            contentValues.put("g", eVar.h);
            contentValues.put("h", eVar.i);
            contentValues.put("i", eVar.j);
            contentValues.put(t.t, eVar.d);
            contentValues.put("ui", eVar.l);
            contentValues.put("ut", eVar.m);
            contentValues.put("oi", eVar.k);
            contentValues.put("inn", eVar.n.toString());
            return insert(contentValues);
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
            return -1L;
        }
    }

    public final long a(com.getui.gs.g.e eVar, com.getui.gs.g.e eVar2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("b", String.valueOf(eVar2.c));
            contentValues.put("c", String.valueOf(eVar2.b));
            contentValues.put("s", eVar2.e);
            contentValues.put(nt.h, eVar2.f);
            contentValues.put(nt.i, eVar2.g);
            contentValues.put("g", eVar2.h);
            contentValues.put("h", eVar2.i);
            contentValues.put("i", eVar2.j);
            contentValues.put(t.t, eVar2.d);
            contentValues.put("ui", eVar2.l);
            contentValues.put("ut", eVar2.m);
            contentValues.put("oi", eVar2.k);
            contentValues.put("inn", eVar.n.toString());
            String str = eVar.d;
            String str2 = eVar2.d;
            String[] split = str.split("\\|");
            String[] split2 = str2.split("\\|");
            String str3 = split2[0] + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + split[1] + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + split2[2];
            eVar2.d = str3;
            contentValues.put(t.t, str3);
            return update(contentValues, "a=?", new String[]{String.valueOf(eVar.f4592a)});
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
            return -1L;
        }
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public String createSql() {
        return "CREATE TABLE IF NOT EXISTS t (a INTEGER PRIMARY KEY AUTOINCREMENT, b TEXT, c TEXT, s TEXT, e TEXT, f TEXT, g TEXT, h TEXT, i TEXT, j TEXT, ui TEXT, ut TEXT, oi TEXT, inn TEXT, d TEXT)";
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public String getTableName() {
        return "t";
    }

    @Override // com.getui.gtc.base.db.AbstractTable
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 2) {
            d.a(sQLiteDatabase, getTableName(), "s TEXT ");
        }
        if (i < 3) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("e TEXT ");
            arrayList.add("f TEXT ");
            arrayList.add("g TEXT ");
            arrayList.add("h TEXT ");
            arrayList.add("i TEXT ");
            d.a(sQLiteDatabase, getTableName(), arrayList);
        }
        if (i < 4) {
            d.a(sQLiteDatabase, getTableName(), "inn TEXT ");
        }
        if (i < 5) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("ui TEXT ");
            arrayList2.add("ut TEXT ");
            arrayList2.add("oi TEXT ");
            d.a(sQLiteDatabase, getTableName(), arrayList2);
        }
    }

    private com.getui.gs.g.e a(Cursor cursor) {
        com.getui.gs.g.e eVar = new com.getui.gs.g.e();
        try {
            eVar.f4592a = cursor.getInt(cursor.getColumnIndex("a"));
            eVar.c = Integer.parseInt(cursor.getString(cursor.getColumnIndex("b")));
            eVar.b = Long.parseLong(cursor.getString(cursor.getColumnIndex("c")));
            eVar.e = cursor.getString(cursor.getColumnIndex("s"));
            eVar.f = cursor.getString(cursor.getColumnIndex(nt.h));
            eVar.g = cursor.getString(cursor.getColumnIndex(nt.i));
            eVar.h = cursor.getString(cursor.getColumnIndex("g"));
            eVar.i = cursor.getString(cursor.getColumnIndex("h"));
            eVar.j = cursor.getString(cursor.getColumnIndex("i"));
            eVar.d = cursor.getString(cursor.getColumnIndex(t.t));
            eVar.a(new JSONObject(cursor.getString(cursor.getColumnIndex("inn"))));
            eVar.l = cursor.getString(cursor.getColumnIndex("ui"));
            eVar.m = cursor.getString(cursor.getColumnIndex("ut"));
            eVar.k = cursor.getString(cursor.getColumnIndex("oi"));
            return eVar;
        } catch (Throwable unused) {
            b.a.f4600a.f4599a.e("removed invalid offline data: id = " + eVar.f4592a + ", type = " + eVar.c);
            a(eVar.f4592a);
            return null;
        }
    }

    public final com.getui.gs.g.e a(String str, int i) {
        try {
            Cursor query = getReadableDatabase().query(getTableName(), null, "s=? and b=?", new String[]{str, String.valueOf(i)}, null, null, null);
            try {
                if (!query.moveToNext()) {
                    query.close();
                    return null;
                }
                com.getui.gs.g.e a2 = a(query);
                query.close();
                return a2;
            } finally {
            }
        } catch (Throwable th) {
            th.printStackTrace();
            b.a.f4600a.f4599a.e(th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r1 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.getui.gs.g.e> a(int r11) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.getReadableDatabase()     // Catch: java.lang.Throwable -> L31
            java.lang.String r3 = r10.getTableName()     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = "b ="
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch: java.lang.Throwable -> L31
            java.lang.String r5 = r4.concat(r11)     // Catch: java.lang.Throwable -> L31
            r8 = 0
            r9 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L31
        L21:
            boolean r11 = r1.moveToNext()     // Catch: java.lang.Throwable -> L31
            if (r11 == 0) goto L33
            com.getui.gs.g.e r11 = r10.a(r1)     // Catch: java.lang.Throwable -> L31
            if (r11 == 0) goto L21
            r0.add(r11)     // Catch: java.lang.Throwable -> L31
            goto L21
        L31:
            r11 = move-exception
            goto L37
        L33:
            r1.close()
            goto L43
        L37:
            com.getui.gs.h.b r2 = com.getui.gs.h.b.a.a()     // Catch: java.lang.Throwable -> L44
            com.getui.gtc.base.log.Logger r2 = r2.f4599a     // Catch: java.lang.Throwable -> L44
            r2.e(r11)     // Catch: java.lang.Throwable -> L44
            if (r1 == 0) goto L43
            goto L33
        L43:
            return r0
        L44:
            r11 = move-exception
            if (r1 == 0) goto L4a
            r1.close()
        L4a:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gs.b.f.a(int):java.util.List");
    }

    private synchronized void a() {
        try {
            Cursor query = getReadableDatabase().query(getTableName(), new String[]{"COUNT(*)"}, null, null, null, null, null);
            query.moveToNext();
            long j = query.getLong(0);
            query.close();
            long h = j - com.getui.gs.ias.core.a.h();
            if (h > 0) {
                getWritableDatabase().delete(getTableName(), "a IN(SELECT a FROM " + getTableName() + " ORDER BY c ASC LIMIT " + h + ")", null);
                b.a.f4600a.f4599a.d("delete old expired type data from type data table");
            }
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
        }
    }

    public final void a(com.getui.gs.g.e eVar) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            writableDatabase.beginTransaction();
            JSONObject jSONObject = new JSONObject();
            int i = eVar.c;
            if (i == 8) {
                jSONObject.put(FileDownloadModel.TOTAL, com.getui.gs.g.c.d());
                jSONObject.put("s11", com.getui.gs.h.f.a());
            } else {
                if (i != 11) {
                    throw new IllegalArgumentException("typeData illegal type : ".concat(String.valueOf(i)));
                }
                jSONObject.put(FileDownloadModel.TOTAL, com.getui.gs.g.c.e());
            }
            eVar.a(jSONObject);
            b(eVar);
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
            return delete("a=?", new String[]{String.valueOf(j)}) > 0;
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
            StringBuilder sb = new StringBuilder("a IN (");
            sb.append(str);
            sb.append(")");
            return writableDatabase.delete(tableName, sb.toString(), null) > 0;
        } catch (Throwable th) {
            b.a.f4600a.f4599a.e(th);
            return false;
        }
    }
}
