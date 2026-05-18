package com.byazt.su;

import android.text.TextUtils;
import com.byazt.uj.re;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1031, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public boolean dm;
    public final String eb;
    public final List<re> ix = new ArrayList();
    public final boolean k;
    public String l;
    public String mi;
    public final String re;
    public final int st;

    public ix(JSONObject jSONObject, l lVar) {
        int i = 0;
        this.st = jSONObject.optInt("dislike_control", 0);
        this.k = jSONObject.optBoolean("close_on_dislike", false);
        String st = lVar != null ? lVar.st() : "";
        this.dm = lVar != null ? lVar.eb() : false;
        JSONArray optJSONArray = jSONObject.optJSONArray("filter_words");
        if (optJSONArray != null) {
            boolean z = false;
            while (i < optJSONArray.length()) {
                l st2 = l.st(optJSONArray.optJSONObject(i));
                st2.ix(this.dm);
                if (this.dm) {
                    String st3 = st2.st();
                    if (!"8:1".equals(st3)) {
                        if ("99:1".equals(st3)) {
                        }
                    }
                    i++;
                }
                if (st2.re()) {
                    this.ix.add(st2);
                    if (!z) {
                        z = TextUtils.equals(st2.st(), st);
                    }
                }
                i++;
            }
            i = z ? 1 : 0;
        }
        if (lVar != null && i == 0) {
            this.ix.add(lVar);
        }
        this.eb = jSONObject.optString("ad_id");
        this.re = jSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
    }

    public String dm() {
        return this.mi;
    }

    public String eb() {
        return this.re;
    }

    public boolean ix() {
        return this.dm;
    }

    public String k() {
        return this.eb;
    }

    public String l() {
        return this.l;
    }

    public boolean lg() {
        return this.k;
    }

    public JSONArray mi() {
        JSONObject dm;
        JSONArray jSONArray = new JSONArray();
        List<re> list = this.ix;
        if (list != null) {
            for (re reVar : list) {
                if ((reVar instanceof l) && (dm = ((l) reVar).dm()) != null) {
                    jSONArray.put(dm);
                }
            }
        }
        return jSONArray;
    }

    public boolean re() {
        return this.st == 1;
    }

    public void st(JSONObject jSONObject) throws JSONException {
        jSONObject.put("dislike_control", this.st);
        jSONObject.put("filter_words", mi());
        jSONObject.put("close_on_dislike", lg());
    }

    public void ix(String str) {
        this.mi = str;
    }

    public List<re> st() {
        return this.ix;
    }

    public void st(String str) {
        this.l = str;
    }
}
