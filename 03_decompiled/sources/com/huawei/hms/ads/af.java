package com.huawei.hms.ads;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.openalliance.ad.beans.metadata.MetaData;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.MaterialClickInfo;
import com.huawei.openalliance.ad.inter.data.VideoInfo;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class af extends ah {
    private static final String Z = "JsbAdClick";

    public af() {
        super(ak.C);
    }

    @Override // com.huawei.hms.ads.ah, com.huawei.hms.ads.ae
    public void execute(final Context context, final String str, final RemoteCallResultCallback<String> remoteCallResultCallback) {
        fh.Code(Z, "start");
        final JSONObject jSONObject = new JSONObject(str);
        final int optInt = jSONObject.optInt("adType", -1);
        Code(context, str, true, new ad() { // from class: com.huawei.hms.ads.af.1
            @Override // com.huawei.hms.ads.ad
            public void Code(AdContentData adContentData) {
                int i;
                if (adContentData != null) {
                    MetaData S = adContentData.S();
                    if (S != null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("appId", S.b());
                        hashMap.put(kk.V, S.a());
                        if (optInt == 3 && adContentData.t() != null) {
                            VideoInfo videoInfo = new VideoInfo(adContentData.t());
                            hashMap.put(com.huawei.openalliance.ad.constant.bf.m, adContentData.D());
                            hashMap.put(com.huawei.openalliance.ad.constant.bf.p, String.valueOf(adContentData.J()));
                            hashMap.put(com.huawei.openalliance.ad.constant.bf.s, adContentData.H() ? "true" : "false");
                            hashMap.put(com.huawei.openalliance.ad.constant.bf.r, videoInfo.a());
                        }
                        String optString = jSONObject.optString("type");
                        if (!TextUtils.isEmpty(optString)) {
                            fh.V(af.Z, "got action type: %s", optString);
                            bz.Code(str, adContentData);
                        }
                        kr Code = ks.Code(af.this.Code(context), adContentData, hashMap);
                        if (!Code.Code()) {
                            fh.Code(af.Z, "fail open land page");
                            i = 3003;
                        } else if (af.this.Code(adContentData)) {
                            MaterialClickInfo C = af.this.C(str);
                            Integer B = af.this.B(str);
                            boolean z = C.D() == null && C.L() == null;
                            if (B != null && 13 == B.intValue() && z) {
                                C.B((Integer) 1);
                            }
                            adContentData.Code(af.this.S(jSONObject.optString(com.huawei.openalliance.ad.constant.ba.aX)));
                            af.this.Code(Code, context, adContentData, C, B);
                        } else {
                            fh.V(af.Z, "ad is not in whitelist");
                            i = 3004;
                        }
                    }
                    i = 1000;
                } else {
                    fh.Code(af.Z, "ad not exist");
                    i = 3002;
                }
                ah.Code(remoteCallResultCallback, af.this.Code, i, null, true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Code(kr krVar, Context context, AdContentData adContentData, MaterialClickInfo materialClickInfo, Integer num) {
        int intValue = num == null ? 12 : num.intValue();
        fh.V(Z, "source = %s", Integer.valueOf(intValue));
        jk.Code(context, adContentData, (String) null, 0, 0, krVar.Z(), intValue, com.huawei.openalliance.ad.utils.b.Code(context), materialClickInfo);
    }
}
