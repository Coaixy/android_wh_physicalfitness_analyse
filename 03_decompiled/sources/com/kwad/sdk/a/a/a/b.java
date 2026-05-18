package com.kwad.sdk.a.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.utils.ai;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    public static int atE = 0;
    public static long vm = -1;

    public static void J(Context context) {
        a aVar = new a();
        if (j(System.currentTimeMillis())) {
            atE++;
        } else {
            atE = 1;
        }
        long currentTimeMillis = System.currentTimeMillis();
        vm = currentTimeMillis;
        aVar.atE = atE;
        aVar.jJ = currentTimeMillis;
        ai.at(context, aVar.toJson().toString());
    }

    public static int dQ() {
        if (!j(System.currentTimeMillis())) {
            atE = 0;
        }
        return atE;
    }

    private static long im() {
        long j = vm;
        if (j != -1) {
            return j;
        }
        String Vm = ai.Vm();
        if (TextUtils.isEmpty(Vm)) {
            return 0L;
        }
        a aVar = new a();
        try {
            aVar.parseJson(new JSONObject(Vm));
            vm = aVar.jJ;
            atE = aVar.atE;
        } catch (Exception e) {
            c.printStackTraceOnly(e);
        }
        return vm;
    }

    private static boolean j(long j) {
        return im() > 0 && j > 0 && im() / 2460601000L == j / 2460601000L;
    }
}
