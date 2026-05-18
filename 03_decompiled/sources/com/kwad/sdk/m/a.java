package com.kwad.sdk.m;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.kwad.sdk.m.d;
import com.kwad.sdk.utils.ab;
import com.kwad.sdk.utils.ai;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static final String TAG = "Ranger_" + c.class.getSimpleName();

    public static void a(@NonNull d dVar) {
        final List<d.a> list = dVar.blT;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.kwad.sdk.core.c.b.LQ();
        com.kwad.sdk.core.c.b.a(new com.kwad.sdk.core.c.d() { // from class: com.kwad.sdk.m.a.1
            @Override // com.kwad.sdk.core.c.d, com.kwad.sdk.core.c.c
            /* renamed from: onActivityCreated */
            public final void a(Activity activity, Bundle bundle) {
                super.a(activity, bundle);
                try {
                    a.a(activity, list);
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.e(a.TAG, Log.getStackTraceString(th));
                }
            }
        });
    }

    private static String e(Object obj, String str) {
        Object field;
        return (TextUtils.isEmpty(str) || (field = ab.getField(obj, str)) == null) ? "" : field.getClass().getName();
    }

    public static void a(Activity activity, @NonNull List<d.a> list) {
        try {
            for (d.a aVar : list) {
                if (aVar != null) {
                    String str = "";
                    if (TextUtils.equals(activity.getClass().getName(), aVar.blV)) {
                        str = aVar.blV;
                    } else if (!TextUtils.isEmpty(aVar.blW) && activity.getClass().getName().startsWith(aVar.blV)) {
                        str = e(activity, aVar.blW);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        int b = ai.b("ksadsdk_perf_ranger_v2", str, 0) + 1;
                        ai.a("ksadsdk_perf_ranger_v2", str, b);
                        com.kwad.sdk.core.d.c.d(TAG, "act:" + str + " num:" + b);
                    }
                }
            }
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.e(TAG, "record:" + Log.getStackTraceString(th));
        }
    }
}
