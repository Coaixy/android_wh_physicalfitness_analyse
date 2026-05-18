package com.byazt.oyg;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.oeb.m;
import com.umeng.socialize.common.SocializeConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 838, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends st {

    @NonNull
    public String sl;

    @NonNull
    public String t;

    public k(@NonNull String str, @NonNull JSONObject jSONObject) {
        this.t = str;
        this.sl = jSONObject.toString();
        this.m = 0;
    }

    @Override // com.byazt.oyg.st
    public String dm() {
        return "param:" + this.sl + " logType:" + this.t;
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
        jSONObject.put("log_type", this.t);
        try {
            JSONObject jSONObject2 = new JSONObject(this.sl);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject2.get(next);
                if (jSONObject.opt(next) != null) {
                    m.ix("misc事件存在重复的key", null);
                }
                jSONObject.put(next, obj);
            }
        } catch (Exception e) {
            m.l("解析 event misc 失败", e);
        }
        return jSONObject;
    }

    @Override // com.byazt.oyg.st
    @NonNull
    public String k() {
        return "event_misc";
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
        arrayList.addAll(Arrays.asList("params", "varchar", "log_type", "varchar"));
        return arrayList;
    }

    @Override // com.byazt.oyg.st
    public int st(@NonNull Cursor cursor) {
        int st = super.st(cursor);
        int i = st + 1;
        this.sl = cursor.getString(st);
        int i2 = st + 2;
        this.t = cursor.getString(i);
        return i2;
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull ContentValues contentValues) {
        super.st(contentValues);
        contentValues.put("params", this.sl);
        contentValues.put("log_type", this.t);
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull JSONObject jSONObject) throws JSONException {
        super.st(jSONObject);
        jSONObject.put("params", this.sl);
        jSONObject.put("log_type", this.t);
    }

    @Override // com.byazt.oyg.st
    public st ix(@NonNull JSONObject jSONObject) {
        super.ix(jSONObject);
        this.sl = jSONObject.optString("params", null);
        this.t = jSONObject.optString("log_type", null);
        return this;
    }
}
