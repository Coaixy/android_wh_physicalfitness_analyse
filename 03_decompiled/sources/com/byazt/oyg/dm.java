package com.byazt.oyg;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.socialize.common.SocializeConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 838, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends st {
    public String ax;
    public String e;
    public String ek;
    public String f;
    public String g;
    public String iy;
    public int q;
    public long sl;
    public String t;

    private JSONObject sl() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_key", this.ax);
        jSONObject.put("refer_page_key", this.t);
        jSONObject.put("is_back", this.q);
        jSONObject.put("duration", this.sl);
        jSONObject.put(ArticleInfo.PAGE_TITLE, this.ek);
        jSONObject.put("refer_page_title", this.e);
        jSONObject.put("page_path", this.iy);
        jSONObject.put("referrer_page_path", this.f);
        return jSONObject;
    }

    @Override // com.byazt.oyg.st
    public String dm() {
        return this.ax + ", " + this.sl;
    }

    @Override // com.byazt.oyg.st
    public st ix(@NonNull JSONObject jSONObject) {
        super.ix(jSONObject);
        this.ax = jSONObject.optString("page_key", null);
        this.t = jSONObject.optString("refer_page_key", null);
        this.sl = jSONObject.optLong("duration", 0L);
        this.q = jSONObject.optInt("is_back", 0);
        this.ek = jSONObject.optString(ArticleInfo.PAGE_TITLE, null);
        this.e = jSONObject.optString("refer_page_title", null);
        this.iy = jSONObject.optString("page_path", null);
        this.f = jSONObject.optString("referrer_page_path", null);
        return this;
    }

    @Override // com.byazt.oyg.st
    @NonNull
    public String k() {
        return "page";
    }

    public boolean m() {
        return this.sl == -1;
    }

    @Override // com.byazt.oyg.st
    public List<String> st() {
        List<String> st = super.st();
        ArrayList arrayList = new ArrayList(st.size());
        arrayList.addAll(st);
        arrayList.addAll(Arrays.asList("page_key", "varchar", "refer_page_key", "varchar", "duration", "integer", "is_back", "integer", "last_session", "varchar", ArticleInfo.PAGE_TITLE, "varchar", "refer_page_title", "varchar", "page_path", "varchar", "referrer_page_path", "varchar"));
        return arrayList;
    }

    public boolean v() {
        return this.ax.contains(":");
    }

    @Override // com.byazt.oyg.st
    public int st(@NonNull Cursor cursor) {
        int st = super.st(cursor);
        this.ax = cursor.getString(st);
        this.t = cursor.getString(st + 1);
        this.sl = cursor.getLong(st + 2);
        this.q = cursor.getInt(st + 3);
        this.g = cursor.getString(st + 4);
        this.ek = cursor.getString(st + 5);
        this.e = cursor.getString(st + 6);
        int i = st + 8;
        this.iy = cursor.getString(st + 7);
        int i2 = st + 9;
        this.f = cursor.getString(i);
        return i2;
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
        jSONObject.put("event", "bav2b_page");
        jSONObject.put("is_bav", 1);
        jSONObject.put("params", sl());
        jSONObject.put("datetime", this.v);
        return jSONObject;
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull ContentValues contentValues) {
        super.st(contentValues);
        contentValues.put("page_key", this.ax);
        contentValues.put("refer_page_key", this.t);
        contentValues.put("duration", Long.valueOf(this.sl));
        contentValues.put("is_back", Integer.valueOf(this.q));
        contentValues.put("last_session", this.g);
        contentValues.put(ArticleInfo.PAGE_TITLE, this.ek);
        contentValues.put("refer_page_title", this.e);
        contentValues.put("page_path", this.iy);
        contentValues.put("referrer_page_path", this.f);
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull JSONObject jSONObject) throws JSONException {
        super.st(jSONObject);
        jSONObject.put("page_key", this.ax);
        jSONObject.put("refer_page_key", this.t);
        jSONObject.put("duration", this.sl);
        jSONObject.put("is_back", this.q);
        jSONObject.put(ArticleInfo.PAGE_TITLE, this.ek);
        jSONObject.put("refer_page_title", this.e);
        jSONObject.put("page_path", this.iy);
        jSONObject.put("referrer_page_path", this.f);
    }
}
