package com.kwad.sdk.commercial.convert;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.bi;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private static void B(final com.kwad.sdk.commercial.c.a aVar) {
        GlobalThreadPools.NY().execute(new bi() { // from class: com.kwad.sdk.commercial.convert.d.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                try {
                    com.kwad.sdk.commercial.c.d(com.kwad.sdk.commercial.d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.001d).b(BusinessType.OTHER).P("ad_sdk_link_time", "status").A(com.kwad.sdk.commercial.c.a.this).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        });
    }

    public static void a(int i, long j, int i2) {
        B(AdLinkMonitorMsg.obtain().setAdStyle(i).setDurationTime(j).setStatus(1).setMaterialLoadType(i2));
    }

    public static void b(int i, int i2, long j) {
        B(AdLinkMonitorMsg.obtain().setAdStyle(i).setDurationTime(j).setStatus(4).setRenderType(i2));
    }

    public static void e(int i, long j) {
        B(AdLinkMonitorMsg.obtain().setAdStyle(i).setDurationTime(j).setStatus(2));
    }

    public static void f(int i, long j) {
        B(AdLinkMonitorMsg.obtain().setAdStyle(i).setDurationTime(j).setStatus(3));
    }
}
