package com.kwad.library.solder.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.library.solder.lib.b.c;
import com.kwad.library.solder.lib.c.b;
import com.kwad.library.solder.lib.ext.b;
import com.kwad.library.solder.lib.i;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static void a(Context context, @NonNull b bVar, b.c cVar) {
        i.DP().a(context, new c(bVar), cVar);
    }

    public static com.kwad.library.b.a n(Context context, String str) {
        com.kwad.library.solder.lib.a.a p = i.DP().p(context, str);
        if (p != null && p.isLoaded() && (p instanceof com.kwad.library.b.a)) {
            return (com.kwad.library.b.a) p;
        }
        return null;
    }

    public static void o(Context context, String str) {
        i.DP().o(context, str);
    }

    public static void a(Context context, @NonNull com.kwad.library.solder.lib.c.b bVar, b.a aVar) {
        i.DP().a(context, new com.kwad.library.solder.lib.b.a(bVar), aVar);
    }
}
