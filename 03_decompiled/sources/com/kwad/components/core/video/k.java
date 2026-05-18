package com.kwad.components.core.video;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.a.a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.an;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class k {
    private static Map<String, Integer> anq = new ConcurrentHashMap();

    public static boolean a(@NonNull String str, String str2, a.C0792a c0792a) {
        String md5 = an.md5(str2);
        long currentTimeMillis = System.currentTimeMillis();
        com.kwad.sdk.core.d.c.i("VideoCacheHelper", "start cache video key:" + md5 + "--url:" + str);
        boolean b = com.kwad.sdk.core.diskcache.b.a.Lr().b(str, str2, c0792a);
        com.kwad.sdk.core.d.c.i("VideoCacheHelper", "finish cache video key:" + md5 + "--cache time:" + (System.currentTimeMillis() - currentTimeMillis) + "--success:" + b);
        return b;
    }

    public static boolean bd(@NonNull AdTemplate adTemplate) {
        File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(com.kwad.sdk.core.response.b.a.M(com.kwad.sdk.core.response.b.e.eM(adTemplate)));
        return cM != null && cM.exists();
    }

    private static int bo(String str) {
        Integer num = anq.get(str);
        return num != null ? num.intValue() : com.kwad.sdk.core.config.e.FZ();
    }

    public static String j(Context context, @NonNull AdTemplate adTemplate) {
        return a(context, com.kwad.sdk.core.response.b.e.fc(adTemplate), com.kwad.sdk.core.response.b.a.M(com.kwad.sdk.core.response.b.e.eM(adTemplate)));
    }

    public static String k(Context context, String str) {
        return a(context, bo(str), str);
    }

    public static void n(String str, int i) {
        anq.put(str, Integer.valueOf(i));
    }

    private static String a(Context context, int i, String str) {
        if (i >= 0) {
            return i > 0 ? com.kwad.sdk.core.videocache.c.a.cl(context).fv(str) : str;
        }
        File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(str);
        return (cM == null || !cM.exists()) ? str : cM.getAbsolutePath();
    }
}
