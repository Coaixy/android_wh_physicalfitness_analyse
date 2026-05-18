package com.kwad.sdk.resourceCache;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.resourceCache.model.WarmUpReportMessage;
import com.kwad.sdk.resourceCache.model.WarmUpResponse;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public static void a(final WarmUpResponse.ResourceItem resourceItem, final int i) {
        i.execute(new bi() { // from class: com.kwad.sdk.resourceCache.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.b(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new WarmUpReportMessage().setDownloadStatus(1).setResourceType(i).setResourceKey(resourceItem.resourceKey).setUrl(resourceItem.url));
            }
        });
    }

    public static void b(final WarmUpResponse.ResourceItem resourceItem, final int i) {
        i.execute(new bi() { // from class: com.kwad.sdk.resourceCache.c.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.b(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new WarmUpReportMessage().setDownloadStatus(4).setResourceType(i).setResourceKey(resourceItem.resourceKey).setUrl(resourceItem.url));
            }
        });
    }

    public static void c(final WarmUpResponse.ResourceItem resourceItem, final int i) {
        i.execute(new bi() { // from class: com.kwad.sdk.resourceCache.c.3
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.b(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new WarmUpReportMessage().setDownloadStatus(2).setResourceType(i).setResourceKey(resourceItem.resourceKey).setUrl(resourceItem.url));
            }
        });
    }

    public static void a(final WarmUpResponse.ResourceItem resourceItem, final int i, int i2, final String str) {
        final int i3 = 0;
        i.execute(new bi() { // from class: com.kwad.sdk.resourceCache.c.4
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                com.kwad.sdk.commercial.c.b(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new WarmUpReportMessage().setDownloadStatus(3).setResourceType(i).setResourceKey(resourceItem.resourceKey).setUrl(resourceItem.url).setErrorCode(i3).setErrorMsg(str));
            }
        });
    }

    public static void a(final List<WarmUpResponse.ResourceItem> list, final List<WarmUpResponse.ResourceItem> list2, final int i) {
        i.execute(new bi() { // from class: com.kwad.sdk.resourceCache.c.5
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                try {
                    com.kwad.sdk.commercial.c.c(ILoggerReporter.Category.APM_LOG, com.kwai.adclient.kscommerciallogger.model.a.btp, new WarmUpReportMessage().setFreeDisk(i).setConfigItems(ac.Y(new ArrayList(list)).toString()).setLocalItems(ac.Y(new ArrayList(list2)).toString()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
