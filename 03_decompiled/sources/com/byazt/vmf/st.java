package com.byazt.vmf;

import android.content.ContentValues;
import android.database.Cursor;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.nf.mi;
import com.byazt.tmb.p;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1933, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static void ix() {
        try {
            com.byazt.ma.st.delete(jf.getContext(), "dpl_status_record", "create_time < ?", new String[]{String.valueOf(System.currentTimeMillis() - 604800000)});
        } catch (Throwable unused) {
        }
    }

    public static JSONObject st() {
        int i;
        int i2;
        if (p.st() <= 0 || p.ix() <= 0) {
            return new JSONObject();
        }
        int st = p.st();
        Cursor query = com.byazt.ma.st.query(jf.getContext(), "dpl_status_record", null, "create_time >= ?", new String[]{String.valueOf(System.currentTimeMillis() - (st * 60000))}, null, null, null);
        int i3 = 0;
        if (query == null || !query.moveToFirst()) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            do {
                int i4 = query.getInt(query.getColumnIndex("status"));
                if (i4 == 1) {
                    i3++;
                } else if (i4 == 2) {
                    i++;
                } else if (i4 == 3) {
                    i2++;
                }
            } while (query.moveToNext());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("minute", st);
            jSONObject.put("trigger_count", i3);
            jSONObject.put("dialog_count", i);
            jSONObject.put("reject_count", i2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static void st(final int i) {
        if (p.st() <= 0 || p.ix() <= 0) {
            return;
        }
        mi.st(new lg("recordStatus") { // from class: com.byazt.vmf.st.1
            @Override // java.lang.Runnable
            public void run() {
                ContentValues contentValues = new ContentValues();
                contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("status", Integer.valueOf(i));
                com.byazt.ma.st.insert(jf.getContext(), "dpl_status_record", contentValues);
            }
        });
    }

    public static void st(JSONObject jSONObject) {
        if (p.st() <= 0 || p.ix() <= 0) {
            return;
        }
        try {
            jSONObject.put("dpl_status_counter", st());
        } catch (JSONException unused) {
        }
    }
}
