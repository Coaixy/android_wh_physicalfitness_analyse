package com.bytedance.msdk.adapter.gdt;

import android.content.Context;
import com.bytedance.msdk.adapter.gdt.base.MediationAdLoaderBaseFunction;
import com.bytedance.msdk.adapter.gdt.base.config.MediationAdSlotValueSet;
import com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.e;
import com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.g;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class GdtDrawLoader extends MediationAdLoaderBaseFunction {
    @Override // com.bytedance.msdk.adapter.gdt.base.MediationAdLoaderBaseFunction
    public void realLoader(final Context context, final MediationAdSlotValueSet mediationAdSlotValueSet) {
        if (context != null) {
            g.a(context, mediationAdSlotValueSet, this.mGmAdLoader, new e(), new g.a() { // from class: com.bytedance.msdk.adapter.gdt.GdtDrawLoader.1
                @Override // com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.g.a
                public void useOriginLoader() {
                    new com.GGvw.GGvw.GGvw.GGvw.g(GdtDrawLoader.this).a(context, mediationAdSlotValueSet);
                }
            });
        }
    }
}
