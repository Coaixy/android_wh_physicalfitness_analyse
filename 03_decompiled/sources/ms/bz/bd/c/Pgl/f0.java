package ms.bz.bd.c.Pgl;

import ms.bz.bd.c.Pgl.pblz;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
final class f0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(long j, String str, Object obj) throws Throwable {
        JSONObject l;
        try {
            q1 st = q1.st();
            return (!st.k() || (l = st.l()) == null) ? "" : l.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
