package com.byazt.lds;

import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.ie.ix;
import com.byazt.nf.mi;
import com.byazt.nf.sl;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1267, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final int st;

    public st(int i) {
        this.st = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        mi.st(new lg("csj-plugin-check") { // from class: com.byazt.lds.st.2
            @Override // java.lang.Runnable
            public void run() {
                if (st.this.ix() == 5) {
                    ix.st();
                }
            }
        });
    }

    public void eb() {
        JSONObject vc = jf.ix().vc();
        if (vc == null) {
            return;
        }
        try {
            st(vc, "com.byted.live.lite", 4, true);
            st(vc, "com.byted.csj.ext", 8, true);
            st(vc, "com.byted.mixed", 0, true);
            st(vc, "com.byted.pangle", 0, false);
        } catch (Throwable th) {
            ax.ix("onReceiveServerStatus", th);
        }
    }

    public int ix() {
        return st(4);
    }

    public int k() {
        return 2;
    }

    public int l() {
        return st(8);
    }

    public String toString() {
        return String.valueOf(this.st);
    }

    public int st(int i) {
        int i2 = this.st >> i;
        int i3 = i2 & 7;
        return i3 == 0 ? k() : ((i2 & 8) >> 3) == 1 ? -i3 : i3;
    }

    public st(int i, boolean z) {
        this.st = i;
        com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.lds.st.1
            @Override // java.lang.Runnable
            public void run() {
                st.this.re();
            }
        }, 5000L);
    }

    public int st() {
        return st(0);
    }

    public int st(String str) {
        if ("com.byted.live.lite".equals(str)) {
            if (jf.ix().eo()) {
                return ix();
            }
            return 4;
        }
        if ("com.byted.csj.ext".equals(str)) {
            return l();
        }
        if ("com.byted.pangle".equals(str)) {
            return st();
        }
        return k();
    }

    private void st(JSONObject jSONObject, String str, int i, boolean z) {
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            return;
        }
        int optInt = optJSONObject.optInt(CommonConstant.ReqAccessTokenParam.STATE_LABEL, 2);
        if (optInt == 5) {
            int ix = sl.ix(str);
            int l = sl.l(str);
            int k = sl.k(str);
            if (z || l > k) {
                String optString = optJSONObject.optString("api_rule", ContainerUtils.KEY_VALUE_DELIMITER);
                String optString2 = optJSONObject.optString("plugin_rule", ContainerUtils.KEY_VALUE_DELIMITER);
                int optInt2 = optJSONObject.optInt("api_v", 0);
                int optInt3 = optJSONObject.optInt("plugin_v", 0);
                if (st(ix, optInt2, optString) && st(l, optInt3, optString2)) {
                    sl.st(str);
                    return;
                }
                return;
            }
            return;
        }
        if (optInt == -1 && st(i) == 5 && sl.l(str) > sl.k(str)) {
            sl.st(str);
        }
    }

    private boolean st(int i, int i2, String str) {
        str.hashCode();
        switch (str) {
            case "<":
                return i < i2;
            case "=":
            case "==":
                return i == i2;
            case ">":
                return i > i2;
            case "<=":
                return i <= i2;
            case ">=":
                return i >= i2;
            default:
                return false;
        }
    }
}
