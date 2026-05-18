package com.kwad.sdk;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.model.SDKInitMsg;
import com.kwad.sdk.utils.bi;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m {
    private static int aGa;

    public static void a(final com.kwai.adclient.kscommerciallogger.model.d dVar, final String str) {
        com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.sdk.m.7
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.a(ILoggerReporter.Category.ERROR_LOG, com.kwai.adclient.kscommerciallogger.model.d.this, new SDKInitMsg().setInitCount(m.aGa).setErrorReason(str).setInitStatus(2));
            }
        });
    }

    public static void am(long j) {
        final long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : -1L;
        aGa++;
        com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.sdk.m.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.a(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new SDKInitMsg().setLaunchIntervalTime(currentTimeMillis).setInitCount(m.aGa).setInitStatus(0));
            }
        });
    }

    public static void an(final long j) {
        if (j > 10000) {
            j = -1;
        }
        com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.sdk.m.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.a(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new SDKInitMsg().setTotalDurationTime(j).setInitCount(m.aGa).setInitStatus(1));
            }
        });
    }

    public static void ao(final long j) {
        if (j > 10000) {
            j = -1;
        }
        com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.sdk.m.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.a(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new SDKInitMsg().setTotalDurationTime(j).setInitCount(m.aGa).setInitStatus(6));
            }
        });
    }

    public static void ap(final long j) {
        if (j > 10000) {
            j = -1;
        }
        com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.sdk.m.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.a(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new SDKInitMsg().setTotalDurationTime(j).setInitCount(m.aGa).setInitStatus(3));
            }
        });
    }

    public static void aq(final long j) {
        if (j > 10000) {
            j = -1;
        }
        com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.sdk.m.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.a(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new SDKInitMsg().setTotalDurationTime(j).setInitCount(m.aGa).setInitStatus(4));
            }
        });
    }

    public static void ar(final long j) {
        if (j > 10000) {
            j = -1;
        }
        com.kwad.sdk.utils.i.execute(new bi() { // from class: com.kwad.sdk.m.6
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.a(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new SDKInitMsg().setTotalDurationTime(j).setInitCount(m.aGa).setInitStatus(5));
            }
        });
    }
}
