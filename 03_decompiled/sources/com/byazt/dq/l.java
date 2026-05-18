package com.byazt.dq;

import com.byazt.zt.st;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 225, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l implements com.byazt.zt.st {

    @com.byazt.od.st(st = {0, 1, 225, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st implements st.InterfaceC0352st {
        public String ix;
        public com.byazt.fb.st st;

        private st(String str) {
            this.ix = str;
            this.st = com.byazt.fb.st.st(str);
        }

        public static st st(String str) {
            return new st(str);
        }

        @Override // com.byazt.zt.st.InterfaceC0352st
        public Object st(JSONObject jSONObject) {
            com.byazt.fb.st stVar = this.st;
            if (stVar == null) {
                return this.ix;
            }
            Object st = stVar.st(jSONObject);
            if (st instanceof String) {
                return st;
            }
            if (st instanceof com.byazt.wi.st) {
                return String.valueOf(e.st((com.byazt.wi.st) st));
            }
            if (st == null || !st.getClass().isArray()) {
                return String.valueOf(st);
            }
            try {
                return new JSONArray(st).toString();
            } catch (JSONException unused) {
                return String.valueOf(st);
            }
        }
    }

    @Override // com.byazt.zt.st
    public st.InterfaceC0352st st(String str) {
        return st.st(str);
    }
}
