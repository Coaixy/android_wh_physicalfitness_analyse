package com.byazt.iv;

import android.util.Pair;
import com.obs.services.internal.utils.Mimetypes;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 1477})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class gu extends com.byazt.rf.eb {
    public gu(com.byazt.lx.sl slVar) {
        super(slVar);
    }

    public void ix(JSONObject jSONObject, String str) {
        if (com.byazt.hv.jf.ix().zr()) {
            st(jSONObject, str);
        } else {
            l(com.byazt.hd.st.st(jSONObject).toString());
        }
    }

    public void l(JSONObject jSONObject, String str) {
        if (com.byazt.hv.jf.ix().mj()) {
            st(jSONObject, str);
        } else {
            l(com.byazt.hd.st.st(jSONObject).toString());
        }
    }

    public void st(JSONObject jSONObject, String str) {
        Pair<Integer, ?> pair;
        Object obj;
        try {
            pair = com.byazt.eb.re.st().st(jSONObject.toString(), str);
        } catch (Throwable th) {
            com.byazt.hd.ax.l(th.getMessage());
            pair = null;
        }
        if (pair == null || (obj = pair.first) == null) {
            l(com.byazt.hd.st.st(jSONObject).toString());
        } else {
            if (((Integer) obj).intValue() != 4) {
                st((JSONObject) pair.second);
                return;
            }
            st(Mimetypes.MIMETYPE_OCTET_STREAM, (byte[]) pair.second);
            st(true);
            ix("x-pglcypher", String.valueOf(pair.first));
        }
    }
}
