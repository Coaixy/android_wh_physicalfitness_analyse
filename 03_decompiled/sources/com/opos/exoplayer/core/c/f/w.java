package com.opos.exoplayer.core.c.f;

import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.f.u;
import com.opos.exoplayer.core.drm.DrmInitData;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class w {

    /* renamed from: a, reason: collision with root package name */
    private final List<Format> f7693a;
    private final com.opos.exoplayer.core.c.n[] b;

    public w(List<Format> list) {
        this.f7693a = list;
        this.b = new com.opos.exoplayer.core.c.n[list.size()];
    }

    public void a(long j, com.opos.exoplayer.core.i.p pVar) {
        com.opos.exoplayer.core.f.a.c.a(j, pVar, this.b);
    }

    public void a(com.opos.exoplayer.core.c.g gVar, u.d dVar) {
        for (int i = 0; i < this.b.length; i++) {
            dVar.a();
            com.opos.exoplayer.core.c.n a2 = gVar.a(dVar.b(), 3);
            Format format = this.f7693a.get(i);
            String str = format.f;
            com.opos.exoplayer.core.i.a.a(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption mime type provided: " + str);
            String str2 = format.f7562a;
            if (str2 == null) {
                str2 = dVar.c();
            }
            a2.a(Format.a(str2, str, (String) null, -1, format.x, format.y, format.z, (DrmInitData) null));
            this.b[i] = a2;
        }
    }
}
