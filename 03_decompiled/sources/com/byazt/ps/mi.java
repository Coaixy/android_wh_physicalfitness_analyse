package com.byazt.ps;

import android.app.Activity;
import com.byazt.hd.ax;
import com.byazt.ps.ix;
import com.byazt.tmb.gh;
import com.byazt.tmb.zw;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 79, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends st {
    public mi(Activity activity, zw zwVar, gh ghVar) {
        super(activity, zwVar, ghVar);
    }

    @Override // com.byazt.ps.st, com.byazt.ps.ix
    public ix.st ix(m mVar) {
        return l(mVar);
    }

    @Override // com.byazt.ps.ix
    public int mi() {
        return 4;
    }

    @Override // com.byazt.ps.ix
    public boolean re() {
        return this.re;
    }

    @Override // com.byazt.ps.ix
    public String st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("alert_title", "参与互动可以领取福利");
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject.toString();
    }
}
