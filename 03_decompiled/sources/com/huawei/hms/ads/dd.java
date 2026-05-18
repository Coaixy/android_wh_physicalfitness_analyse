package com.huawei.hms.ads;

import android.content.Context;
import android.os.Bundle;
import com.huawei.openalliance.ad.beans.inner.AnalysisEventReport;
import com.huawei.openalliance.ad.beans.inner.ApiStatisticsReq;
import com.huawei.openalliance.ad.beans.metadata.AdTimeStatistics;
import com.huawei.openalliance.ad.beans.metadata.DelayInfo;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import com.huawei.openalliance.ad.ipc.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class dd {
    private static final String Code = "AnalysisReport";

    private static <T> void I(Context context, String str, String str2, RemoteCallResultCallback<T> remoteCallResultCallback, Class<T> cls) {
        d.Code(context).Code(str, str2, remoteCallResultCallback, cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int V(DelayInfo delayInfo) {
        Integer l;
        int f = delayInfo.f();
        if (f == -2) {
            Integer F = com.huawei.openalliance.ad.utils.bc.F(delayInfo.b());
            f = delayInfo.i() + (F != null ? 10000 + F.intValue() : 10000);
        } else if (f == 494 && (l = delayInfo.l()) != null) {
            f = l.intValue();
        }
        delayInfo.I(f);
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ApiStatisticsReq V(long j, String str, String str2, int i, int i2, DelayInfo delayInfo) {
        ApiStatisticsReq apiStatisticsReq = new ApiStatisticsReq();
        apiStatisticsReq.V(j);
        apiStatisticsReq.V(str);
        apiStatisticsReq.S(str2);
        apiStatisticsReq.I(i);
        apiStatisticsReq.V(i2);
        apiStatisticsReq.Code(delayInfo);
        return apiStatisticsReq;
    }

    public static void Code(int i, long j, Context context, long j2, AdContentData adContentData) {
        if (adContentData == null) {
            return;
        }
        try {
            AnalysisEventReport analysisEventReport = new AnalysisEventReport();
            if (i == 1) {
                analysisEventReport.V(com.huawei.openalliance.ad.beans.inner.a.C);
                analysisEventReport.Z(String.valueOf(j2));
            } else {
                analysisEventReport.V(com.huawei.openalliance.ad.beans.inner.a.S);
            }
            analysisEventReport.B(String.valueOf(j));
            fh.Code(Code, "reportSplashStartMode, mode: %s, timeInterval: %s, adStartLoadTime: %s", Integer.valueOf(i), analysisEventReport.F(), analysisEventReport.D());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(br.f.T, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport));
            fh.V(Code, "reportSplashStartMode, adContentData.uniqueId: %s", adContentData.aa());
            jSONObject.putOpt(com.huawei.openalliance.ad.constant.bf.at, com.huawei.openalliance.ad.utils.ad.V(adContentData));
            V(context, com.huawei.openalliance.ad.constant.s.O, jSONObject.toString(), null, null);
        } catch (Throwable th) {
            fh.I(Code, "reportSplashStartMode ex: %s", th.getClass().getSimpleName());
        }
    }

    public static void V(final Context context, final String str, final AdContentData adContentData) {
        if (adContentData == null) {
            return;
        }
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                    analysisEventReport.Z(str);
                    analysisEventReport.B(context.getPackageName());
                    analysisEventReport.S("DECOUPLE_SDK");
                    analysisEventReport.V(com.huawei.openalliance.ad.beans.inner.a.B);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(br.f.T, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport));
                    fh.V(dd.Code, "reportJumpFastApp, adContentData.uniqueId: %s", adContentData.aa());
                    jSONObject.putOpt(com.huawei.openalliance.ad.constant.bf.at, com.huawei.openalliance.ad.utils.ad.V(adContentData));
                    if (fh.Code()) {
                        fh.Code(dd.Code, "ExceptionType is %s, reportJumpFastApp, appName is %s.", com.huawei.openalliance.ad.beans.inner.a.B, str);
                    }
                    dd.V(context, com.huawei.openalliance.ad.constant.s.O, jSONObject.toString(), null, null);
                } catch (Throwable th) {
                    fh.I(dd.Code, "reportJumpFastApp:" + th.getClass().getSimpleName());
                }
            }
        });
    }

    public static void Code(Context context) {
        V(context, dc.F, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void V(Context context, String str, String str2, RemoteCallResultCallback<T> remoteCallResultCallback, Class<T> cls) {
        com.huawei.openalliance.ad.ipc.g.V(context).Code(str, str2, remoteCallResultCallback, cls);
    }

    public static void Code(final Context context, final int i, final Integer num, final Integer num2) {
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.2
            @Override // java.lang.Runnable
            public void run() {
                AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                analysisEventReport.V(com.huawei.openalliance.ad.constant.x.dN);
                analysisEventReport.I(String.valueOf(i));
                analysisEventReport.Z(String.valueOf(num));
                analysisEventReport.B(String.valueOf(num2));
                analysisEventReport.I(System.currentTimeMillis());
                dd.V(context, dc.c, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
            }
        });
    }

    public static <T extends com.huawei.openalliance.ad.inter.data.d> void Code(final Context context, final int i, final String str, final int i2, final Map<String, List<T>> map, final long j, final long j2, final long j3) {
        if (j <= 0 || j > j2) {
            return;
        }
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.11
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList;
                ArrayList arrayList2;
                DelayInfo delayInfo;
                if (com.huawei.openalliance.ad.utils.al.Code(map)) {
                    arrayList = null;
                    arrayList2 = null;
                    delayInfo = null;
                } else {
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    delayInfo = null;
                    for (Map.Entry entry : map.entrySet()) {
                        arrayList.add(entry.getKey());
                        List<com.huawei.openalliance.ad.inter.data.d> list = (List) entry.getValue();
                        if (!com.huawei.openalliance.ad.utils.ag.Code(list)) {
                            for (com.huawei.openalliance.ad.inter.data.d dVar : list) {
                                if (dVar != null) {
                                    if (dVar instanceof com.huawei.openalliance.ad.inter.data.c) {
                                        com.huawei.openalliance.ad.inter.data.c cVar = (com.huawei.openalliance.ad.inter.data.c) dVar;
                                        if (cVar.M() != null) {
                                            delayInfo = cVar.M();
                                        }
                                    }
                                    arrayList2.add(dVar.d());
                                }
                            }
                        }
                    }
                }
                if (delayInfo == null) {
                    delayInfo = new DelayInfo();
                }
                DelayInfo delayInfo2 = delayInfo;
                delayInfo2.Code(arrayList);
                delayInfo2.V(arrayList2);
                delayInfo2.j().Code(j);
                delayInfo2.j().V(j2);
                delayInfo2.j().c(j3);
                dd.V(context, com.huawei.openalliance.ad.constant.s.d, com.huawei.openalliance.ad.utils.ad.V(dd.V(j2 - j, com.huawei.openalliance.ad.constant.h.Code, str, i2, i, delayInfo2)), null, null);
            }
        });
    }

    public static <T extends com.huawei.openalliance.ad.inter.data.d> void Code(final Context context, final int i, final String str, final int i2, final Map<String, List<T>> map, final long j, final DelayInfo delayInfo) {
        if (fh.Code()) {
            fh.Code(Code, "reportE2ECostTime,  duration = %s delayInfo: %s", Long.valueOf(j), Boolean.valueOf(delayInfo != null));
        }
        if (context == null || delayInfo == null || j <= 0) {
            return;
        }
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.12
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList;
                ArrayList arrayList2;
                DelayInfo M;
                if (com.huawei.openalliance.ad.utils.al.Code(map)) {
                    arrayList = null;
                    arrayList2 = null;
                } else {
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    for (Map.Entry entry : map.entrySet()) {
                        arrayList.add(entry.getKey());
                        List<com.huawei.openalliance.ad.inter.data.d> list = (List) entry.getValue();
                        if (!com.huawei.openalliance.ad.utils.ag.Code(list)) {
                            for (com.huawei.openalliance.ad.inter.data.d dVar : list) {
                                if (dVar != null) {
                                    arrayList2.add(dVar.d());
                                    if (dVar instanceof com.huawei.openalliance.ad.inter.data.c) {
                                        com.huawei.openalliance.ad.inter.data.c cVar = (com.huawei.openalliance.ad.inter.data.c) dVar;
                                        if (cVar.M() != null && (M = cVar.M()) != null && M.p() > 0) {
                                            delayInfo.a(M.p());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                delayInfo.Code(arrayList);
                delayInfo.V(arrayList2);
                dd.V(context, com.huawei.openalliance.ad.constant.s.d, com.huawei.openalliance.ad.utils.ad.V(dd.V(j, com.huawei.openalliance.ad.constant.h.Code, str, i2, i, delayInfo)), null, null);
            }
        });
    }

    public static void Code(Context context, int i, String str, AdContentData adContentData) {
        AnalysisEventReport analysisEventReport = new AnalysisEventReport();
        analysisEventReport.Code(adContentData);
        fh.V(Code, "reportImageLoadFailedEvent, adContentData.uniqueId: %s", adContentData.aa());
        analysisEventReport.Code(i);
        analysisEventReport.I(str);
        analysisEventReport.c(adContentData.a());
        analysisEventReport.d(adContentData.aE());
        analysisEventReport.e(adContentData.L());
        analysisEventReport.I(adContentData.aF());
        V(context, com.huawei.openalliance.ad.constant.s.q, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
    }

    public static void Code(Context context, int i, String str, String str2, String str3) {
        AnalysisEventReport analysisEventReport = new AnalysisEventReport();
        analysisEventReport.V(i);
        analysisEventReport.I(str);
        analysisEventReport.Z(str2);
        analysisEventReport.B(str3);
        V(context, com.huawei.openalliance.ad.download.app.a.Code.equals(str3) ? dc.I : dc.Z, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
    }

    public static void Code(final Context context, final Bundle bundle, final AdContentData adContentData) {
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.16
            @Override // java.lang.Runnable
            public void run() {
                AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                AdContentData adContentData2 = AdContentData.this;
                if (adContentData2 != null) {
                    analysisEventReport.c(adContentData2.a());
                    analysisEventReport.d(AdContentData.this.aE());
                    analysisEventReport.e(AdContentData.this.L());
                    analysisEventReport.I(AdContentData.this.aF());
                    analysisEventReport.Code(AdContentData.this);
                    fh.V(dd.Code, "splashEventReport, uniqueId: %s", AdContentData.this.aa());
                }
                Bundle bundle2 = bundle;
                if (bundle2 != null) {
                    el elVar = new el(bundle2);
                    analysisEventReport.V(elVar.w(br.f.J));
                    analysisEventReport.I(elVar.w(br.f.M));
                    analysisEventReport.Z(elVar.w(br.f.N));
                    analysisEventReport.B(elVar.w(br.f.O));
                    analysisEventReport.C(elVar.w(br.f.P));
                    analysisEventReport.S(elVar.w(br.f.Q));
                }
                dd.V(context, dc.b, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
            }
        });
    }

    public static void Code(final Context context, final kw kwVar, final String str) {
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.3
            @Override // java.lang.Runnable
            public void run() {
                AdContentData adContentData = new AdContentData();
                adContentData.B(kw.this.B());
                adContentData.C(kw.this.C());
                adContentData.d(kw.this.Z());
                AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                analysisEventReport.Code(adContentData);
                analysisEventReport.I(kw.this.S());
                analysisEventReport.Z(kw.this.F());
                analysisEventReport.B(str);
                dd.V(context, com.huawei.openalliance.ad.constant.s.M, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
            }
        });
    }

    public void Code(Context context, AnalysisEventReport analysisEventReport, AdContentData adContentData) {
        if (context == null || analysisEventReport == null || adContentData == null) {
            return;
        }
        try {
            fh.Code(Code, "reportCommonExceptionEvent: %s", com.huawei.openalliance.ad.utils.ad.V(analysisEventReport));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(br.f.T, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport));
            fh.V(Code, "reportCommonExceptionEvent, adContentData.uniqueId: %s", adContentData.aa());
            jSONObject.putOpt(com.huawei.openalliance.ad.constant.bf.at, com.huawei.openalliance.ad.utils.ad.V(adContentData));
            V(context, com.huawei.openalliance.ad.constant.s.O, jSONObject.toString(), null, null);
        } catch (Throwable th) {
            fh.I(Code, "reportCommonExceptionEvent ex: %s", th.getClass().getSimpleName());
        }
    }

    public static void Code(Context context, AdContentData adContentData) {
        AnalysisEventReport analysisEventReport = new AnalysisEventReport();
        if (adContentData != null) {
            analysisEventReport.c(adContentData.a());
            analysisEventReport.d(adContentData.aE());
            analysisEventReport.e(adContentData.L());
            analysisEventReport.I(adContentData.aF());
            analysisEventReport.I(adContentData.at());
            fh.V(Code, "reportPraise, uniqueId: %s", adContentData.aa());
            analysisEventReport.Code(adContentData);
        } else {
            analysisEventReport.c("");
        }
        V(context, dc.L, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
    }

    public static void Code(Context context, AdContentData adContentData, long j, long j2) {
        AnalysisEventReport analysisEventReport = new AnalysisEventReport();
        analysisEventReport.V(j);
        analysisEventReport.I(j2);
        if (adContentData != null) {
            analysisEventReport.c(adContentData.a());
            analysisEventReport.d(adContentData.aE());
            analysisEventReport.e(adContentData.L());
            analysisEventReport.I(adContentData.aF());
            fh.V(Code, "reportVideoStartTimeCost, uniqueId: %s", adContentData.aa());
            analysisEventReport.Code(adContentData);
        } else {
            analysisEventReport.c("");
        }
        V(context, dc.V, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
    }

    public static void Code(Context context, AdContentData adContentData, String str) {
        AnalysisEventReport analysisEventReport = new AnalysisEventReport();
        analysisEventReport.Code(adContentData);
        analysisEventReport.I(str);
        if (adContentData != null) {
            analysisEventReport.c(adContentData.a());
            analysisEventReport.d(adContentData.aE());
            analysisEventReport.e(adContentData.L());
            analysisEventReport.I(adContentData.aF());
        }
        V(context, com.huawei.openalliance.ad.constant.s.v, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
    }

    public static void Code(final Context context, final AdContentData adContentData, final String str, final boolean z, final boolean z2) {
        if (adContentData == null) {
            return;
        }
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                    analysisEventReport.Z(String.valueOf(z));
                    analysisEventReport.B(String.valueOf(z2));
                    analysisEventReport.S(str);
                    analysisEventReport.V(com.huawei.openalliance.ad.beans.inner.a.Z);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(br.f.T, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport));
                    fh.V(dd.Code, "reportBiddingResultByVersionLow, adContentData.uniqueId: %s", adContentData.aa());
                    jSONObject.putOpt(com.huawei.openalliance.ad.constant.bf.at, com.huawei.openalliance.ad.utils.ad.V(adContentData));
                    if (fh.Code()) {
                        fh.Code(dd.Code, "ExceptionType is %s, Bidding Result is %s, Report Result %s, url is %s", com.huawei.openalliance.ad.beans.inner.a.Z, Boolean.valueOf(z), Boolean.valueOf(z2), str);
                    }
                    dd.V(context, com.huawei.openalliance.ad.constant.s.O, jSONObject.toString(), null, null);
                } catch (Throwable th) {
                    fh.I(dd.Code, "report onAnalysis error, type: %s, reportBiddingResultByVersionLow: %s", com.huawei.openalliance.ad.beans.inner.a.Z, th.getClass().getSimpleName());
                }
            }
        });
    }

    public static void Code(final Context context, final AdContentData adContentData, final boolean z, final boolean z2, final int i) {
        if (adContentData == null) {
            return;
        }
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.5
            @Override // java.lang.Runnable
            public void run() {
                boolean z3;
                int i2;
                try {
                    AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                    analysisEventReport.V(com.huawei.openalliance.ad.constant.x.dO);
                    analysisEventReport.I(context.getPackageName());
                    if (adContentData.aU() != null) {
                        VideoConfiguration aU = adContentData.aU();
                        z3 = aU.isStartMuted();
                        i2 = aU.getAutoPlayNetwork();
                        analysisEventReport.Z(String.valueOf(z));
                        analysisEventReport.B(String.valueOf(i2));
                        analysisEventReport.C(String.valueOf(z2));
                        analysisEventReport.S(String.valueOf(z3));
                    } else {
                        z3 = false;
                        i2 = 0;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(br.f.T, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport));
                    fh.V(dd.Code, "rpt TYPE_CONFIG_VIDEO, uniqueId: %s", adContentData.aa());
                    jSONObject.putOpt(com.huawei.openalliance.ad.constant.bf.at, com.huawei.openalliance.ad.utils.ad.V(adContentData));
                    if (fh.Code()) {
                        fh.Code(dd.Code, "ExceptionType is %s, Media pkgName is %s, AdType is %s, ServerFirst is %s, AutoPlay is %s, ServerFirst is %s, isMute is %s", com.huawei.openalliance.ad.constant.x.dO, context.getPackageName(), Integer.valueOf(i), Boolean.valueOf(z), Boolean.valueOf(z3), Boolean.valueOf(z2), Integer.valueOf(i2));
                    }
                    dd.V(context, com.huawei.openalliance.ad.constant.s.O, jSONObject.toString(), null, null);
                } catch (Throwable th) {
                    fh.I(dd.Code, "report onAnalysis error, type: %s, onSetVideoConfigMedia: %s", com.huawei.openalliance.ad.constant.x.dO, th.getClass().getSimpleName());
                }
            }
        });
    }

    public static void Code(final Context context, final com.huawei.openalliance.ad.inter.data.d dVar, final String str) {
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (com.huawei.openalliance.ad.inter.data.d.this == null) {
                        return;
                    }
                    AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                    analysisEventReport.f(com.huawei.openalliance.ad.inter.data.d.this.g());
                    analysisEventReport.e(com.huawei.openalliance.ad.inter.data.d.this.r());
                    analysisEventReport.c(com.huawei.openalliance.ad.inter.data.d.this.d());
                    analysisEventReport.V(str);
                    JSONObject jSONObject = new JSONObject();
                    if (fh.Code()) {
                        fh.Code(dd.Code, "ExceptionType is %s, ContentId is %s, SlotId is %s, TaskId is %s", str, com.huawei.openalliance.ad.inter.data.d.this.d(), com.huawei.openalliance.ad.inter.data.d.this.r(), com.huawei.openalliance.ad.inter.data.d.this.g());
                    }
                    if (com.huawei.openalliance.ad.inter.data.d.this.q() != null) {
                        fh.V(dd.Code, "ExceptionType is %s, uniqueId is %s", str, com.huawei.openalliance.ad.inter.data.d.this.q().aa());
                    } else {
                        fh.V(dd.Code, "ExceptionType is %s, not has adContentData", str);
                    }
                    jSONObject.put(br.f.T, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport));
                    jSONObject.putOpt(com.huawei.openalliance.ad.constant.bf.at, com.huawei.openalliance.ad.utils.ad.V(com.huawei.openalliance.ad.inter.data.d.this.q()));
                    dd.V(context, com.huawei.openalliance.ad.constant.s.O, jSONObject.toString(), null, null);
                } catch (Throwable th) {
                    fh.I(dd.Code, "report onAnalysis error, type: %s, reportPlayable: %s", str, th.getClass().getSimpleName());
                }
            }
        });
    }

    public static void Code(final Context context, final String str) {
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.4
            @Override // java.lang.Runnable
            public void run() {
                dd.V(context, com.huawei.openalliance.ad.constant.s.O, str, null, null);
            }
        });
    }

    public static void Code(Context context, String str, int i, int i2) {
        try {
            AnalysisEventReport analysisEventReport = new AnalysisEventReport();
            analysisEventReport.V(com.huawei.openalliance.ad.beans.inner.a.f5763a);
            analysisEventReport.e(str);
            analysisEventReport.Z(String.valueOf(i));
            analysisEventReport.B(String.valueOf(i2));
            fh.Code(Code, "reportSingleSlotShowMultiFail onAnalysis, slotId: %s, adCount: %s, templateAdCount: %s", str, Integer.valueOf(i), Integer.valueOf(i2));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(br.f.T, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport));
            V(context, com.huawei.openalliance.ad.constant.s.O, jSONObject.toString(), null, null);
        } catch (Throwable th) {
            fh.I(Code, "reportSingleSlotShowMultiFail error : %s", th.getClass().getSimpleName());
        }
    }

    public static void Code(final Context context, final String str, final int i, final AdContentData adContentData, final DelayInfo delayInfo) {
        if (delayInfo == null || delayInfo.Code() == null) {
            return;
        }
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.10
            @Override // java.lang.Runnable
            public void run() {
                AdContentData adContentData2 = AdContentData.this;
                if (adContentData2 != null) {
                    delayInfo.V(adContentData2.ak());
                    delayInfo.V(Collections.singletonList(AdContentData.this.a()));
                    delayInfo.Code(AdContentData.this.aq());
                    delayInfo.Code(Integer.valueOf(AdContentData.this.l()));
                    DelayInfo an = AdContentData.this.an();
                    if (an != null) {
                        delayInfo.C(an.c());
                        delayInfo.Code(an.V());
                        delayInfo.I(an.Z());
                        delayInfo.B(an.C());
                        delayInfo.V(an.I());
                        delayInfo.F(an.g().longValue());
                        delayInfo.I(an.m());
                        AdTimeStatistics j = an.j();
                        if (j != null) {
                            AdTimeStatistics j2 = delayInfo.j();
                            j.Code(j2.Code());
                            j.V(j2.V());
                            j.c(j2.c());
                            j.d(j2.d());
                            j.e(j2.e());
                            delayInfo.Code(j);
                        }
                    }
                }
                dd.V(context, com.huawei.openalliance.ad.constant.s.d, com.huawei.openalliance.ad.utils.ad.V(dd.V(delayInfo.Code().longValue(), com.huawei.openalliance.ad.constant.h.Code, str, i, dd.V(delayInfo), delayInfo)), null, null);
            }
        });
    }

    public static void Code(final Context context, final String str, final AdContentData adContentData) {
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.15
            @Override // java.lang.Runnable
            public void run() {
                AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                analysisEventReport.I(str);
                AdContentData adContentData2 = adContentData;
                if (adContentData2 != null) {
                    analysisEventReport.c(adContentData2.a());
                    analysisEventReport.d(adContentData.aE());
                    analysisEventReport.e(adContentData.L());
                    analysisEventReport.I(adContentData.aF());
                    analysisEventReport.Code(adContentData);
                }
                dd.V(context, dc.f5337a, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
            }
        });
    }

    public static void Code(Context context, String str, AdContentData adContentData, String str2) {
        AnalysisEventReport analysisEventReport = new AnalysisEventReport();
        analysisEventReport.c(str);
        analysisEventReport.I(str2);
        if (adContentData != null) {
            analysisEventReport.d(adContentData.aE());
            analysisEventReport.e(adContentData.L());
            analysisEventReport.I(adContentData.aF());
        }
        V(context, dc.C, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
    }

    public static void Code(final Context context, final String str, final String str2, final int i, final int i2, final String str3) {
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.1
            @Override // java.lang.Runnable
            public void run() {
                AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                analysisEventReport.Code(i2);
                analysisEventReport.V(i);
                analysisEventReport.I(str);
                analysisEventReport.Z(str2);
                analysisEventReport.B(str3);
                dd.V(context, dc.Code, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
            }
        });
    }

    public static void Code(final Context context, final String str, final String str2, final int i, final String str3) {
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.14
            @Override // java.lang.Runnable
            public void run() {
                AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                analysisEventReport.I(str);
                analysisEventReport.Z(str2);
                analysisEventReport.Code(i);
                analysisEventReport.B(str3);
                dd.V(context, dc.D, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
            }
        });
    }

    public static void Code(final Context context, final String str, final String str2, final long j) {
        com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.13
            @Override // java.lang.Runnable
            public void run() {
                AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                analysisEventReport.I(str);
                analysisEventReport.Z(str2);
                analysisEventReport.V(j);
                analysisEventReport.Code(0);
                dd.V(context, dc.D, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
            }
        });
    }

    public static void Code(Context context, String str, String str2, long j, AdContentData adContentData, String str3) {
        AnalysisEventReport analysisEventReport = new AnalysisEventReport();
        analysisEventReport.Code(adContentData);
        analysisEventReport.c(str2);
        analysisEventReport.I(str);
        analysisEventReport.I(j);
        analysisEventReport.V(str3);
        if (adContentData != null) {
            analysisEventReport.d(adContentData.aE());
            analysisEventReport.e(adContentData.L());
            analysisEventReport.I(adContentData.aF());
        }
        I(context, dc.B, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport), null, null);
    }

    public static void Code(Context context, String str, String str2, String str3) {
        try {
            AnalysisEventReport analysisEventReport = new AnalysisEventReport();
            analysisEventReport.V(com.huawei.openalliance.ad.beans.inner.a.L);
            analysisEventReport.I(str);
            analysisEventReport.Z(str2);
            analysisEventReport.B(str3);
            fh.Code(Code, "reportDslZipSha256CheckResult onAnalysis, checkResult: %s, dslVersion: %s, failReason: %s", str, str2, str3);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(br.f.T, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport));
            V(context, com.huawei.openalliance.ad.constant.s.O, jSONObject.toString(), null, null);
        } catch (Throwable th) {
            fh.I(Code, "reportDslZipSha256CheckResult ex: %s", th.getClass().getSimpleName());
        }
    }

    public static void Code(final Context context, final String str, final String str2, final String str3, final int i) {
        if (context == null) {
            fh.I(Code, "report para err");
        } else {
            com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.dd.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        AnalysisEventReport analysisEventReport = new AnalysisEventReport();
                        analysisEventReport.V(com.huawei.openalliance.ad.constant.x.dP);
                        analysisEventReport.I(com.huawei.openalliance.ad.utils.bc.Code(Integer.valueOf(i)));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(br.f.T, com.huawei.openalliance.ad.utils.ad.V(analysisEventReport));
                        jSONObject.put("slotid", str);
                        jSONObject.put("content_id", str2);
                        jSONObject.put("unique_id", str3);
                        if (fh.Code()) {
                            fh.Code(dd.Code, "ExceptionType is %s, Media pkgName is %s, downloadResult is %s", com.huawei.openalliance.ad.constant.x.dP, context.getPackageName(), Integer.valueOf(i));
                        }
                        dd.V(context, com.huawei.openalliance.ad.constant.s.O, com.huawei.openalliance.ad.utils.ad.V(jSONObject), null, null);
                    } catch (Throwable th) {
                        fh.I(dd.Code, "report onAnalysis error, type: %s, reportDownloadInterface: %s", com.huawei.openalliance.ad.constant.x.dP, th.getClass().getSimpleName());
                    }
                }
            });
        }
    }
}
