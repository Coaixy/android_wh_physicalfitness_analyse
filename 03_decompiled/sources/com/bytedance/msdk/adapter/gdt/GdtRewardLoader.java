package com.bytedance.msdk.adapter.gdt;

import android.content.Context;
import com.GGvw.GGvw.GGvw.GGvw.l;
import com.bytedance.msdk.adapter.gdt.base.MediationAdLoaderBaseFunction;
import com.bytedance.msdk.adapter.gdt.base.config.MediationAdSlotValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.g;
import com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.q;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class GdtRewardLoader extends MediationAdLoaderBaseFunction {
    @Override // com.bytedance.msdk.adapter.gdt.base.MediationAdLoaderBaseFunction
    public void realLoader(final Context context, final MediationAdSlotValueSet mediationAdSlotValueSet) {
        if (context == null || mediationAdSlotValueSet == null) {
            notifyAdFailed(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "context is null or adSlotValueSet is null");
        } else {
            g.a(context, mediationAdSlotValueSet, this.mGmAdLoader, new q(), new g.a() { // from class: com.bytedance.msdk.adapter.gdt.GdtRewardLoader.1
                @Override // com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.g.a
                public void useOriginLoader() {
                    new l(mediationAdSlotValueSet, GdtRewardLoader.this.getGMBridge(), GdtRewardLoader.this).a(context);
                }
            });
        }
    }
}
