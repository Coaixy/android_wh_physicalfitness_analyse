package com.kwad.components.ad.interstitial.c;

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
public class b extends com.kwad.sdk.core.response.a.a {
    private static SimpleDateFormat jI = new SimpleDateFormat("yyyy-MM-dd");
    public long jJ = -1;
    public int mc = 0;
    public int md = 0;

    public static void J(Context context) {
        String Va = ai.Va();
        b bVar = new b();
        if (TextUtils.isEmpty(Va)) {
            bVar.mc = 1;
            bVar.jJ = System.currentTimeMillis();
            ai.ai(context, bVar.toJson().toString());
            return;
        }
        try {
            bVar.parseJson(new JSONObject(Va));
            if (b(bVar.jJ, System.currentTimeMillis())) {
                bVar.mc++;
            } else {
                bVar.mc = 1;
                bVar.md = 0;
                bVar.jJ = System.currentTimeMillis();
            }
            ai.ai(context, bVar.toJson().toString());
        } catch (Exception e) {
            c.printStackTraceOnly(e);
        }
    }

    public static void K(Context context) {
        String Va = ai.Va();
        b bVar = new b();
        if (TextUtils.isEmpty(Va)) {
            bVar.md = 1;
            bVar.jJ = System.currentTimeMillis();
            ai.ai(context, bVar.toJson().toString());
            return;
        }
        try {
            bVar.parseJson(new JSONObject(Va));
            if (b(bVar.jJ, System.currentTimeMillis())) {
                bVar.md++;
            } else {
                bVar.md = 1;
                bVar.mc = 0;
                bVar.jJ = System.currentTimeMillis();
            }
            ai.ai(context, bVar.toJson().toString());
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

    public static int dQ() {
        String Va = ai.Va();
        if (TextUtils.isEmpty(Va)) {
            return 0;
        }
        b bVar = new b();
        try {
            bVar.parseJson(new JSONObject(Va));
            return bVar.mc;
        } catch (Exception e) {
            c.printStackTraceOnly(e);
            return 0;
        }
    }

    public static int dR() {
        String Va = ai.Va();
        if (TextUtils.isEmpty(Va)) {
            return 0;
        }
        b bVar = new b();
        try {
            bVar.parseJson(new JSONObject(Va));
            return bVar.md;
        } catch (Exception e) {
            c.printStackTraceOnly(e);
            return 0;
        }
    }
}
