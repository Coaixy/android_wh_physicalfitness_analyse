package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.content.SharedPreferences;
import com.byazt.nt.ix;
import ms.bz.bd.c.Pgl.pblz;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
final class r extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(long j, String str, Object obj) throws Throwable {
        Context ix = pblw.st().ix();
        String[] split = str.split((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "a1f8c7", new byte[]{76, 47}));
        String str2 = split[0];
        String str3 = split[1];
        SharedPreferences.Editor edit = ix.ix(ix, str2, 0).edit();
        edit.putString(str3, (String) obj);
        edit.commit();
        return null;
    }
}
