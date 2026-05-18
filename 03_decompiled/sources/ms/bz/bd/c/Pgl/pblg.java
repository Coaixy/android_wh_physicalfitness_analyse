package ms.bz.bd.c.Pgl;

import android.os.Build;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class pblg {
    private static HashMap ix() {
        HashMap hashMap = new HashMap();
        hashMap.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "daf427", new byte[]{36}), Build.MODEL);
        hashMap.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "63475c", new byte[]{117}), Build.BRAND);
        hashMap.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "9b7ae4", new byte[]{123}), Build.BOARD);
        hashMap.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "9881d3", new byte[]{124}), Build.VERSION.RELEASE);
        hashMap.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "84d6f0", new byte[]{124}), Build.DISPLAY);
        hashMap.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "da352e", new byte[]{35}), Build.HARDWARE);
        hashMap.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "925f0d", new byte[]{Byte.MAX_VALUE}), Build.FINGERPRINT);
        return hashMap;
    }

    public static String st() {
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap ix = ix();
            for (String str : ix.keySet()) {
                jSONObject.put(str, ix.get(str));
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "e72018", new byte[]{111, 40});
        }
    }
}
