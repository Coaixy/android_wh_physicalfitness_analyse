package com.kwad.components.core.offline.b;

import android.content.Context;
import com.ksad.annotation.invoker.ForInvoker;
import com.kwad.components.core.offline.b.a.l;
import com.kwad.components.offline.api.OfflineHostProvider;
import com.kwad.components.offline.e.c;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static final AtomicBoolean mHasInit = new AtomicBoolean();

    @ForInvoker(methodId = "initOC")
    public static void aB(Context context) {
        com.kwad.components.offline.a.b.aU(context);
        com.kwad.components.offline.b.b.aU(context);
        com.kwad.components.offline.c.b.aU(context);
        com.kwad.components.offline.d.b.aU(context);
        c.aU(context);
    }

    public static void init(final Context context) {
        AtomicBoolean atomicBoolean = mHasInit;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        OfflineHostProvider.get().init(context, new l());
        i.execute(new bi() { // from class: com.kwad.components.core.offline.b.b.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                b.aB(context);
            }
        });
    }
}
