package com.byazt.gk;

import android.annotation.SuppressLint;
import android.content.Context;
import com.umeng.analytics.pro.bm;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, 71})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class t extends l {
    public final Context eb;

    public t(Context context) {
        super(true, true);
        this.eb = context;
    }

    @Override // com.byazt.gk.l
    @SuppressLint({"MissingPermission"})
    public boolean st(JSONObject jSONObject) throws JSONException {
        lg.st(jSONObject, bm.Q, com.byazt.oeb.eb.st(this.eb));
        return true;
    }
}
