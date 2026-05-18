package com.byazt.cr;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Nullable;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends com.byazt.se.eb<JSONObject, JSONObject> {
    public Context ix;
    public String st;

    public st(String str, Context context) {
        this.st = str;
        this.ix = context;
    }

    public static void st(com.byazt.se.iy iyVar, Context context) {
        iyVar.st("closeView", (com.byazt.se.eb<?, ?>) new st("closeView", context));
    }

    @Override // com.byazt.se.eb
    @Nullable
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        String str = this.st;
        str.hashCode();
        if (str.equals("closeView")) {
            Context context = this.ix;
            if (context != null) {
                ((Activity) context).finish();
                jSONObject2.put("success", true);
            } else {
                jSONObject2.put("success", false);
            }
        }
        return jSONObject2;
    }
}
