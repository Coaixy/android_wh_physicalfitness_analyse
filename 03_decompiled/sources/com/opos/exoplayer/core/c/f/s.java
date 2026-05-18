package com.opos.exoplayer.core.c.f;

import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.f.u;
import com.opos.exoplayer.core.drm.DrmInitData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class s implements q {

    /* renamed from: a, reason: collision with root package name */
    private com.opos.exoplayer.core.i.w f7685a;
    private com.opos.exoplayer.core.c.n b;
    private boolean c;

    @Override // com.opos.exoplayer.core.c.f.q
    public void a(com.opos.exoplayer.core.i.p pVar) {
        if (!this.c) {
            if (this.f7685a.c() == -9223372036854775807L) {
                return;
            }
            this.b.a(Format.a((String) null, MimeTypes.APPLICATION_SCTE35, this.f7685a.c()));
            this.c = true;
        }
        int b = pVar.b();
        this.b.a(pVar, b);
        this.b.a(this.f7685a.b(), 1, b, 0, null);
    }

    @Override // com.opos.exoplayer.core.c.f.q
    public void a(com.opos.exoplayer.core.i.w wVar, com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        this.f7685a = wVar;
        dVar.a();
        com.opos.exoplayer.core.c.n a2 = gVar.a(dVar.b(), 4);
        this.b = a2;
        a2.a(Format.a(dVar.c(), MimeTypes.APPLICATION_SCTE35, (String) null, -1, (DrmInitData) null));
    }
}
