package com.kwad.sdk.collector;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.aa;
import com.kwad.sdk.utils.aw;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class f {
    @Nullable
    public static JSONArray HW() {
        Context context = ServiceProvider.getContext();
        List<g> bF = bF(context);
        bF.add(bE(context));
        return g.C(bF);
    }

    private static g bE(Context context) {
        boolean dJ = aw.dJ(context);
        com.kwad.sdk.core.d.c.d("InfoCollector", "queryAccessibilityServicePermission result: " + dJ);
        return new g(com.kuaishou.weapon.p0.g.k, dJ ? g.PERMISSION_GRANTED : g.PERMISSION_DENIED);
    }

    @NonNull
    private static List<g> bF(Context context) {
        String[] dh;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if (context != null && (dh = aa.dh(context)) != null) {
            for (String str : dh) {
                int aA = aw.aA(context, str);
                copyOnWriteArrayList.add(new g(str, aA == 0 ? g.PERMISSION_GRANTED : aA == -1 ? g.PERMISSION_DENIED : g.aIu));
            }
        }
        return copyOnWriteArrayList;
    }
}
