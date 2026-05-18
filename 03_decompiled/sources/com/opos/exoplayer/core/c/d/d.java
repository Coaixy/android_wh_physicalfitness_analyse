package com.opos.exoplayer.core.c.d;

import com.opos.exoplayer.core.i.p;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final UUID f7632a;
        private final int b;
        private final byte[] c;

        public a(UUID uuid, int i, byte[] bArr) {
            this.f7632a = uuid;
            this.b = i;
            this.c = bArr;
        }
    }

    public static UUID a(byte[] bArr) {
        a b = b(bArr);
        if (b == null) {
            return null;
        }
        return b.f7632a;
    }

    private static a b(byte[] bArr) {
        p pVar = new p(bArr);
        if (pVar.c() < 32) {
            return null;
        }
        pVar.c(0);
        if (pVar.o() != pVar.b() + 4 || pVar.o() != g.U) {
            return null;
        }
        int a2 = g.a(pVar.o());
        if (a2 > 1) {
            com.opos.cmn.an.f.a.c("PsshAtomUtil", "Unsupported pssh version: " + a2);
            return null;
        }
        UUID uuid = new UUID(pVar.q(), pVar.q());
        if (a2 == 1) {
            pVar.d(pVar.u() * 16);
        }
        int u = pVar.u();
        if (u != pVar.b()) {
            return null;
        }
        byte[] bArr2 = new byte[u];
        pVar.a(bArr2, 0, u);
        return new a(uuid, a2, bArr2);
    }
}
