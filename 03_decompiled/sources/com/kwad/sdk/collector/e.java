package com.kwad.sdk.collector;

import com.kwad.sdk.utils.r;
import com.kwad.sdk.utils.y;
import java.io.File;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    public static String dk(String str) {
        try {
            return new String(com.kwad.sdk.core.a.c.LH().encode(r.o(y.X(new File(str)))));
        } catch (IOException e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            return null;
        }
    }
}
