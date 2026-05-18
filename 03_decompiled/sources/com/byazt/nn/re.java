package com.byazt.nn;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.byazt.pw.BaseConstants;
import com.hihonor.adsdk.base.g.j.e.a;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1550, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements eb {
    public Context ix;
    public com.byazt.ul.eb st;

    public re(com.byazt.ul.eb ebVar) {
        this.ix = ebVar.getContext();
        this.st = ebVar;
    }

    public static String ix() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0,retry INTEGER default 0,extra TEXT ,encrypt INTEGER default 0)").toString();
    }

    public static String k() {
        return "ALTER TABLE trackurl ADD COLUMN encrypt INTEGER default 0";
    }

    public static String l() {
        return "ALTER TABLE trackurl ADD COLUMN extra TEXT";
    }

    @Override // com.byazt.nn.eb
    public void delete(k kVar) {
        com.byazt.kk.ix.delete(this.ix, a.m, "id=?", new String[]{kVar.ix()}, this.st);
    }

    @Override // com.byazt.nn.eb
    public void insert(k kVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", kVar.ix());
        contentValues.put("url", kVar.l());
        contentValues.put("replaceholder", Integer.valueOf(kVar.k() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(kVar.eb()));
        contentValues.put(BaseConstants.EVENT_LABEL_EXTRA, com.byazt.hd.st.ix(kVar.st().toString()));
        contentValues.put("encrypt", (Integer) 1);
        com.byazt.kk.ix.insert(this.ix, a.m, contentValues, this.st);
    }

    @Override // com.byazt.nn.eb
    public List<k> st() {
        JSONObject jSONObject;
        LinkedList linkedList = new LinkedList();
        Cursor query = com.byazt.kk.ix.query(this.ix, a.m, null, null, null, null, null, null, this.st);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    try {
                        String string = query.getString(query.getColumnIndex("id"));
                        String string2 = query.getString(query.getColumnIndex("url"));
                        boolean z = query.getInt(query.getColumnIndex("replaceholder")) > 0;
                        int i = query.getInt(query.getColumnIndex("retry"));
                        String string3 = query.getString(query.getColumnIndex(BaseConstants.EVENT_LABEL_EXTRA));
                        int i2 = query.getInt(query.getColumnIndex("encrypt"));
                        if (i2 > 0) {
                            string3 = com.byazt.hd.st.l(string3);
                        }
                        try {
                            jSONObject = new JSONObject(string3);
                        } catch (Exception unused) {
                            jSONObject = null;
                        }
                        linkedList.add(new k(string, string2, z, i, jSONObject, i2));
                    } finally {
                        query.close();
                    }
                } catch (Throwable unused2) {
                }
            }
        }
        return linkedList;
    }

    @Override // com.byazt.nn.eb
    public void update(k kVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", kVar.ix());
        contentValues.put("url", kVar.l());
        contentValues.put("replaceholder", Integer.valueOf(kVar.k() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(kVar.eb()));
        contentValues.put(BaseConstants.EVENT_LABEL_EXTRA, com.byazt.hd.st.ix(kVar.st().toString()));
        contentValues.put("encrypt", (Integer) 1);
        com.byazt.kk.ix.update(this.ix, a.m, contentValues, "id=?", new String[]{kVar.ix()}, this.st);
    }
}
