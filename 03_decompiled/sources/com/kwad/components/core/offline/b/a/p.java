package com.kwad.components.core.offline.b.a;

import com.kwad.components.offline.api.core.network.IIdc;
import com.tianmu.http.constant.HttpConstant;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class p implements IIdc {
    @Override // com.kwad.components.offline.api.core.network.IIdc
    public final String hostForAPI(String str) {
        if (str.equals("api")) {
            return com.kwad.sdk.h.EH();
        }
        return HttpConstant.HTTPS + com.kwad.sdk.core.network.idc.a.Mh().Y(str, null);
    }
}
