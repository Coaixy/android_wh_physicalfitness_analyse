package com.byazt.tmb;

import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 168})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class wy {
    public String ix;
    public List<com.byazt.ij.ix> l = new ArrayList();
    public String st;

    public wy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.st = jSONObject.optString("id");
        this.ix = jSONObject.optString("url");
        l();
    }

    private void l() {
        String st = st(this.st);
        if (!TextUtils.isEmpty(st)) {
            ix(st);
            return;
        }
        com.byazt.rf.l l = com.byazt.xn.eb.st().ix().l();
        if (l == null || TextUtils.isEmpty(this.ix)) {
            return;
        }
        l.st(this.ix);
        l.st(new com.byazt.ng.st() { // from class: com.byazt.tmb.wy.1
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                if (ixVar != null) {
                    try {
                        if (!ixVar.lg() || ixVar.eb() == null) {
                            return;
                        }
                        com.byazt.yk.l st2 = com.byazt.hv.ix.st();
                        String eb = ixVar.eb();
                        st2.put(wy.this.st, eb);
                        wy.this.ix(eb);
                    } catch (Exception unused) {
                    }
                }
            }
        });
    }

    public List<com.byazt.ij.ix> ix() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("pattern");
            for (int i = 0; i < jSONArray.length(); i++) {
                this.l.add(new com.byazt.ij.ix(jSONArray.getJSONObject(i)));
            }
        } catch (Exception unused) {
        }
    }

    public String st() {
        return this.st;
    }

    private String st(String str) {
        com.byazt.yk.l st;
        if (TextUtils.isEmpty(str) || (st = com.byazt.hv.ix.st()) == null) {
            return null;
        }
        return st.get(str, "");
    }

    public wy(String str, JSONArray jSONArray) {
        this.st = str;
        st(jSONArray);
    }

    private void st(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                this.l.add(new com.byazt.ij.ix(jSONArray.getJSONObject(i)));
            } catch (Exception unused) {
                return;
            }
        }
    }
}
