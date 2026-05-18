package com.kwad.components.ad.feed.monitor;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.a.a;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.videocache.f;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.y;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static Pair<Integer, String> m(@NonNull AdTemplate adTemplate) {
        String M = com.kwad.sdk.core.response.b.a.M(e.eM(adTemplate));
        if (TextUtils.isEmpty(M)) {
            return new Pair<>(2, "empty videoUrl");
        }
        int FZ = com.kwad.sdk.core.config.e.FZ();
        int i = 1;
        String str = "";
        if (FZ < 0) {
            File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(M);
            if (!y.Q(cM)) {
                a.C0792a c0792a = new a.C0792a();
                int i2 = com.kwad.sdk.core.diskcache.b.a.Lr().a(M, c0792a) ? 1 : 2;
                str = c0792a.msg;
                i = i2;
            }
            adTemplate.setDownloadSize(cM != null ? cM.length() : 0L);
        } else if (FZ > 0) {
            a.C0792a c0792a2 = new a.C0792a();
            f cl = com.kwad.sdk.core.videocache.c.a.cl(ServiceProvider.getContext());
            if (!cl.fx(M)) {
                i = cl.a(M, (long) (FZ * 1024), c0792a2, null) ? 1 : 2;
            }
            str = c0792a2.msg;
            adTemplate.setDownloadSize(FZ * 1024);
        } else {
            adTemplate.setDownloadSize(0L);
        }
        return new Pair<>(Integer.valueOf(i), str);
    }
}
