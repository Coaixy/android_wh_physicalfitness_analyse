package com.huawei.hms.ads;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.openalliance.ad.beans.inner.AdEventReport;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.MaterialClickInfo;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class bm extends bl {
    private static final String Z = "JsbReportClickEvent";

    public bm() {
        super(ak.n);
    }

    @Override // com.huawei.hms.ads.ah, com.huawei.hms.ads.ae
    public void execute(final Context context, final String str, final RemoteCallResultCallback<String> remoteCallResultCallback) {
        fh.Code(Z, "start");
        final AdEventReport adEventReport = (AdEventReport) com.huawei.openalliance.ad.utils.ad.Code(str, AdEventReport.class, new Class[0]);
        final JSONObject jSONObject = new JSONObject(str);
        Code(context, str, true, new ad() { // from class: com.huawei.hms.ads.bm.1
            @Override // com.huawei.hms.ads.ad
            public void Code(AdContentData adContentData) {
                int i;
                int i2;
                int i3;
                String str2;
                String str3;
                int i4;
                if (adContentData == null) {
                    fh.V(bm.Z, "ad not exist");
                    i = 3002;
                } else if (bm.this.Code(adContentData)) {
                    adContentData.Code(bm.this.S(jSONObject.optString(com.huawei.openalliance.ad.constant.ba.aX)));
                    AdEventReport adEventReport2 = adEventReport;
                    boolean z = false;
                    String str4 = com.huawei.openalliance.ad.constant.v.f5777a;
                    if (adEventReport2 != null) {
                        int h = adEventReport2.h();
                        i3 = adEventReport.i();
                        if (!TextUtils.isEmpty(adEventReport.j())) {
                            str4 = adEventReport.j();
                        }
                        int intValue = adEventReport.a() != null ? adEventReport.a().intValue() : 13;
                        str3 = adEventReport.p();
                        i2 = intValue;
                        str2 = str4;
                        i4 = h;
                    } else {
                        i2 = 13;
                        i3 = 0;
                        str2 = com.huawei.openalliance.ad.constant.v.f5777a;
                        str3 = null;
                        i4 = 0;
                    }
                    MaterialClickInfo C = bm.this.C(str);
                    if (C.D() == null && C.L() == null) {
                        z = true;
                    }
                    if (13 == i2 && z) {
                        C.B((Integer) 1);
                    }
                    Context context2 = context;
                    jk.Code(context2, adContentData, str3, i4, i3, str2, i2, com.huawei.openalliance.ad.utils.b.Code(context2), C);
                    i = 1000;
                } else {
                    fh.V(bm.Z, "ad is not in whitelist");
                    i = 3004;
                }
                ah.Code(remoteCallResultCallback, bm.this.Code, i, null, true);
            }
        });
    }
}
