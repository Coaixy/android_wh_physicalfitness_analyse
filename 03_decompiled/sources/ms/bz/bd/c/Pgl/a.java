package ms.bz.bd.c.Pgl;

import com.byazt.nt.ix;
import java.io.File;
import ms.bz.bd.c.Pgl.pblz;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
final class a extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(long j, String str, Object obj) throws Throwable {
        File file = new File(ix.st(pblw.st().ix()), (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "80778f", new byte[]{103, Utf8.REPLACEMENT_BYTE, 87, 71, 6, 101, 58}));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }
}
