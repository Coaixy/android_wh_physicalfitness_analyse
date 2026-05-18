package com.kwad.components.ad.reward;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.br;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p {

    public static class a {
        private String errorMsg;
        private boolean tQ;

        public a(String str) {
            JSONObject jSONObject;
            this.errorMsg = "-";
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                th.printStackTrace();
                this.tQ = false;
                this.errorMsg = "数据解析失败";
                jSONObject = null;
            }
            parseJson(jSONObject);
        }

        private void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject != null) {
                this.tQ = jSONObject.optBoolean("isValid");
                this.errorMsg = jSONObject.toString();
            }
        }

        public final boolean isValid() {
            return this.tQ;
        }
    }

    public static void b(final AdTemplate adTemplate, AdInfo adInfo) {
        final String bW = com.kwad.sdk.core.response.b.a.bW(adInfo);
        com.kwad.sdk.core.d.c.d("ServerCallbackHandle", "handleRewardVerify callbackUrl: " + bW);
        if (br.isNullString(bW)) {
            return;
        }
        com.kwad.sdk.utils.i.execute(new Runnable() { // from class: com.kwad.components.ad.reward.p.1
            private void J(String str) {
                com.kwad.components.core.p.a.vK().h(adTemplate, 1, str);
            }

            private void hF() {
                com.kwad.components.core.p.a.vK().h(adTemplate, 0, "success");
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    com.kwad.sdk.core.network.c doGet = com.kwad.sdk.g.EF().doGet(bW, null);
                    if (doGet == null) {
                        J("Network Error: url invalid");
                        return;
                    }
                    if (doGet.code != 200) {
                        J("Network Error: " + doGet.aSk);
                    } else {
                        a aVar = new a(doGet.aSk);
                        if (aVar.isValid()) {
                            hF();
                        } else {
                            J(aVar.errorMsg);
                        }
                    }
                } catch (Throwable th) {
                    J("Request Error: " + th.getMessage());
                }
            }
        });
    }
}
