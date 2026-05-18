package com.hihonor.adsdk.base.j.n;

import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    private static final String hnadsa = "LocationHandlerFactory";

    @Nullable
    public static b hnadsa(int i) {
        if (i == 1) {
            return new d();
        }
        if (i == 2) {
            return new e();
        }
        com.hihonor.adsdk.common.b.b.hnadse(hnadsa, "cannot create LocationHandler", new Object[0]);
        return null;
    }
}
