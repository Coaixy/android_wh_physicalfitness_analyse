package com.byazt.lt;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.yyx.sl;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 74, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static volatile l ix;
    public SQLiteDatabase st;

    private l() {
        try {
            this.st = new ix(sl.getContext()).getWritableDatabase();
        } catch (Throwable th) {
            com.byazt.uzz.l.st().st(th, "ClickEventHelper");
        }
    }

    public static l st() {
        if (ix == null) {
            synchronized (l.class) {
                try {
                    if (ix == null) {
                        ix = new l();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public boolean ix() {
        return com.byazt.ytr.st.l().st("click_event_switch", 0) == 1;
    }

    public boolean l() {
        return com.byazt.ytr.st.l().st("click_event_switch", 0) == 2;
    }

    private void l(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.st;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String optString = new JSONObject(str).optString("req_id");
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            this.st.delete("click_event", "time < ? AND ad_id = ? AND req_id = ?", new String[]{String.valueOf(System.currentTimeMillis() - 1209600000), String.valueOf(j), optString});
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public boolean ix(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.st;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        Cursor cursor = null;
        try {
            try {
                String optString = new JSONObject(str).optString("req_id");
                if (TextUtils.isEmpty(optString)) {
                    return false;
                }
                cursor = this.st.query("click_event", ix.st, "time > ? AND ad_id = ? AND req_id = ?", new String[]{String.valueOf(System.currentTimeMillis() - 1209600000), String.valueOf(j), optString}, null, null, null, null);
                boolean z = cursor.getCount() > 0;
                cursor.close();
                return z;
            } catch (Exception e) {
                ax.st(e);
                if (cursor != null) {
                    cursor.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public void st(long j, String str) {
        String optString;
        SQLiteDatabase sQLiteDatabase = this.st;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            optString = new JSONObject(str).optString("req_id");
        } catch (Exception e) {
            ax.st(e);
        }
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("ad_id", Long.valueOf(j));
        contentValues.put("req_id", optString);
        contentValues.put(CrashHianalyticsData.TIME, Long.valueOf(System.currentTimeMillis()));
        this.st.insert("click_event", null, contentValues);
        l(j, str);
    }
}
