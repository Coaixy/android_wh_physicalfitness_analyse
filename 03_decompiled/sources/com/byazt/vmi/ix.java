package com.byazt.vmi;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1186, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static volatile ix st;
    public List<st> ix = new CopyOnWriteArrayList();

    @com.byazt.od.st(st = {0, 1, 1186, 29})
    public static class st {
        public JSONObject ix;
        public k st;

        public st(k kVar, JSONObject jSONObject) {
            this.st = kVar;
            this.ix = jSONObject;
        }

        public JSONObject ix() {
            return com.byazt.vmi.st.st(this.st, this.ix);
        }

        public k st() {
            return this.st;
        }
    }

    private ix() {
    }

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new ix();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public List<st> ix() {
        return this.ix;
    }

    public void l() {
        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 清空埋点辅助模块");
        List<st> list = this.ix;
        if (list != null) {
            list.clear();
        }
    }

    public void st(k kVar, JSONObject jSONObject) {
        com.byazt.orw.ix.st("TTMediationSDK", "--==-- 保存到埋点辅助模块");
        this.ix.add(new st(kVar, jSONObject));
    }
}
