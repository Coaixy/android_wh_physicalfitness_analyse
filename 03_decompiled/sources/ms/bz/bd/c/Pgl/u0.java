package ms.bz.bd.c.Pgl;

import com.google.common.base.Ascii;
import ms.bz.bd.c.Pgl.pblz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
final class u0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(long j, String str, Object obj) throws Throwable {
        boolean z;
        try {
            z = y0.ix(pblw.st().ix(), str, obj.toString());
        } catch (Throwable unused) {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f12c0e", new byte[]{112, 50, 71});
            z = false;
        }
        if (z) {
            return (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "5744ef", new byte[]{11, Ascii.RS});
        }
        return null;
    }
}
