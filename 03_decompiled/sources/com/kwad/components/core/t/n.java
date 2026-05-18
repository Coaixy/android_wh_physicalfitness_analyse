package com.kwad.components.core.t;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.components.core.e.d.a;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class n {
    public static boolean e(@NonNull AdTemplate adTemplate, boolean z) {
        if (!z && com.kwad.sdk.core.response.b.b.dL(com.kwad.sdk.core.response.b.e.eM(adTemplate))) {
            return com.kwad.sdk.core.config.e.Ku();
        }
        return false;
    }

    public static void i(@NonNull Context context, @NonNull AdTemplate adTemplate) {
        com.kwad.components.core.e.d.a.a(new a.C0705a(context).aq(true).aF(adTemplate));
    }
}
