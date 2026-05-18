package com.kwad.components.ad.j;

import com.kwad.sdk.core.network.e;
import com.kwad.sdk.core.network.f;
import com.kwad.sdk.core.network.h;
import com.kwad.sdk.internal.api.SceneImpl;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class d implements h.a {
    private static volatile d MP;

    private d() {
    }

    public static d nX() {
        if (MP == null) {
            synchronized (d.class) {
                try {
                    if (MP == null) {
                        MP = new d();
                    }
                } finally {
                }
            }
        }
        return MP;
    }

    @Override // com.kwad.sdk.core.network.h.a
    public final void a(f fVar, int i) {
        SceneImpl scene;
        if (!(fVar instanceof com.kwad.components.core.request.a) || i == e.aSq.errorCode || (scene = fVar.getScene()) == null) {
            return;
        }
        com.kwad.components.core.p.a.vK().c(scene.getPosId(), i == e.aSl.errorCode ? 21001 : i == e.aSp.errorCode ? 21003 : (i <= 0 || i >= 1000) ? 21004 : 21002);
    }

    public final void init() {
        h.Ma().a(this);
    }
}
