package com.byazt.vx;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.byazt.hd.ax;
import java.util.ArrayList;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, 906, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class l extends SQLiteOpenHelper {
    public final String ix;
    public final Context st;

    public l(Context context, String str, int i) {
        super(new com.byazt.nt.st(context), str, (SQLiteDatabase.CursorFactory) null, i);
        this.ix = "CSJSQLiteOpenHelper";
        this.st = context;
    }

    private ArrayList<String> ix(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (rawQuery != null) {
                while (rawQuery.moveToNext()) {
                    String string = rawQuery.getString(0);
                    if (!TextUtils.equals(string, "android_metadata") && !TextUtils.equals(string, "sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                rawQuery.close();
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            st(sQLiteDatabase, this.st);
        } catch (Throwable th) {
            ax.k("CSJSQLiteOpenHelper", th.getMessage());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            st(sQLiteDatabase);
            st(sQLiteDatabase, this.st);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i > i2) {
            try {
                st(sQLiteDatabase);
            } catch (Throwable th) {
                ax.k("CSJSQLiteOpenHelper", th.getMessage());
                return;
            }
        }
        st(sQLiteDatabase, this.st);
        st(sQLiteDatabase, i, i2);
    }

    public void st(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public void st(SQLiteDatabase sQLiteDatabase, Context context) {
    }

    public void st(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> ix = ix(sQLiteDatabase);
        if (ix == null || ix.size() <= 0) {
            return;
        }
        Iterator<String> it = ix.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }
}
