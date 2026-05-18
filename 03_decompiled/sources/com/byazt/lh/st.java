package com.byazt.lh;

import android.content.Context;
import android.text.TextUtils;
import com.byakv.z.TTEncryptUtils;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2367, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st extends com.byazt.os.st {
    public st(Context context, JSONObject jSONObject) {
        super(context, jSONObject);
    }

    @Override // com.byazt.os.st
    public String ix() {
        JSONArray optJSONArray = this.k.optJSONArray("path");
        if (optJSONArray == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < optJSONArray.length(); i++) {
            try {
                String string = optJSONArray.getString(i);
                jSONObject.put(string, st(string));
            } catch (Exception e) {
                if (e.getCause() != null) {
                    this.l = e.getCause().getMessage();
                } else {
                    this.l = e.getMessage();
                }
            }
        }
        return jSONObject.toString();
    }

    @Override // com.byazt.os.st
    public String l() {
        return "d_a0";
    }

    public String st(String str) {
        try {
            String dA0Result = TTEncryptUtils.getDA0Result(str);
            if (com.byazt.ae.st.ix()) {
                com.byazt.ae.st.st("__kite", "p：" + str + " r:" + dA0Result);
            }
            return !TextUtils.isEmpty(dA0Result) ? dA0Result : "";
        } catch (Exception unused) {
            return "";
        }
    }
}
