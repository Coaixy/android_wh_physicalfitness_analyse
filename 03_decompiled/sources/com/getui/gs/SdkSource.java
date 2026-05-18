package com.getui.gs;

import com.getui.gs.h.b;
import com.getui.gtc.dim.DimCallback;
import com.getui.gtc.dim.DimSource;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class SdkSource extends DimSource {
    public static final SdkSource INSTANCE = new SdkSource();

    private SdkSource() {
    }

    @Override // com.getui.gtc.dim.DimSource
    public <P, V> V get(P p, DimCallback<P, V> dimCallback) {
        b.a.f4600a.f4599a.d("dim sys call from ido");
        if (dimCallback != null) {
            return dimCallback.get(p);
        }
        return null;
    }
}
