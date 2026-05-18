package com.opos.exoplayer.core.c.a;

import com.google.android.exoplayer2.util.MimeTypes;
import com.opos.exoplayer.core.Format;
import com.opos.exoplayer.core.c.a.b;
import com.opos.exoplayer.core.c.n;
import com.opos.exoplayer.core.drm.DrmInitData;
import com.opos.exoplayer.core.i.p;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class e extends b {
    private final p b;
    private final p c;
    private int d;
    private boolean e;
    private int f;

    public e(n nVar) {
        super(nVar);
        this.b = new p(com.opos.exoplayer.core.i.n.f7836a);
        this.c = new p(4);
    }

    @Override // com.opos.exoplayer.core.c.a.b
    public boolean a(p pVar) {
        int g = pVar.g();
        int i = (g >> 4) & 15;
        int i2 = g & 15;
        if (i2 == 7) {
            this.f = i;
            return i != 5;
        }
        throw new b.a("Video format not supported: " + i2);
    }

    @Override // com.opos.exoplayer.core.c.a.b
    public void b(p pVar, long j) {
        int g = pVar.g();
        long l = j + (pVar.l() * 1000);
        if (g == 0 && !this.e) {
            p pVar2 = new p(new byte[pVar.b()]);
            pVar.a(pVar2.f7840a, 0, pVar.b());
            com.opos.exoplayer.core.video.a a2 = com.opos.exoplayer.core.video.a.a(pVar2);
            this.d = a2.b;
            this.f7611a.a(Format.a((String) null, MimeTypes.VIDEO_H264, (String) null, -1, -1, a2.c, a2.d, -1.0f, a2.f7881a, -1, a2.e, (DrmInitData) null));
            this.e = true;
            return;
        }
        if (g == 1 && this.e) {
            byte[] bArr = this.c.f7840a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i = 4 - this.d;
            int i2 = 0;
            while (pVar.b() > 0) {
                pVar.a(this.c.f7840a, i, this.d);
                this.c.c(0);
                int u = this.c.u();
                this.b.c(0);
                this.f7611a.a(this.b, 4);
                this.f7611a.a(pVar, u);
                i2 = i2 + 4 + u;
            }
            this.f7611a.a(l, this.f == 1 ? 1 : 0, i2, 0, null);
        }
    }
}
