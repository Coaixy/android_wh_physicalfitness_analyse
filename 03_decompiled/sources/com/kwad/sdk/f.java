package com.kwad.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    private volatile boolean aFl = false;
    private com.kwad.sdk.g.a aFm;

    private f(com.kwad.sdk.g.a aVar) {
        this.aFm = aVar;
    }

    public static f ag(final long j) {
        return d(new com.kwad.sdk.g.a() { // from class: com.kwad.sdk.f.1
            @Override // com.kwad.sdk.g.a
            public final void accept(Object obj) {
                m.am(j);
            }
        });
    }

    public static f ah(final long j) {
        return d(new com.kwad.sdk.g.a() { // from class: com.kwad.sdk.f.2
            @Override // com.kwad.sdk.g.a
            public final void accept(Object obj) {
                m.an(j);
            }
        });
    }

    public static f ai(final long j) {
        return d(new com.kwad.sdk.g.a() { // from class: com.kwad.sdk.f.3
            @Override // com.kwad.sdk.g.a
            public final void accept(Object obj) {
                m.aq(j);
            }
        });
    }

    public static f aj(final long j) {
        return d(new com.kwad.sdk.g.a() { // from class: com.kwad.sdk.f.4
            @Override // com.kwad.sdk.g.a
            public final void accept(Object obj) {
                m.ar(j);
            }
        });
    }

    private static f d(com.kwad.sdk.g.a aVar) {
        return new f(aVar);
    }

    public final synchronized void report() {
        if (this.aFm != null && !this.aFl) {
            this.aFm.accept(null);
            this.aFl = true;
        }
    }
}
