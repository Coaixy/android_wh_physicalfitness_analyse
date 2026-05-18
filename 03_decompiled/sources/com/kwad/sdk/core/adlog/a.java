package com.kwad.sdk.core.adlog;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.ads.gf;
import com.igexin.assist.sdk.AssistPushConsts;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.b.e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.track.AdTrackLog;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.h;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.al;
import com.kwad.sdk.utils.br;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends com.kwad.sdk.core.network.b {
    int aKs;

    @NonNull
    private final com.kwad.sdk.core.adlog.c.a aKt;
    private final AdTemplate mAdTemplate;

    @KsJson
    /* renamed from: com.kwad.sdk.core.adlog.a$a, reason: collision with other inner class name */
    public static class C0779a extends com.kwad.sdk.core.response.a.a {
        public int aKA;
        public int aKB;
        public int aKC;
        public int aKD;
        public boolean aKE;
        public String aKF;
        public JSONObject aKG;
        public int aKI;
        public int aKJ;
        public int aKK;
        public int aKL;
        public String aKM;
        public String aKN;
        public int aKO;
        public int aKP;
        public int aKQ;
        public int aKR;

        @Nullable
        public AdTrackLog aKS;
        public int aKT;
        public int aKu;
        public String aKv;
        public String aKw;
        public String aKy;
        public int aKz;
        public String templateId;
        public int aKx = -1;
        public long duration = -1;
        public int showLiveStatus = -1;
        public int aKH = 0;
        public int showLiveStyle = -1;

        public final AdTrackLog a(AdTemplate adTemplate, String str, String str2, com.kwad.sdk.g.a<AdTrackLog> aVar) {
            h hVar;
            if (adTemplate == null || (hVar = (h) ServiceProvider.get(h.class)) == null || !hVar.FY()) {
                return null;
            }
            AdTrackLog adTrackLog = new AdTrackLog(str, str2);
            this.aKS = adTrackLog;
            adTrackLog.bindABParams(adTemplate);
            if (aVar != null) {
                aVar.accept(this.aKS);
            }
            return this.aKS;
        }

        @Override // com.kwad.sdk.core.response.a.a
        public void afterToJson(JSONObject jSONObject) {
            super.afterToJson(jSONObject);
            int i = this.aKx;
            if (i != -1) {
                ac.putValue(jSONObject, "shield_reason", i);
            }
            long j = this.duration;
            if (j != -1) {
                ac.putValue(jSONObject, "duration", j);
            }
            int i2 = this.showLiveStatus;
            if (i2 != -1) {
                ac.putValue(jSONObject, "show_live_status", i2);
            }
            int i3 = this.showLiveStyle;
            if (i3 != -1) {
                ac.putValue(jSONObject, "show_live_style", i3);
            }
            AdTrackLog adTrackLog = this.aKS;
            if (adTrackLog != null) {
                ac.putValue(jSONObject, "ad_track_log", adTrackLog.toJson().toString());
            }
            JSONObject jSONObject2 = this.aKG;
            if (jSONObject2 != null) {
                try {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject.putOpt(next, this.aKG.get(next));
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public a(@NonNull com.kwad.sdk.core.adlog.c.a aVar) {
        this.aKt = aVar;
        this.mAdTemplate = aVar.adTemplate;
        this.aKs = aVar.aJX;
    }

    private void IN() {
        JSONObject jSONObject = this.aKt.aLr;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        ac.putValue(jSONObject, "clientTimestamp", System.currentTimeMillis());
        putBody("extData", jSONObject.toString());
    }

    private void a(String str, @Nullable com.kwad.sdk.core.adlog.c.a aVar) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        int i = aVar.aLY;
        if (i >= 0) {
            putBody("adOrder", i);
        }
        int i2 = aVar.Qj;
        if (i2 >= 0) {
            putBody("adInterstitialSource", i2);
        }
        if (!TextUtils.isEmpty(aVar.aLw)) {
            putBody("adRenderArea", aVar.aLw);
        }
        putBody("adxResult", aVar.adxResult);
        int i3 = aVar.aMc;
        if (i3 != 0) {
            putBody("fingerSwipeType", i3);
        }
        int i4 = aVar.aMd;
        if (i4 != 0) {
            putBody("fingerSwipeDistance", i4);
        }
        int i5 = aVar.aLV;
        if (i5 != -1) {
            putBody("installStatus", i5);
        }
        C0779a c0779a = aVar.Ql;
        if (c0779a != null) {
            putBody("clientExtData", c0779a.toJson().toString());
        }
        String str2 = aVar.aMg;
        if (str2 != null) {
            putBody("clientPkFailAdInfo", str2);
        }
        int i6 = aVar.Qn;
        if (i6 != -1) {
            putBody("triggerType", i6);
        }
        int i7 = aVar.Qm;
        if (i7 != 0) {
            putBody("photoSizeStyle", i7);
        }
    }

    private void b(String str, @Nullable com.kwad.sdk.core.adlog.c.a aVar) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        int i = aVar.mO;
        if (i != 0) {
            putBody("itemClickType", i);
        }
        if (!TextUtils.isEmpty(aVar.Qk)) {
            putBody(AssistPushConsts.MSG_TYPE_PAYLOAD, aVar.Qk);
        }
        int i2 = aVar.aLN;
        if (i2 != 0) {
            putBody("adAggPageSource", i2);
        }
        int i3 = aVar.aLY;
        if (i3 >= 0) {
            putBody("adOrder", i3);
        }
        int i4 = aVar.Qj;
        if (i4 >= 0) {
            putBody("adInterstitialSource", i4);
        }
        int i5 = aVar.Qn;
        if (i5 != -1) {
            putBody("triggerType", i5);
        }
        int i6 = aVar.aMf;
        if (i6 != 0) {
            putBody("cardCloseType", i6);
        }
        putBody("adxResult", aVar.adxResult);
        double d = aVar.mR;
        if (d > 0.0d) {
            putBody("splashShakeAcceleration", d);
        }
        if (!TextUtils.isEmpty(aVar.aLZ)) {
            putBody("splashInteractionRotateAngle", aVar.aLZ);
        }
        int i7 = aVar.aMc;
        if (i7 != 0) {
            putBody("fingerSwipeType", i7);
        }
        int i8 = aVar.aMd;
        if (i8 != 0) {
            putBody("fingerSwipeDistance", i8);
        }
        long j = aVar.zw;
        if (j > 0) {
            putBody("playedDuration", j);
        }
        int i9 = aVar.aLX;
        if (i9 > 0) {
            putBody("playedRate", i9);
        }
        String str2 = aVar.aMg;
        if (str2 != null) {
            putBody("clientPkFailAdInfo", str2);
        }
        int i10 = aVar.aLF;
        if (i10 != -1) {
            putBody("retainCodeType", i10);
        }
        C0779a c0779a = aVar.Ql;
        if (c0779a != null) {
            putBody("clientExtData", c0779a.toJson().toString());
        }
        int i11 = aVar.aMe;
        if (i11 != 0) {
            putBody("finger_swiper_angle", i11);
        }
        int i12 = aVar.Qm;
        if (i12 != 0) {
            putBody("photoSizeStyle", i12);
        }
    }

    private void c(String str, @Nullable com.kwad.sdk.core.adlog.c.a aVar) {
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        int i = aVar.aLu;
        if (i != 0) {
            putBody("itemCloseType", i);
        }
        int i2 = aVar.aLs;
        if (i2 > 0) {
            putBody("photoPlaySecond", i2);
        }
        int i3 = aVar.aLt;
        if (i3 != 0) {
            putBody("awardReceiveStage", i3);
        }
        int i4 = aVar.aLv;
        if (i4 != 0) {
            putBody("elementType", i4);
        }
        if (!TextUtils.isEmpty(aVar.Qk)) {
            putBody(AssistPushConsts.MSG_TYPE_PAYLOAD, aVar.Qk);
        }
        C0779a c0779a = aVar.Ql;
        if (c0779a != null) {
            putBody("clientExtData", c0779a.toJson().toString());
        }
        int i5 = aVar.aLG;
        if (i5 > 0) {
            putBody("deeplinkType", i5);
        }
        if (!TextUtils.isEmpty(aVar.aLH)) {
            putBody("deeplinkAppName", aVar.aLH);
        }
        int i6 = aVar.aLI;
        if (i6 != 0) {
            putBody("deeplinkFailedReason", i6);
        }
        int i7 = aVar.downloadSource;
        if (i7 > 0) {
            putBody(gf.I, i7);
        }
        int i8 = aVar.aMf;
        if (i8 != 0) {
            putBody("cardCloseType", i8);
        }
        int i9 = aVar.aLJ;
        if (i9 > 0) {
            putBody("isPackageChanged", i9);
        }
        putBody("installedFrom", aVar.aLK);
        putBody("isChangedEndcard", aVar.aLM);
        int i10 = aVar.aLN;
        if (i10 != 0) {
            putBody("adAggPageSource", i10);
        }
        String str2 = aVar.aLL;
        if (str2 != null) {
            putBody("downloadFailedReason", str2);
        }
        if (!br.isNullString(aVar.aLP)) {
            putBody("installedPackageName", aVar.aLP);
        }
        if (!br.isNullString(aVar.aLO)) {
            putBody("serverPackageName", aVar.aLO);
        }
        int i11 = aVar.aLR;
        if (i11 > 0) {
            putBody("closeButtonClickTime", i11);
        }
        int i12 = aVar.aLQ;
        if (i12 > 0) {
            putBody("closeButtonImpressionTime", i12);
        }
        int i13 = aVar.downloadStatus;
        if (i13 >= 0) {
            putBody("downloadStatus", i13);
        }
        long j = aVar.aLS;
        if (j > 0) {
            putBody("landingPageLoadedDuration", j);
        }
        long j2 = aVar.QP;
        if (j2 > 0) {
            putBody("leaveTime", j2);
        }
        long j3 = aVar.aLT;
        if (j3 > 0) {
            putBody("adItemClickBackDuration", j3);
        }
        int i14 = aVar.aLF;
        if (i14 != -1) {
            putBody("retainCodeType", i14);
        }
        long j4 = aVar.aLx;
        if (j4 > -1) {
            putBody("highestLossPrice", j4);
        }
        int i15 = aVar.aLy;
        if (i15 >= 0 || i15 == -9999) {
            putBody("impFailReason", i15);
        }
        long j5 = aVar.aLz;
        if (j5 > -1 || j5 == -9999) {
            putBody("winEcpm", j5);
        }
        int i16 = aVar.adnType;
        if (i16 > 0 || i16 == -9999) {
            putBody("adnType", i16);
        }
        if (!TextUtils.isEmpty(aVar.adnName)) {
            putBody(MediationConstant.KEY_ADN_NAME, aVar.adnName);
        }
        if (!TextUtils.isEmpty(aVar.aLA)) {
            putBody("adnAdvertiser", aVar.aLA);
        }
        if (!TextUtils.isEmpty(aVar.aLB)) {
            putBody("adnTitle", aVar.aLB);
        }
        if (!TextUtils.isEmpty(aVar.aLC)) {
            putBody("adnRequestId", aVar.aLC);
        }
        putBody("adnShowType", aVar.aLD);
        putBody("adnClickType", aVar.aLE);
        putBody("adnMaterialType", aVar.adnMaterialType);
        if (!TextUtils.isEmpty(aVar.adnMaterialUrl)) {
            putBody("adnMaterialUrl", aVar.adnMaterialUrl);
        }
        putBody("downloadCardType", aVar.aLW);
        putBody("landingPageType", aVar.acN);
        int i17 = aVar.Qj;
        if (i17 >= 0) {
            putBody("adInterstitialSource", i17);
        }
        int i18 = aVar.aMa;
        if (i18 > 0) {
            putBody("downloadInstallType", i18);
        }
        int i19 = aVar.aMc;
        if (i19 != 0) {
            putBody("fingerSwipeType", i19);
        }
        int i20 = aVar.aMd;
        if (i20 != 0) {
            putBody("fingerSwipeDistance", i20);
        }
        int i21 = aVar.aMb;
        if (i21 > 0) {
            putBody("businessSceneType", i21);
        }
        long j6 = aVar.zw;
        if (j6 > 0) {
            putBody("playedDuration", j6);
        }
        int i22 = aVar.aLX;
        if (i22 > 0) {
            putBody("playedRate", i22);
        }
        int i23 = aVar.aLU;
        if (i23 != -1) {
            putBody("appStorePageType", i23);
        }
        int i24 = aVar.Qn;
        if (i24 != -1) {
            putBody("triggerType", i24);
        }
        int i25 = aVar.Qm;
        if (i25 != 0) {
            putBody("photoSizeStyle", i25);
        }
    }

    @Override // com.kwad.sdk.core.network.b
    public final void buildBaseBody() {
    }

    @Override // com.kwad.sdk.core.network.b
    public final void buildBaseHeader() {
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final JSONObject getBody() {
        return this.mBodyParams;
    }

    @Override // com.kwad.sdk.core.network.b, com.kwad.sdk.core.network.f
    public final String getUrl() {
        String replaceFirst;
        Context context = ServiceProvider.getContext();
        AdInfo eM = e.eM(this.mAdTemplate);
        int i = this.aKs;
        if (i == 1) {
            String str = eM.adBaseInfo.showUrl;
            replaceFirst = ((this.mAdTemplate.mBidEcpm == 0 && ((h) ServiceProvider.get(h.class)).FN()) ? str.replaceFirst("__PR__", String.valueOf(com.kwad.sdk.core.response.b.a.aV(e.eM(this.mAdTemplate)))) : str.replaceFirst("__PR__", String.valueOf(this.mAdTemplate.mBidEcpm))).replaceFirst("__TYPE__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerType)).replaceFirst("__BEHAVIOR__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerBehavior));
            a(replaceFirst, this.aKt);
            a(replaceFirst, this.mAdTemplate, this.aKt);
        } else if (i == 2) {
            replaceFirst = al.av(context, al.a(eM.adBaseInfo.clickUrl, this.aKt.mQ)).replaceFirst("__PR__", String.valueOf(this.mAdTemplate.mBidEcpm)).replaceFirst("__TYPE__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerType)).replaceFirst("__BEHAVIOR__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerBehavior));
            b(replaceFirst, this.aKt);
            a(replaceFirst, this.mAdTemplate, this.aKt);
        } else {
            replaceFirst = eM.adBaseInfo.convUrl.replaceFirst("__ACTION__", String.valueOf(i)).replaceFirst("__PR__", String.valueOf(this.mAdTemplate.mBidEcpm)).replaceFirst("__TYPE__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerType)).replaceFirst("__BEHAVIOR__", String.valueOf(this.mAdTemplate.mVideoPlayerStatus.mVideoPlayerBehavior));
            c(replaceFirst, this.aKt);
        }
        IN();
        return replaceFirst;
    }

    private void a(String str, AdTemplate adTemplate, @Nullable com.kwad.sdk.core.adlog.c.a aVar) {
        if (TextUtils.isEmpty(str) || adTemplate == null) {
            return;
        }
        int i = adTemplate.mInitVoiceStatus;
        if (i != 0) {
            putBody("initVoiceStatus", i);
        }
        if (this.mAdTemplate.mBidEcpm == 0) {
            putBody("ecpmType", 2);
        } else {
            putBody("ecpmType", 1);
        }
        if (aVar == null) {
            return;
        }
        int i2 = aVar.aLN;
        if (i2 != 0) {
            putBody("adAggPageSource", i2);
        }
        if (TextUtils.isEmpty(aVar.Qk)) {
            return;
        }
        putBody(AssistPushConsts.MSG_TYPE_PAYLOAD, aVar.Qk);
    }
}
