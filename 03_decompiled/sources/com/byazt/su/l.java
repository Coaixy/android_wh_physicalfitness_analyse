package com.byazt.su;

import android.text.TextUtils;
import com.byazt.uj.re;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1031, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends re {
    public boolean eb;
    public String ix;
    public List<re> k;
    public boolean l;
    public String st;

    public l(String str, String str2) {
        super(null);
        this.st = str;
        this.ix = str2;
    }

    public JSONObject dm() {
        try {
            if (!re()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", st());
            jSONObject.put("name", ix());
            jSONObject.put("is_selected", l());
            jSONObject.put("new_ui", this.eb);
            if (mi()) {
                JSONArray jSONArray = new JSONArray();
                for (re reVar : k()) {
                    if (reVar instanceof l) {
                        jSONArray.put(((l) reVar).dm());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("options", jSONArray);
                }
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean eb() {
        return this.eb;
    }

    @Override // com.byazt.uj.re
    public String ix() {
        return this.ix;
    }

    @Override // com.byazt.uj.re
    public List<re> k() {
        return this.k;
    }

    @Override // com.byazt.uj.re
    public boolean l() {
        return this.l;
    }

    @Override // com.byazt.uj.re
    public boolean mi() {
        List<re> list = this.k;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.byazt.uj.re
    public boolean re() {
        return (TextUtils.isEmpty(this.st) || TextUtils.isEmpty(this.ix)) ? false : true;
    }

    @Override // com.byazt.uj.re
    public String st() {
        return this.st;
    }

    public void ix(String str) {
        this.ix = str;
    }

    public void st(String str) {
        this.st = str;
    }

    public void ix(boolean z) {
        this.eb = z;
    }

    @Override // com.byazt.uj.re
    public void st(boolean z) {
        this.l = z;
    }

    public l() {
        super(null);
    }

    @Override // com.byazt.uj.re
    public void st(re reVar) {
        if (reVar == null) {
            return;
        }
        if (this.k == null) {
            this.k = new ArrayList();
        }
        this.k.add(reVar);
    }

    public static l st(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            l lVar = new l();
            lVar.st(jSONObject.optString("id"));
            lVar.ix(jSONObject.optString("name"));
            lVar.st(jSONObject.optBoolean("is_selected"));
            JSONArray optJSONArray = jSONObject.optJSONArray("options");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    l st = st(optJSONArray.optJSONObject(i));
                    if (st != null && st.re()) {
                        lVar.st(st);
                    }
                }
            }
            return lVar;
        } catch (Throwable unused) {
            return null;
        }
    }
}
