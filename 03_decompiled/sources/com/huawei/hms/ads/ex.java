package com.huawei.hms.ads;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.ads.inter.listeners.IInterstitialAdStatusListener;
import com.huawei.hms.ads.jsb.inner.data.JsbCallBackData;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ex extends ah {

    public static class a implements IInterstitialAdStatusListener {
        private String Code;
        private RemoteCallResultCallback<String> V;

        public a(RemoteCallResultCallback<String> remoteCallResultCallback, String str) {
            this.V = remoteCallResultCallback;
            this.Code = str;
        }

        @Override // com.huawei.hms.ads.inter.listeners.IInterstitialAdStatusListener
        public void onAdClicked() {
            ah.Code(this.V, this.Code, 1000, new JsbCallBackData(null, false, ai.b));
        }

        @Override // com.huawei.hms.ads.inter.listeners.IInterstitialAdStatusListener
        public void onAdClosed() {
            ah.Code(this.V, this.Code, 1000, new JsbCallBackData(null, false, ai.F));
        }

        @Override // com.huawei.hms.ads.inter.listeners.IInterstitialAdStatusListener
        public void onAdCompleted() {
            ah.Code(this.V, this.Code, 1000, new JsbCallBackData(null, false, ai.f5329a));
        }

        @Override // com.huawei.hms.ads.inter.listeners.IInterstitialAdStatusListener
        public void onAdError(int i, int i2) {
            ah.Code(this.V, this.Code, 1000, new JsbCallBackData(null, false, ai.L));
        }

        @Override // com.huawei.hms.ads.inter.listeners.IInterstitialAdStatusListener
        public void onAdShown() {
            ah.Code(this.V, this.Code, 1000, new JsbCallBackData(null, false, ai.D));
        }

        @Override // com.huawei.hms.ads.inter.listeners.IInterstitialAdStatusListener
        public void onLeftApp() {
        }

        @Override // com.huawei.hms.ads.inter.listeners.IInterstitialAdStatusListener
        public void onRewarded() {
        }
    }

    public ex() {
        super(ak.k);
    }

    @Override // com.huawei.hms.ads.ah, com.huawei.hms.ads.ae
    public void execute(final Context context, final String str, final RemoteCallResultCallback<String> remoteCallResultCallback) {
        Code(context, str, true, new ad() { // from class: com.huawei.hms.ads.ex.1
            @Override // com.huawei.hms.ads.ad
            public void Code(AdContentData adContentData) {
                if (adContentData == null) {
                    ah.Code(remoteCallResultCallback, ex.this.Code, 3002, null, true);
                    fh.Code("JsbStartInterstitialAdActivity", "adContentData is null, start activity failed");
                    return;
                }
                com.huawei.hms.ads.inter.data.a aVar = new com.huawei.hms.ads.inter.data.a(adContentData);
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String optString = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.u);
                    String optString2 = jSONObject.optString(com.huawei.openalliance.ad.constant.ba.r);
                    boolean optBoolean = jSONObject.optBoolean("muted", true);
                    boolean optBoolean2 = jSONObject.optBoolean(com.huawei.openalliance.ad.constant.ba.aC, true);
                    if (!TextUtils.isEmpty(optString)) {
                        aVar.Code(optString);
                    }
                    if (!TextUtils.isEmpty(optString2)) {
                        aVar.V(optString2);
                    }
                    aVar.Code(optBoolean);
                    aVar.setMobileDataAlertSwitch(optBoolean2);
                    aVar.V(true);
                } catch (Throwable unused) {
                    fh.I("JsbStartInterstitialAdActivity", "content parse error");
                }
                aVar.show(ex.this.Code(context), new a(remoteCallResultCallback, ex.this.Code));
                ex.this.V(remoteCallResultCallback, false);
            }
        });
    }
}
