package com.kwad.components.ad.interstitial.d;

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
    public long me = -1;
    public int mf = 0;

    public static void L(Context context) {
        String Ve = ai.Ve();
        a aVar = new a();
        if (TextUtils.isEmpty(Ve)) {
            aVar.mf = 1;
            aVar.me = System.currentTimeMillis();
            ai.an(context, aVar.toJson().toString());
            return;
        }
        try {
            aVar.parseJson(new JSONObject(Ve));
            if (b(aVar.me, System.currentTimeMillis())) {
                aVar.mf++;
            } else {
                aVar.mf = 1;
                aVar.me = System.currentTimeMillis();
            }
            ai.an(context, aVar.toJson().toString());
        } catch (Exception e) {
            c.printStackTrace(e);
        }
    }

    private static boolean b(long j, long j2) {
        if (j > 0 && j2 > 0) {
            try {
                return jI.format(new Date(j)).equals(jI.format(new Date(j2)));
            } catch (Exception e) {
                c.printStackTrace(e);
            }
        }
        return false;
    }

    public static int dS() {
        String Ve = ai.Ve();
        if (TextUtils.isEmpty(Ve)) {
            return 0;
        }
        a aVar = new a();
        try {
            aVar.parseJson(new JSONObject(Ve));
            if (b(aVar.me, System.currentTimeMillis())) {
                return aVar.mf;
            }
            return 0;
        } catch (Exception e) {
            c.printStackTrace(e);
            return 0;
        }
    }
}
