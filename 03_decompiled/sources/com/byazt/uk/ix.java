package com.byazt.uk;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public int ix;
    public boolean k;
    public int l;
    public int st;

    public int ix() {
        return this.ix;
    }

    public boolean k() {
        return this.k;
    }

    public int l() {
        return this.l;
    }

    public int st() {
        return this.st;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("expire_days", ix());
            jSONObject.put("log_level", st());
            jSONObject.put("max_size", l());
            jSONObject.put("is_open", k());
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject.toString();
    }

    public void ix(int i) {
        this.ix = i;
    }

    public void l(int i) {
        this.l = i;
    }

    public void st(int i) {
        this.st = i;
    }

    public static ix st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return st(new JSONObject(str));
        } catch (JSONException e) {
            ax.ix("CLogConfig", "parse failed:".concat(String.valueOf(e)));
            return null;
        }
    }

    public static ix st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ix ixVar = new ix();
        ixVar.ix(jSONObject.optInt("expire_days"));
        ixVar.st(jSONObject.optInt("log_level"));
        ixVar.l(jSONObject.optInt("max_size"));
        ixVar.st(jSONObject.optBoolean("is_open"));
        return ixVar;
    }

    public void st(boolean z) {
        this.k = z;
    }
}
