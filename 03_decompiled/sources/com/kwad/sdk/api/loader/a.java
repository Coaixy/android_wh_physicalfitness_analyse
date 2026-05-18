package com.kwad.sdk.api.loader;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.umeng.analytics.pro.bm;
import java.io.File;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class a {

    /* renamed from: com.kwad.sdk.api.loader.a$a, reason: collision with other inner class name */
    public static class C0772a {
        int aGQ;
        String aGR;
        transient File aGS;
        long interval;
        String md5;
        String sdkVersion;

        public final boolean Hw() {
            return this.aGQ == 1;
        }

        public final boolean Hx() {
            return this.aGQ == -1;
        }

        public final void parseJson(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.aGQ = jSONObject.optInt("dynamicType");
            this.aGR = jSONObject.optString("dynamicUrl");
            this.md5 = jSONObject.optString("md5");
            this.interval = jSONObject.optLong(bm.aY);
            this.sdkVersion = jSONObject.optString("sdkVersion");
        }

        public final String toString() {
            return "Data{dynamicType=" + this.aGQ + ", dynamicUrl='" + this.aGR + "', md5='" + this.md5 + "', interval=" + this.interval + ", sdkVersion='" + this.sdkVersion + "', downloadFile=" + this.aGS + '}';
        }
    }

    public static class b {
        C0772a aGT;
        String errorMsg;
        long result;

        public final boolean isLegal() {
            return this.result == 1 && this.aGT != null;
        }

        public final void parseJson(JSONObject jSONObject) {
            this.result = jSONObject.optLong("result");
            this.errorMsg = jSONObject.optString(MediationConstant.KEY_ERROR_MSG);
            C0772a c0772a = new C0772a();
            this.aGT = c0772a;
            c0772a.parseJson(jSONObject.optJSONObject("data"));
        }

        public final String toString() {
            return "UpdateData{result=" + this.result + ", errorMsg='" + this.errorMsg + "', data=" + this.aGT + '}';
        }
    }
}
