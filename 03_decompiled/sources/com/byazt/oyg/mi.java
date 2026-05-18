package com.byazt.oyg;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.byazt.oeb.m;
import com.byazt.oyg.ix;
import com.igexin.c.a.c.a.d;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 838, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends st {
    public int ax;
    public long e;
    public JSONArray ek;
    public long f;
    public JSONArray g;
    public JSONArray i;
    public JSONArray iy;
    public long jf;
    public lg p;
    public re q;
    public byte[] sl;
    public int t;
    public JSONObject x;

    @Override // com.byazt.oyg.st
    public String dm() {
        return String.valueOf(this.st);
    }

    @Override // com.byazt.oyg.st
    public JSONObject ix() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put("header", this.x);
        jSONObject.put("time_sync", com.byazt.co.st.st);
        jSONObject.put("local_time", System.currentTimeMillis() / 1000);
        if (this.q != null) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.q.re());
            jSONObject.put("launch", jSONArray);
        }
        lg lgVar = this.p;
        int i = 0;
        if (lgVar != null) {
            JSONObject re = lgVar.re();
            JSONArray jSONArray2 = this.i;
            int length = jSONArray2 != null ? jSONArray2.length() : 0;
            JSONArray jSONArray3 = new JSONArray();
            int i2 = 0;
            long j = 0;
            while (i2 < length) {
                JSONArray jSONArray4 = new JSONArray();
                JSONObject jSONObject2 = new JSONObject(this.i.optString(i2));
                JSONObject jSONObject3 = new JSONObject(jSONObject2.optString("params"));
                jSONArray4.put(i, jSONObject3.optString("page_key", ""));
                jSONArray4.put(1, (jSONObject3.optInt("duration", i) + 999) / 1000);
                jSONArray3.put(jSONArray4);
                int i3 = length;
                long optLong = jSONObject2.optLong("local_time_ms", 0L);
                if (optLong > j) {
                    re.put("$page_title", jSONObject3.optString(ArticleInfo.PAGE_TITLE, ""));
                    re.put("$page_key", jSONObject3.optString("page_key", ""));
                    j = optLong;
                }
                i2++;
                length = i3;
                i = 0;
            }
            if (length > 0) {
                re.put("activites", jSONArray3);
            }
            JSONArray jSONArray5 = new JSONArray();
            jSONArray5.put(re);
            jSONObject.put("terminate", jSONArray5);
        }
        JSONArray jSONArray6 = this.ek;
        int length2 = jSONArray6 != null ? jSONArray6.length() : 0;
        if (length2 > 0) {
            jSONObject.put("event", this.ek);
        }
        JSONArray jSONArray7 = this.i;
        int length3 = jSONArray7 != null ? jSONArray7.length() : 0;
        JSONArray jSONArray8 = this.iy;
        int length4 = jSONArray8 != null ? jSONArray8.length() : 0;
        if (length4 > 0) {
            jSONObject.put("event_v3", this.iy);
        }
        JSONArray jSONArray9 = this.g;
        int length5 = jSONArray9 != null ? jSONArray9.length() : 0;
        if (length5 > 0) {
            jSONObject.put(d.d, this.g);
        }
        StringBuilder sb = new StringBuilder("pack {");
        sb.append("ts:");
        sb.append(this.ix);
        sb.append(", la:");
        Object obj = this.q;
        if (obj == null) {
            obj = "0";
        }
        sb.append(obj);
        sb.append(", te:");
        lg lgVar2 = this.p;
        sb.append(lgVar2 != null ? lgVar2 : "0");
        sb.append(", p:");
        sb.append(length3);
        sb.append(", v1:");
        sb.append(length2);
        sb.append(", v3:");
        sb.append(length4);
        sb.append(", m:");
        sb.append(length5);
        m.st(sb.toString());
        return jSONObject;
    }

    @Override // com.byazt.oyg.st
    @NonNull
    public String k() {
        return "pack";
    }

    public byte[] m() {
        this.sl = null;
        try {
            byte[] st = com.byazt.oeb.l.st(re().toString());
            this.sl = st;
            return st;
        } catch (OutOfMemoryError e) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            while (true) {
                ix.C0244ix[] c0244ixArr = ix.l;
                if (i >= c0244ixArr.length) {
                    throw new RuntimeException(sb.toString(), e);
                }
                ix.C0244ix c0244ix = c0244ixArr[i];
                if (c0244ix != null) {
                    sb.append(c0244ix.toString());
                    sb.append(";");
                }
                i++;
            }
        }
    }

    public void st(JSONObject jSONObject, re reVar, lg lgVar, JSONArray jSONArray, JSONArray[] jSONArrayArr, long[] jArr, int i) {
        st(0L);
        this.x = jSONObject;
        this.q = reVar;
        this.p = lgVar;
        this.i = jSONArray;
        this.ek = jSONArrayArr[0];
        this.e = jArr[0];
        this.iy = jSONArrayArr[1];
        this.f = jArr[1];
        this.g = jSONArrayArr[2];
        this.jf = jArr[2];
        this.m = i;
    }

    @Override // com.byazt.oyg.st
    public List<String> st() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "_data", "blob", "_fail", "integer", "event_type", "integer");
    }

    @Override // com.byazt.oyg.st
    public int st(@NonNull Cursor cursor) {
        this.st = cursor.getLong(0);
        this.ix = cursor.getLong(1);
        this.sl = cursor.getBlob(2);
        this.t = cursor.getInt(3);
        this.m = cursor.getInt(4);
        this.k = "";
        this.x = null;
        this.q = null;
        this.p = null;
        this.i = null;
        this.ek = null;
        this.iy = null;
        this.g = null;
        return 5;
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.ix));
        contentValues.put("_data", m());
        contentValues.put("event_type", Integer.valueOf(this.m));
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull JSONObject jSONObject) {
        m.ix((Throwable) null);
    }

    @Override // com.byazt.oyg.st
    public st ix(@NonNull JSONObject jSONObject) {
        m.ix((Throwable) null);
        return null;
    }
}
