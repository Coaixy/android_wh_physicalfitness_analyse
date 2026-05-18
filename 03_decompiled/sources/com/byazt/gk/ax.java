package com.byazt.gk;

import android.content.Context;
import com.hihonor.adsdk.base.g.j.e.a;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, TbsListener.ErrorCode.DEXOAT_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ax extends l {
    public final Context eb;
    public final dm re;

    public ax(Context context, dm dmVar) {
        super(true, false);
        this.eb = context;
        this.re = dmVar;
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException, SecurityException {
        Map<String, String> st = com.byazt.wax.mi.st(this.eb, this.re.eb());
        if (st == null) {
            return !com.byazt.un.st.ix;
        }
        jSONObject.put(a.hnadsw, new JSONObject(st));
        return true;
    }
}
