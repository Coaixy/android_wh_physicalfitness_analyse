package com.kwad.sdk.core.video.a;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.report.g;
import com.kwad.sdk.core.report.n;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ax;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    private static AtomicBoolean aYv = null;
    private static int aYw = -1;
    private static final AtomicBoolean aYx = new AtomicBoolean(false);
    private static final AtomicBoolean aYy = new AtomicBoolean(false);
    private static int aYz = 0;
    private static boolean alR = false;

    public static boolean HV() {
        return aYy.get() || com.kwad.framework.a.a.NU.booleanValue();
    }

    public static int OA() {
        return aYz;
    }

    public static boolean OB() {
        AtomicBoolean atomicBoolean = aYv;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
        aYv = atomicBoolean2;
        return atomicBoolean2.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c a(@NonNull Context context, boolean z, boolean z2, boolean z3, int i) {
        boolean z4;
        b bVar;
        b bVar2;
        try {
            if (HV() && z2 && OB()) {
                com.kwad.sdk.core.d.c.i("MediaPlayerImpl", "constructPlayer KwaiMediaPlayer");
                d dVar = new d(i);
                aYz = 2;
                dVar.bJ(z);
                bVar2 = dVar;
            } else {
                com.kwad.sdk.core.d.c.i("MediaPlayerImpl", "constructPlayer AndroidMediaPlayer");
                b bVar3 = new b();
                aYz = 1;
                bVar2 = bVar3;
            }
            z4 = false;
            bVar = bVar2;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.e("MediaPlayerImpl", "constructPlayer exception, using AndroidMediaPlayer", th);
            if (!alR) {
                alR = true;
                com.kwad.sdk.service.d.gatherException(th);
            }
            b bVar4 = new b();
            aYz = 1;
            z4 = true;
            bVar = bVar4;
        }
        int a2 = ax.a(HV(), ServiceProvider.get(com.kwad.sdk.service.a.f.class) != null && ((com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class)).Ft(), z2, OB(), z4, z3, bVar.getMediaPlayerType());
        com.kwad.sdk.core.d.c.V("KwaiPlayHelper", "player v=" + Integer.toBinaryString(a2));
        if (aYw != a2) {
            aYw = a2;
            eB(a2);
        }
        return bVar;
    }

    private static void eB(int i) {
        n nVar = new n(10212L);
        nVar.aVl = i;
        g.a2(nVar);
    }
}
