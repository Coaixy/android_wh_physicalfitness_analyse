package com.hihonor.adsdk.base.download.marketdownload;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.api.e;
import com.hihonor.adsdk.base.bean.DetailPageCtrl;
import com.hihonor.adsdk.base.download.d;
import com.hihonor.adsdk.base.download.g;
import com.hihonor.adsdk.base.g.j.d.i;
import com.hihonor.adsdk.base.g.j.d.j;
import com.hihonor.adsdk.base.g.j.e.a;
import com.hihonor.adsdk.base.g.k.c.f;
import com.hihonor.adsdk.base.g.k.c.p;
import com.hihonor.adsdk.base.init.HnAdConfig;
import com.hihonor.adsdk.common.f.q;
import com.hihonor.adsdk.common.f.z;
import com.hihonor.dlinstall.DownloadInstallClient;
import com.hihonor.dlinstall.DownloadInstallTask;
import com.hihonor.dlinstall.ability.syncapp.AdAppReport;
import com.hihonor.dlinstall.report.DlInstallReportConfig;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class c {
    private static final String hnadsc = "MarketDownLoadManager";
    private static volatile c hnadsd;
    private final int hnadsa = -1;
    private final long hnadsb = 1000;

    public static c hnadsa() {
        if (hnadsd == null) {
            synchronized (c.class) {
                try {
                    if (hnadsd == null) {
                        hnadsd = new c();
                    }
                } finally {
                }
            }
        }
        return hnadsd;
    }

    private int hnadsb(String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "getStoreChannel storeChannel = %s", str);
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            return q.hnadsd(str, true);
        } catch (Exception e) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsc, "getStoreChannel, exception = " + e.getMessage(), new Object[0]);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean hnadsb() {
        /*
            r8 = this;
            com.hihonor.adsdk.base.HnAds r0 = com.hihonor.adsdk.base.HnAds.get()
            android.content.Context r0 = r0.getContext()
            r1 = 1
            java.lang.String r2 = "MarketDownLoadManager"
            r3 = 0
            if (r0 != 0) goto L16
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r3 = "getServiceVersion context is null"
            com.hihonor.adsdk.common.b.b.hnadsc(r2, r3, r0)
            return r1
        L16:
            long r4 = com.hihonor.dlinstall.DownloadInstallClient.getServiceVersion(r0)     // Catch: java.lang.Exception -> L2a
            java.lang.String r0 = "getServiceVersion serviceVersion = %d"
            java.lang.Long r6 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Exception -> L28
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Exception -> L28
            com.hihonor.adsdk.common.b.b.hnadsc(r2, r0, r6)     // Catch: java.lang.Exception -> L28
            goto L47
        L28:
            r0 = move-exception
            goto L2d
        L2a:
            r0 = move-exception
            r4 = 0
        L2d:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "getServiceVersion error msg = "
            r6.append(r7)
            java.lang.String r0 = r0.getMessage()
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            java.lang.Object[] r6 = new java.lang.Object[r3]
            com.hihonor.adsdk.common.b.b.hnadsb(r2, r0, r6)
        L47:
            r6 = 11
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 >= 0) goto L4e
            goto L4f
        L4e:
            r1 = r3
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.adsdk.base.download.marketdownload.c.hnadsb():boolean");
    }

    public DownloadInstallTask hnadsa(Context context, g gVar, int i, boolean z) {
        if (gVar != null && context != null) {
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
            hnadsa(linkedHashMap);
            List<String> hnadsa = hnadsa(gVar.hnadsh(), linkedHashMap);
            hnadsa(i, gVar.hnadss(), linkedHashMap);
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "getDownloadInstallTask params size = %d, scene = %d", Integer.valueOf(linkedHashMap.size()), Integer.valueOf(i));
            List<String> hnadsa2 = hnadsa(gVar.hnadsn(), linkedHashMap);
            List<String> hnadsa3 = hnadsa(gVar.hnadso(), linkedHashMap);
            List<String> hnadsa4 = hnadsa(gVar.hnadst(), linkedHashMap);
            List<String> hnadsa5 = hnadsa(gVar.hnadsj(), linkedHashMap);
            return hnadsa(context, gVar, new DlInstallReportConfig.Builder().addDownloadStartReportUrl(hnadsa2).addDownloadSuccessReportUrl(hnadsa3).addDownloadFailReportUrl(hnadsa5).addInstallStartReportUrl(hnadsa5).addInstallSuccessReportUrl(hnadsa4).addInstallFailReportUrl(hnadsa5).addCommonsReportUrl(hnadsa5).addClickReportUrl(hnadsa).build(), z).build();
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "getDownloadInstallTask adDIInfo is null or context is null", new Object[0]);
        return null;
    }

    private DownloadInstallTask.Builder hnadsa(Context context, g gVar, DlInstallReportConfig dlInstallReportConfig, boolean z) {
        int hnadsb = hnadsb(gVar.l());
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "getDownloadInstallTask storeChannel = %d, subChannel = %s, packageName = %s", Integer.valueOf(hnadsb), gVar.m(), gVar.hnadsd());
        DownloadInstallTask.Builder newTaskBuilder = DownloadInstallClient.newTaskBuilder(context, gVar.hnadsd());
        newTaskBuilder.setChannel(hnadsb).setWifiRequired(!hnadsb()).setReportConfig(dlInstallReportConfig).setAdAppReport(hnadsa(gVar)).setSubChannel(gVar.m()).setUseDialogTip(true).setReferrer(gVar.hnadsg() == null ? "" : gVar.hnadsg());
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "getDownloadInstallTask status = %s", Integer.valueOf(gVar.k()));
        if (gVar.k() == -1 || gVar.k() == 2008) {
            long currentTimeMillis = System.currentTimeMillis();
            long j = currentTimeMillis / 1000;
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "getDownloadInstallTask currentTimeMillis = %s, currentTimeSecond = %s", Long.valueOf(currentTimeMillis), Long.valueOf(j));
            newTaskBuilder.setClickTime(Long.valueOf(j));
        }
        DetailPageCtrl hnadsl = gVar.hnadsl();
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "getDownloadInstallTask detailPageCtrl: " + hnadsl, new Object[0]);
        if (z && hnadsl != null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "getDownloadInstallTask detailPageCtrl partner = %s, ts = %s, detailType = %d, downloadType = %d", hnadsl.getPartner(), hnadsl.getTs(), Integer.valueOf(hnadsl.getDetailType()), Integer.valueOf(hnadsl.getDownloadType()));
            int detailType = hnadsl.getDetailType();
            if (detailType != 0 && detailType != 1) {
                newTaskBuilder.setPartner(hnadsl.getPartner() == null ? "" : hnadsl.getPartner()).setAuthSign(hnadsl.getSign() == null ? "" : hnadsl.getSign()).setTs(hnadsl.getTs() != null ? hnadsl.getTs() : "").setDetailType(hnadsl.getDetailType()).setDownloadType(hnadsl.getDownloadType());
            }
        } else {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "getDownloadInstallTask download partner = %s, ts = %s", gVar.b(), Long.valueOf(gVar.p()));
            newTaskBuilder.setPartner(gVar.b()).setAuthSign(gVar.j()).setTs(String.valueOf(gVar.p()));
        }
        return newTaskBuilder;
    }

    private void hnadsa(LinkedHashMap<String, String> linkedHashMap) {
        String hnadsb = com.hihonor.adsdk.base.init.j.b.hnadsa().hnadsb();
        linkedHashMap.put(com.hihonor.adsdk.base.g.j.e.c.hnadsk, hnadsb);
        linkedHashMap.put(com.hihonor.adsdk.base.g.j.e.c.hnadsl, com.hihonor.adsdk.base.j.b.hnadsc(hnadsb.getBytes(StandardCharsets.UTF_8)));
        linkedHashMap.put(com.hihonor.adsdk.base.g.j.e.c.hnadss, com.hihonor.adsdk.base.g.j.a.hnadsa().hnadsh);
    }

    private void hnadsa(int i, int i2, LinkedHashMap<String, String> linkedHashMap) {
        String str;
        try {
            str = z.hnadsa(new JSONObject().put(a.InterfaceC0463a.hnadsd, i).put("installType", i2).toString());
        } catch (JSONException e) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsc, "setSuccessExt, Set ext exception., Exception: " + e.getMessage(), new Object[0]);
            str = "";
        }
        linkedHashMap.put(com.hihonor.adsdk.base.g.j.e.c.hnadsp, str);
    }

    private String hnadsa(String str, LinkedHashMap<String, String> linkedHashMap) {
        for (String str2 : linkedHashMap.keySet()) {
            String str3 = linkedHashMap.get(str2);
            if (TextUtils.isEmpty(str3)) {
                str3 = "";
            }
            str = str.replace(str2, Uri.encode(str3));
        }
        return str;
    }

    private List<String> hnadsa(List<String> list, LinkedHashMap<String, String> linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(hnadsa(it.next(), linkedHashMap));
        }
        return arrayList;
    }

    private AdAppReport hnadsa(g gVar) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "getAdAppReport", new Object[0]);
        AdAppReport adAppReport = new AdAppReport();
        adAppReport.setAdId(gVar.hnadsa());
        adAppReport.setAdType(String.valueOf(gVar.hnadsb()));
        adAppReport.setAdUnitId(gVar.hnadsc());
        adAppReport.setChannelInfo(gVar.hnadsg());
        adAppReport.setExtraJson(gVar.hnadsq());
        adAppReport.setAdRequestId(gVar.g());
        HnAdConfig cfg = HnAds.get().getCfg();
        if (cfg != null && !TextUtils.isEmpty(cfg.getAppId())) {
            adAppReport.setMediaId(cfg.getAppId());
        }
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsc, (Object) ("getAdAppReport adAppReport = " + adAppReport));
        return adAppReport;
    }

    private void hnadsa(boolean z, BaseAd baseAd, int i) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "reportOpenMarketDetailPage", new Object[0]);
        if (Objects.isNull(baseAd)) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsc, "reportOpenMarketDetailPage , but ad is null", new Object[0]);
            return;
        }
        com.hihonor.adsdk.base.g.j.d.h1.a hnadsa = com.hihonor.adsdk.base.g.j.g.b.hnadsa(baseAd);
        if (z) {
            new j(baseAd, baseAd.getAdUnitId(), hnadsa, baseAd.getSequence(), 1).hnadsa(com.hihonor.adsdk.base.g.j.e.a.C0, String.valueOf(baseAd.getLandingPageType())).hnadsa(com.hihonor.adsdk.base.g.j.e.a.D0, String.valueOf(baseAd.getNewLandingPageType())).hnadsa(com.hihonor.adsdk.base.g.j.e.a.w0, String.valueOf(i)).hnadsa(com.hihonor.adsdk.base.g.j.e.a.g1, String.valueOf(hnadsa(baseAd.getDetailPageCtrl()))).hnadse();
            new com.hihonor.adsdk.base.g.k.c.g(1, 0).hnadsa(baseAd, baseAd.getTrackUrl().getDpSuccess());
            return;
        }
        com.hihonor.adsdk.base.g.j.d.h1.b bVar = new com.hihonor.adsdk.base.g.j.d.h1.b();
        bVar.hnadsc(String.valueOf(baseAd.getSequence()));
        bVar.hnadsb(String.valueOf(1));
        bVar.hnadse(baseAd.getDeeplinkUrl());
        bVar.hnadsd(String.valueOf(baseAd.getLandingPageType()));
        bVar.hnadsf(String.valueOf(baseAd.getNewLandingPageType()));
        new i(baseAd.getAdUnitId(), hnadsa, bVar, ErrorCode.AD_WEB_MARKET_ERROR, ErrorCode.STR_AD_WEB_MARKET_ERROR).hnadsa("index", String.valueOf(baseAd.getItemPosition())).hnadsa(com.hihonor.adsdk.base.g.j.e.a.w0, String.valueOf(i)).hnadsa(com.hihonor.adsdk.base.g.j.e.a.g1, String.valueOf(hnadsa(baseAd.getDetailPageCtrl()))).hnadse();
        new f(ErrorCode.AD_WEB_MARKET_ERROR, ErrorCode.STR_AD_WEB_MARKET_ERROR, 1, 0).hnadsa(baseAd, baseAd.getTrackUrl().getCommons());
    }

    private int hnadsa(DetailPageCtrl detailPageCtrl) {
        if (detailPageCtrl == null) {
            return 2;
        }
        return detailPageCtrl.getDetailType();
    }

    public boolean hnadsa(BaseAd baseAd, Activity activity, int i) {
        boolean hnadsa;
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "openMarketDetailPage", new Object[0]);
        if (activity != null && baseAd != null) {
            DownloadInstallTask hnadsa2 = hnadsa((Context) activity, com.hihonor.adsdk.base.download.f.hnadsa(baseAd).hnadsa(), 0, true);
            if (hnadsa2 == null) {
                com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "openMarketDetailPage downloadInstallTask is null", new Object[0]);
                return false;
            }
            DetailPageCtrl detailPageCtrl = baseAd.getDetailPageCtrl();
            if (detailPageCtrl == null) {
                hnadsa = hnadsa(activity, hnadsa2);
            } else {
                int detailType = detailPageCtrl.getDetailType();
                if (detailType != 0 && detailType != 1) {
                    hnadsa = hnadsa(activity, hnadsa2);
                } else {
                    hnadsa = hnadsa(activity, hnadsa2, detailPageCtrl.getDetailType(), 2);
                }
            }
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "openMarketDetailPage isOpenDetailPageSuccess = %s", Boolean.valueOf(hnadsa));
            hnadsa(hnadsa, baseAd, i);
            if (hnadsa) {
                e.hnadsa().hnadsa(baseAd.getAppPackage());
            }
            return hnadsa;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "openMarketDetailPage context is null or ad is null", new Object[0]);
        return false;
    }

    private boolean hnadsa(Activity activity, DownloadInstallTask downloadInstallTask) {
        if (activity != null && downloadInstallTask != null) {
            return DownloadInstallClient.openDetailPage(activity, downloadInstallTask);
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "openDistributionStationsDetailPage context is null or downloadInstallTask is null", new Object[0]);
        return false;
    }

    private boolean hnadsa(Activity activity, DownloadInstallTask downloadInstallTask, int i, int i2) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "openNoDistributionStationsDetailPage detailType = %d, screenType = %d", Integer.valueOf(i), Integer.valueOf(i2));
        if (activity != null && downloadInstallTask != null) {
            return DownloadInstallClient.openDetailPage(activity, downloadInstallTask, i, i2);
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "openNoDistributionStationsDetailPage context is null or downloadInstallTask is null", new Object[0]);
        return false;
    }

    public void hnadsa(boolean z, String str) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "reportOpenTrafficDownloadPage isOpenTrafficDownloadPage = %b", Boolean.valueOf(z));
        g hnadsa = hnadsa(str);
        if (hnadsa == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "reportOpenTrafficDownloadPage adDIInfo is null", new Object[0]);
        } else if (z) {
            new com.hihonor.adsdk.base.g.j.d.g1.c(com.hihonor.adsdk.base.g.j.g.c.hnadsa(hnadsa), hnadsa.h(), String.valueOf(1), hnadsa.hnadsc(), com.hihonor.adsdk.base.g.j.g.b.hnadsa(hnadsa)).hnadse();
            new p(hnadsa.h()).hnadsc(hnadsa.hnadsa(), hnadsa.hnadsc(), hnadsa.g(), hnadsa.hnadsj());
        }
    }

    public g hnadsa(String str) {
        com.hihonor.adsdk.base.download.f hnadsa = d.hnadsa().hnadsa(str);
        if (hnadsa == null) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, "onOpenApp adDIHandler is null", new Object[0]);
            return null;
        }
        return hnadsa.hnadsa();
    }
}
