package com.kwad.sdk.core.response.b;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.api.model.KsLiveInfo;
import com.kwad.sdk.api.model.liveModel.KsCouponInfo;
import com.kwad.sdk.api.model.liveModel.KsLiveBaseInfo;
import com.kwad.sdk.api.model.liveModel.KsLiveShopInfo;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.AdVideoPreCacheConfig;
import com.kwad.sdk.core.response.model.CouponInfo;
import com.kwad.sdk.core.response.model.LiveInfo;
import com.kwad.sdk.core.response.model.PhotoInfo;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.service.ServiceProvider;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {
    @Nullable
    private static g Nr() {
        com.kwad.sdk.service.a.f fVar = (com.kwad.sdk.service.a.f) ServiceProvider.get(com.kwad.sdk.service.a.f.class);
        if (fVar != null) {
            return fVar.Ah();
        }
        return null;
    }

    public static boolean O(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return false;
        }
        AdInfo eM = eM(adTemplate);
        return (a.aJ(eM) || a.dc(eM) || eU(adTemplate) != 3) ? false : true;
    }

    @Nullable
    public static AdTemplate a(List<AdTemplate> list, long j, int i) {
        if (j >= 0 && list != null) {
            for (AdTemplate adTemplate : list) {
                if (b(adTemplate, j, i)) {
                    return adTemplate;
                }
            }
        }
        return null;
    }

    public static boolean b(List<AdTemplate> list, long j, int i) {
        AdTemplate a2 = a(list, j, i);
        if (a2 == null) {
            return false;
        }
        long eW = eW(a2);
        int eG = eG(a2);
        if (i > 0) {
            if (eW != j || eG != i) {
                return false;
            }
        } else if (eW != j) {
            return false;
        }
        return true;
    }

    public static boolean eE(@NonNull AdTemplate adTemplate) {
        return (adTemplate.realShowType != 2 || adTemplate.adInfoList.isEmpty() || adTemplate.adInfoList.get(0) == null) ? false : true;
    }

    public static long eF(@NonNull AdTemplate adTemplate) {
        return adTemplate.posId;
    }

    public static int eG(@NonNull AdTemplate adTemplate) {
        return adTemplate.adStyle;
    }

    @Deprecated
    public static int eH(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return 0;
        }
        SceneImpl sceneImpl = adTemplate.mAdScene;
        return (sceneImpl == null || sceneImpl.adStyle == 0) ? eG(adTemplate) : sceneImpl.getAdStyle();
    }

    public static int eI(@NonNull AdTemplate adTemplate) {
        return adTemplate.contentType;
    }

    public static long eJ(@NonNull AdTemplate adTemplate) {
        return adTemplate.llsid;
    }

    public static String eK(@NonNull AdTemplate adTemplate) {
        return adTemplate.extra;
    }

    public static String eL(@NonNull AdTemplate adTemplate) {
        return adTemplate.impAdExtra;
    }

    @NonNull
    public static AdInfo eM(@NonNull AdTemplate adTemplate) {
        AdInfo adInfo = adTemplate.adInfoList.size() > 0 ? adTemplate.adInfoList.get(0) : null;
        if (adInfo != null) {
            return adInfo;
        }
        com.kwad.sdk.core.d.c.e("AdTemplateHelper", "adInfo in null");
        return new AdInfo();
    }

    @NonNull
    public static PhotoInfo eN(@NonNull AdTemplate adTemplate) {
        return adTemplate.photoInfo;
    }

    public static String eO(@NonNull AdTemplate adTemplate) {
        return eE(adTemplate) ? a.M(eM(adTemplate)) : h.a(eN(adTemplate));
    }

    public static String eP(@NonNull AdTemplate adTemplate) {
        return eM(adTemplate).adConversionInfo.appDownloadUrl;
    }

    public static String eQ(@NonNull AdTemplate adTemplate) {
        g Nr = Nr();
        String Nv = Nr == null ? "" : Nr.Nv();
        return TextUtils.isEmpty(Nv) ? Nv : a.ab(eM(adTemplate));
    }

    public static String eR(@NonNull AdTemplate adTemplate) {
        if (eE(adTemplate)) {
            return a.ct(eM(adTemplate));
        }
        g Nr = Nr();
        return Nr == null ? "" : Nr.Nw();
    }

    public static long eS(@NonNull AdTemplate adTemplate) {
        if (eE(adTemplate)) {
            return a.ae(eM(adTemplate));
        }
        g Nr = Nr();
        return Nr == null ? adTemplate.hashCode() : Nr.Nx();
    }

    public static int eT(@NonNull AdTemplate adTemplate) {
        g Nr = Nr();
        if (Nr == null) {
            return 0;
        }
        return Nr.Ny();
    }

    public static int eU(AdTemplate adTemplate) {
        if (adTemplate == null) {
            return -1;
        }
        return eM(adTemplate).adBaseInfo.taskType;
    }

    public static String eV(@NonNull AdTemplate adTemplate) {
        return eE(adTemplate) ? a.cN(eM(adTemplate)) : h.c(eN(adTemplate));
    }

    public static long eW(@Nullable AdTemplate adTemplate) {
        if (adTemplate == null) {
            return 0L;
        }
        return eM(adTemplate).adBaseInfo.creativeId;
    }

    public static boolean eX(AdTemplate adTemplate) {
        return eM(adTemplate).adConversionInfo.blockCallbackIfSpam && adTemplate.mCheatingFlow;
    }

    public static boolean eY(@NonNull AdTemplate adTemplate) {
        int n = n(adTemplate, true);
        return n == 1 || n == 2;
    }

    public static boolean eZ(@NonNull AdTemplate adTemplate) {
        int n = n(adTemplate, false);
        return n == 1 || n == 2;
    }

    public static int fa(@NonNull AdTemplate adTemplate) {
        return eM(adTemplate).adBaseInfo.ecpm;
    }

    public static boolean fb(@NonNull AdTemplate adTemplate) {
        AdInfo eM = eM(adTemplate);
        return eM.adStyleConfInfo.adPushDownloadJumpType == 0 && eG(adTemplate) == 17 && a.aJ(eM);
    }

    public static int fc(@NonNull AdTemplate adTemplate) {
        AdVideoPreCacheConfig adVideoPreCacheConfig = adTemplate.adVideoPreCacheConfig;
        if (adVideoPreCacheConfig != null) {
            return adVideoPreCacheConfig.adVideoPreCacheSize;
        }
        com.kwad.sdk.service.a.h hVar = (com.kwad.sdk.service.a.h) ServiceProvider.get(com.kwad.sdk.service.a.h.class);
        if (hVar != null) {
            return hVar.FZ();
        }
        return 800;
    }

    public static KsLiveInfo fd(AdTemplate adTemplate) {
        AdInfo eM = eM(adTemplate);
        if (eM.adBaseInfo.roiType == 0) {
            return null;
        }
        KsLiveInfo ksLiveInfo = new KsLiveInfo();
        ksLiveInfo.setRoiType(eM.adBaseInfo.roiType);
        KsLiveBaseInfo ksLiveBaseInfo = ksLiveInfo.getKsLiveBaseInfo();
        String str = eM.advertiserInfo.userName;
        if (str != null) {
            ksLiveBaseInfo.setUserName(str);
        }
        String str2 = eM.advertiserInfo.portraitUrl;
        if (str2 != null) {
            ksLiveBaseInfo.setPortraitUrl(str2);
        }
        long j = eM.adBaseInfo.liveDisplayWatchingCount;
        if (j > 0) {
            ksLiveBaseInfo.setLiveDisplayWatchingCount(j);
        }
        KsLiveShopInfo ksLiveShopInfo = new KsLiveShopInfo();
        AdProductInfo adProductInfo = eM.adProductInfo;
        ksLiveShopInfo.setIcon(adProductInfo.icon);
        ksLiveShopInfo.setName(adProductInfo.name);
        ksLiveShopInfo.setPrice(adProductInfo.price);
        ksLiveShopInfo.setOriginPrice(adProductInfo.originPrice);
        ksLiveShopInfo.setVolume(adProductInfo.volume);
        List<CouponInfo> list = adProductInfo.couponList;
        if (list != null && list.size() > 0) {
            ksLiveShopInfo.setHaveCoupon(true);
        }
        ksLiveInfo.getKsLiveShopInfo().add(ksLiveShopInfo);
        KsCouponInfo ksCouponInfo = new KsCouponInfo();
        CouponInfo firstCouponList = adProductInfo.getFirstCouponList();
        if (firstCouponList != null) {
            ksCouponInfo.setDisplayBase(firstCouponList.displayBase);
            ksCouponInfo.setDisplayType(firstCouponList.displayType);
            ksCouponInfo.setDisplayValue(firstCouponList.displayValue);
            ksCouponInfo.setEndFetchTime(firstCouponList.endFetchTime);
            ksCouponInfo.setStartFetchTime(firstCouponList.startFetchTime);
            ksLiveInfo.getKsCouponInfo().add(ksCouponInfo);
        }
        return ksLiveInfo;
    }

    public static int fe(@NonNull AdTemplate adTemplate) {
        return eM(adTemplate).adBaseInfo.adRolloutSize;
    }

    public static boolean ff(@NonNull AdTemplate adTemplate) {
        int eG = eG(adTemplate);
        if (eG == 13) {
            return true;
        }
        return eG == 23 && fe(adTemplate) == 2;
    }

    public static boolean fg(@NonNull AdTemplate adTemplate) {
        int eG = eG(adTemplate);
        if (eG == 3) {
            return true;
        }
        return eG == 23 && fe(adTemplate) == 1;
    }

    public static int fh(@NonNull AdTemplate adTemplate) {
        return adTemplate.type;
    }

    public static int fi(@NonNull AdTemplate adTemplate) {
        return adTemplate.defaultType;
    }

    public static long fj(@NonNull AdTemplate adTemplate) {
        return eM(adTemplate).adProductInfo.itemId;
    }

    public static boolean fk(AdTemplate adTemplate) {
        LiveInfo liveInfo;
        return (adTemplate == null || (liveInfo = adTemplate.liveInfo) == null || liveInfo.playInfo == null) ? false : true;
    }

    public static boolean m(AdTemplate adTemplate, boolean z) {
        if (adTemplate == null) {
            return false;
        }
        AdInfo eM = eM(adTemplate);
        return a.aJ(eM) && !a.dc(eM) && !z && eU(adTemplate) == 2;
    }

    public static int n(@NonNull AdTemplate adTemplate, boolean z) {
        AdInfo eM = eM(adTemplate);
        if (!fg(adTemplate)) {
            return eM.adBaseInfo.mABParams.playableStyle;
        }
        int i = z ? eM.adMatrixInfo.adDataV2.actionBarInfo.cardType : eM.adMatrixInfo.adDataV2.endCardInfo.cardType;
        if (i == 5) {
            return 1;
        }
        return i == 6 ? 2 : -1;
    }

    public static boolean b(AdTemplate adTemplate, long j, int i) {
        long eW = eW(adTemplate);
        int eG = eG(adTemplate);
        if (i > 0) {
            if (eW != j || eG != i) {
                return false;
            }
        } else if (eW != j) {
            return false;
        }
        return true;
    }
}
