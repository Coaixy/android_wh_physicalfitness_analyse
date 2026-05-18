package com.huawei.hms.ads;

import android.content.Context;
import com.iab.omid.library.huawei.adsession.AdSessionContext;
import com.iab.omid.library.huawei.adsession.Partner;
import com.iab.omid.library.huawei.adsession.VerificationScriptResource;
import java.io.IOException;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class hh implements hn {
    private static final String Code = "AdSessionContextWrapper";
    private static boolean I = hc.Code(hc.i);
    private static final String V = "Huawei";
    private Context Z;

    public hh(Context context) {
        this.Z = context;
    }

    public AdSessionContext Code(hq hqVar, String str) {
        String str2;
        if (!hc.Code(hc.p) || !hc.Code(hc.q) || !hc.Code(hc.i)) {
            fh.I(Code, "createNativeAdSessionContext, not available ");
            return null;
        }
        List<VerificationScriptResource> V2 = hqVar.V();
        if (V2.isEmpty()) {
            return null;
        }
        try {
            str2 = com.huawei.openalliance.ad.utils.bc.Code("openmeasure/omsdk-v1.js", this.Z);
        } catch (IOException e) {
            fh.I(Code, "getNativeAdSession: " + com.huawei.openalliance.ad.utils.bl.Code(e.getMessage()));
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        return AdSessionContext.createNativeAdSessionContext(Partner.createPartner(V, "13.4.81.300"), str2, V2, str, (String) null);
    }

    public static boolean Code() {
        return I;
    }
}
