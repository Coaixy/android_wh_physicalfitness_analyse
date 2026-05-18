package com.kwad.sdk.core.adlog;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.ads.nativead.DetailedCreativeType;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.report.h;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.f;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.au;
import com.kwad.sdk.utils.bi;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private static ExecutorService aKV = GlobalThreadPools.NS();
    public static JSONObject aKW;
    public static boolean aKX;

    @KsJson
    public static class a extends com.kwad.sdk.core.response.a.a {
        public int code;
        public String msg;

        public a(int i, String str) {
            this.code = i;
            this.msg = str;
        }
    }

    private static boolean I(AdInfo adInfo) {
        f fVar = (f) ServiceProvider.get(f.class);
        if (fVar == null) {
            return false;
        }
        String aC = com.kwad.sdk.core.response.b.a.aC(adInfo);
        if (TextUtils.isEmpty(aC)) {
            return false;
        }
        return au.aw(fVar.getContext(), aC);
    }

    private static int IP() {
        return as.isOrientationPortrait() ? 2 : 1;
    }

    public static void a(AdTemplate adTemplate, com.kwad.sdk.core.adlog.c.a aVar, @Nullable JSONObject jSONObject) {
        if (aVar != null) {
            try {
                if (adTemplate.fromCache) {
                    aVar.a(h.cD(adTemplate));
                }
                aVar.e(adTemplate, null, null);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
                return;
            }
        }
        a(adTemplate, 2, aVar, jSONObject);
    }

    public static void c(final AdTemplate adTemplate, final JSONObject jSONObject) {
        aKV.submit(new bi() { // from class: com.kwad.sdk.core.adlog.c.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                a.C0779a c0779a = new a.C0779a();
                c0779a.aKz = AdTemplate.this.downLoadType;
                com.kwad.sdk.core.adlog.c.b dV = new com.kwad.sdk.core.adlog.c.b().b(c0779a).dV(AdTemplate.this.downloadSource);
                c.a(AdTemplate.this, dV);
                c.a(AdTemplate.this, 31, dV.Jd(), jSONObject);
                AdInfo eM = e.eM(AdTemplate.this);
                au.az(eM.downloadFilePath, eM.downloadId);
            }
        });
    }

    public static void cj(AdTemplate adTemplate) {
        v(adTemplate, 4);
    }

    public static void ck(AdTemplate adTemplate) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.downloadSource = adTemplate.downloadSource;
        adTemplate.downLoadType = 3;
        aVar.a(new a.C0779a());
        aVar.Ql.aKz = adTemplate.downLoadType;
        a(adTemplate, 30, aVar, (JSONObject) null);
    }

    public static void cl(AdTemplate adTemplate) {
        v(adTemplate, 36);
    }

    public static void cm(AdTemplate adTemplate) {
        v(adTemplate, 38);
    }

    public static void cn(AdTemplate adTemplate) {
        v(adTemplate, 41);
    }

    public static void co(AdTemplate adTemplate) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLO = com.kwad.sdk.core.response.b.a.aC(e.eM(adTemplate));
        a(adTemplate, 768, aVar, new JSONObject());
    }

    public static void cp(@Nullable AdTemplate adTemplate) {
        f(adTemplate, null);
    }

    public static void cq(@Nullable AdTemplate adTemplate) {
        g(adTemplate, null);
    }

    public static void cr(@Nullable AdTemplate adTemplate) {
        v(adTemplate, 58);
    }

    public static void cs(AdTemplate adTemplate) {
        v(adTemplate, DetailedCreativeType.LONG_TEXT);
    }

    public static void ct(AdTemplate adTemplate) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.downloadStatus = com.kwad.sdk.core.response.b.a.bE(e.eM(adTemplate));
        com.kwad.sdk.core.d.c.d("AdReportManager", "reportDownloadCardClose downloadStatus=" + aVar.downloadStatus);
        a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_READ_RETRY_COUNT, aVar, (JSONObject) null);
    }

    public static void cu(AdTemplate adTemplate) {
        v(adTemplate, 722);
    }

    public static void cv(AdTemplate adTemplate) {
        v(adTemplate, 721);
    }

    public static void cw(AdTemplate adTemplate) {
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKK = com.kwad.sdk.core.response.b.a.dE(e.eM(adTemplate)) ? 1 : 0;
        c0779a.aKR = 1;
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        bVar.b(c0779a);
        a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, bVar.Jd(), (JSONObject) null);
    }

    public static void cx(@Nullable AdTemplate adTemplate) {
        a(adTemplate, 1031, (com.kwad.sdk.core.adlog.c.a) null, (JSONObject) null);
    }

    private static boolean cy(AdTemplate adTemplate) {
        if (e.eE(adTemplate)) {
            return true;
        }
        f fVar = (f) ServiceProvider.get(f.class);
        return fVar != null && fVar.bj(adTemplate);
    }

    public static void d(AdTemplate adTemplate, JSONObject jSONObject) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.downloadSource = adTemplate.downloadSource;
        aVar.a(new a.C0779a());
        aVar.Ql.aKz = adTemplate.downLoadType;
        a(adTemplate, 35, aVar, jSONObject);
    }

    public static void e(final AdTemplate adTemplate, final JSONObject jSONObject) {
        aKV.submit(new bi() { // from class: com.kwad.sdk.core.adlog.c.2
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                AdInfo eM = e.eM(AdTemplate.this);
                int aA = au.aA(eM.downloadId, com.kwad.sdk.core.response.b.a.aC(eM));
                com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
                AdTemplate adTemplate2 = AdTemplate.this;
                aVar.downloadSource = adTemplate2.downloadSource;
                aVar.aLJ = aA;
                aVar.aLK = adTemplate2.installFrom;
                aVar.a(new a.C0779a());
                a.C0779a c0779a = aVar.Ql;
                AdTemplate adTemplate3 = AdTemplate.this;
                c0779a.aKz = adTemplate3.downLoadType;
                c.a(adTemplate3, 32, aVar, jSONObject);
            }
        });
    }

    public static void f(@Nullable AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        d(adTemplate, 399, jSONObject);
    }

    public static void g(@Nullable AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        d(adTemplate, 400, jSONObject);
    }

    public static void h(AdTemplate adTemplate, JSONObject jSONObject) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLu = 1;
        a.C0779a c0779a = new a.C0779a();
        aVar.Ql = c0779a;
        c0779a.templateId = "101";
        a(adTemplate, 3, aVar, (JSONObject) null);
    }

    public static void i(@Nullable AdTemplate adTemplate, boolean z) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        a.C0779a c0779a = new a.C0779a();
        if (z) {
            c0779a.aKD = 1;
        } else {
            c0779a.aKD = 2;
        }
        aVar.a(c0779a);
        a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, aVar, (JSONObject) null);
    }

    public static void j(AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        d(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, jSONObject);
    }

    public static void k(AdTemplate adTemplate, int i) {
        adTemplate.mInstallApkFromSDK = true;
        adTemplate.mInstallApkFormUser = i == 1;
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aMa = i;
        aVar.a(new a.C0779a());
        aVar.Ql.aKz = adTemplate.downLoadType;
        a(adTemplate, 37, aVar, (JSONObject) null);
    }

    public static void l(AdTemplate adTemplate, int i) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.Qm = i;
        a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_READ_BLOCK_MODE, aVar, (JSONObject) null);
    }

    public static void m(@Nullable AdTemplate adTemplate, int i) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLI = i;
        d(adTemplate, "wxsmallapp", 1, aVar);
    }

    public static void n(@Nullable AdTemplate adTemplate, int i) {
        h(adTemplate, i, 0);
    }

    public static void o(AdTemplate adTemplate, int i) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLt = i;
        a(adTemplate, 759, aVar, (JSONObject) null);
    }

    public static void p(AdTemplate adTemplate, int i) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLs = i;
        a(adTemplate, 28, aVar, (JSONObject) null);
    }

    public static void q(AdTemplate adTemplate, int i) {
        if (adTemplate == null) {
            return;
        }
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLO = com.kwad.sdk.core.response.b.a.aC(e.eM(adTemplate));
        a(adTemplate, i, aVar, new JSONObject());
    }

    public static void r(AdTemplate adTemplate, int i) {
        a(adTemplate, i, new com.kwad.sdk.core.adlog.c.a(), new JSONObject());
    }

    @Deprecated
    public static void s(AdTemplate adTemplate, int i) {
        e(adTemplate, null, new com.kwad.sdk.core.adlog.c.b().dU(i));
    }

    public static void t(AdTemplate adTemplate, int i) {
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKK = com.kwad.sdk.core.response.b.a.dE(e.eM(adTemplate)) ? 1 : 0;
        c0779a.aKR = i;
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        bVar.b(c0779a);
        a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, bVar.Jd(), (JSONObject) null);
    }

    public static void u(@Nullable AdTemplate adTemplate, int i) {
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKP = i;
        bVar.b(c0779a);
        a(adTemplate, 1032, bVar.Jd(), (JSONObject) null);
    }

    private static void v(AdTemplate adTemplate, int i) {
        a(adTemplate, i, (com.kwad.sdk.core.adlog.c.a) null, new JSONObject());
    }

    public static boolean b(@NonNull AdTemplate adTemplate, @Nullable JSONObject jSONObject, @Nullable com.kwad.sdk.core.adlog.c.b bVar) {
        if (adTemplate.mPvReported) {
            return false;
        }
        adTemplate.mPvReported = true;
        AdInfo eM = e.eM(adTemplate);
        if (bVar == null) {
            bVar = new com.kwad.sdk.core.adlog.c.b();
        }
        bVar.eg(IP());
        com.kwad.sdk.core.adlog.c.a Jd = bVar.Jd();
        if (adTemplate.fromCache) {
            Jd.a(h.cD(adTemplate));
        }
        Jd.aLV = I(eM) ? 1 : 0;
        return a(adTemplate, 1, Jd, jSONObject);
    }

    public static void c(@Nullable AdTemplate adTemplate, String str, int i, com.kwad.sdk.core.adlog.c.a aVar) {
        if (aVar == null) {
            aVar = new com.kwad.sdk.core.adlog.c.a();
        }
        aVar.aLG = i;
        if (!str.equals("")) {
            aVar.aLH = str;
        }
        a(adTemplate, 320, aVar, (JSONObject) null);
    }

    public static void e(AdTemplate adTemplate, JSONObject jSONObject, @Nullable com.kwad.sdk.core.adlog.c.b bVar) {
        if (bVar == null) {
            bVar = new com.kwad.sdk.core.adlog.c.b();
        }
        com.kwad.sdk.core.adlog.c.a Jd = bVar.Jd();
        Jd.e(adTemplate, null, null);
        a(adTemplate, 141, Jd, jSONObject);
    }

    public static void j(AdTemplate adTemplate, boolean z) {
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKA = 1;
        bVar.b(c0779a);
        if (z) {
            bVar.eb(33);
        }
        a(adTemplate, 804, bVar.Jd(), (JSONObject) null);
    }

    public static void n(AdTemplate adTemplate, long j) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLT = j;
        a(adTemplate, 401, aVar, (JSONObject) null);
    }

    public static void l(@Nullable AdTemplate adTemplate, long j) {
        a(adTemplate, 52, com.kwad.sdk.core.adlog.c.a.Jb().ay(j), (JSONObject) null);
    }

    public static void m(AdTemplate adTemplate, long j) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLx = j;
        a(adTemplate, 600, aVar, (JSONObject) null);
    }

    @Deprecated
    public static void a(AdTemplate adTemplate, int i, @Nullable al.a aVar) {
        com.kwad.sdk.core.adlog.c.a aVar2 = new com.kwad.sdk.core.adlog.c.a();
        aVar2.mO = i;
        int i2 = adTemplate.swipeAngle;
        if (i2 != 0) {
            aVar2.aMe = i2;
        }
        if (aVar != null) {
            aVar2.mQ = aVar;
        }
        a(adTemplate, aVar2, (JSONObject) null);
    }

    public static void d(@Nullable AdTemplate adTemplate, String str, int i, com.kwad.sdk.core.adlog.c.a aVar) {
        aVar.aLG = i;
        if (!str.equals("")) {
            aVar.aLH = str;
        }
        a(adTemplate, 321, aVar, (JSONObject) null);
    }

    public static void h(@Nullable AdTemplate adTemplate, int i, int i2) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLU = i;
        aVar.Qn = i2;
        a(adTemplate, 323, aVar, (JSONObject) null);
    }

    public static void l(@Nullable AdTemplate adTemplate, boolean z) {
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKE = z;
        bVar.b(c0779a);
        a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, bVar.Jd(), (JSONObject) null);
    }

    public static void c(AdTemplate adTemplate, @Nullable JSONObject jSONObject, com.kwad.sdk.core.adlog.c.b bVar) {
        a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_PACKET_RECV_TIME, bVar != null ? bVar.Jd() : null, (JSONObject) null);
    }

    public static void i(AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        d(adTemplate, 501, jSONObject);
    }

    public static void i(AdTemplate adTemplate, int i, int i2) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLv = 69;
        aVar.aLQ = i;
        aVar.aLR = i2;
        a(adTemplate, 501, aVar, (JSONObject) null);
    }

    public static void j(@Nullable AdTemplate adTemplate, int i, int i2) {
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKP = i;
        c0779a.aKQ = i2;
        bVar.b(c0779a);
        a(adTemplate, 1030, bVar.Jd(), (JSONObject) null);
    }

    public static void k(AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        d(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_PACKET_RECV_TIME, jSONObject);
    }

    public static void c(AdTemplate adTemplate, int i, @Nullable JSONObject jSONObject) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLO = com.kwad.sdk.core.response.b.a.aC(e.eM(adTemplate));
        aVar.aLv = 93;
        a(adTemplate, 140, aVar, (JSONObject) null);
    }

    public static void k(AdTemplate adTemplate, boolean z) {
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKA = 2;
        bVar.b(c0779a);
        if (z) {
            bVar.eb(33);
        }
        a(adTemplate, 804, bVar.Jd(), (JSONObject) null);
    }

    public static void d(@Nullable AdTemplate adTemplate, String str, int i, int i2) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLG = i;
        if (aVar.Ql == null) {
            aVar.Ql = new a.C0779a();
        }
        aVar.Ql.aKT = i2;
        if (!str.equals("")) {
            aVar.aLH = str;
        }
        a(adTemplate, 803, aVar, (JSONObject) null);
    }

    public static void h(@Nullable AdTemplate adTemplate, boolean z) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        a.C0779a c0779a = new a.C0779a();
        if (z) {
            c0779a.aKD = 1;
        } else {
            c0779a.aKD = 2;
        }
        aVar.a(c0779a);
        a(adTemplate, 323, aVar, (JSONObject) null);
    }

    public static void a(AdTemplate adTemplate, com.kwad.sdk.core.adlog.c.b bVar, JSONObject jSONObject) {
        a(adTemplate, bVar != null ? bVar.Jd() : null, jSONObject);
    }

    public static void b(AdTemplate adTemplate, com.kwad.sdk.core.adlog.c.b bVar, @Nullable JSONObject jSONObject) {
        a(adTemplate, 3, bVar != null ? bVar.Jd() : null, jSONObject);
    }

    public static void a(AdTemplate adTemplate, long j, @Nullable JSONObject jSONObject) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        a.C0779a c0779a = new a.C0779a();
        if (j != -1) {
            c0779a.duration = j;
            aVar.Ql = c0779a;
        }
        a(adTemplate, 934, aVar, (JSONObject) null);
    }

    public static void b(AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.downloadSource = adTemplate.downloadSource;
        aVar.a(new a.C0779a());
        aVar.Ql.aKz = adTemplate.downLoadType;
        a(adTemplate, 34, aVar, jSONObject);
    }

    public static void k(@Nullable AdTemplate adTemplate, int i, int i2) {
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKP = i;
        c0779a.aKQ = i2;
        bVar.b(c0779a);
        a(adTemplate, 1033, bVar.Jd(), (JSONObject) null);
    }

    public static void d(AdTemplate adTemplate, @Nullable JSONObject jSONObject, com.kwad.sdk.core.adlog.c.b bVar) {
        if (bVar == null) {
            bVar = new com.kwad.sdk.core.adlog.c.b();
        }
        com.kwad.sdk.core.adlog.c.a Jd = bVar.Jd();
        Jd.e(adTemplate, null, null);
        a(adTemplate, 140, Jd, jSONObject);
    }

    @Deprecated
    public static void a(AdTemplate adTemplate, int i, long j, @Nullable JSONObject jSONObject) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLu = i;
        a.C0779a c0779a = new a.C0779a();
        c0779a.duration = j;
        aVar.Ql = c0779a;
        a(adTemplate, 3, aVar, jSONObject);
    }

    public static void b(@Nullable AdTemplate adTemplate, String str, int i, com.kwad.sdk.core.adlog.c.a aVar) {
        if (aVar == null) {
            aVar = new com.kwad.sdk.core.adlog.c.a();
        }
        aVar.aLG = i;
        if (!str.equals("")) {
            aVar.aLH = str;
        }
        a(adTemplate, 1039, aVar, (JSONObject) null);
    }

    private static void d(AdTemplate adTemplate, int i, JSONObject jSONObject) {
        a(adTemplate, i, (com.kwad.sdk.core.adlog.c.a) null, jSONObject);
    }

    public static void a(AdTemplate adTemplate, int i, long j, int i2, long j2, @Nullable JSONObject jSONObject) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.zw = j;
        aVar.aLX = i2;
        aVar.aLu = i;
        a.C0779a c0779a = new a.C0779a();
        c0779a.duration = j2;
        aVar.Ql = c0779a;
        a(adTemplate, 3, aVar, (JSONObject) null);
    }

    public static void b(@Nullable AdTemplate adTemplate, com.kwad.sdk.core.adlog.c.a aVar, long j) {
        aVar.aLS = j;
        a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_VIDEO_DIFF_THRESHOLD, aVar, (JSONObject) null);
    }

    public static void b(@Nullable AdTemplate adTemplate, com.kwad.sdk.core.adlog.c.a aVar) {
        a(adTemplate, 59, aVar, (JSONObject) null);
    }

    @Deprecated
    public static void b(AdTemplate adTemplate, int i, @Nullable JSONObject jSONObject) {
        d(adTemplate, jSONObject, new com.kwad.sdk.core.adlog.c.b().dU(i));
    }

    public static void a(AdTemplate adTemplate, @Nullable JSONObject jSONObject) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.downloadSource = adTemplate.downloadSource;
        aVar.a(new a.C0779a());
        aVar.Ql.aKz = adTemplate.downLoadType;
        a(adTemplate, 33, aVar, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(AdTemplate adTemplate, com.kwad.sdk.core.adlog.c.b bVar) {
        AdInfo eM = e.eM(adTemplate);
        String str = eM.downloadFilePath;
        if (str == null) {
            return;
        }
        String aC = com.kwad.sdk.core.response.b.a.aC(eM);
        String hV = au.hV(str);
        if (hV == null || TextUtils.isEmpty(hV) || hV.equals(aC)) {
            return;
        }
        bVar.ec(hV);
        bVar.eb(aC);
        eM.adBaseInfo.appPackageName = hV;
    }

    public static void a(AdTemplate adTemplate, a aVar) {
        com.kwad.sdk.core.adlog.c.a aVar2 = new com.kwad.sdk.core.adlog.c.a();
        aVar2.aLL = aVar.toJson().toString();
        aVar2.a(new a.C0779a());
        aVar2.Ql.aKz = adTemplate.downLoadType;
        a(adTemplate, 40, aVar2, (JSONObject) null);
    }

    public static void a(@Nullable AdTemplate adTemplate, String str, int i, com.kwad.sdk.core.adlog.c.a aVar) {
        if (aVar == null) {
            aVar = new com.kwad.sdk.core.adlog.c.a();
        }
        aVar.aLG = i;
        if (!str.equals("")) {
            aVar.aLH = str;
        }
        a(adTemplate, 1038, aVar, (JSONObject) null);
    }

    public static void a(@Nullable AdTemplate adTemplate, String str, int i) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLG = 1;
        if (!str.equals("")) {
            aVar.aLH = str;
        }
        a(adTemplate, 803, aVar, (JSONObject) null);
    }

    public static void a(@Nullable AdTemplate adTemplate, com.kwad.sdk.core.adlog.c.a aVar) {
        a(adTemplate, 50, aVar, (JSONObject) null);
    }

    public static void a(@Nullable AdTemplate adTemplate, com.kwad.sdk.core.adlog.c.a aVar, long j) {
        aVar.aLS = j;
        a(adTemplate, 51, aVar, (JSONObject) null);
    }

    public static void a(AdTemplate adTemplate, int i, @Nullable JSONObject jSONObject) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.aLs = i;
        a(adTemplate, 402, aVar, jSONObject);
    }

    public static void a(AdTemplate adTemplate, int i, AdExposureFailedReason adExposureFailedReason) {
        if (i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == -9999 || i == 6) {
            com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
            aVar.aLy = i;
            if (adExposureFailedReason != null) {
                aVar.aLz = adExposureFailedReason.winEcpm;
                try {
                    int i2 = adExposureFailedReason.adnType;
                    aVar.adnType = i2;
                    if (i2 == 2) {
                        aVar.adnName = adExposureFailedReason.adnName;
                    }
                    if (!TextUtils.isEmpty(adExposureFailedReason.adUserName)) {
                        aVar.aLA = adExposureFailedReason.adUserName;
                    }
                    if (!TextUtils.isEmpty(adExposureFailedReason.adTitle)) {
                        aVar.aLB = adExposureFailedReason.adTitle;
                    }
                    if (!TextUtils.isEmpty(adExposureFailedReason.adRequestId)) {
                        aVar.aLC = adExposureFailedReason.adRequestId;
                    }
                    aVar.aLD = adExposureFailedReason.isShow;
                    aVar.aLE = adExposureFailedReason.isClick;
                    aVar.adnMaterialType = adExposureFailedReason.adnMaterialType;
                    aVar.adnMaterialUrl = adExposureFailedReason.adnMaterialUrl;
                } catch (Throwable unused) {
                }
            }
            a(adTemplate, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_START_TIME, aVar, (JSONObject) null);
        }
    }

    public static void a(AdTemplate adTemplate, int i, JSONObject jSONObject, String str) {
        com.kwad.sdk.core.adlog.c.a aVar = new com.kwad.sdk.core.adlog.c.a();
        aVar.Qk = str;
        a(adTemplate, i, aVar, jSONObject);
    }

    public static void a(@Nullable AdTemplate adTemplate, boolean z, int i) {
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKE = z;
        bVar.b(c0779a);
        bVar.eh(i);
        a(adTemplate, 935, bVar.Jd(), (JSONObject) null);
    }

    public static void a(AdTemplate adTemplate, String str, String str2, int i) {
        com.kwad.sdk.core.adlog.c.b bVar = new com.kwad.sdk.core.adlog.c.b();
        a.C0779a c0779a = new a.C0779a();
        c0779a.aKK = com.kwad.sdk.core.response.b.a.dE(e.eM(adTemplate)) ? 1 : 0;
        c0779a.aKM = str;
        c0779a.aKN = str2;
        c0779a.aKO = i;
        bVar.b(c0779a);
        a(adTemplate, 1024, bVar.Jd(), (JSONObject) null);
    }

    public static boolean a(@Nullable AdTemplate adTemplate, int i, @Nullable com.kwad.sdk.core.adlog.c.a aVar, @Nullable JSONObject jSONObject) {
        if (adTemplate == null || !cy(adTemplate)) {
            return false;
        }
        if (aVar == null) {
            aVar = new com.kwad.sdk.core.adlog.c.a();
        }
        aVar.aLW = com.kwad.sdk.core.response.b.a.aX(e.eM(adTemplate));
        aVar.adxResult = adTemplate.adxResult;
        if (i == 2 && aKX) {
            if (aVar.Ql == null) {
                aVar.Ql = new a.C0779a();
            }
            aVar.Ql.aKG = aKW;
        }
        if (i == 1 && e.eG(adTemplate) == 4 && com.kwad.sdk.core.response.b.a.dA(e.eM(adTemplate))) {
            if (aVar.Ql == null) {
                aVar.Ql = new a.C0779a();
            }
            aVar.Ql.aKF = com.kwad.sdk.core.response.b.a.dB(e.eM(adTemplate));
        }
        if (i == 1 || i == 2) {
            if (aVar.Ql == null) {
                aVar.Ql = new a.C0779a();
            }
            aVar.Ql.aKK = com.kwad.sdk.core.response.b.a.dE(e.eM(adTemplate)) ? 1 : 0;
            if (AdTemplate.isInnerEcCancelDowngrade) {
                aVar.Ql.aKL = 1;
            }
        }
        aVar.adTemplate = adTemplate;
        aVar.aJX = i;
        aVar.aLr = jSONObject;
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        com.kwad.sdk.core.d.c.d("AdReportManager", sb.toString());
        b.a(aVar);
        return true;
    }
}
