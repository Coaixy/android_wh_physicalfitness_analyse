package com.byazt.oyg;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.common.SocializeConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 838, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb extends st {
    public boolean ax;
    public String sl;
    public String t;

    public eb(String str, boolean z, String str2) {
        this.t = str;
        this.ax = z;
        this.sl = str2;
        this.m = 0;
    }

    @Override // com.byazt.oyg.st
    public String dm() {
        return this.t;
    }

    @Override // com.byazt.oyg.st
    public JSONObject ix() throws JSONException {
        JSONObject jSONObject = new JSONObject();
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
        jSONObject.put("event", this.t);
        if (this.ax) {
            jSONObject.put("is_bav", 1);
        }
        if (!TextUtils.isEmpty(this.sl)) {
            jSONObject.put("params", new JSONObject(this.sl));
        }
        jSONObject.put("datetime", this.v);
        if (!TextUtils.isEmpty(this.dm)) {
            jSONObject.put("ab_sdk_version", this.dm);
        }
        return jSONObject;
    }

    @Override // com.byazt.oyg.st
    @NonNull
    public String k() {
        return "eventv3";
    }

    @Override // com.byazt.oyg.st
    public String lg() {
        return this.sl;
    }

    @Override // com.byazt.oyg.st
    public List<String> st() {
        List<String> st = super.st();
        ArrayList arrayList = new ArrayList(st.size());
        arrayList.addAll(st);
        arrayList.addAll(Arrays.asList("event", "varchar", "params", "varchar", "is_bav", "integer"));
        return arrayList;
    }

    @Override // com.byazt.oyg.st
    public int st(@NonNull Cursor cursor) {
        int st = super.st(cursor);
        this.t = cursor.getString(st);
        int i = st + 2;
        this.sl = cursor.getString(st + 1);
        int i2 = st + 3;
        this.ax = cursor.getInt(i) == 1;
        return i2;
    }

    public eb(String str, boolean z, String str2, int i) {
        this.t = str;
        this.ax = z;
        this.sl = str2;
        this.m = i;
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull ContentValues contentValues) {
        super.st(contentValues);
        contentValues.put("event", this.t);
        contentValues.put("params", this.sl);
        contentValues.put("is_bav", Integer.valueOf(this.ax ? 1 : 0));
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull JSONObject jSONObject) throws JSONException {
        super.st(jSONObject);
        jSONObject.put("event", this.t);
        jSONObject.put("params", this.sl);
        jSONObject.put("is_bav", this.ax);
    }

    @Override // com.byazt.oyg.st
    public st ix(@NonNull JSONObject jSONObject) {
        super.ix(jSONObject);
        this.t = jSONObject.optString("event", null);
        this.sl = jSONObject.optString("params", null);
        this.ax = jSONObject.optBoolean("is_bav", false);
        return this;
    }
}
