package com.byazt.cui;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.byazt.cui.st;
import com.byazt.hd.ax;
import com.byazt.lx.m;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 155, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l extends st {
    public String dm;

    public l(com.byazt.zm.st stVar, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        super(stVar, str, str2, jSONObject, str3, str4);
        this.dm = "inspect_data";
    }

    public JSONObject eb() {
        int i;
        JSONArray optJSONArray;
        try {
            i = this.st.ix().get();
            optJSONArray = this.re.optJSONArray(this.dm);
        } catch (Exception e) {
            ax.st(e);
        }
        if (optJSONArray == null) {
            return null;
        }
        int length = optJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = optJSONArray.getJSONObject(i2);
            int optInt = jSONObject.optInt("jump_number", -1);
            if (optInt != -1 && optInt == i) {
                return jSONObject;
            }
        }
        return null;
    }

    @Override // com.byazt.cui.st
    public void ix(Context context, String str, com.byazt.zm.ix ixVar, WebResourceResponse webResourceResponse, m mVar, Map<String, Object> map) {
    }

    public void k() {
        JSONObject jSONObject = this.re;
        if (jSONObject == null) {
            return;
        }
        com.byazt.vl.ax.st().l(jSONObject.toString(), this.re.optString("req_id"));
    }

    @Override // com.byazt.cui.st
    public void l() {
        this.st.st(new Runnable() { // from class: com.byazt.cui.l.1
            @Override // java.lang.Runnable
            public void run() {
                l.this.k();
            }
        });
    }

    @Override // com.byazt.cui.st
    public void st(Context context, String str, com.byazt.zm.ix ixVar, WebResourceResponse webResourceResponse, m mVar, Map<String, Object> map) {
    }

    @Override // com.byazt.cui.st
    public void st(String str, String str2) {
    }

    @Override // com.byazt.cui.st
    public void st(JSONObject jSONObject, String str, m mVar, String str2, String str3, Map<String, String> map, Map<String, Object> map2) {
    }

    @Override // com.byazt.cui.st
    public boolean st(WebView webView) {
        return true;
    }

    @Override // com.byazt.cui.st
    public boolean st(m mVar) {
        return true;
    }

    @Override // com.byazt.cui.st
    public void st() {
        try {
            this.re.putOpt("req_id", this.l);
            this.re.put(this.dm, new JSONArray());
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.cui.st
    public void st(String str) {
        int i = this.st.ix().get();
        JSONArray optJSONArray = this.re.optJSONArray(this.dm);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("jump_number", i);
            jSONObject.put("jump_url", str);
            optJSONArray.put(jSONObject);
            this.re.put("inspect_data", optJSONArray);
        } catch (Exception e) {
            ax.st(e);
        }
    }

    @Override // com.byazt.cui.st
    public void st(com.byazt.zm.ix ixVar, WebResourceResponse webResourceResponse, m mVar, st.InterfaceC0142st interfaceC0142st) {
        Uri st = ixVar.st();
        if (st != null) {
            try {
                String uri = st.toString();
                String str = "unknown";
                if (mVar != null && mVar.ix() != null) {
                    str = mVar.ix().trim().toLowerCase();
                }
                JSONObject eb = eb();
                if (eb == null) {
                    ax.k("weblp", "error pageCountJson is null");
                } else {
                    JSONArray optJSONArray = eb.optJSONArray(str);
                    if (optJSONArray == null) {
                        optJSONArray = new JSONArray();
                    }
                    optJSONArray.put(uri);
                    eb.putOpt(str, optJSONArray);
                }
            } catch (Exception e) {
                ax.st(e);
                ax.l("weblp", "error", e);
            }
        }
        interfaceC0142st.st(false, null);
    }
}
