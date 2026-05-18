package ms.bz.bd.c.Pgl;

import com.byazt.nt.ix;
import com.google.common.base.Ascii;
import java.io.File;
import ms.bz.bd.c.Pgl.pblz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
final class t0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(long j, String str, Object obj) throws Throwable {
        File file = new File(ix.st(pblw.st().ix()), (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "ecaf88", new byte[]{58, 108, 1, Ascii.SYN, 6, 59, 103}));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }
}
