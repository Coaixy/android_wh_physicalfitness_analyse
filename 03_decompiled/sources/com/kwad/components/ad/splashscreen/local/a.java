package com.kwad.components.ad.splashscreen.local;

import android.content.Context;
import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.utils.ai;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends com.kwad.sdk.core.response.a.a {
    private static SimpleDateFormat jI = new SimpleDateFormat("yyyy-MM-dd");
    public long jJ = 0;
    public int jK = 0;

    public static void V(Context context) {
        String Vc = ai.Vc();
        a aVar = new a();
        if (TextUtils.isEmpty(Vc)) {
            aVar.jK = 1;
            aVar.jJ = System.currentTimeMillis();
            ai.al(context, aVar.toJson().toString());
            return;
        }
        try {
            aVar.parseJson(new JSONObject(Vc));
            if (b(aVar.jJ, System.currentTimeMillis())) {
                aVar.jK++;
            } else {
                aVar.jK = 1;
            }
            aVar.jJ = System.currentTimeMillis();
            ai.al(context, aVar.toJson().toString());
        } catch (Exception e) {
            c.printStackTraceOnly(e);
        }
    }

    private static boolean b(long j, long j2) {
        if (j > 0 && j2 > 0) {
            try {
                return jI.format(new Date(j)).equals(jI.format(new Date(j2)));
            } catch (Exception e) {
                c.printStackTraceOnly(e);
            }
        }
        return false;
    }
}
