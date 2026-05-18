package com.huawei.hms.ads;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.ads.jsb.inner.data.JsbCallBackData;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.RewardItem;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ey extends ah {

    public static class a implements com.huawei.openalliance.ad.inter.listeners.g {
        RewardItem Code;
        private RemoteCallResultCallback<String> I;
        private String V;

        public a(RemoteCallResultCallback<String> remoteCallResultCallback, String str, RewardItem rewardItem) {
            this.Code = rewardItem;
            this.I = remoteCallResultCallback;
            this.V = str;
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.g
        public void B() {
            ah.Code(this.I, this.V, 1000, new JsbCallBackData(this.Code, false, ai.Z));
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.g
        public void Code() {
            ah.Code(this.I, this.V, 1000, new JsbCallBackData(null, false, ai.I));
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.g
        public void I() {
            ah.Code(this.I, this.V, 1000, new JsbCallBackData(null, false, ai.S));
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.g
        public void V() {
            ah.Code(this.I, this.V, 1000, new JsbCallBackData(null, false, ai.C));
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.g
        public void Z() {
            ah.Code(this.I, this.V, 1000, new JsbCallBackData(null, false, ai.V));
        }

        @Override // com.huawei.openalliance.ad.inter.listeners.g
        public void Code(int i, int i2) {
            ah.Code(this.I, this.V, 1000, new JsbCallBackData(null, false, ai.B));
        }
    }

    public ey() {
        super(ak.j);
    }

    @Override // com.huawei.hms.ads.ah, com.huawei.hms.ads.ae
    public void execute(final Context context, final String str, final RemoteCallResultCallback<String> remoteCallResultCallback) {
        Code(context, str, true, new ad() { // from class: com.huawei.hms.ads.ey.1
            @Override // com.huawei.hms.ads.ad
            public void Code(AdContentData adContentData) {
                if (adContentData == null) {
                    fh.V("JsbStartRewardAdActivity", "adContentData is null, start activity failed");
                    ah.Code(remoteCallResultCallback, ey.this.Code, 3002, null, true);
                    return;
                }
                com.huawei.openalliance.ad.inter.data.q qVar = new com.huawei.openalliance.ad.inter.data.q(adContentData);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String optString = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.u);
                    String optString2 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.r);
                    boolean optBoolean = jSONObject.optBoolean("muted", true);
                    boolean optBoolean2 = jSONObject.optBoolean(com.huawei.openalliance.ad.constant.ba.aA, true);
                    int optInt = jSONObject.optInt("audioFocusType", 1);
                    if (!TextUtils.isEmpty(optString)) {
                        qVar.Code(optString);
                    }
                    if (!TextUtils.isEmpty(optString2)) {
                        qVar.V(optString2);
                    }
                    if (optInt == 1 || optInt == 2 || optInt == 0) {
                        qVar.Code(optInt);
                    }
                    qVar.Code(optBoolean);
                    qVar.V(optBoolean2);
                    qVar.a_(true);
                } catch (Throwable unused) {
                    fh.I("JsbStartRewardAdActivity", "content parse error");
                }
                qVar.Code(ey.this.Code(context), new a(remoteCallResultCallback, ey.this.Code, qVar.S()));
                ey.this.V(remoteCallResultCallback, false);
            }
        });
    }
}
