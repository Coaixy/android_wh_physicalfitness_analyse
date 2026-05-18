package com.byazt.oyg;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.oeb.m;
import com.umeng.socialize.common.SocializeConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 838, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends st {
    public String ax;
    public int ek = 0;
    public long sl;
    public long t;

    @Override // com.byazt.oyg.st
    public String dm() {
        return String.valueOf(this.sl);
    }

    @Override // com.byazt.oyg.st
    public JSONObject ix() throws JSONException {
        re reVar;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("local_time_ms", this.ix);
        jSONObject.put("tea_event_index", this.l);
        jSONObject.put("session_id", this.k);
        jSONObject.put("stop_timestamp", this.t / 1000);
        jSONObject.put("duration", this.sl / 1000);
        jSONObject.put("datetime", this.v);
        long j = this.eb;
        if (j > 0) {
            jSONObject.put(SocializeConstants.TENCENT_UID, j);
        }
        jSONObject.put("user_unique_id", TextUtils.isEmpty(this.re) ? JSONObject.NULL : this.re);
        if (!TextUtils.isEmpty(this.mi)) {
            jSONObject.put("ssid", this.mi);
        }
        if (!TextUtils.isEmpty(this.dm)) {
            jSONObject.put("ab_sdk_version", this.dm);
        }
        if (!TextUtils.isEmpty(this.ax)) {
            jSONObject.put("uuid_changed", true);
            if (!TextUtils.equals(this.ax, this.k)) {
                jSONObject.put("original_session_id", this.ax);
            }
        }
        if (this.ek == 0 && (reVar = (re) ix.ix.get("launch")) != null && !reVar.g) {
            this.ek = 6;
        }
        jSONObject.put("launch_from", this.ek);
        return jSONObject;
    }

    @Override // com.byazt.oyg.st
    @NonNull
    public String k() {
        return "terminate";
    }

    @Override // com.byazt.oyg.st
    public List<String> st() {
        return null;
    }

    @Override // com.byazt.oyg.st
    public int st(@NonNull Cursor cursor) {
        m.ix((Throwable) null);
        return 0;
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull ContentValues contentValues) {
        m.ix((Throwable) null);
    }

    @Override // com.byazt.oyg.st
    public void st(@NonNull JSONObject jSONObject) {
        m.ix((Throwable) null);
    }

    @Override // com.byazt.oyg.st
    public st ix(@NonNull JSONObject jSONObject) {
        m.ix((Throwable) null);
        return this;
    }
}
