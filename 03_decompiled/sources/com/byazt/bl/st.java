package com.byazt.bl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.hd.ax;
import com.byazt.xe.m;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 2227, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st<T> {
    public final String ix;
    public final String st = "_id";

    public st(String str) {
        this.ix = str;
    }

    public void insert(SQLiteDatabase sQLiteDatabase, T t) {
        if (sQLiteDatabase == null || t == null) {
            return;
        }
        try {
            sQLiteDatabase.insert(this.ix, null, st((st<T>) t));
        } catch (Exception e) {
            m.ix(e);
        }
    }

    public abstract ContentValues st(T t);

    public abstract HashMap<String, String> st();

    public void st(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(this.ix);
            sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
            HashMap<String, String> st = st();
            if (st != null) {
                for (String str : st.keySet()) {
                    sb.append(str);
                    sb.append(PPSLabelView.Code);
                    sb.append(st.get(str));
                    sb.append(",");
                }
                sb.delete(sb.length() - 1, sb.length());
                sb.append(")");
                sQLiteDatabase.execSQL(sb.toString());
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }
}
