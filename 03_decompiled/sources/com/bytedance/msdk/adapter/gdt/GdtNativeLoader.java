package com.bytedance.msdk.adapter.gdt;

import android.content.Context;
import com.GGvw.GGvw.GGvw.GGvw.k;
import com.bytedance.msdk.adapter.gdt.base.MediationAdLoaderBaseFunction;
import com.bytedance.msdk.adapter.gdt.base.config.MediationAdSlotValueSet;
import com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.g;
import com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.o;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class GdtNativeLoader extends MediationAdLoaderBaseFunction {
    @Override // com.bytedance.msdk.adapter.gdt.base.MediationAdLoaderBaseFunction
    public void realLoader(final Context context, final MediationAdSlotValueSet mediationAdSlotValueSet) {
        if (context != null) {
            g.a(context, mediationAdSlotValueSet, this.mGmAdLoader, new o(), new g.a() { // from class: com.bytedance.msdk.adapter.gdt.GdtNativeLoader.1
                @Override // com.x2wHE9qY5e.GGvw.GGvw.GGvw.GGvw.g.a
                public void useOriginLoader() {
                    new k(GdtNativeLoader.this).a(context, mediationAdSlotValueSet);
                }
            });
        }
    }
}
