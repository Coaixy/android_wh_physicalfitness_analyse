package com.byazt.oyg;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.huawei.openalliance.ad.constant.x;
import com.umeng.socialize.common.SocializeConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 838, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    public String ax;
    public long e;
    public String ek;
    public long iy;
    public String sl;
    public String t;

    @Override // com.byazt.oyg.st
    public String dm() {
        return this.t + ", " + this.ax;
    }

    @Override // com.byazt.oyg.st
    public st ix(@NonNull JSONObject jSONObject) {
        super.ix(jSONObject);
        this.l = jSONObject.optLong("tea_event_index", 0L);
        this.sl = jSONObject.optString(x.cy, null);
        this.t = jSONObject.optString("tag", null);
        this.e = jSONObject.optLong("value", 0L);
        this.iy = jSONObject.optLong("ext_value", 0L);
        this.ek = jSONObject.optString("params", null);
        this.ax = jSONObject.optString("label", null);
        return this;
    }

    @Override // com.byazt.oyg.st
    @NonNull
    public String k() {
        return "event";
    }

    @Override // com.byazt.oyg.st
    public String lg() {
        return this.ek;
    }

    @Override // com.byazt.oyg.st
    public List<String> st() {
        List<String> st = super.st();
        ArrayList arrayList = new ArrayList(st.size());
        arrayList.addAll(st);
        arrayList.addAll(Arrays.asList(x.cy, "varchar", "tag", "varchar", "value", "integer", "ext_value", "integer", "params", "varchar", "label", "varchar"));
        return arrayList;
    }

    @Override // com.byazt.oyg.st
    public int st(@NonNull Cursor cursor) {
        int st = super.st(cursor);
        this.sl = cursor.getString(st);
        this.t = cursor.getString(st + 1);
        this.e = cursor.getLong(st + 2);
        this.iy = cursor.getLong(st + 3);
        int i = st + 5;
        this.ek = cursor.getString(st + 4);
        int i2 = st + 6;
        this.ax = cursor.getString(i);
        return i2;
    }

    @Override // com.byazt.oyg.st
    public JSONObject ix() throws JSONException {
        JSONObject jSONObject = !TextUtils.isEmpty(this.ek) ? new JSONObject(this.ek) : null;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("local_time_ms", this.ix);
        jSONObject.put("tea_event_index", this.l);
        jSONObject.put("session_id", this.k);
        long j = this.eb;
        if (j > 0) {
            jSONObject.put(SocializeConstants.TENCENT_UID, j);
        }
        jSONObject.put("user_unique_id", TextUtils.isEmpty(this.re) ? JSONObject.NULL : this.re);
        if (!TextUtils.isEmpty(this.mi)) {
            jSONObject.put("ssid", this.mi);
        }
        jSONObject.put(x.cy, this.sl);
        jSONObject.put("tag", this.t);
        jSONObject.put("value", this.e);
        jSONObject.put("ext_value", this.iy);
        jSONObject.put("label", this.ax);
        jSONObject.put("datetime", this.v);
        if (!TextUtils.isEmpty(this.dm)) {
            jSONObject.put("ab_sdk_version", this.dm);
        }
        return jSONObject;
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull ContentValues contentValues) {
        super.st(contentValues);
        contentValues.put(x.cy, this.sl);
        contentValues.put("tag", this.t);
        contentValues.put("value", Long.valueOf(this.e));
        contentValues.put("ext_value", Long.valueOf(this.iy));
        contentValues.put("params", this.ek);
        contentValues.put("label", this.ax);
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull JSONObject jSONObject) throws JSONException {
        super.st(jSONObject);
        jSONObject.put("tea_event_index", this.l);
        jSONObject.put(x.cy, this.sl);
        jSONObject.put("tag", this.t);
        jSONObject.put("value", this.e);
        jSONObject.put("ext_value", this.iy);
        jSONObject.put("params", this.ek);
        jSONObject.put("label", this.ax);
    }
}
