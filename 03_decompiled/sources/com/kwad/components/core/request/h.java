package com.kwad.components.core.request;

import android.content.Context;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.network.o;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.ah;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.bi;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class h {
    private static final AtomicBoolean sHasInit = new AtomicBoolean();
    private static volatile boolean ajc = false;
    private static final List<a> ajd = new CopyOnWriteArrayList();

    public interface a {
        void d(@NonNull SdkConfigData sdkConfigData);

        void vY();
    }

    public interface b extends a {
        void vZ();
    }

    public static synchronized void a(a aVar) {
        synchronized (h.class) {
            com.kwad.sdk.core.d.c.d("ConfigRequestManager", "init config");
            if (sHasInit.get()) {
                com.kwad.sdk.core.d.c.d("ConfigRequestManager", "config request manager has init");
            } else {
                ajd.add(aVar);
                com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.components.core.request.h.1
                    @Override // com.kwad.sdk.utils.bi
                    public final void doTask() {
                        Context TU = ServiceProvider.TU();
                        ai.l(TU, ai.dp(TU) + 1);
                        com.kwad.sdk.core.config.e.bM(TU);
                        h.vU();
                        h.vT();
                    }
                });
            }
        }
    }

    public static /* synthetic */ boolean access$102(boolean z) {
        ajc = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p(int i, String str) {
        for (a aVar : ajd) {
            try {
                if (aVar instanceof b) {
                    ((b) aVar).vZ();
                }
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    public static void vT() {
        com.kwad.sdk.core.d.c.d("ConfigRequestManager", "requestConfig");
        new com.kwad.sdk.core.network.l<g, SdkConfigData>() { // from class: com.kwad.components.core.request.h.2
            @NonNull
            private static SdkConfigData bf(String str) {
                SdkConfigData sdkConfigData = new SdkConfigData();
                try {
                    ai.as(ServiceProvider.TU(), str);
                    sdkConfigData.parseJson(new JSONObject(str));
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
                return sdkConfigData;
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.a
            @NonNull
            /* renamed from: vX, reason: merged with bridge method [inline-methods] */
            public g createRequest() {
                GlobalThreadPools.NY().execute(new Runnable() { // from class: com.kwad.components.core.request.h.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            com.kwad.sdk.core.request.model.e.No();
                        } catch (Throwable unused) {
                        }
                    }
                });
                return new g();
            }

            @Override // com.kwad.sdk.core.network.l
            @NonNull
            public final /* synthetic */ SdkConfigData parseData(String str) {
                return bf(str);
            }
        }.request(new o<g, SdkConfigData>() { // from class: com.kwad.components.core.request.h.3
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onError(@NonNull g gVar, int i, String str) {
                super.onError(gVar, i, str);
                com.kwad.sdk.core.d.c.d("ConfigRequestManager", "onError errorCode=" + i + " errorMsg=" + str);
                h.p(i, str);
            }

            private static void c(@NonNull SdkConfigData sdkConfigData) {
                try {
                    com.kwad.sdk.core.d.c.V("ConfigRequestManager", "load config success");
                    com.kwad.sdk.core.config.b.bK(ServiceProvider.TU());
                    com.kwad.sdk.core.config.e.f(sdkConfigData);
                    h.access$102(true);
                    h.a(sdkConfigData);
                    ah.UR();
                    ah.UL();
                    ai.l(ServiceProvider.TU(), 0);
                    if (ai.UY() != com.kwad.sdk.core.config.e.KB()) {
                        ai.f(ServiceProvider.TU(), com.kwad.sdk.core.config.e.KB());
                    }
                    h.sHasInit.set(true);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }

            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            public final /* synthetic */ void onSuccess(@NonNull com.kwad.sdk.core.network.f fVar, @NonNull BaseResultData baseResultData) {
                c((SdkConfigData) baseResultData);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void vU() {
        Iterator<a> it = ajd.iterator();
        while (it.hasNext()) {
            try {
                it.next().vY();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }

    public static void b(a aVar) {
        try {
            ajd.add(aVar);
            if (com.kwad.sdk.core.config.e.isLoaded()) {
                aVar.vY();
            }
            if (ajc) {
                aVar.d(com.kwad.sdk.core.config.e.JN());
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(@NonNull SdkConfigData sdkConfigData) {
        Iterator<a> it = ajd.iterator();
        while (it.hasNext()) {
            try {
                it.next().d(sdkConfigData);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }
}
