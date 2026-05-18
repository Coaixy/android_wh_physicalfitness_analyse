package com.kwad.components.ad.interstitial.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.ad.interstitial.report.b;
import com.kwad.sdk.core.network.a.a;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.videocache.f;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.y;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static boolean s(@NonNull AdTemplate adTemplate) {
        boolean z;
        String M = com.kwad.sdk.core.response.b.a.M(e.eM(adTemplate));
        if (TextUtils.isEmpty(M)) {
            b.eS().b(adTemplate, "empty videoUrl");
            return false;
        }
        b.eS().x(adTemplate);
        int FZ = com.kwad.sdk.core.config.e.FZ();
        String str = "";
        if (FZ < 0) {
            File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(M);
            if (y.Q(cM)) {
                z = true;
            } else {
                a.C0792a c0792a = new a.C0792a();
                z = com.kwad.sdk.core.diskcache.b.a.Lr().a(M, c0792a);
                str = c0792a.msg;
            }
            adTemplate.setDownloadSize(cM != null ? cM.length() : 0L);
            adTemplate.setDownloadType(2);
        } else if (FZ > 0) {
            a.C0792a c0792a2 = new a.C0792a();
            f b = com.kwad.sdk.core.config.e.Kv() == 1 ? com.kwad.sdk.core.videocache.c.a.b(ServiceProvider.getContext(), 1, 0) : com.kwad.sdk.core.config.e.Kv() == 2 ? com.kwad.sdk.core.videocache.c.a.b(ServiceProvider.getContext(), 1, 1) : com.kwad.sdk.core.videocache.c.a.cl(ServiceProvider.getContext());
            z = !b.fx(M) ? b.a(M, FZ * 1024, c0792a2, null) : true;
            str = c0792a2.msg;
            adTemplate.setDownloadSize(FZ * 1024);
            adTemplate.setDownloadType(3);
        } else {
            adTemplate.setDownloadSize(0L);
            adTemplate.setDownloadType(1);
            z = true;
        }
        if (z) {
            adTemplate.setDownloadStatus(1);
        } else {
            adTemplate.setDownloadStatus(2);
            b.eS().b(adTemplate, str);
            com.kwad.components.ad.interstitial.report.realtime.a.eY();
            com.kwad.components.ad.interstitial.report.realtime.a.b(str, adTemplate);
        }
        return z;
    }
}
