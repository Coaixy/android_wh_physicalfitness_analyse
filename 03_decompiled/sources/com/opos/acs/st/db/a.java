package com.opos.acs.st.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.opos.acs.st.utils.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    private static SQLiteDatabase f7182a;

    private a(Context context) {
        super(context, "acs_st.db", (SQLiteDatabase.CursorFactory) null, 8);
    }

    public static synchronized SQLiteDatabase a(Context context) {
        String str;
        String str2;
        synchronized (a.class) {
            SQLiteDatabase sQLiteDatabase = f7182a;
            if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                try {
                    f7182a = new a(context).getWritableDatabase();
                } catch (SQLiteException e) {
                    e = e;
                    str = "SQLiteHelper";
                    str2 = "getInstance SQLiteException";
                    f.c(str, str2, e);
                    return f7182a;
                } catch (Exception e2) {
                    e = e2;
                    str = "SQLiteHelper";
                    str2 = "getInstance Exception";
                    f.c(str, str2, e);
                    return f7182a;
                }
            }
        }
        return f7182a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            f.b("SQLiteHelper", "create table:");
            a(sQLiteDatabase);
        } catch (Exception e) {
            f.c("SQLiteHelper", e.getMessage());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        f.b("SQLiteHelper", "onDowngrade db old version code=" + i + "\tnew version code=" + i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        f.b("SQLiteHelper", "upgrade db old version code=" + i + "\tnew version code=" + i2);
        if (i2 > i) {
            a(sQLiteDatabase, i);
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.beginTransaction();
            try {
                try {
                    sQLiteDatabase.execSQL("create table\tt_acs_st_db_cache\t(ID\tinteger primary key autoincrement,EVENT_ID\ttext,ACS_ID\ttext,URL\ttext,HEAD_JSON_STRING\ttext,BODY_JSON_STRING\ttext,EVENT_JSON_STRING\ttext,BATCH_ID\ttext,EVENT_TIME\tlong,UPLOAD_TYPE\tinteger);");
                    sQLiteDatabase.execSQL("create table\tt_stat_batch_entity\t(ID\tinteger primary key autoincrement,BATCH_ID\ttext,ACS_POS_IDS\ttext,EFFECTIVE_TAG\tinteger);");
                    sQLiteDatabase.execSQL("create table\tt_biz_entity\t(ID\tinteger primary key autoincrement,BIZ_DATA\ttext,EVENT_TIME\tlong,UPDATE_TIME\tlong);");
                    sQLiteDatabase.setTransactionSuccessful();
                    f.b("SQLiteHelper", "createTable success!");
                } catch (Exception e) {
                    f.c("SQLiteHelper", e.getMessage(), e);
                }
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase, int i) {
        if (sQLiteDatabase != null) {
            sQLiteDatabase.beginTransaction();
            try {
                if (i < 6) {
                    try {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_acs_st_db_cache");
                        sQLiteDatabase.execSQL("create table\tt_acs_st_db_cache\t(ID\tinteger primary key autoincrement,EVENT_ID\ttext,ACS_ID\ttext,URL\ttext,HEAD_JSON_STRING\ttext,BODY_JSON_STRING\ttext,EVENT_JSON_STRING\ttext,BATCH_ID\ttext,EVENT_TIME\tlong,UPLOAD_TYPE\tinteger);");
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_stat_batch_entity");
                        sQLiteDatabase.execSQL("create table\tt_stat_batch_entity\t(ID\tinteger primary key autoincrement,BATCH_ID\ttext,ACS_POS_IDS\ttext,EFFECTIVE_TAG\tinteger);");
                        i = 6;
                    } catch (Exception e) {
                        f.b("SQLiteHelper", "database update exception!", e);
                        try {
                            a(sQLiteDatabase, "t_acs_st_db_cache");
                            sQLiteDatabase.execSQL("create table\tt_acs_st_db_cache\t(ID\tinteger primary key autoincrement,EVENT_ID\ttext,ACS_ID\ttext,URL\ttext,HEAD_JSON_STRING\ttext,BODY_JSON_STRING\ttext,EVENT_JSON_STRING\ttext,BATCH_ID\ttext,EVENT_TIME\tlong,UPLOAD_TYPE\tinteger);");
                            a(sQLiteDatabase, "t_stat_batch_entity");
                            sQLiteDatabase.execSQL("create table\tt_stat_batch_entity\t(ID\tinteger primary key autoincrement,BATCH_ID\ttext,ACS_POS_IDS\ttext,EFFECTIVE_TAG\tinteger);");
                            a(sQLiteDatabase, "t_biz_entity");
                            sQLiteDatabase.execSQL("create table\tt_biz_entity\t(ID\tinteger primary key autoincrement,BIZ_DATA\ttext,EVENT_TIME\tlong,UPDATE_TIME\tlong);");
                            sQLiteDatabase.setTransactionSuccessful();
                            f.b("SQLiteHelper", "deal update exception success!");
                        } catch (Exception e2) {
                            f.b("SQLiteHelper", e2.getMessage(), e2);
                        }
                    }
                }
                if (i < 7) {
                    sQLiteDatabase.execSQL("create table\tt_biz_entity\t(ID\tinteger primary key autoincrement,BIZ_DATA\ttext,EVENT_TIME\tlong,UPDATE_TIME\tlong);");
                    i = 7;
                }
                if (i < 8 && !a(sQLiteDatabase, "t_acs_st_db_cache", "UPLOAD_TYPE")) {
                    sQLiteDatabase.execSQL("ALTER TABLE t_acs_st_db_cache ADD COLUMN UPLOAD_TYPE integer");
                }
                sQLiteDatabase.setTransactionSuccessful();
                f.b("SQLiteHelper", "updateTable success!");
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                sQLiteDatabase.endTransaction();
                throw th;
            }
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0039, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r1 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        if (r1.contains(r6) == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0046, code lost:
    
        if (r4 == null) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.database.sqlite.SQLiteDatabase r4, java.lang.String r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "SQLiteHelper"
            if (r4 == 0) goto L59
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 != 0) goto L59
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            if (r1 != 0) goto L59
            r1 = 0
            java.lang.String r2 = "select sql from sqlite_master where type = 'table' and name = '%s'"
            java.lang.Object[] r3 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            java.lang.String r2 = java.lang.String.format(r2, r3)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            android.database.Cursor r4 = r4.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L3f
            if (r4 == 0) goto L37
            boolean r2 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            if (r2 == 0) goto L37
            java.lang.String r2 = "sql"
            int r2 = r4.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            java.lang.String r1 = r4.getString(r2)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L35
            goto L37
        L32:
            r5 = move-exception
            r1 = r4
            goto L53
        L35:
            r2 = move-exception
            goto L41
        L37:
            if (r4 == 0) goto L49
        L39:
            r4.close()
            goto L49
        L3d:
            r5 = move-exception
            goto L53
        L3f:
            r2 = move-exception
            r4 = r1
        L41:
            java.lang.String r3 = "isDBTableFieldExist"
            com.opos.acs.st.utils.f.b(r0, r3, r2)     // Catch: java.lang.Throwable -> L32
            if (r4 == 0) goto L49
            goto L39
        L49:
            if (r1 == 0) goto L59
            boolean r4 = r1.contains(r6)
            if (r4 == 0) goto L59
            r4 = 1
            goto L5a
        L53:
            if (r1 == 0) goto L58
            r1.close()
        L58:
            throw r5
        L59:
            r4 = 0
        L5a:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "isDBTableFieldExist tableName:"
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = " fieldName:"
            r1.append(r5)
            r1.append(r6)
            java.lang.String r5 = " result:"
            r1.append(r5)
            r1.append(r4)
            java.lang.String r5 = r1.toString()
            com.opos.acs.st.utils.f.a(r0, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.acs.st.db.a.a(android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String):boolean");
    }
}
