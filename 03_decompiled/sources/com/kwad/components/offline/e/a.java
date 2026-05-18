package com.kwad.components.offline.e;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a implements com.kwad.components.core.offline.a.f.b {
    @Override // com.kwad.components.core.offline.a.f.b
    public final void a(com.kwad.components.core.offline.a.f.a aVar) {
        c.As().a(aVar);
    }

    @Override // com.kwad.components.core.offline.a.f.b
    public final void b(com.kwad.components.core.offline.a.f.a aVar) {
        c.As().b(aVar);
    }

    @Override // com.kwad.sdk.components.b
    public final Class<?> getComponentsType() {
        return com.kwad.components.core.offline.a.f.b.class;
    }

    @Override // com.kwad.sdk.components.b
    public final void init(Context context) {
    }

    @Override // com.kwad.sdk.components.b
    public final int priority() {
        return 100;
    }
}
