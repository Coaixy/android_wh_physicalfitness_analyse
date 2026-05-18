package com.byazt.ps;

import android.app.Activity;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ps.ix;
import com.byazt.tmb.dw;
import com.byazt.tmb.gh;
import com.byazt.tmb.zw;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 79, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class lg extends st {
    public String iy;

    public lg(Activity activity, zw zwVar, gh ghVar) {
        super(activity, zwVar, ghVar);
        dw tv2 = this.mi.tv();
        if (tv2 != null) {
            this.iy = tv2.st();
        }
    }

    @Override // com.byazt.ps.st, com.byazt.ps.ix
    public ix.st ix(m mVar) {
        return l(mVar);
    }

    @Override // com.byazt.ps.ix
    public int mi() {
        return 5;
    }

    @Override // com.byazt.ps.ix
    public boolean re() {
        String str = this.iy;
        return (str == null || str.equals("0") || TextUtils.isEmpty(this.iy)) ? false : true;
    }

    @Override // com.byazt.ps.ix
    public String st() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("red_pack_amount", this.iy);
            boolean z = false;
            try {
                if (Double.parseDouble(this.iy) != 0.0d) {
                    z = true;
                }
            } catch (NumberFormatException unused) {
            }
            jSONObject.put("is_display_unit", z);
        } catch (JSONException e) {
            ax.st(e);
        }
        return jSONObject.toString();
    }
}
