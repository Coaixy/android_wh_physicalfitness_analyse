package com.kwad.components.ad.reward.model;

import android.content.Context;
import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.utils.ai;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    private static SimpleDateFormat jI = new SimpleDateFormat("yyyy-MM-dd");
    public long me = -1;
    public int mf = 0;

    public static void L(Context context) {
        String Vd = ai.Vd();
        b bVar = new b();
        if (TextUtils.isEmpty(Vd)) {
            bVar.mf = 1;
            bVar.me = System.currentTimeMillis();
            ai.am(context, bVar.toJson().toString());
            return;
        }
        try {
            bVar.parseJson(new JSONObject(Vd));
            if (b(bVar.me, System.currentTimeMillis())) {
                bVar.mf++;
            } else {
                bVar.mf = 1;
                bVar.me = System.currentTimeMillis();
            }
            ai.am(context, bVar.toJson().toString());
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
        }
    }

    private static boolean b(long j, long j2) {
        if (j > 0 && j2 > 0) {
            try {
                return jI.format(new Date(j)).equals(jI.format(new Date(j2)));
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        }
        return false;
    }

    public static int dS() {
        String Vd = ai.Vd();
        if (TextUtils.isEmpty(Vd)) {
            return 0;
        }
        b bVar = new b();
        try {
            bVar.parseJson(new JSONObject(Vd));
            if (b(bVar.me, System.currentTimeMillis())) {
                return bVar.mf;
            }
            return 0;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTrace(e);
            return 0;
        }
    }
}
