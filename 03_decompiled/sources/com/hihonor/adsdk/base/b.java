package com.hihonor.adsdk.base;

import com.hihonor.adsdk.base.AdSlot;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b extends AdSlot {
    private int hnadsa;

    public b(AdSlot.Builder builder) {
        super(builder);
        this.hnadsa = 0;
    }

    public void hnadsa(int i) {
        this.hnadsa = i;
    }

    public static int hnadsa(AdSlot adSlot) {
        if (adSlot instanceof b) {
            return ((b) adSlot).hnadsa;
        }
        return 0;
    }
}
