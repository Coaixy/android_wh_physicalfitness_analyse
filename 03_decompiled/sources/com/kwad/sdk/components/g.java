package com.kwad.sdk.components;

import com.kwad.sdk.components.DevelopMangerComponents;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class g {
    public static boolean dN(String str) {
        DevelopMangerComponents.DevelopValue dM = d.dM(str);
        return dM != null && ((Boolean) dM.getValue()).booleanValue();
    }

    public static boolean encryptDisable() {
        return dN("KEY_HOST_ENCRYPT_DISABLE");
    }
}
