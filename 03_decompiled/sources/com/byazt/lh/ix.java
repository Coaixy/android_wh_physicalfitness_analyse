package com.byazt.lh;

import android.content.Context;
import com.byakv.z.TTEncryptUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 2367, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends com.byazt.os.st {
    public ix(Context context, JSONObject jSONObject) {
        super(context, jSONObject);
    }

    @Override // com.byazt.os.st
    public String ix() {
        JSONArray optJSONArray = this.k.optJSONArray("path");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return "";
        }
        int length = optJSONArray.length();
        String[] strArr = new String[length];
        for (int i = 0; i < optJSONArray.length(); i++) {
            try {
                strArr[i] = optJSONArray.getString(i);
            } catch (JSONException e) {
                com.byazt.ae.st.ix("__kite" + l() + "jsonArray parse error " + e.getMessage());
            }
        }
        if (com.byazt.ae.st.ix()) {
            com.byazt.ae.st.st("__kite" + l() + " plist size: " + length);
        }
        try {
            return st(strArr);
        } catch (Exception e2) {
            if (e2.getCause() != null) {
                this.l = e2.getCause().getMessage();
            } else {
                this.l = e2.getMessage();
            }
            return "";
        }
    }

    @Override // com.byazt.os.st
    public String l() {
        return "d_i0";
    }

    public String st(String[] strArr) {
        try {
            int[] dI0Result = TTEncryptUtils.getDI0Result(strArr);
            if (dI0Result == null || dI0Result.length <= 0) {
                return "";
            }
            JSONObject jSONObject = new JSONObject();
            for (int i = 0; i < dI0Result.length; i++) {
                jSONObject.put(strArr[i], dI0Result[i]);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
