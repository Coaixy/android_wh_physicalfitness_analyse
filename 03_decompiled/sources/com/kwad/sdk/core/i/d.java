package com.kwad.sdk.core.i;

import android.content.Context;
import com.huawei.hms.framework.common.BundleUtil;
import com.kwad.sdk.utils.n;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d implements c {
    @Override // com.kwad.sdk.core.i.c
    public final String Os() {
        return "";
    }

    @Override // com.kwad.sdk.core.i.c
    public final void bI(boolean z) {
    }

    @Override // com.kwad.sdk.core.i.c
    public final String cc(Context context) {
        return "";
    }

    @Override // com.kwad.sdk.core.i.c
    public final String cd(Context context) {
        return "KSADSDK_V5.1.20.1_" + context.getPackageName() + BundleUtil.UNDERLINE_TAG + n.da(context);
    }
}
