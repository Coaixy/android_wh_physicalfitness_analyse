package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class bt extends bl {
    private static final String Z = "JsbReportPlayTimeEvent";

    public bt() {
        super(ak.l);
    }

    @Override // com.huawei.hms.ads.ah, com.huawei.hms.ads.ae
    public void execute(final Context context, String str, final RemoteCallResultCallback<String> remoteCallResultCallback) {
        fh.Code(Z, "start");
        final long optLong = new JSONObject(str).optLong(com.huawei.openalliance.ad.constant.ba.bc, 0L);
        Code(context, str, new ad() { // from class: com.huawei.hms.ads.bt.1
            @Override // com.huawei.hms.ads.ad
            public void Code(AdContentData adContentData) {
                adContentData.B(optLong);
                jk.V(context, adContentData, com.huawei.openalliance.ad.constant.aj.h);
                bt.this.V(remoteCallResultCallback, true);
            }
        });
    }
}
