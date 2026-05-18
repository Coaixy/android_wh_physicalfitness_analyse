package com.byazt.ps;

import android.app.Activity;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ps.ix;
import com.byazt.tmb.gh;
import com.byazt.tmb.s;
import com.byazt.tmb.zw;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 79, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v extends st {
    public v(Activity activity, zw zwVar, gh ghVar) {
        super(activity, zwVar, ghVar);
    }

    @Override // com.byazt.ps.st, com.byazt.ps.ix
    public ix.st ix(m mVar) {
        return l(mVar);
    }

    @Override // com.byazt.ps.ix
    public int mi() {
        return 2;
    }

    @Override // com.byazt.ps.ix
    public boolean re() {
        if (s.l(this.mi)) {
            return (Integer.parseInt(this.sl) == 0 || TextUtils.isEmpty(this.sl) || TextUtils.isEmpty(this.v)) ? false : true;
        }
        return false;
    }

    @Override // com.byazt.ps.ix
    public String st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("alert_title", "继续观看 " + this.st + "s 可获得奖励");
            jSONObject.put("number", this.sl);
            jSONObject.put("number_unit", this.v);
            jSONObject.put("remain_time", this.st);
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject.toString();
    }
}
