package com.bytedance.msdk.adapter.gdt;

import android.app.Activity;
import android.content.Context;
import com.GGvw.GGvw.GGvw.GGvw.f;
import com.bytedance.msdk.adapter.gdt.base.MediationAdLoaderBaseFunction;
import com.bytedance.msdk.adapter.gdt.base.config.MediationAdSlotValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.b;
import com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class GdtBannerLoader extends MediationAdLoaderBaseFunction {
    @Override // com.bytedance.msdk.adapter.gdt.base.MediationAdLoaderBaseFunction
    public void realLoader(final Context context, final MediationAdSlotValueSet mediationAdSlotValueSet) {
        if (context instanceof Activity) {
            g.a(context, mediationAdSlotValueSet, this.mGmAdLoader, new b(), new g.a() { // from class: com.bytedance.msdk.adapter.gdt.GdtBannerLoader.1
                @Override // com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.g.a
                public void useOriginLoader() {
                    new f(GdtBannerLoader.this).a(context, mediationAdSlotValueSet);
                }
            });
        } else {
            notifyAdFailed(MediationConstant.ErrorCode.ADN_AD_CONTEXT, "context type error, context need activity");
        }
    }
}
