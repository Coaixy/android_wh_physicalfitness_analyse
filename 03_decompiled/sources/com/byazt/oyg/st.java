package com.byazt.oyg;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.util.f;
import com.byazt.oeb.m;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.umeng.socialize.common.SocializeConstants;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 838, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st implements Cloneable {
    public static final SimpleDateFormat sl = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    public String dm;
    public long eb;
    public long ix;
    public String k;
    public long l;
    public int lg;
    public int m;
    public String mi;
    public String re;
    public long st;
    public String v;

    public st() {
        st(0L);
    }

    public static String ix(long j) {
        return sl.format(new Date(j));
    }

    public String dm() {
        return "sid:" + this.k;
    }

    @NonNull
    public final JSONObject eb() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("k_cls", k());
            st(jSONObject);
        } catch (JSONException e) {
            m.ix(e);
        }
        return jSONObject;
    }

    public abstract JSONObject ix() throws JSONException;

    @NonNull
    public abstract String k();

    public final String l() {
        List<String> st = st();
        if (st == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("create table if not exists ");
        sb.append(k());
        sb.append("(");
        for (int i = 0; i < st.size(); i += 2) {
            sb.append(st.get(i));
            sb.append(PPSLabelView.Code);
            sb.append(st.get(i + 1));
            sb.append(",");
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(")");
        return sb.toString();
    }

    public String lg() {
        return null;
    }

    /* renamed from: mi, reason: merged with bridge method [inline-methods] */
    public st clone() {
        try {
            return (st) super.clone();
        } catch (CloneNotSupportedException e) {
            m.ix(e);
            return null;
        }
    }

    @NonNull
    public final JSONObject re() {
        try {
            this.v = ix(this.ix);
            return ix();
        } catch (JSONException e) {
            m.ix(e);
            return null;
        }
    }

    public void st(long j) {
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        this.ix = j;
    }

    @NonNull
    public String toString() {
        String k = k();
        if (!getClass().getSimpleName().equalsIgnoreCase(k)) {
            k = k + ", " + getClass().getSimpleName();
        }
        String str = this.k;
        String str2 = "-";
        if (str != null) {
            int indexOf = str.indexOf("-");
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
            str2 = str;
        }
        return "{" + k + ", " + dm() + ", " + str2 + ", " + this.ix + f.d;
    }

    public st ix(@NonNull JSONObject jSONObject) {
        this.ix = jSONObject.optLong("local_time_ms", 0L);
        this.st = 0L;
        this.l = 0L;
        this.lg = 0;
        this.eb = 0L;
        this.k = null;
        this.re = null;
        this.mi = null;
        this.dm = null;
        return this;
    }

    public List<String> st() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", "integer", "tea_event_index", "integer", "nt", "integer", SocializeConstants.TENCENT_UID, "integer", "session_id", "varchar", "user_unique_id", "varchar", "ssid", "varchar", "ab_sdk_version", "varchar", "event_type", "integer");
    }

    public int st(@NonNull Cursor cursor) {
        this.st = cursor.getLong(0);
        this.ix = cursor.getLong(1);
        this.l = cursor.getLong(2);
        this.lg = cursor.getInt(3);
        this.eb = cursor.getLong(4);
        this.k = cursor.getString(5);
        this.re = cursor.getString(6);
        this.mi = cursor.getString(7);
        this.dm = cursor.getString(8);
        this.m = cursor.getInt(9);
        return 10;
    }

    public final ContentValues ix(@Nullable ContentValues contentValues) {
        if (contentValues == null) {
            contentValues = new ContentValues();
        } else {
            contentValues.clear();
        }
        st(contentValues);
        return contentValues;
    }

    public void st(@NonNull ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.ix));
        contentValues.put("tea_event_index", Long.valueOf(this.l));
        contentValues.put("nt", Integer.valueOf(this.lg));
        contentValues.put(SocializeConstants.TENCENT_UID, Long.valueOf(this.eb));
        contentValues.put("session_id", this.k);
        contentValues.put("user_unique_id", this.re);
        contentValues.put("ssid", this.mi);
        contentValues.put("ab_sdk_version", this.dm);
        contentValues.put("event_type", Integer.valueOf(this.m));
    }

    public void st(@NonNull JSONObject jSONObject) throws JSONException {
        jSONObject.put("local_time_ms", this.ix);
    }

    public static st st(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return ix.ix.get(jSONObject.optString("k_cls", "")).clone().ix(jSONObject);
        } catch (Throwable th) {
            m.ix(th);
            return null;
        }
    }
}
