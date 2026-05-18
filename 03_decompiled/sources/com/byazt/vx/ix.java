package com.byazt.vx;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.gi.k;
import com.byazt.gi.mi;
import com.byazt.gi.re;
import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 906, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends l {
    public final String ix;

    public ix(Context context, int i) {
        super(context, "ttopensdk.db", i);
        this.ix = "OldSqliteDatabase";
    }

    private void ix(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(re.eb("adevent"));
        sQLiteDatabase.execSQL(k.l("loghighpriority"));
        sQLiteDatabase.execSQL(mi.eb("logstats"));
        sQLiteDatabase.execSQL(com.byazt.gi.st.l("logstatsbatch"));
        l(sQLiteDatabase, i, i2);
    }

    private void l(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(com.byazt.nn.re.l());
        sQLiteDatabase.execSQL(com.byazt.nn.re.k());
    }

    @Override // com.byazt.vx.l
    public void st(SQLiteDatabase sQLiteDatabase, Context context) {
        com.byazt.vl.ix.l.get();
        sQLiteDatabase.execSQL(re.k("adevent"));
        sQLiteDatabase.execSQL(k.ix("loghighpriority"));
        sQLiteDatabase.execSQL(mi.k("logstats"));
        sQLiteDatabase.execSQL(com.byazt.gi.st.ix("logstatsbatch"));
        sQLiteDatabase.execSQL(com.byazt.nn.re.ix());
        sQLiteDatabase.execSQL(com.byazt.to.ix.l());
        sQLiteDatabase.execSQL(com.byazt.br.l.l());
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS setting_base_info (_id INTEGER PRIMARY KEY,value TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS setting_global_info (_id INTEGER PRIMARY KEY,value TEXT)");
        sQLiteDatabase.execSQL(com.byazt.bo.l.l());
    }

    @Override // com.byazt.vx.l
    public void st(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        while (i < i2) {
            switch (i) {
                case 1:
                    ix(sQLiteDatabase, i, i2);
                    break;
                case 2:
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'ad_video_info';");
                    ix(sQLiteDatabase, i, i2);
                    break;
                case 3:
                    sQLiteDatabase.execSQL(mi.k("logstats"));
                    ix(sQLiteDatabase, i, i2);
                    break;
                case 4:
                    sQLiteDatabase.execSQL(com.byazt.to.ix.l());
                    ix(sQLiteDatabase, i, i2);
                    break;
                case 5:
                    sQLiteDatabase.execSQL(com.byazt.gi.st.ix("logstatsbatch"));
                    ix(sQLiteDatabase, i, i2);
                    break;
                case 6:
                case 8:
                case 9:
                    ix(sQLiteDatabase, i, i2);
                    break;
                case 7:
                    sQLiteDatabase.execSQL(com.byazt.br.l.l());
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS setting_base_info (_id INTEGER PRIMARY KEY,value TEXT)");
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS setting_global_info (_id INTEGER PRIMARY KEY,value TEXT)");
                    ix(sQLiteDatabase, i, i2);
                    break;
                case 10:
                case 11:
                    try {
                        l(sQLiteDatabase, i, i2);
                        break;
                    } catch (Exception e) {
                        ax.k("OldSqliteDatabase", "database onUpgrade error version: " + i + ", msg: " + e.getMessage());
                        break;
                    }
            }
            i++;
        }
    }
}
