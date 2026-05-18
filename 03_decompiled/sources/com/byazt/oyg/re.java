package com.byazt.oyg;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.byazt.oeb.m;
import com.cdo.oaps.ad.OapsKey;
import com.umeng.socialize.common.SocializeConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 838, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re extends st {
    public boolean ax;
    public int e;
    public String ek;
    public String f;
    public boolean g;
    public String iy;
    public boolean q;
    public int sl;
    public String t;

    public re(boolean z) {
        this.g = z;
    }

    @Override // com.byazt.oyg.st
    public String dm() {
        return this.ax ? OapsKey.KEY_BG : "fg";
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
        boolean z = this.ax;
        if (z) {
            jSONObject.put("is_background", z);
        }
        jSONObject.put("datetime", this.v);
        if (!TextUtils.isEmpty(this.dm)) {
            jSONObject.put("ab_sdk_version", this.dm);
        }
        if (!TextUtils.isEmpty(this.ek)) {
            jSONObject.put("uuid_changed", true);
            jSONObject.put("original_session_id", this.ek);
        }
        if (this.e == 1) {
            jSONObject.put("$is_first_time", "true");
        }
        jSONObject.put("$resume_from_background", !this.g);
        jSONObject.put("is_background", !this.g);
        return jSONObject;
    }

    @Override // com.byazt.oyg.st
    @NonNull
    public String k() {
        return "launch";
    }

    @Override // com.byazt.oyg.st
    public List<String> st() {
        List<String> st = super.st();
        ArrayList arrayList = new ArrayList(st.size());
        arrayList.addAll(st);
        arrayList.addAll(Arrays.asList("ver_name", "varchar", "ver_code", "integer", "last_session", "varchar", "is_first_time", "integer", ArticleInfo.PAGE_TITLE, "varchar", "page_key", "varchar", "resume_from_background", "integer"));
        return arrayList;
    }

    @Override // com.byazt.oyg.st
    public int st(@NonNull Cursor cursor) {
        int st = super.st(cursor);
        this.t = cursor.getString(st);
        this.sl = cursor.getInt(st + 1);
        this.ek = cursor.getString(st + 2);
        this.e = cursor.getInt(st + 3);
        this.iy = cursor.getString(st + 4);
        int i = st + 6;
        this.f = cursor.getString(st + 5);
        int i2 = st + 7;
        this.q = cursor.getInt(i) == 0;
        return i2;
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull ContentValues contentValues) {
        super.st(contentValues);
        contentValues.put("ver_name", this.t);
        contentValues.put("ver_code", Integer.valueOf(this.sl));
        contentValues.put("last_session", this.ek);
        contentValues.put("is_first_time", Integer.valueOf(this.e));
        contentValues.put(ArticleInfo.PAGE_TITLE, this.iy);
        contentValues.put("page_key", this.f);
        contentValues.put("resume_from_background", Integer.valueOf(this.q ? 1 : 0));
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
