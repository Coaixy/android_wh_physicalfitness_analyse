package com.kwad.components.ad.reward.h;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.utils.ai;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static long vm = -1;
    public static int vn;

    public static void J(Context context) {
        b bVar = new b();
        if (j(System.currentTimeMillis())) {
            vn++;
        } else {
            vn = 1;
        }
        long currentTimeMillis = System.currentTimeMillis();
        vm = currentTimeMillis;
        bVar.vo = vn;
        bVar.jJ = currentTimeMillis;
        ai.ak(context, bVar.toJson().toString());
    }

    public static int dQ() {
        if (!j(System.currentTimeMillis())) {
            vn = 0;
        }
        return vn;
    }

    private static long im() {
        long j = vm;
        if (j != -1) {
            return j;
        }
        String Vb = ai.Vb();
        if (TextUtils.isEmpty(Vb)) {
            return 0L;
        }
        b bVar = new b();
        try {
            bVar.parseJson(new JSONObject(Vb));
            vm = bVar.jJ;
            vn = bVar.vo;
        } catch (Exception e) {
            c.printStackTraceOnly(e);
        }
        return vm;
    }

    private static boolean j(long j) {
        return im() > 0 && j > 0 && im() / 2460601000L == j / 2460601000L;
    }
}
