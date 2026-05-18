package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class an extends ah {
    private static final String Z = "JsbFeedbackClose";

    public an() {
        super(ak.G);
    }

    @Override // com.huawei.hms.ads.ah, com.huawei.hms.ads.ae
    public void execute(final Context context, String str, final RemoteCallResultCallback<String> remoteCallResultCallback) {
        if (fh.Code()) {
            fh.Code(Z, "start");
        }
        final String optString = new JSONObject(str).optString(com.huawei.openalliance.ad.constant.ba.aW, "3");
        Code(context, str, new ad() { // from class: com.huawei.hms.ads.an.1
            @Override // com.huawei.hms.ads.ad
            public void Code(AdContentData adContentData) {
                int i;
                if (adContentData != null) {
                    dd.Code(context, adContentData, optString);
                    i = 1000;
                } else {
                    fh.Code(an.Z, "ad not exist");
                    i = 3002;
                }
                ah.Code(remoteCallResultCallback, an.this.Code, i, null, true);
            }
        });
    }
}
