package com.opos.exoplayer.core.c.g;

import com.opos.exoplayer.core.c.f;
import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.i.y;
import com.opos.exoplayer.core.o;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class c {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f7696a;
        public final long b;

        private a(int i, long j) {
            this.f7696a = i;
            this.b = j;
        }

        public static a a(f fVar, p pVar) {
            fVar.c(pVar.f7840a, 0, 8);
            pVar.c(0);
            return new a(pVar.o(), pVar.n());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.opos.exoplayer.core.c.g.b a(com.opos.exoplayer.core.c.f r17) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.exoplayer.core.c.g.c.a(com.opos.exoplayer.core.c.f):com.opos.exoplayer.core.c.g.b");
    }

    public static void a(f fVar, b bVar) {
        com.opos.exoplayer.core.i.a.a(fVar);
        com.opos.exoplayer.core.i.a.a(bVar);
        fVar.a();
        p pVar = new p(8);
        while (true) {
            a a2 = a.a(fVar, pVar);
            if (a2.f7696a == y.f("data")) {
                fVar.b(8);
                bVar.a(fVar.c(), a2.b);
                return;
            }
            com.opos.cmn.an.f.a.c("WavHeaderReader", "Ignoring unknown WAV chunk: " + a2.f7696a);
            long j = a2.b + 8;
            if (a2.f7696a == y.f("RIFF")) {
                j = 12;
            }
            if (j > 2147483647L) {
                throw new o("Chunk is too large (~2GB+) to skip; id: " + a2.f7696a);
            }
            fVar.b((int) j);
        }
    }
}
