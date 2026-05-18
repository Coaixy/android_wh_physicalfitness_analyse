package com.byazt.bl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.byazt.xe.m;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 2227, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix extends st<com.byazt.p.st> {
    public ix() {
        super("duplicatelog");
    }

    @Override // com.byazt.bl.st
    public void insert(SQLiteDatabase sQLiteDatabase, com.byazt.p.st stVar) {
        if (stVar == null || st(sQLiteDatabase, stVar.st)) {
            return;
        }
        super.insert(sQLiteDatabase, (SQLiteDatabase) stVar);
        try {
            sQLiteDatabase.execSQL("delete from " + this.ix + " where _id in (select _id from " + this.ix + " order by insert_time desc limit 1000 offset 500)");
        } catch (Exception e) {
            m.ix(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean st(android.database.sqlite.SQLiteDatabase r11, java.lang.String r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L2e
            boolean r1 = android.text.TextUtils.isEmpty(r12)
            if (r1 == 0) goto La
            goto L2e
        La:
            java.lang.String r3 = r10.ix     // Catch: java.lang.Exception -> L25
            java.lang.String r5 = "path=?"
            java.lang.String[] r6 = new java.lang.String[]{r12}     // Catch: java.lang.Exception -> L25
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            r2 = r11
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L25
            int r12 = r11.getCount()     // Catch: java.lang.Exception -> L25
            r11.close()     // Catch: java.lang.Exception -> L23
            goto L2a
        L23:
            r11 = move-exception
            goto L27
        L25:
            r11 = move-exception
            r12 = r0
        L27:
            com.byazt.xe.m.ix(r11)
        L2a:
            if (r12 <= 0) goto L2e
            r11 = 1
            return r11
        L2e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.bl.ix.st(android.database.sqlite.SQLiteDatabase, java.lang.String):boolean");
    }

    @Override // com.byazt.bl.st
    public HashMap<String, String> st() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("path", "TEXT");
        hashMap.put("insert_time", "INTEGER");
        hashMap.put("ext1", "TEXT");
        hashMap.put("ext2", "TEXT");
        return hashMap;
    }

    @Override // com.byazt.bl.st
    public ContentValues st(com.byazt.p.st stVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", stVar.st);
        contentValues.put("insert_time", Long.valueOf(stVar.ix));
        return contentValues;
    }
}
