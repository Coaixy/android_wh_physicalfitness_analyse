package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.HashMap;
import ms.bz.bd.c.Pgl.pblz;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
final class w0 extends pblz.pgla {
    @Override // ms.bz.bd.c.Pgl.pblz.pgla
    public final Object st(long j, String str, Object obj) throws Throwable {
        String str2;
        Context ix = pblw.st().ix();
        ApplicationInfo applicationInfo = ix.getPackageManager().getApplicationInfo(ix.getPackageName(), 0);
        String str3 = applicationInfo.sourceDir;
        if (str3 == null) {
            str3 = applicationInfo.publicSourceDir;
        }
        HashMap st = pblc.st(str3);
        String str4 = "";
        String str5 = (st == null || !st.containsKey(1903654775)) ? "" : (String) st.get(1903654775);
        if (str5 != null && str5.length() > 0) {
            JSONObject jSONObject = new JSONObject(str5);
            try {
                str2 = jSONObject.getString((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "b4191a", new byte[]{126, 51, 86, 76, 49, 99, 108, 16, 110, 110, 76, 53, 74, 76, 0, 120, 100, Ascii.EM}));
            } catch (JSONException unused) {
                str2 = "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            sb.append((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "18b57b", new byte[]{123}));
            try {
                str4 = jSONObject.getString((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "807df7", new byte[]{59, 55, 72, Ascii.NAK, 88, 51, 62, 46, 100, 33, 32, 62, SignedBytes.MAX_POWER_OF_TWO}));
            } catch (JSONException unused2) {
            }
            sb.append(str4);
            str4 = sb.toString();
        }
        return str4.length() == 0 ? (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d874b2", new byte[]{91, 53, 74, 69}) : str4;
    }
}
