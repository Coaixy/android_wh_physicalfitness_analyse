package com.kwad.sdk.core.videocache.c;

import android.content.Context;
import com.kwad.sdk.core.videocache.f;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static f aZI;

    public static f b(Context context, int i, int i2) {
        f fVar = aZI;
        if (fVar != null) {
            return fVar;
        }
        f c = c(context, i, i2);
        aZI = c;
        return c;
    }

    private static f c(Context context, int i, int i2) {
        return new f.a(context).aL(536870912L).eD(i).eE(i2).OO();
    }

    public static f cl(Context context) {
        return b(context, 0, 0);
    }
}
