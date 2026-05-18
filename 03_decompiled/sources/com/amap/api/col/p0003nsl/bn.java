package com.amap.api.col.p0003nsl;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.alibaba.idst.nui.FileUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class bn implements od {

    /* renamed from: a, reason: collision with root package name */
    private static volatile bn f2492a;

    private bn() {
    }

    public static bn a() {
        if (f2492a == null) {
            synchronized (bn.class) {
                try {
                    if (f2492a == null) {
                        f2492a = new bn();
                    }
                } finally {
                }
            }
        }
        return f2492a;
    }

    @Override // com.amap.api.col.p0003nsl.od
    public final String b() {
        return "offlineDbV4.db";
    }

    @Override // com.amap.api.col.p0003nsl.od
    public final int c() {
        return 2;
    }

    @Override // com.amap.api.col.p0003nsl.od
    public final void a(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS update_item (_id integer primary key autoincrement, title  TEXT, url TEXT,mAdcode TEXT,fileName TEXT,version TEXT,lLocalLength INTEGER,lRemoteLength INTEGER,localPath TEXT,mIndex INTEGER,isProvince INTEGER NOT NULL,mCompleteCode INTEGER,mCityCode TEXT,mState INTEGER,mPinyin TEXT, UNIQUE(mAdcode));");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS update_item_file (_id integer primary key autoincrement,mAdcode TTEXT, file TEXT);");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS update_item_download_info (_id integer primary key autoincrement,mAdcode TEXT,fileLength integer,splitter integer,startPos integer,endPos integer, UNIQUE(mAdcode));");
        } catch (Throwable th) {
            nv.c(th, "DB", "onCreate");
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.col.p0003nsl.od
    public final void a(SQLiteDatabase sQLiteDatabase, int i) {
        if (sQLiteDatabase != null && i == 1) {
            sQLiteDatabase.execSQL("ALTER TABLE update_item ADD COLUMN mPinyin TEXT;");
            Cursor query = sQLiteDatabase.query("update_item", null, null, null, null, null, null);
            if (query == null) {
                sQLiteDatabase.close();
                sQLiteDatabase = null;
            }
            if (query != null) {
                while (query.moveToNext()) {
                    String string = query.getString(query.getColumnIndex("url"));
                    String substring = string.substring(string.lastIndexOf("/") + 1);
                    sQLiteDatabase.execSQL("update update_item set mPinyin=? where url =?", new String[]{substring.substring(0, substring.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR)), string});
                }
                query.close();
            }
        }
    }
}
