package com.byazt.gk;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends l {
    public final Context eb;
    public final dm re;

    public st(Context context, dm dmVar) {
        super(true, false);
        this.eb = context;
        this.re = dmVar;
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException, SecurityException {
        if (!TextUtils.isEmpty(this.re.ut())) {
            jSONObject.put("ab_client", this.re.ut());
        }
        if (!TextUtils.isEmpty(this.re.g())) {
            if (com.byazt.oeb.m.ix) {
                com.byazt.oeb.m.st("init config has abversion:" + this.re.g(), null);
            }
            jSONObject.put("ab_version", this.re.g());
        }
        if (!TextUtils.isEmpty(this.re.by())) {
            jSONObject.put("ab_group", this.re.by());
        }
        if (TextUtils.isEmpty(this.re.j())) {
            return true;
        }
        jSONObject.put("ab_feature", this.re.j());
        return true;
    }
}
