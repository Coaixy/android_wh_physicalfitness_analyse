package com.kwad.components.core.pfmonitor;

import com.kwad.components.core.pfmonitor.model.DiskReportInfo;
import com.kwad.components.core.pfmonitor.model.f;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public static void r(List<f> list) {
        try {
            DiskReportInfo createCommonPathListInfo = DiskReportInfo.createCommonPathListInfo(list);
            com.kwad.sdk.core.d.c.d("DiskPerformanceReporter", "reportPathList info: " + createCommonPathListInfo.pathList);
            com.kwad.sdk.commercial.c.c((com.kwad.sdk.commercial.c.a) createCommonPathListInfo, false);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }

    public static void s(List<f> list) {
        try {
            DiskReportInfo createErrorInfo = DiskReportInfo.createErrorInfo(list);
            com.kwad.sdk.core.d.c.d("DiskPerformanceReporter", "reportPathError info: " + createErrorInfo.pathList);
            com.kwad.sdk.commercial.c.c((com.kwad.sdk.commercial.c.a) createErrorInfo, true);
        } catch (Throwable th) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(th);
        }
    }
}
