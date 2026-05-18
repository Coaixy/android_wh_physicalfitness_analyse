package com.kwad.components.ad.d;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.kwad.components.ad.reward.monitor.c;
import com.kwad.components.ad.reward.monitor.d;
import com.kwad.components.core.video.k;
import com.kwad.sdk.core.network.a.a;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.AdVideoPreCacheConfig;
import com.kwad.sdk.core.videocache.f;
import com.kwad.sdk.export.proxy.AdHttpResponseListener;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.y;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    @WorkerThread
    public static boolean a(@NonNull AdTemplate adTemplate, boolean z, final AdVideoPreCacheConfig adVideoPreCacheConfig, final a aVar) {
        String str;
        String M = com.kwad.sdk.core.response.b.a.M(e.eM(adTemplate));
        if (TextUtils.isEmpty(M)) {
            return false;
        }
        final long adVideoPreCacheSize = adVideoPreCacheConfig.getAdVideoPreCacheSize() * 1024;
        boolean z2 = true;
        if (adVideoPreCacheSize > 0) {
            long j = adVideoPreCacheConfig.isContinueLoadingAll() ? -1L : adVideoPreCacheSize;
            a.C0792a c0792a = new a.C0792a();
            f cl = com.kwad.sdk.core.videocache.c.a.cl(ServiceProvider.getContext());
            if (cl.fw(M)) {
                a(aVar);
            } else {
                z2 = cl.a(M, j, c0792a, new AdHttpResponseListener() { // from class: com.kwad.components.ad.d.b.1

                    /* renamed from: cn, reason: collision with root package name */
                    private boolean f6448cn = false;

                    @Override // com.kwad.sdk.export.proxy.AdHttpResponseListener
                    public final boolean onReadProgress(long j2, long j3) {
                        if ((j2 >= adVideoPreCacheSize || j2 >= j3) && !this.f6448cn) {
                            this.f6448cn = true;
                            b.a(aVar);
                            if (!adVideoPreCacheConfig.isContinueLoadingAll()) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // com.kwad.sdk.export.proxy.AdHttpResponseListener
                    public final void onResponseEnd() {
                    }

                    @Override // com.kwad.sdk.export.proxy.AdHttpResponseListener
                    public final void onResponseStart() {
                    }
                });
            }
            str = c0792a.msg;
        } else {
            str = "";
            if (adVideoPreCacheSize < 0) {
                File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(M);
                if (!y.Q(cM)) {
                    a.C0792a c0792a2 = new a.C0792a();
                    z2 = com.kwad.sdk.core.diskcache.b.a.Lr().a(M, c0792a2);
                    str = c0792a2.msg;
                }
                adTemplate.setDownloadSize(cM != null ? cM.length() : 0L);
                if (z2) {
                    a(aVar);
                }
            } else {
                a(aVar);
            }
        }
        if (z2) {
            k.n(M, adVideoPreCacheConfig.getAdVideoPreCacheSize());
        } else {
            d.a(z, adTemplate, str);
            c.a(z, adTemplate);
            a(aVar, str);
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(a aVar) {
        if (aVar == null) {
            return;
        }
        aVar.ag();
    }

    private static void a(a aVar, String str) {
        if (aVar == null) {
            return;
        }
        aVar.ah();
    }
}
