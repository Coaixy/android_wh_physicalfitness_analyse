package com.heytap.msp.opos.sv.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.msp.opos.sv.interapi.bean.commonad.deeplink.DeepLinkRequest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class a implements b {
    private String a(DeepLinkRequest deepLinkRequest) {
        return deepLinkRequest == null ? "checkDeepLinkRequest() request is null." : TextUtils.isEmpty(deepLinkRequest.getDeepLinkUrl()) ? "checkDeepLinkRequest() deepLinkUrl is invalid." : TextUtils.isEmpty(deepLinkRequest.getDpToken()) ? "checkDeepLinkRequest() dpToken is invalid." : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00f4  */
    @Override // com.heytap.msp.opos.sv.a.a.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.heytap.msp.opos.sv.interapi.bean.commonad.deeplink.DeepLinkResult executeDeepLink(android.content.Context r8, com.heytap.msp.opos.sv.interapi.bean.commonad.deeplink.DeepLinkRequest r9) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.msp.opos.sv.a.a.a.executeDeepLink(android.content.Context, com.heytap.msp.opos.sv.interapi.bean.commonad.deeplink.DeepLinkRequest):com.heytap.msp.opos.sv.interapi.bean.commonad.deeplink.DeepLinkResult");
    }

    private boolean a(Context context) {
        return com.heytap.msp.opos.sv.a.b.a.a(context) >= 1003000;
    }
}
