package com.byazt.cr;

import com.byazt.ax.mi;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 174, 1477})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class gu extends com.byazt.se.eb<JSONObject, JSONObject> {
    public mi.st st;

    public gu(mi.st stVar) {
        this.st = stVar;
    }

    public JSONObject l() {
        return new JSONObject();
    }

    public static void st(com.byazt.se.iy iyVar, mi.st stVar) {
        iyVar.st("UgenDownloadDialogInteraction", (com.byazt.se.eb<?, ?>) new gu(stVar));
    }

    @Override // com.byazt.se.eb
    public JSONObject st(JSONObject jSONObject, com.byazt.se.re reVar) throws Exception {
        st(jSONObject);
        return l();
    }

    private void st(JSONObject jSONObject) {
        if (jSONObject == null || this.st == null) {
            return;
        }
        int optInt = jSONObject.optInt("InteractionType");
        if (optInt == 1) {
            this.st.l(null);
            return;
        }
        if (optInt == 2) {
            this.st.st(null);
            return;
        }
        if (optInt == 3) {
            this.st.st();
        } else if (optInt == 4) {
            this.st.ix(null);
        } else {
            if (optInt != 5) {
                return;
            }
            this.st.k(null);
        }
    }
}
