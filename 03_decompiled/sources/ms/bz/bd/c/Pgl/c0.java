package ms.bz.bd.c.Pgl;

import android.net.ConnectivityManager;
import com.google.common.base.Ascii;
import ms.bz.bd.c.Pgl.pblz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
final class c0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(long j, String str, Object obj) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) pblw.st().ix().getSystemService((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d8d57a", new byte[]{118, 53, Ascii.EM, 79, 13, 117, 115, 16, 35, 108, 97, 35}));
            return (String) (connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()).hasTransport(4) ? com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "325376", new byte[]{115}) : com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "bf5e48", new byte[]{35}));
        } catch (Throwable unused) {
            return (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "703b36", new byte[]{118});
        }
    }
}
