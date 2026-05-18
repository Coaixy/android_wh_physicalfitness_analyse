package com.byazt.on;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public String ix;
    public com.byazt.su.l k;
    public String l;
    public boolean st;

    public static k st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return st(new JSONObject(str));
        } catch (JSONException e) {
            ax.ix("OncallUploadConfig", "parse failed:".concat(String.valueOf(e)));
            return null;
        }
    }

    public com.byazt.su.l eb() {
        return this.k;
    }

    public boolean ix() {
        return this.st;
    }

    public String k() {
        return this.l;
    }

    public String l() {
        return this.ix;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("enable", Boolean.valueOf(this.st));
            jSONObject.putOpt("upload_api", this.ix);
            jSONObject.putOpt("alert_text", this.l);
            com.byazt.su.l lVar = this.k;
            if (lVar != null) {
                jSONObject.putOpt("filter_word", lVar.dm());
            }
        } catch (JSONException e) {
            ax.ix("OncallUploadConfig", e);
        }
        return jSONObject.toString();
    }

    public static k st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        k kVar = new k();
        kVar.st = jSONObject.optBoolean("enable");
        kVar.ix = jSONObject.optString("upload_api");
        kVar.l = jSONObject.optString("alert_text");
        JSONObject optJSONObject = jSONObject.optJSONObject("filter_word");
        if (optJSONObject != null) {
            com.byazt.su.l st = com.byazt.su.l.st(optJSONObject);
            if (st != null) {
                if (TextUtils.isEmpty(st.st())) {
                    st.st("99:1");
                }
                if (TextUtils.isEmpty(st.ix())) {
                    st.ix("素材反馈");
                }
                st.ix(false);
            }
            kVar.k = st;
        }
        return kVar;
    }

    public static com.byazt.su.l st() {
        k hu = jf.ix().hu();
        if (hu == null || TextUtils.isEmpty(hu.ix)) {
            return null;
        }
        if (jf.ix().jj()) {
            com.byazt.su.l lVar = new com.byazt.su.l();
            lVar.st("99:1");
            lVar.ix(true);
            lVar.ix("其他问题");
            return lVar;
        }
        return hu.eb();
    }
}
