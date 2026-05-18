package com.byazt.dr;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.byazt.gi.k;
import com.byazt.gi.mi;
import com.byazt.ul.re;
import java.util.ArrayList;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, 2342, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends SQLiteOpenHelper {
    public re ix;
    public final Context st;

    public st(Context context, re reVar) {
        super(new com.byazt.nt.st(context), "ttadlog.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.st = context;
        this.ix = reVar;
    }

    private void ix(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> l = l(sQLiteDatabase);
        if (l == null || l.size() <= 0) {
            return;
        }
        Iterator<String> it = l.iterator();
        while (it.hasNext()) {
            sQLiteDatabase.execSQL(String.format("DROP TABLE IF EXISTS %s ;", it.next()));
        }
    }

    private ArrayList<String> l(SQLiteDatabase sQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' order by name", null);
            if (rawQuery != null) {
                while (rawQuery.moveToNext()) {
                    String string = rawQuery.getString(0);
                    if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                        arrayList.add(string);
                    }
                }
                rawQuery.close();
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    private void st(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(com.byazt.gi.re.k(this.ix.ix()));
        sQLiteDatabase.execSQL(k.ix(this.ix.st()));
        sQLiteDatabase.execSQL(mi.k(this.ix.k()));
        sQLiteDatabase.execSQL(com.byazt.gi.st.ix(this.ix.eb()));
        sQLiteDatabase.execSQL(com.byazt.nn.re.ix());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            st(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            if (i <= i2) {
                st(sQLiteDatabase);
            } else {
                ix(sQLiteDatabase);
                st(sQLiteDatabase);
            }
        } catch (Throwable unused) {
        }
    }
}
