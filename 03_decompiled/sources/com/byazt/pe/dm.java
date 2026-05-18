package com.byazt.pe;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 1541, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends SQLiteOpenHelper {
    public dm(Context context, String str, int i) {
        super(new com.byazt.nt.st(context), str, (SQLiteDatabase.CursorFactory) null, i);
        com.byazt.orw.ix.st("DBHelper", "DatabaseHelper ........");
    }

    private static String ix() {
        return "CREATE TABLE IF NOT EXISTS adevent_applog (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0, encrypt INTEGER default 0)";
    }

    private static String k() {
        return "ALTER TABLE adevent_applog ADD COLUMN encrypt INTEGER default 0";
    }

    private static String l() {
        return "ALTER TABLE adevent ADD COLUMN encrypt INTEGER default 0";
    }

    private void st(SQLiteDatabase sQLiteDatabase) {
        com.byazt.orw.ix.st("DBHelper", "initDB........");
        try {
            sQLiteDatabase.execSQL(st());
        } catch (Throwable th) {
            ax.st(th);
        }
        try {
            sQLiteDatabase.execSQL(ix());
        } catch (Throwable th2) {
            ax.st(th2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            st(sQLiteDatabase);
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            com.byazt.orw.ix.st("DBHelper", "onUpgrade....数据库版本升级.....");
            if (i == 1 || i == 2) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'show_freqctl';");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'show_pacing';");
            } else if (i != 3) {
                return;
            }
            sQLiteDatabase.execSQL(ix());
            st(sQLiteDatabase, i, i2);
        } catch (Throwable th) {
            ax.st(th);
        }
    }

    private void st(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            sQLiteDatabase.execSQL(l());
        } catch (Throwable th) {
            ax.st(th);
        }
        try {
            sQLiteDatabase.execSQL(k());
        } catch (Throwable th2) {
            ax.st(th2);
        }
    }

    private static String st() {
        return "CREATE TABLE IF NOT EXISTS adevent (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0, encrypt INTEGER default 0)";
    }
}
