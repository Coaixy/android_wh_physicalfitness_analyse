package com.hihonor.adsdk.base.g.k.c;

import android.net.Uri;
import android.text.TextUtils;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.adsdk.base.HnAds;
import com.hihonor.adsdk.base.api.BaseAd;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.dp.AdDatabase;
import com.hihonor.adsdk.base.dp.entity.AdTrack;
import com.hihonor.adsdk.base.g.j.e.a;
import com.hihonor.adsdk.base.g.k.c.k0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class k0 {
    public static final int hnadsb = 2;
    private static final String hnadsc = "BaseTrack";
    protected final LinkedHashMap<String, String> hnadsa = new LinkedHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsb(String str, String str2, String str3, List list) {
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsc, (Object) "call on report.");
        hnadsa(str, str2, str3, list);
    }

    public int hnadsa() {
        return 2;
    }

    public abstract int hnadsb();

    public int hnadsc() {
        return 0;
    }

    public void hnadsd() {
        String hnadsb2 = com.hihonor.adsdk.base.init.j.b.hnadsa().hnadsb();
        this.hnadsa.put(com.hihonor.adsdk.base.g.j.e.c.hnadsk, hnadsb2);
        this.hnadsa.put(com.hihonor.adsdk.base.g.j.e.c.hnadsl, com.hihonor.adsdk.base.j.b.hnadsc(hnadsb2.getBytes(StandardCharsets.UTF_8)));
        this.hnadsa.put(com.hihonor.adsdk.base.g.j.e.c.hnadsq, String.valueOf(System.currentTimeMillis()));
        this.hnadsa.put(com.hihonor.adsdk.base.g.j.e.c.hnadsr, String.valueOf(hnadsa()));
        this.hnadsa.put(com.hihonor.adsdk.base.g.j.e.c.hnadss, com.hihonor.adsdk.base.g.j.a.hnadsa().hnadsh);
    }

    public void hnadsa(int i, int i2) {
        String str;
        try {
            str = com.hihonor.adsdk.common.f.z.hnadsa(new JSONObject().put(a.InterfaceC0463a.hnadsd, i).put("installType", i2).toString());
        } catch (JSONException e) {
            com.hihonor.adsdk.common.b.b.hnadse(hnadsc, "setExt, Set ext exception, Exception: " + e.getMessage(), new Object[0]);
            str = "";
        }
        this.hnadsa.put(com.hihonor.adsdk.base.g.j.e.c.hnadsp, str);
    }

    public void hnadsc(final String str, final String str2, final String str3, final List<String> list) {
        if (list == null || list.isEmpty()) {
            com.hihonor.adsdk.common.b.b.hnadsa(hnadsc, (Object) "execute track report, but trackUrls is null");
        } else {
            com.hihonor.adsdk.common.f.a0.hnadse(new Runnable() { // from class: os1
                @Override // java.lang.Runnable
                public final void run() {
                    k0.this.hnadsb(str, str2, str3, list);
                }
            });
        }
    }

    public String hnadsa(String str) {
        for (String str2 : this.hnadsa.keySet()) {
            String str3 = this.hnadsa.get(str2);
            if (TextUtils.isEmpty(str3)) {
                str3 = "";
            }
            str = str.replace(str2, Uri.encode(str3));
        }
        return str;
    }

    public void hnadsa(String str, String str2) {
        hnadsc("", str, str2, Collections.singletonList(com.hihonor.adsdk.base.net.p.a.hnadsa() + c.h2.hnadsd));
    }

    public void hnadsa(BaseAd baseAd, List<String> list) {
        String str;
        String str2;
        String str3;
        if (Objects.nonNull(baseAd)) {
            str = baseAd.getAdId();
            str3 = baseAd.getAdUnitId();
            str2 = baseAd.getRequestId();
        } else {
            str = "";
            str2 = "";
            str3 = str2;
        }
        hnadsc(str, str3, str2, list);
    }

    private void hnadsa(String str, String str2, String str3, List<String> list) {
        com.hihonor.adsdk.common.b.b.hnadsa(hnadsc, (Object) "execute track report internal");
        long currentTimeMillis = System.currentTimeMillis();
        hnadsd();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            String hnadsa = hnadsa(it.next());
            AdTrack adTrack = new AdTrack();
            adTrack.setTrackUrl(hnadsa);
            adTrack.setTrackingType(hnadsb());
            adTrack.setTime(currentTimeMillis);
            adTrack.setReportState(0);
            adTrack.setReportTime(currentTimeMillis);
            adTrack.setReportCnt(0);
            adTrack.setBody(this.hnadsa.containsKey(com.hihonor.adsdk.base.g.j.e.c.hnadst) ? this.hnadsa.get(com.hihonor.adsdk.base.g.j.e.c.hnadst) : "");
            adTrack.setMethod(this.hnadsa.containsKey(com.hihonor.adsdk.base.g.j.e.c.hnadsu) ? this.hnadsa.get(com.hihonor.adsdk.base.g.j.e.c.hnadsu) : "GET");
            adTrack.setAdUnitId(str2);
            adTrack.setRequestId(str3);
            adTrack.setAdId(str);
            adTrack.setUrlType(hnadsc());
            adTrack.setRecordId(UUID.randomUUID().toString());
            com.hihonor.adsdk.common.b.b.hnadsa(hnadsc, (Object) ("============>TRACK-START trackUrl: " + hnadsa + ", reqMarker：" + str3 + ", body: " + adTrack.getBody()));
            arrayList.add(adTrack);
        }
        hnadsa(str2, str3, arrayList);
    }

    private void hnadsa(String str, String str2, List<AdTrack> list) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, ">>>>>>>>>>>>> onReportInternal enter", new Object[0]);
        try {
            try {
                AdDatabase hnadsa = AdDatabase.hnadsa(HnAds.get().getContext());
                if (hnadsa != null) {
                    List<Long> hnadsa2 = hnadsa.hnadsa().hnadsa(list);
                    com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, ">>>>>>>>>>>>> Start Insert Tracking , size=" + com.hihonor.adsdk.common.f.f.hnadsb((Collection<?>) hnadsa2), new Object[0]);
                    if (com.hihonor.adsdk.common.f.f.hnadsa((Collection<?>) hnadsa2)) {
                        com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, ">>>>>>>>>>>>> Start Report Tracking", new Object[0]);
                        com.hihonor.adsdk.base.g.k.a.hnadsa().hnadsa(list, true);
                        return;
                    } else {
                        for (int i = 0; i < hnadsa2.size(); i++) {
                            list.get(i).setId(hnadsa2.get(i).longValue());
                        }
                    }
                }
                com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, ">>>>>>>>>>>>> Start Report Tracking", new Object[0]);
                com.hihonor.adsdk.base.g.k.a.hnadsa().hnadsa(list, true);
            } catch (Exception e) {
                com.hihonor.adsdk.common.b.b.hnadse(hnadsc, "execute Task, execute track report error, Exception: " + e.getMessage(), new Object[0]);
                new com.hihonor.adsdk.base.g.j.d.x(str, com.hihonor.adsdk.base.g.j.g.b.hnadsa("", str2, -1, 0), ErrorCode.AD_TRACK_DB_ERR, ErrorCode.STR_AD_TRACK_DB_ERR + com.hihonor.adsdk.base.j.g.hnadsa(list) + ",Exception msg : " + e.getMessage()).hnadsa("code", String.valueOf(ErrorCode.AD_CODE_INSERT_BATCH_TRACK_ERROR)).hnadse();
                com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, ">>>>>>>>>>>>> Start Report Tracking", new Object[0]);
                com.hihonor.adsdk.base.g.k.a.hnadsa().hnadsa(list, true);
            }
        } catch (Throwable th) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadsc, ">>>>>>>>>>>>> Start Report Tracking", new Object[0]);
            com.hihonor.adsdk.base.g.k.a.hnadsa().hnadsa(list, true);
            throw th;
        }
    }
}
