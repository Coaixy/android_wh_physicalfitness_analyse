package com.getui.gs.b;

import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.getui.gtc.base.db.AbstractDb;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class d extends AbstractDb {
    public static void a(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        sQLiteDatabase.execSQL("Alter table " + str + " add column " + str2);
    }

    @Override // com.getui.gtc.base.db.AbstractDb
    public String getDbName() {
        return "gs-ido.db";
    }

    @Override // com.getui.gtc.base.db.AbstractDb
    public int getVersion() {
        return 5;
    }

    public static void a(SQLiteDatabase sQLiteDatabase, String str, List<String> list) {
        if (list.size() == 0) {
            return;
        }
        for (String str2 : list) {
            if (!TextUtils.isEmpty(str2)) {
                sQLiteDatabase.execSQL("Alter table " + str + " add column " + str2);
            }
        }
    }
}
