package com.kwad.sdk.core.response.b;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.FeedSlideConf;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.as;
import com.kwad.sdk.utils.br;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static Random aWO = new Random();

    public static int a(boolean z, @NonNull AdInfo adInfo) {
        return z ? adInfo.adMatrixInfo.adDataV2.neoTKInfo.renderType : adInfo.adMatrixInfo.adDataV2.fullScreenInfo.renderType;
    }

    @NonNull
    public static AdMatrixInfo cJ(@NonNull AdTemplate adTemplate) {
        return e.eE(adTemplate) ? e.eM(adTemplate).adMatrixInfo : new AdMatrixInfo();
    }

    public static List<AdMatrixInfo.MatrixTemplate> cK(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).styles.templateList;
    }

    @NonNull
    public static AdMatrixInfo.AdDataV2 cL(@NonNull AdTemplate adTemplate) {
        return e.eM(adTemplate).adMatrixInfo.adDataV2;
    }

    public static FeedSlideConf cM(@NonNull AdTemplate adTemplate) {
        JSONArray optJSONArray;
        AdMatrixInfo.TemplateData t = t(adTemplate, dj(adTemplate).templateId);
        try {
            JSONObject optJSONObject = new JSONObject(t != null ? t.data : "").optJSONObject("slideInfo");
            if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("angle")) != null && optJSONArray.length() > 1) {
                FeedSlideConf feedSlideConf = new FeedSlideConf();
                feedSlideConf.minRange = ((Integer) optJSONArray.get(0)).intValue();
                feedSlideConf.maxRange = ((Integer) optJSONArray.get(1)).intValue();
                return feedSlideConf;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @NonNull
    public static AdMatrixInfo.InterstitialCardInfo cN(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.interstitialCardInfo;
    }

    @Nullable
    public static String cO(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = s(adTemplate, cJ(adTemplate).adDataV2.splashActionBarInfo.templateId);
        return s != null ? s.templateUrl : "";
    }

    @NonNull
    private static AdMatrixInfo.ActionBarInfoNew cP(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.actionBarInfo;
    }

    @Nullable
    public static String cQ(@NonNull AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        boolean z = e.fg(adTemplate) || e.eG(adTemplate) == 2;
        if (a.cW(eM)) {
            return "";
        }
        if (z && a.cI(adTemplate)) {
            AdMatrixInfo.MatrixTemplate s = s(adTemplate, dP(adTemplate).templateId);
            return s != null ? s.templateUrl : "";
        }
        AdMatrixInfo.MatrixTemplate s2 = s(adTemplate, cP(adTemplate).templateId);
        return s2 != null ? s2.templateUrl : "";
    }

    public static long cR(@NonNull AdTemplate adTemplate) {
        return cP(adTemplate).maxTimeOut;
    }

    public static boolean cS(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(cQ(adTemplate));
    }

    @NonNull
    private static AdMatrixInfo.AggregationCardInfo cT(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.aggregationCardInfo;
    }

    @Nullable
    public static String cU(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = s(adTemplate, cT(adTemplate).templateId);
        return s != null ? s.templateUrl : "";
    }

    public static long cV(@NonNull AdTemplate adTemplate) {
        return u(adTemplate, cT(adTemplate).templateId);
    }

    public static long cW(@NonNull AdTemplate adTemplate) {
        return cT(adTemplate).changeTime * 1000;
    }

    public static int cX(@NonNull AdTemplate adTemplate) {
        return cT(adTemplate).maxTimesPerDay;
    }

    public static long cY(@NonNull AdTemplate adTemplate) {
        return cT(adTemplate).intervalTime;
    }

    public static boolean cZ(@NonNull AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        return !a.aJ(eM) && a.ax(eM);
    }

    public static boolean dA(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(es(adTemplate));
    }

    public static String dB(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.FeedTKInfo m104do = m104do(adTemplate);
        return TextUtils.isEmpty(m104do.templateId) ? "ksad-feed-card" : m104do.templateId;
    }

    public static boolean dC(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(dq(adTemplate));
    }

    public static float dD(@NonNull AdTemplate adTemplate) {
        int i;
        try {
            i = e.eM(adTemplate).adMatrixInfo.adDataV2.interstitialCardInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            i = 7;
        }
        if (i > 0) {
            return i;
        }
        return 7.0f;
    }

    public static boolean dE(@NonNull AdTemplate adTemplate) {
        try {
            return e.eM(adTemplate).adMatrixInfo.adDataV2.interstitialCardInfo.renderType == 1;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return false;
        }
    }

    public static float dF(@NonNull AdTemplate adTemplate) {
        int i;
        try {
            i = e.eM(adTemplate).adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            i = 7;
        }
        return i;
    }

    public static boolean dG(@NonNull AdInfo adInfo) {
        return !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.splashEndCardTKInfo.templateId);
    }

    public static boolean dH(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashEndCardTKInfo.endCardFullScreenClick;
    }

    public static boolean dI(@NonNull AdInfo adInfo) {
        return !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.topFloorTKInfo.templateId);
    }

    public static boolean dJ(@NonNull AdInfo adInfo) {
        return !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.splashPlayCardTKInfo.templateId);
    }

    public static boolean dK(@NonNull AdInfo adInfo) {
        if (dL(adInfo)) {
            return adInfo.adMatrixInfo.adDataV2.activityMiddlePageInfo.showHeaderBar;
        }
        return true;
    }

    public static boolean dL(@NonNull AdInfo adInfo) {
        return !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.activityMiddlePageInfo.templateId);
    }

    public static String dM(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.rotateInfo.title;
    }

    public static String dN(@NonNull AdInfo adInfo) {
        try {
            return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.subtitle;
        } catch (Exception unused) {
            return "摇一摇";
        }
    }

    public static long dO(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.tkDefaultTimeout;
    }

    public static String dP(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.rotateInfo.subTitle;
    }

    public static String dQ(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.splashActionBarInfo.title;
    }

    public static boolean dR(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.interstitialCardInfo.interactionInfo.interactiveStyle == 2;
    }

    public static int dS(@NonNull AdInfo adInfo) {
        try {
            int i = adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.componentIndex;
            if (i != 2) {
                return 1;
            }
            return i;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return 1;
        }
    }

    public static boolean dT(@NonNull AdInfo adInfo) {
        AdMatrixInfo.AdInteractionInfo adInteractionInfo = adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo;
        return adInteractionInfo.isMediaDisable && adInteractionInfo.interactiveStyle == 4;
    }

    public static boolean dU(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 2;
    }

    public static int dV(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle;
    }

    public static int dW(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle;
    }

    public static boolean dX(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 2;
    }

    public static boolean dY(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 1;
    }

    public static boolean dZ(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 1;
    }

    public static boolean da(@NonNull AdTemplate adTemplate) {
        if (!TextUtils.isEmpty(cU(adTemplate)) && cV(adTemplate) > 0) {
            return as.isOrientationPortrait();
        }
        return false;
    }

    @NonNull
    private static AdMatrixInfo.BaseMatrixTemplate db(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.halfCardInfo;
    }

    @Nullable
    public static String dc(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = s(adTemplate, db(adTemplate).templateId);
        return s != null ? s.templateUrl : "";
    }

    @NonNull
    private static AdMatrixInfo.EndCardInfo dd(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.endCardInfo;
    }

    @Nullable
    public static String de(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = s(adTemplate, dd(adTemplate).templateId);
        return s != null ? s.templateUrl : "";
    }

    public static boolean df(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(de(adTemplate));
    }

    @Nullable
    private static String dg(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = s(adTemplate, e.eM(adTemplate).adMatrixInfo.adDataV2.activityMiddlePageInfo.templateId);
        return s != null ? s.templateUrl : "";
    }

    public static String dh(@NonNull AdTemplate adTemplate) {
        return di(adTemplate) ? dg(adTemplate) : a.aW(e.eM(adTemplate));
    }

    private static boolean di(@NonNull AdTemplate adTemplate) {
        return (adTemplate.mIsForceJumpLandingPage || a.cG(adTemplate) || !dL(e.eM(adTemplate))) ? false : true;
    }

    @NonNull
    private static AdMatrixInfo.FeedInfo dj(@NonNull AdTemplate adTemplate) {
        return dl(adTemplate) ? cJ(adTemplate).adDataV2.adUnionFeedLiveTemplateInfo : cJ(adTemplate).adDataV2.feedInfo;
    }

    @NonNull
    private static AdMatrixInfo.NativeMatrixAdInfo dk(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.nativeAdInfo;
    }

    private static boolean dl(@NonNull AdTemplate adTemplate) {
        return a.cW(e.eM(adTemplate));
    }

    @NonNull
    private static AdMatrixInfo.FeedInfo dm(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.adUnionFeedLiveMediaInfo;
    }

    @Nullable
    public static String dn(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = s(adTemplate, dj(adTemplate).templateId);
        return s != null ? s.templateUrl : "";
    }

    /* renamed from: do, reason: not valid java name */
    private static AdMatrixInfo.FeedTKInfo m104do(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.feedTKCardInfo;
    }

    public static AdMatrixInfo.NativeTKInfo dp(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.nativeTKCardInfo;
    }

    @Nullable
    public static String dq(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = s(adTemplate, dm(adTemplate).templateId);
        return s != null ? s.templateUrl : "";
    }

    @Nullable
    public static boolean dr(@NonNull AdTemplate adTemplate) {
        return dj(adTemplate).interactionInfo.interactiveStyle == 2;
    }

    @Nullable
    public static boolean ds(@NonNull AdTemplate adTemplate) {
        return dj(adTemplate).interactionInfo.shakeInfo.clickDisabled;
    }

    @Nullable
    public static int dt(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.ShakeInfo shakeInfo;
        AdMatrixInfo.AdInteractionInfo adInteractionInfo = dj(adTemplate).interactionInfo;
        if (adInteractionInfo == null || (shakeInfo = adInteractionInfo.shakeInfo) == null) {
            return 0;
        }
        return shakeInfo.acceleration;
    }

    @Nullable
    public static boolean du(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.ShakeInfo shakeInfo;
        AdMatrixInfo.AdInteractionInfo adInteractionInfo = dk(adTemplate).interactionInfo;
        if (adInteractionInfo == null || (shakeInfo = adInteractionInfo.shakeInfo) == null) {
            return false;
        }
        return shakeInfo.enable;
    }

    @Nullable
    public static int dv(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.ShakeInfo shakeInfo;
        AdMatrixInfo.AdInteractionInfo adInteractionInfo = dk(adTemplate).interactionInfo;
        if (adInteractionInfo == null || (shakeInfo = adInteractionInfo.shakeInfo) == null) {
            return 0;
        }
        return shakeInfo.acceleration;
    }

    public static double dw(@NonNull AdTemplate adTemplate) {
        return e.eM(adTemplate).adStyleInfo.feedAdInfo.heightRatio;
    }

    public static boolean dx(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(dn(adTemplate));
    }

    public static boolean dy(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(m104do(adTemplate).templateId);
    }

    public static boolean dz(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.NativeTKInfo dp = dp(adTemplate);
        return (dp == null || TextUtils.isEmpty(dp.templateId) || dp.renderType != 1) ? false : true;
    }

    public static boolean ea(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 3;
    }

    public static boolean eb(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 10;
    }

    public static boolean ec(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 3;
    }

    public static boolean ed(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 10;
    }

    public static boolean ee(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 9;
    }

    public static boolean ef(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactivityDefaultStyle == 12;
    }

    public static boolean eg(@NonNull AdInfo adInfo) {
        try {
            int i = adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle;
            return i == 4 || i == 9;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean eh(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.interactiveStyle == 4;
    }

    public static boolean ei(@NonNull AdInfo adInfo) {
        return !adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.shakeInfo.clickDisabled;
    }

    public static long ej(@NonNull AdInfo adInfo) {
        try {
            long j = adInfo.adMatrixInfo.adDataV2.splashInfo.interactionInfo.switchDefaultTime;
            if (j <= 0) {
                return 1500L;
            }
            return j;
        } catch (Exception unused) {
            return 1500L;
        }
    }

    public static boolean ek(@NonNull AdInfo adInfo) {
        return !adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.shakeInfo.clickDisabled;
    }

    public static float el(@NonNull AdInfo adInfo) {
        int i;
        try {
            i = adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            i = 7;
        }
        return i;
    }

    public static float em(@NonNull AdInfo adInfo) {
        int i;
        try {
            i = adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.shakeInfo.acceleration;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            i = 7;
        }
        return i;
    }

    public static String en(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.title;
    }

    public static String eo(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.shakeInfo.title;
    }

    public static String ep(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.shakeInfo.subtitle;
    }

    public static String eq(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.shakeInfo.subtitle;
    }

    public static AdMatrixInfo.DownloadTexts er(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.splashActionBarInfo.downloadTexts;
    }

    public static AdMatrixInfo.DownloadTexts es(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.splashActionBarInfo.downloadTexts;
    }

    public static boolean et(@NonNull AdInfo adInfo) {
        for (AdMatrixInfo.MatrixTag matrixTag : adInfo.adMatrixInfo.tag) {
            if ("playEndClose".equals(matrixTag.type)) {
                return matrixTag.isHide;
            }
        }
        return false;
    }

    public static boolean eu(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.neoTKInfo.renderType == 1;
    }

    public static boolean ev(@NonNull AdInfo adInfo) {
        return (a.bO(adInfo) || TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.preLandingPageTKInfo.templateId)) ? false : true;
    }

    public static int ew(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.preLandingPageTKInfo.preLandingPageShowType;
    }

    public static String ex(@NonNull AdInfo adInfo) {
        return adInfo.adMatrixInfo.adDataV2.videoLiveTKInfo.templateId;
    }

    public static boolean ey(@NonNull AdInfo adInfo) {
        return a.bh(adInfo) && !TextUtils.isEmpty(adInfo.adMatrixInfo.adDataV2.videoImageTKInfo.templateId);
    }

    public static boolean fk(String str) {
        try {
            return ((com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class)).cN(str);
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean g(@NonNull AdInfo adInfo) {
        return (!adInfo.adRewardInfo.recommendAggregateSwitch || a.dc(adInfo) || a.bO(adInfo)) ? false : true;
    }

    @Nullable
    public static AdMatrixInfo.MatrixTemplate s(@NonNull AdTemplate adTemplate, String str) {
        for (AdMatrixInfo.MatrixTemplate matrixTemplate : cJ(adTemplate).styles.templateList) {
            if (br.isEquals(str, matrixTemplate.templateId)) {
                return matrixTemplate;
            }
        }
        return null;
    }

    @Nullable
    private static AdMatrixInfo.TemplateData t(@NonNull AdTemplate adTemplate, String str) {
        for (AdMatrixInfo.TemplateData templateData : cJ(adTemplate).adDataV2.templateDataList) {
            if (br.isEquals(str, templateData.templateId)) {
                return templateData;
            }
        }
        return null;
    }

    private static long u(@NonNull AdTemplate adTemplate, String str) {
        AdMatrixInfo.TemplateData t = t(adTemplate, str);
        if (t != null) {
            return t.templateDelayTime;
        }
        return 0L;
    }

    public static AdMatrixInfo.RotateInfo dG(@NonNull AdTemplate adTemplate) {
        try {
            return e.eM(adTemplate).adMatrixInfo.adDataV2.splashInfo.interactionInfo.rotateInfo;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return null;
        }
    }

    public static AdMatrixInfo.RotateInfo dH(@NonNull AdTemplate adTemplate) {
        try {
            AdMatrixInfo.AdInteractionInfo adInteractionInfo = dj(adTemplate).interactionInfo;
            if (adInteractionInfo != null) {
                return adInteractionInfo.rotateInfo;
            }
            return null;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return null;
        }
    }

    public static AdMatrixInfo.RotateInfo dI(@NonNull AdTemplate adTemplate) {
        try {
            AdMatrixInfo.AdInteractionInfo adInteractionInfo = dk(adTemplate).interactionInfo;
            if (adInteractionInfo != null) {
                return adInteractionInfo.rotateInfo;
            }
            return null;
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            return null;
        }
    }

    @NonNull
    private static AdMatrixInfo.BaseMatrixTemplate dJ(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.complianceCardInfo;
    }

    public static boolean dL(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(dK(adTemplate));
    }

    @NonNull
    private static AdMatrixInfo.BaseMatrixTemplate dM(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.downloadConfirmCardInfo;
    }

    public static boolean dO(@NonNull AdTemplate adTemplate) {
        return !TextUtils.isEmpty(dN(adTemplate));
    }

    public static AdMatrixInfo.MerchantLiveReservationInfo dP(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.merchantLiveReservationInfo;
    }

    public static AdMatrixInfo.FullScreenInfo dQ(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.fullScreenInfo;
    }

    public static AdMatrixInfo.SplashPlayCardTKInfo dR(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.splashPlayCardTKInfo;
    }

    public static int dT(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.splashPlayCardTKInfo.renderType;
    }

    public static AdMatrixInfo.AdBannerTKInfo dU(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.bannerTKInfo;
    }

    public static boolean dV(AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        return (g(eM) || e.eY(adTemplate) || cP(adTemplate).cardType == 4 || e.eM(adTemplate).adStyleInfo2.playDetailInfo.detailCommonInfo.rewardInteractionType > 0 || eM.adMatrixInfo.adDataV2.fullScreenInfo.interactionInfo.interactiveStyle != 2) ? false : true;
    }

    public static boolean dW(AdTemplate adTemplate) {
        AdInfo eM = e.eM(adTemplate);
        return (g(eM) || e.eY(adTemplate) || cP(adTemplate).cardType == 4 || e.eM(adTemplate).adStyleInfo2.playDetailInfo.detailWebCardInfo.cardType == 4 || eM.adMatrixInfo.adDataV2.neoVideoInfo.interactionInfo.interactiveStyle != 2) ? false : true;
    }

    @Nullable
    public static AdMatrixInfo.PreLandingPageTKInfo dX(@NonNull AdTemplate adTemplate) {
        return e.eM(adTemplate).adMatrixInfo.adDataV2.preLandingPageTKInfo;
    }

    public static boolean dY(@NonNull AdTemplate adTemplate) {
        return cL(adTemplate).installedActivateInfo.cardSwitch;
    }

    public static long dZ(@NonNull AdTemplate adTemplate) {
        long j = cL(adTemplate).installedActivateInfo.showTime;
        if (j > 0) {
            return j;
        }
        return 0L;
    }

    public static String ea(AdTemplate adTemplate) {
        return cL(adTemplate).topFloorTKInfo.templateId;
    }

    public static String eb(AdTemplate adTemplate) {
        return cL(adTemplate).neoTKInfo.templateId;
    }

    public static String ec(AdTemplate adTemplate) {
        return cL(adTemplate).videoLiveTKInfo.templateId;
    }

    public static String ed(AdTemplate adTemplate) {
        return cL(adTemplate).innerEcLiveTKInfo.templateId;
    }

    public static String ee(AdTemplate adTemplate) {
        return cL(adTemplate).videoImageTKInfo.templateId;
    }

    public static String ef(AdTemplate adTemplate) {
        return cL(adTemplate).fullScreenInfo.templateId;
    }

    public static String eg(AdTemplate adTemplate) {
        return cL(adTemplate).rewardVideoTaskInfo.templateId;
    }

    public static String eh(AdTemplate adTemplate) {
        return cL(adTemplate).splashPlayCardTKInfo.templateId;
    }

    public static String ei(AdTemplate adTemplate) {
        return cL(adTemplate).splashEndCardTKInfo.templateId;
    }

    public static String ej(AdTemplate adTemplate) {
        return cL(adTemplate).bannerTKInfo.templateId;
    }

    public static String ek(AdTemplate adTemplate) {
        return cL(adTemplate).interstitialCardInfo.templateId;
    }

    public static String en(AdTemplate adTemplate) {
        return cL(adTemplate).rewardWebTaskCloseInfo.templateId;
    }

    public static String eo(AdTemplate adTemplate) {
        return cL(adTemplate).rewardVideoInteractInfo.templateId;
    }

    public static String ep(AdTemplate adTemplate) {
        return cL(adTemplate).pushTKInfo.templateId;
    }

    public static String eq(AdTemplate adTemplate) {
        return cL(adTemplate).preLandingPageTKInfo.templateId;
    }

    public static String er(AdTemplate adTemplate) {
        return cL(adTemplate).feedTKCardInfo.templateId;
    }

    public static String es(AdTemplate adTemplate) {
        return cL(adTemplate).drawTKCardInfo.templateId;
    }

    public static String eu(AdTemplate adTemplate) {
        return cL(adTemplate).innerEcAuthInfo.closureAuthToastText;
    }

    public static boolean ew(AdTemplate adTemplate) {
        return cL(adTemplate).innerEcAuthInfo.showAuthDialogSwitch;
    }

    @Nullable
    public static String dK(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = s(adTemplate, dJ(adTemplate).templateId);
        return s != null ? s.templateUrl : "";
    }

    @Nullable
    public static String dN(@NonNull AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate s = s(adTemplate, dM(adTemplate).templateId);
        return s != null ? s.templateUrl : "";
    }

    public static long dS(@NonNull AdTemplate adTemplate) {
        return cJ(adTemplate).adDataV2.splashPlayCardTKInfo.tkTimeout;
    }

    public static String el(AdTemplate adTemplate) {
        return cL(adTemplate).confirmTKInfo.templateId;
    }

    public static String em(AdTemplate adTemplate) {
        return cL(adTemplate).activityTKInfo.templateId;
    }

    public static int ev(AdTemplate adTemplate) {
        return cL(adTemplate).innerEcAuthInfo.cancelClosureAuthTime;
    }

    public static boolean et(AdTemplate adTemplate) {
        AdMatrixInfo.InnerEcAuthInfo innerEcAuthInfo = cL(adTemplate).innerEcAuthInfo;
        return innerEcAuthInfo.showAuthDialogSwitch && innerEcAuthInfo.closureAuthToastSwitch;
    }
}
