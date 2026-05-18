package com.kwad.components.ad.c.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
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
public final class a {
    @WorkerThread
    public static boolean a(@NonNull AdTemplate adTemplate, final AdVideoPreCacheConfig adVideoPreCacheConfig, final b bVar) {
        String str;
        String M = com.kwad.sdk.core.response.b.a.M(e.eM(adTemplate));
        if (TextUtils.isEmpty(M)) {
            a(bVar, "字段为null");
            return false;
        }
        final long adVideoPreCacheSize = adVideoPreCacheConfig.getAdVideoPreCacheSize() * 1024;
        boolean z = true;
        if (adVideoPreCacheSize > 0) {
            long j = adVideoPreCacheConfig.isContinueLoadingAll() ? -1L : adVideoPreCacheSize;
            a.C0792a c0792a = new a.C0792a();
            f cl = com.kwad.sdk.core.videocache.c.a.cl(ServiceProvider.getContext());
            if (cl.fw(M)) {
                a(bVar);
            } else {
                z = cl.a(M, j, c0792a, new AdHttpResponseListener() { // from class: com.kwad.components.ad.c.a.a.1

                    /* renamed from: cn, reason: collision with root package name */
                    private boolean f6447cn = false;

                    @Override // com.kwad.sdk.export.proxy.AdHttpResponseListener
                    public final boolean onReadProgress(long j2, long j3) {
                        if ((j2 >= adVideoPreCacheSize || j2 >= j3) && !this.f6447cn) {
                            this.f6447cn = true;
                            a.a(bVar);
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
            String str2 = "";
            if (adVideoPreCacheSize < 0) {
                File cM = com.kwad.sdk.core.diskcache.b.a.Lr().cM(M);
                if (!y.Q(cM)) {
                    a.C0792a c0792a2 = new a.C0792a();
                    z = com.kwad.sdk.core.diskcache.b.a.Lr().a(M, c0792a2);
                    str2 = c0792a2.msg;
                }
                adTemplate.setDownloadSize(cM != null ? cM.length() : 0L);
                if (z) {
                    a(bVar);
                }
            } else {
                a(bVar);
            }
            str = str2;
        }
        if (z) {
            k.n(M, adVideoPreCacheConfig.getAdVideoPreCacheSize());
        } else {
            a(bVar, str);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(b bVar) {
        if (bVar == null) {
            return;
        }
        bVar.ag();
    }

    private static void a(b bVar, String str) {
        if (bVar == null) {
            return;
        }
        bVar.ah();
    }
}
